'use strict';

/**
 * LexiaPy assistant backend.
 *
 * Keeps the Gemini API key on the server: the Android app never ships a
 * provider credential, it only calls this small HTTP contract.
 *
 *   GET  /health                 -> { status, gemini, model }
 *   POST /api/assistant/chat     -> { text, citations, suggestedFollowUps, isDraftTemplate }
 *        body: { prompt: string, profile: "ABOGADO" | "CIUDADANO" }
 *
 * Zero npm dependencies: Node 22 ships fetch, http and AbortSignal.timeout.
 */

const http = require('node:http');

const PORT = Number(process.env.PORT || 8080);
const GEMINI_API_KEY = process.env.GEMINI_API_KEY || '';
const GEMINI_MODEL = process.env.GEMINI_MODEL || 'gemini-flash-latest';
const GEMINI_URL =
  `https://generativelanguage.googleapis.com/v1beta/models/${GEMINI_MODEL}:generateContent`;

const MAX_PROMPT_CHARS = 1500;
const MAX_BODY_BYTES = 16 * 1024;
const PROVIDER_TIMEOUT_MS = 45_000;
const RATE_LIMIT_MAX = 20;
const RATE_LIMIT_WINDOW_MS = 10 * 60 * 1000;
const PROFILES = new Set(['ABOGADO', 'CIUDADANO']);

const RESPONSE_SCHEMA = {
  type: 'object',
  properties: {
    text: { type: 'string' },
    citations: { type: 'array', items: { type: 'string' } },
    suggestedFollowUps: { type: 'array', items: { type: 'string' } },
    isDraftTemplate: { type: 'boolean' },
  },
  required: ['text', 'citations', 'suggestedFollowUps', 'isDraftTemplate'],
};

const SYSTEM_INSTRUCTION = [
  'Sos LexiaPy, un asistente jurídico especializado en la legislación de la República del Paraguay.',
  'Respondé siempre en español rioplatense/paraguayo, con precisión normativa y sin inventar artículos:',
  'si no estás seguro de una norma, aclaralo expresamente.',
  'Citá normas reales (Constitución Nacional de 1992, Código Civil, Código Procesal Civil, Ley 213/93,',
  'Ley 1680/01 CNA, Código Penal) y jurisprudencia de la Corte Suprema de Justicia cuando corresponda.',
  'Adaptá el registro al perfil: ABOGADO pide fundamentación técnica y plazos procesales;',
  'CIUDADANO pide lenguaje sencillo, pasos concretos y sin jerga.',
  'Cuando el pedido sea redactar un escrito, devolvé el borrador completo con placeholders entre corchetes',
  'y marcá isDraftTemplate en true.',
  'No brindes asesoramiento para delinquir ni datos de terceros.',
  'Devolvé únicamente el JSON del esquema pedido.',
].join(' ');

/** ip -> { count, resetAt } */
const rateBuckets = new Map();

function isRateLimited(ip) {
  const now = Date.now();
  const bucket = rateBuckets.get(ip);
  if (!bucket || bucket.resetAt <= now) {
    rateBuckets.set(ip, { count: 1, resetAt: now + RATE_LIMIT_WINDOW_MS });
    return false;
  }
  bucket.count += 1;
  return bucket.count > RATE_LIMIT_MAX;
}

function sendJson(res, status, payload) {
  const body = JSON.stringify(payload);
  res.writeHead(status, {
    'Content-Type': 'application/json; charset=utf-8',
    'Content-Length': Buffer.byteLength(body),
    'Cache-Control': 'no-store',
  });
  res.end(body);
}

function fail(res, status, code, message) {
  sendJson(res, status, { error: { code, message } });
}

function readJsonBody(req) {
  return new Promise((resolve, reject) => {
    let size = 0;
    const chunks = [];
    req.on('data', (chunk) => {
      size += chunk.length;
      if (size > MAX_BODY_BYTES) {
        reject(Object.assign(new Error('body too large'), { code: 'payload_too_large' }));
        req.destroy();
        return;
      }
      chunks.push(chunk);
    });
    req.on('end', () => {
      const raw = Buffer.concat(chunks).toString('utf8');
      if (!raw.trim()) {
        reject(Object.assign(new Error('empty body'), { code: 'invalid_json' }));
        return;
      }
      try {
        resolve(JSON.parse(raw));
      } catch {
        reject(Object.assign(new Error('invalid json'), { code: 'invalid_json' }));
      }
    });
    req.on('error', reject);
  });
}

function validateRequest(payload) {
  if (!payload || typeof payload !== 'object') {
    return 'El cuerpo de la petición debe ser un objeto JSON.';
  }
  const prompt = typeof payload.prompt === 'string' ? payload.prompt.trim() : '';
  if (!prompt) {
    return 'La consulta (prompt) es obligatoria.';
  }
  if (prompt.length > MAX_PROMPT_CHARS) {
    return `La consulta supera el límite de ${MAX_PROMPT_CHARS} caracteres.`;
  }
  const profile = typeof payload.profile === 'string' ? payload.profile : 'CIUDADANO';
  if (!PROFILES.has(profile)) {
    return 'El perfil debe ser ABOGADO o CIUDADANO.';
  }
  return null;
}

async function askGemini(prompt, profile) {
  const response = await fetch(GEMINI_URL, {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      'x-goog-api-key': GEMINI_API_KEY,
    },
    signal: AbortSignal.timeout(PROVIDER_TIMEOUT_MS),
    body: JSON.stringify({
      systemInstruction: { parts: [{ text: SYSTEM_INSTRUCTION }] },
      contents: [
        {
          role: 'user',
          parts: [{ text: `Perfil del usuario: ${profile}\n\nConsulta: ${prompt}` }],
        },
      ],
      generationConfig: {
        temperature: 0.4,
        maxOutputTokens: 4096,
        responseMimeType: 'application/json',
        responseSchema: RESPONSE_SCHEMA,
      },
    }),
  });

  const raw = await response.text();
  if (!response.ok) {
    console.error(`[gemini] ${response.status}: ${raw.slice(0, 400)}`);
    const error = new Error('gemini request failed');
    error.providerStatus = response.status;
    throw error;
  }

  const payload = JSON.parse(raw);
  const candidate = payload?.candidates?.[0];
  const parts = candidate?.content?.parts || [];
  const text = parts.map((part) => part?.text || '').join('').trim();
  if (!text) {
    const error = new Error(`empty candidate (finishReason=${candidate?.finishReason})`);
    error.providerStatus = 502;
    throw error;
  }

  let parsed;
  try {
    parsed = JSON.parse(text);
  } catch {
    // The model ignored the schema: return its prose rather than failing.
    parsed = { text, citations: [], suggestedFollowUps: [], isDraftTemplate: false };
  }

  return {
    text: typeof parsed.text === 'string' ? parsed.text : text,
    citations: Array.isArray(parsed.citations) ? parsed.citations.filter((c) => typeof c === 'string') : [],
    suggestedFollowUps: Array.isArray(parsed.suggestedFollowUps)
      ? parsed.suggestedFollowUps.filter((c) => typeof c === 'string').slice(0, 4)
      : [],
    isDraftTemplate: parsed.isDraftTemplate === true,
  };
}

const server = http.createServer(async (req, res) => {
  const url = new URL(req.url, 'http://localhost');

  if (url.pathname === '/health') {
    sendJson(res, 200, {
      status: 'ok',
      gemini: GEMINI_API_KEY ? 'configured' : 'missing',
      model: GEMINI_MODEL,
    });
    return;
  }

  if (url.pathname !== '/api/assistant/chat') {
    fail(res, 404, 'not_found', 'Ruta no encontrada.');
    return;
  }
  if (req.method !== 'POST') {
    res.setHeader('Allow', 'POST');
    fail(res, 405, 'method_not_allowed', 'Usá POST para consultar al asistente.');
    return;
  }

  const ip = req.socket.remoteAddress || 'unknown';
  if (isRateLimited(ip)) {
    fail(res, 429, 'rate_limited', 'Demasiadas consultas seguidas. Esperá unos minutos.');
    return;
  }

  let payload;
  try {
    payload = await readJsonBody(req);
  } catch (error) {
    if (error.code === 'payload_too_large') {
      fail(res, 413, 'payload_too_large', 'La consulta es demasiado grande.');
    } else {
      fail(res, 400, 'invalid_json', 'El cuerpo de la petición no es JSON válido.');
    }
    return;
  }

  const validationError = validateRequest(payload);
  if (validationError) {
    fail(res, 400, 'invalid_request', validationError);
    return;
  }

  if (!GEMINI_API_KEY) {
    fail(res, 503, 'not_configured', 'El servidor no tiene configurada la clave de Gemini.');
    return;
  }

  const prompt = payload.prompt.trim();
  const profile = typeof payload.profile === 'string' ? payload.profile : 'CIUDADANO';

  try {
    const answer = await askGemini(prompt, profile);
    sendJson(res, 200, answer);
  } catch (error) {
    console.error('[assistant] error:', error.message);
    if (error.name === 'TimeoutError' || error.name === 'AbortError') {
      fail(res, 504, 'provider_timeout', 'Gemini tardó demasiado en responder. Intentá de nuevo.');
    } else if (error.providerStatus === 429) {
      fail(res, 429, 'provider_rate_limited', 'El servicio de IA está saturado. Intentá en unos segundos.');
    } else {
      fail(res, 502, 'provider_error', 'No se pudo obtener respuesta de Gemini. Intentá de nuevo.');
    }
  }
});

server.listen(PORT, '0.0.0.0', () => {
  console.log(`[assistant] listening on 0.0.0.0:${PORT} (model ${GEMINI_MODEL})`);
  if (!GEMINI_API_KEY) {
    console.warn('[assistant] GEMINI_API_KEY is missing: /api/assistant/chat will answer 503.');
  }
});

for (const signal of ['SIGTERM', 'SIGINT']) {
  process.on(signal, () => server.close(() => process.exit(0)));
}
