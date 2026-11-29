# LEXIAPARAGUAY CHAT — PAQUETE DE REFERENCIA PARA BASE44

**Propósito:** convertir el contenido legible del proyecto ZIP de LexIAPY Chat en un único documento de texto que Base44 pueda consultar como referencia para integrar sus funcionalidades en el módulo Chat existente de LexIAParaguay.

**Importante — naturaleza del material:** el ZIP original contiene una aplicación Android nativa desarrollada con Kotlin y Jetpack Compose. Este archivo conserva especificaciones, reglas, pruebas y código fuente textual relevante. **No es una aplicación web lista para ejecutar en Base44**. Base44 debe interpretar y adaptar la lógica y los flujos a su frontend web y backend actual, sin copiar componentes Android literalmente.

## Instrucciones obligatorias para Base44

1. Utilizar este documento como fuente de referencia funcional y técnica del proyecto Android.
2. Integrar las funcionalidades en el Chat existente de LexIAParaguay; no crear otra aplicación ni reemplazar el frontend actual.
3. Conservar el diseño, navegación, rutas y funciones actuales de LexIAParaguay.
4. Mantener la arquitectura acordada: Firebase Authentication, FastAPI, Gemini, PostgreSQL y pgvector; Firecrawl para ingesta y actualización de fuentes.
5. No introducir Firebase/Firestore como segunda base de datos de conversaciones sin auditar primero el almacenamiento existente.
6. No copiar directamente Kotlin, Jetpack Compose, Room ni dependencias Android a la aplicación web. Traducir sus responsabilidades a los componentes, servicios, endpoints y modelos compatibles con la arquitectura actual.
7. No utilizar corpus de demostración del ZIP como legislación oficial ni como fuente normativa vigente sin verificarlo.
8. No inventar normas, artículos, sentencias, enlaces, credenciales, endpoints ni resultados de pruebas.
9. No exponer secretos. Los archivos de configuración específicos de Firebase y claves se excluyeron deliberadamente.
10. Antes de modificar código, auditar la aplicación actual y generar una matriz: funcionalidad de referencia → implementación existente → adaptación necesaria → prueba de aceptación.
11. Implementar por fases y mantener la aplicación funcional después de cada fase.
12. Marcar cada función como ACTIVA, PARCIAL o PENDIENTE, respaldando ACTIVA con una prueba real.

## Arquitectura destino que debe conservarse

- Frontend web actual de LexIAParaguay.
- Firebase Authentication para identidad y sesiones.
- FastAPI como backend y orquestador.
- Gemini para análisis y generación.
- PostgreSQL como persistencia central.
- pgvector para recuperación semántica.
- Búsqueda léxica BM25 y búsqueda híbrida.
- Firecrawl para recopilar y actualizar fuentes autorizadas.
- RAG jurídico: recuperar documentos antes de generar respuestas.

## Alcance funcional a integrar

- Chat jurídico conversacional, selección de fueros y modos de consulta.
- Streaming, historial, favoritos, reintentos, adjuntos y síntesis de voz.
- Búsqueda léxica, semántica e híbrida.
- Análisis y comparación de contratos/documentos.
- Generación asistida de escritos y documentos.
- Preparación de audiencias.
- Extracción y estructuración de hechos.
- Búsqueda de casos análogos.
- Verificación de citas y referencias.
- Gestión de expedientes, clientes, actuaciones, tareas y auditoría.
- Cálculo de plazos, feriados, audiencias y vencimientos.
- Documentos personales, biblioteca y fuentes oficiales.
- Directorio y mapa de sedes judiciales, sujeto a verificación de datos.

## Reglas jurídicas

- Priorizar fuentes oficiales paraguayas: BACN, CSJ y Poder Judicial.
- Registrar fuente, URL, fecha de consulta, identificador y metadatos de cada documento.
- Diferenciar norma vigente, modificada, derogada y estado no verificado.
- No presentar una cita como comprobada si no se verificó en la fuente.
- Distinguir jurisprudencia relacionada de precedente obligatorio.
- Separar extractos de fuentes del análisis generado por IA.
- Si no hay respaldo suficiente, advertirlo y no completar con datos inventados.
- Los documentos generados por IA son borradores sujetos a revisión profesional.
- Proteger datos personales, expedientes y documentos privados con aislamiento por usuario y permisos.

## Nota sobre credenciales y servicios

El proyecto original menciona Firebase, Firestore, Firebase AI Logic, Google Search Grounding y una variable `GEMINI_API_KEY`. Estas decisiones describen la aplicación Android original y **no autorizan a cambiar la arquitectura destino de LexIAParaguay**. Base44 debe conservar Gemini mediante el backend seguro actual y comprobar los modelos y servicios realmente disponibles. No debe exponer claves en el navegador.

## Índice del contenido incluido

- `public/assets/aistudio/Documento_1_LexIAPY_Copiloto_Juridico_para_AI_Studio_861eb292.txt`
- `public/assets/aistudio/Documento_2_LexIAPY_Productividad_y_RAG_Paraguayo_para_AI_Studio_0e9c0a8a.txt`
- `.aistudio/artifacts/brain/29b8f587-ff93-459d-aaf1-4715a17017bd/implementation_plan.md`
- `README.md`
- `metadata.json`
- `firebase-blueprint.json`
- `firestore.rules`
- `firestore.test.js`
- `.aistudio/artifacts/brain/29b8f587-ff93-459d-aaf1-4715a17017bd/implementation_plan.md.metadata.json`
- `app/build.gradle.kts`
- `app/proguard-rules.pro`
- `app/src/androidTest/java/com/example/ExampleInstrumentedTest.kt`
- `app/src/main/AndroidManifest.xml`
- `app/src/main/java/com/example/MainActivity.kt`
- `app/src/main/java/com/example/data/ai/LegalAiService.kt`
- `app/src/main/java/com/example/data/ai/LegalTtsPlayer.kt`
- `app/src/main/java/com/example/data/catalog/ParaguayLegalCatalog.kt`
- `app/src/main/java/com/example/data/domain/CitationVerificationService.kt`
- `app/src/main/java/com/example/data/domain/ParaguayDeadlineCalculator.kt`
- `app/src/main/java/com/example/data/local/LegalVectorDatabase.kt`
- `app/src/main/java/com/example/data/preferences/ThemePreferences.kt`
- `app/src/main/java/com/example/data/remote/AppCheckInitializer.kt`
- `app/src/main/java/com/example/data/remote/FirebaseAuthHelper.kt`
- `app/src/main/java/com/example/data/remote/FirestoreErrorHandler.kt`
- `app/src/main/java/com/example/data/remote/FirestoreModels.kt`
- `app/src/main/java/com/example/data/remote/LegalFirestoreRepository.kt`
- `app/src/main/java/com/example/ui/ChatViewModel.kt`
- `app/src/main/java/com/example/ui/DespachoViewModel.kt`
- `app/src/main/java/com/example/ui/LexiaViewModel.kt`
- `app/src/main/java/com/example/ui/ParaguayanLawChatViewModel.kt`
- `app/src/main/java/com/example/ui/components/LexiaChrome.kt`
- `app/src/main/java/com/example/ui/screens/AuthScreen.kt`
- `app/src/main/java/com/example/ui/screens/ChatScreen.kt`
- `app/src/main/java/com/example/ui/screens/DespachoAuditoriaYCaptacionTab.kt`
- `app/src/main/java/com/example/ui/screens/DespachoExpedientesTab.kt`
- `app/src/main/java/com/example/ui/screens/DespachoPlazosYAudienciasTab.kt`
- `app/src/main/java/com/example/ui/screens/DespachoProductividadTab.kt`
- `app/src/main/java/com/example/ui/screens/DespachoWorkspaceScreen.kt`
- `app/src/main/java/com/example/ui/screens/LexIapyChatScreen.kt`
- `app/src/main/java/com/example/ui/screens/PortalsAndCourtsScreens.kt`
- `app/src/main/java/com/example/ui/screens/StructuredChatPanel.kt`
- `app/src/main/java/com/example/ui/screens/VectorSearchScreen.kt`
- `app/src/main/java/com/example/ui/theme/Color.kt`
- `app/src/main/java/com/example/ui/theme/Theme.kt`
- `app/src/main/java/com/example/ui/theme/Type.kt`
- `app/src/main/res/drawable/ic_launcher_background.xml`
- `app/src/main/res/drawable/ic_launcher_foreground.xml`
- `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`
- `app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml`
- `app/src/main/res/values/colors.xml`
- `app/src/main/res/values/firebase_applet_config.xml`
- `app/src/main/res/values/strings.xml`
- `app/src/main/res/values/themes.xml`
- `app/src/main/res/xml/backup_rules.xml`
- `app/src/main/res/xml/data_extraction_rules.xml`
- `app/src/test/java/com/example/AppRenderAndLaunchTest.kt`
- `app/src/test/java/com/example/ExampleRobolectricTest.kt`
- `app/src/test/java/com/example/ExampleUnitTest.kt`
- `app/src/test/java/com/example/ParaguayLegalDomainTest.kt`
- `app/src/test/java/com/example/VectorMathTest.kt`
- `build.gradle.kts`
- `firebase.json`
- `gradle.properties`
- `gradle/libs.versions.toml`
- `public/assets/aistudio/lexiapy_x5f_modelo_x5f_visual__2__841b6a8e.html`
- `settings.gradle.kts`

---

# CONTENIDO FUENTE CONSOLIDADO


## Archivo: `public/assets/aistudio/Documento_1_LexIAPY_Copiloto_Juridico_para_AI_Studio_861eb292.txt`

```text
DOCUMENTO 1
LEXIAPY CHAT - DISEÑO DEL COPILOTO JURÍDICO LEGALTECH
Formato de texto para Google AI Studio (TXT)

NOTA DE CONVERSIÓN
Este archivo conserva por separado el contenido del primer documento fuente. Se reorganizaron los saltos de línea y las tablas para facilitar su lectura por un modelo de IA. No se incorporaron normas, hechos ni conclusiones jurídicas nuevas.

============================================================
1. SOLICITUD Y OBJETIVO ORIGINAL
============================================================

Estoy creando una aplicación de Chat de Inteligencia Artificial (LexIAPY Chat) y necesito que logre priorizar y resolver:

1) Productividad del abogado.
2) Investigación jurídica con IA (legislación y normativa paraguaya).
3) Gestión del despacho.
4) Captación de clientes.

Luego necesito definir qué funciones debe tener un Chat de Inteligencia Artificial en una aplicación Legaltech en Paraguay. También se solicita investigar qué debe saber, conocer, investigar y cómo debe responder y actuar como un Copilot Jurídico LegalTech para abogados y estudios jurídicos.

Capacidades solicitadas en la idea original:
- Responder consultas legales con citas verificables de leyes, jurisprudencia y doctrina.
- Buscar, resumir y comparar legislación, sentencias y precedentes relevantes.
- Generar y revisar contratos, demandas, escritos, poderes y documentos legales.
- Analizar riesgos contractuales, cláusulas críticas y posibles contingencias.
- Gestionar expedientes, actuaciones, evidencias, clientes y plazos procesales.
- Calcular vencimientos judiciales y generar alertas automáticas.
- Utilizar RAG jurídico sobre bases documentales internas y fuentes oficiales.
- Incluir fundamentos legales, referencias y recomendaciones prácticas en cada respuesta.
- Mantener confidencialidad, trazabilidad, cumplimiento normativo y enfoque profesional para abogados.
- Realizar búsqueda semántica en legislación, jurisprudencia y doctrina.
- Comparar criterios judiciales e identificar precedentes relevantes.
- Detectar normas vigentes y derogadas.
- Elaborar resúmenes argumentativos y citas automáticas de fuentes.
- Mantener trazabilidad de cada respuesta y relacionar un caso con otros similares.
- Tomar como referencia las mejores aplicaciones internacionales para adaptar sus capacidades al ejercicio profesional en Paraguay.

La propuesta del documento es convertir LexIAPY Chat en un Copilot Jurídico que reduzca horas de trabajo del abogado y produzca respuestas verificables, no en un chatbot jurídico genérico.

============================================================
2. PRIORIZACIÓN ESTRATÉGICA
============================================================

Prioridad 1 - Productividad del abogado
Por qué va primero: genera valor inmediato y diario; resume, redacta, revisa y organiza el trabajo jurídico.
Primer entregable: chat con RAG sobre documentos del estudio, plantillas y borradores revisables.

Prioridad 2 - Investigación jurídica con IA
Por qué va segunda: diferencia a LexIAPY frente a ChatGPT mediante legislación y jurisprudencia paraguaya con citas verificables.
Primer entregable: búsqueda semántica sobre BACN/CSJ y respuestas con enlaces y extractos.

Prioridad 3 - Gestión del despacho
Por qué va tercera: estructura expedientes, plazos, clientes, tareas y evidencias.
Primer entregable: expediente, calendario procesal y alertas.

Prioridad 4 - Captación de clientes
Por qué va cuarta: escala el negocio una vez que la herramienta sea confiable.
Primer entregable: web pública, diagnóstico inicial y derivación a consulta.

La investigación jurídica no debe ir antes de la productividad porque un abogado adoptará primero una herramienta que le devuelva tiempo: resumir expedientes, preparar borradores y revisar contratos. Sin embargo, la investigación debe estar integrada desde el día uno porque da credibilidad profesional a las respuestas.

============================================================
3. QUÉ DEBE HACER EL CHAT
============================================================

LexIAPY Chat debe funcionar como un asistente jurídico con memoria del caso, capaz de pasar de una pregunta a un entregable revisable.

Capacidades esenciales:

1) Consulta jurídica conversacional. El abogado pregunta en lenguaje natural. Ejemplo: “¿Qué requisitos y riesgos tiene un contrato de arrendamiento comercial en Paraguay?”.

2) Respuesta fundamentada. Cada afirmación relevante debe mostrar norma, artículo, sentencia, doctrina o documento interno con enlace y extracto.

3) Investigación semántica. Buscar por concepto, hecho, parte, materia, juzgado, fecha, disposición citada o similitud factual, no solo por palabras clave.

4) Resumen y comparación. Resumir leyes, decretos, resoluciones, contratos, demandas, pruebas y expedientes; comparar dos versiones o criterios judiciales.

5) Detección de vigencia. Identificar si una norma está vigente, modificada o derogada, o si una sentencia fue revocada, aclarada o superada.

6) Redacción asistida. Preparar contratos, poderes, demandas, contestaciones, escritos, cartas, memorandos y cláusulas, siempre como borrador para revisión humana.

7) Revisión de documentos. Detectar cláusulas riesgosas, obligaciones, plazos, penalidades, jurisdicción, indemnizaciones, garantías, confidencialidad, resolución y vacíos.

8) Análisis de caso. Extraer hechos, partes, pretensiones, defensas, pruebas, causas de acción, riesgos y próximos pasos.

9) Caso análogo. Relacionar el caso actual con precedentes y documentos internos similares, explicando coincidencias y diferencias.

10) Trazabilidad. Conservar pregunta, fuentes usadas, versión del documento, usuario, fecha, ediciones y aprobación del abogado.

El documento utiliza como referencias internacionales a Harvey, Lexis+ AI y CoCounsel: Harvey se presenta como una herramienta de investigación, redacción y revisión con resultados listos para revisión y citas vinculadas a la fuente; Lexis+ AI ofrece investigación conversacional, redacción y verificación de citas; CoCounsel organiza el trabajo en investigación, revisión, resumen y redacción. Véanse las referencias [1], [2] y [3].

============================================================
4. FUENTES PARAGUAYAS OBLIGATORIAS
============================================================

El núcleo diferencial de LexIAPY debe ser un índice jurídico paraguayo confiable y actualizado.

BACN
Uso en LexIAPY: leyes, decretos, resoluciones y publicaciones oficiales; base para detectar texto vigente y fuente oficial. Referencia [4].

Base de Legislación de la CSJ
Uso en LexIAPY: leyes y decretos desde 1869, publicados en Gaceta Oficial, con asociación a su fuente. Referencias [5] y [6].

Base de Jurisprudencia de la CSJ
Uso en LexIAPY: resoluciones de las Salas desde 1995, sistematizadas e indizadas, con búsqueda simple/avanzada y normativa relacionada. Referencias [7] y [8].

Consulta de casos del Poder Judicial
Uso en LexIAPY: fallos, reglamentaciones y producción de juzgados para contexto procesal y trazabilidad. Referencia [9].

Gaceta Oficial
Uso en LexIAPY: fuente primaria de publicación y control de vigencia. Referencia [5].

Bases internas del estudio
Uso en LexIAPY: contratos, precedentes propios, plantillas, dictámenes, expedientes y base de conocimiento del despacho.

Regla de diseño: ninguna respuesta jurídica debe basarse únicamente en el modelo de IA. El modelo debe recuperar documentos oficiales o internos y citarlos. Si no hay fuente suficiente, debe decirlo y proponer una estrategia de investigación.

============================================================
5. ARQUITECTURA RAG JURÍDICA
============================================================

La arquitectura recomendada es RAG híbrido + verificación + control humano.

1) Ingesta documental: BACN, CSJ, Gaceta Oficial, PDFs del estudio, contratos, expedientes y plantillas.

2) Extracción estructurada: tipo de documento, número, fecha, órgano, materia, artículos, partes, resultado, citas, estado de vigencia y metadatos.

3) Indexación híbrida: búsqueda semántica por embeddings más búsqueda léxica por palabras exactas, números de artículo, expediente, carátula y fechas.

4) Recuperación con filtros: jurisdicción, materia, fecha, órgano, vigencia, tipo de fuente y confidencialidad.

5) Generación controlada: el modelo redacta exclusivamente sobre fragmentos recuperados, con citas obligatorias.

6) Verificación posterior: comprobar que cada cita exista, que el artículo citado diga lo afirmado y marcar afirmaciones sin soporte.

7) Revisión humana: el abogado aprueba, corrige o rechaza; esa retroalimentación mejora plantillas, prompts y recuperación de información.

La investigación académica y la práctica de proveedores coinciden en que las alucinaciones no desaparecen por usar IA. Incluso herramientas legales especializadas pueden producir errores, por lo que la verificación independiente de citas y precedentes sigue siendo esencial. Referencias [10], [11] y [12].

============================================================
6. RESPUESTA MODELO
============================================================

Consulta de ejemplo: “¿Puede el arrendador resolver unilateralmente un contrato de arrendamiento comercial por falta de pago?”.

LexIAPY debería devolver:

- Respuesta breve: conclusión condicionada, no una opinión definitiva.
- Hechos requeridos: contrato, mora, intimación, plazo, cláusula resolutoria, notificación y antecedentes.
- Fundamento normativo: artículos pertinentes del Código Civil y normas especiales, con texto y enlace.
- Jurisprudencia: fallos relevantes de la CSJ, con carátula, fecha, órgano, ratio decidendi y enlace.
- Análisis de riesgo: probabilidad de éxito, pruebas faltantes, defensas previsibles y alternativas.
- Borrador accionable: intimación, demanda, cláusula contractual o email al cliente.
- Trazabilidad: enlaces, extractos, fecha de consulta, versión de la base y responsable de la revisión.
- Advertencia profesional: “Borrador preliminar sujeto a revisión letrada; no constituye asesoramiento definitivo”.

============================================================
7. FUNCIONES POR PRIORIDAD
============================================================

7.1. Productividad del abogado
Esta es la capa que debe lanzarse primero.
- Chat privado por materia, cliente, expediente y proyecto.
- Carga de PDF, Word, imágenes, correos, audios y enlaces.
- Resumen ejecutivo de contratos, expedientes y sentencias.
- Extracción de partes, fechas, obligaciones, montos, plazos y riesgos.
- Comparación de dos contratos o versiones, con cambios y riesgos marcados.
- Generación de borradores desde plantillas del estudio.
- Revisión de cláusulas con nivel de riesgo: bajo, medio, alto y crítico.
- Borrador de emails, memorandos, informes y estrategias.
- Biblioteca de precedentes internos y plantillas reutilizables.
- Control de versiones y aprobación final por abogado.

7.2. Investigación jurídica paraguaya
- Pregunta en lenguaje natural sobre legislación, jurisprudencia y doctrina.
- Respuesta con citas clicables y extractos textuales.
- Búsqueda semántica y por filtros: materia, fecha, órgano, tipo de norma y estado.
- Comparación de criterios judiciales y evolución jurisprudencial.
- Identificación de precedentes análogos por hechos y cuestión jurídica.
- Detección de normas derogadas, modificadas o de vigencia dudosa.
- Alerta cuando una cita carece de verificación o está desactualizada.
- Mapa normativo: ley principal, decretos reglamentarios, modificatorias y jurisprudencia relacionada.
- Memoria de investigación: guardar consultas, fuentes y conclusiones por expediente.

7.3. Gestión del despacho
- Expediente digital por cliente, materia, juzgado, carátula y estado.
- Línea de tiempo de actuaciones, audiencias, resoluciones y presentaciones.
- Carga y clasificación de evidencias, con OCR y búsqueda dentro de documentos.
- Cálculo de plazos procesales y administrativos con reglas configurables.
- Alertas automáticas por vencimiento, audiencia, traslado, recurso y presentación.
- Asignación de tareas, responsables, prioridad y estado.
- Generación de carátulas, minutas, cronogramas y resúmenes de expediente.
- Control de conflictos de interés y permisos por usuario.
- Integración futura con Google Calendar, Outlook, WhatsApp Business y correo.

7.4. Captación de clientes
Debe abordarse solo después de que el producto sea confiable.
- Formulario de diagnóstico inicial por área: laboral, civil, comercial, familia, penal, tributario, etc.
- Chat público limitado que oriente, pero no dé asesoramiento definitivo ni garantice resultados.
- Clasificación automática del caso, urgencia y área probable.
- Generación de resumen para el abogado antes de la consulta.
- Agendamiento de consulta y seguimiento.
- Generación de propuestas, presupuestos y cartas de compromiso.
- Contenido jurídico educativo con fuentes verificables para SEO y redes.
- CRM simple: lead, origen, estado, responsable, consulta y conversión.

============================================================
8. BENCHMARKS INTERNACIONALES
============================================================

Harvey
Qué copiar: agentes por flujo de trabajo, investigación, redacción, revisión contractual, due diligence y trazabilidad con citas. Referencias [1], [13] y [14].
Qué adaptar a Paraguay: agentes adaptados a derecho paraguayo, español, prácticas locales y fuentes públicas nacionales.

Lexis+ AI / Protégé
Qué copiar: investigación conversacional, respuestas con citas verificables, análisis documental y señales de riesgo de autoridad. Referencias [15], [2], [16] y [17].
Qué adaptar a Paraguay: reemplazar Shepard’s por un verificador propio de vigencia y relación entre normas y fallos paraguayos.

CoCounsel
Qué copiar: separación clara entre investigar, revisar, resumir y redactar; lectura palabra por palabra de documentos. Referencia [3].
Qué adaptar a Paraguay: flujos para expedientes, contratos, poderes, demandas y diligencias locales.

Docassemble
Qué copiar: formularios guiados y generación documental controlada. Referencia [18].
Qué adaptar a Paraguay: formularios paraguayos para poderes, contratos, demandas y escritos con validación de datos.

Lección destacada: los mejores productos no venden “IA que responde derecho”; venden flujos completos con fuentes, control humano y entregables. Harvey enfatiza que cada afirmación esté respaldada por una cita y que cada paso quede registrado; Lexis destaca la verificación de citas; CoCounsel separa habilidades de investigación, revisión, resumen y redacción. Referencias [3], [16] y [1].

============================================================
9. REGLAS DE SEGURIDAD
============================================================

- Confidencialidad: cifrado en tránsito y reposo, aislamiento por estudio, control de acceso por rol y registro de accesos.
- No entrenar con datos de clientes sin consentimiento expreso y base contractual clara.
- Retención configurable: el estudio debe poder borrar documentos, conversaciones e índices.
- Separación de datos: un cliente no debe poder recuperar información de otro cliente.
- Trazabilidad: guardar quién preguntó, qué fuentes se usaron, qué versión se generó y quién aprobó.
- Control de alucinaciones: citas obligatorias, verificación de existencia, extracto textual y bloqueo de respuestas sin fuente suficiente.
- Límites profesionales: el sistema asiste al abogado; no sustituye el juicio profesional ni emite garantías de resultado.
- Auditoría: registros de consultas, exportaciones, ediciones y documentos compartidos.

============================================================
10. MVP RECOMENDADO
============================================================

Construir primero un MVP de 90 días con este alcance:

1) Chat privado con carga de documentos y RAG interno.
2) Resumen de contratos, demandas, sentencias y expedientes.
3) Búsqueda semántica sobre BACN, legislación CSJ y jurisprudencia CSJ.
4) Respuestas con citas verificables, enlaces y extractos.
5) Generación de borradores desde 10 plantillas iniciales.
6) Revisión de contratos con cláusulas críticas y riesgos.
7) Expediente básico, cronología y alertas de vencimientos.
8) Panel de trazabilidad por consulta y documento.

No lanzar primero captación de clientes ni predicción de resultados judiciales. Lanzar primero un producto que el abogado use todos los días, confíe en sus fuentes y pueda corregir fácilmente.

============================================================
11. DIFERENCIADOR DE LEXIAPY
============================================================

Propuesta:
“LexIAPY Chat: el Copilot Jurídico paraguayo que investiga, redacta, revisa y gestiona con fuentes verificables”.

Su ventaja no es “tener IA”, sino ofrecer:
- Derecho paraguayo indexado y actualizado.
- Citas verificables con enlace a fuente oficial.
- RAG sobre documentos confidenciales del estudio.
- Borradores jurídicos listos para revisión humana.
- Gestión de expedientes y plazos.
- Trazabilidad total y confidencialidad por defecto.
- Flujo completo: consulta, investigación, análisis, redacción, revisión y entrega.

La investigación jurídica con IA debe ser un copiloto con evidencia, no un oráculo. Ese es el estándar que deben seguir Harvey, Lexis+ AI y CoCounsel, y el estándar que LexIAPY debe superar en el contexto paraguayo. Referencias [16], [1] y [3].

============================================================
12. REFERENCIAS Y ENLACES DEL DOCUMENTO ORIGINAL
============================================================

[1] https://www.harvey.ai/platform/agents
[2] https://help.lexisnexis.com/Flare/lexisplusai/US/en_US/Content/FAQ/whatisAI.htm
[3] https://help.casetext.com/en/articles/7874505-how-does-cocounsel-work
[4] https://www.bacn.gov.py/buscar/buscar?s=sentencia
[5] https://www.pj.gov.py/notas/11051-base-de-datos-de-la-legislacion-paraguaya-disponible-en-el-sitio-web-del-poder-judicial
[6] https://www.pj.gov.py/notas/17040-normativa-y-decretos-destacados
[7] https://www.pj.gov.py/notas/23994-disponible-base-de-datos-de-jurisprudencia-en-sitio-web-del-poder-judicial
[8] https://www.pj.gov.py/contenido/2753-base-de-jurisprudencia-de-la-corte-suprema-de-justicia/2753
[9] https://www.pj.gov.py/notas/6373-consulta-de-casos-puede-realizarse-desde-la-web-del-poder-judicial
[10] https://arxiv.org/abs/2405.20362
[11] https://reglab.stanford.edu/publications/hallucination-free-assessing-the-reliability-of-leading-ai-legal-research-tools/
[12] https://www.thomsonreuters.com/en-us/posts/wp-content/uploads/sites/20/2026/01/Hallucinations-Report-2026_FINAL.pdf
[13] https://www.harvey.ai/platform
[14] https://help.harvey.ai/articles/harvey-faq
[15] https://www.lexisnexis.com/en-us/products/lexis-plus.page
[16] https://www.lexisnexis.com/en-us/products/lexis-plus-protege/legal-research.page
[17] https://www.lexisnexis.com/en-us
[18] https://arxiv.org/abs/2312.09198
[19] https://arxiv.org/abs/2306.16092
[20] https://pj.gov.py/notas/23977-disponible-base-de-datos-de-jurisprudencia-en-sitio-web-del-poder-judicial
[21] https://www.pj.gov.py/notas/10393-servicios-disponibles-en-el-sitio-web
[22] https://www.pj.gov.py/ebook/libros_files/revista-juridica-2023-02.pdf
[23] https://www.pj.gov.py/notas/16207-normativa-relevante
[24] https://arxiv.org/html/2608.14210v1
[25] https://www.pj.gov.py/notas/17550-normativa-resaltante
[26] https://www.pj.gov.py/notas/15113-nueva-version-del-sistema-de-busqueda-de-jurisprudencia
[27] https://jurnal.unej.ac.id/index.php/IJLS/article/view/21787
[28] https://pti.org.ua/ndipzir/en/article/view/1418
[29] https://www.revistaft.com/ft/article/view/3211
[30] https://lida.hse.ru/article/view/38943
[31] https://arxiv.org/abs/2502.17638
[32] https://arxiv.org/abs/2502.17943
[33] https://www.harvey.ai/solutions/law-firms
[34] https://arxiv.org/ftp/arxiv/papers/2308/2308.05502.pdf
[35] https://www.harvey.ai/blog/ai-for-legal-research-guide
[36] https://arxiv.org/abs/2309.11325
[37] https://help.harvey.ai/topics/assistant
[38] https://www.lexisnexis.com/en-us/solutions/ai.page
[39] https://www.lexisnexis.com/en-int/artificial-intelligence
[40] https://www.lexisnexis.com/en-au/products/lexis-plus-protege
[41] https://www.lexisnexis.com/en-us/products/lexis-plus-protege/general-ai.page

FIN DEL DOCUMENTO 1
```

## Archivo: `public/assets/aistudio/Documento_2_LexIAPY_Productividad_y_RAG_Paraguayo_para_AI_Studio_0e9c0a8a.txt`

```text
DOCUMENTO 2
LEXIAPY - FUNCIONES DE PRODUCTIVIDAD E INVESTIGACIÓN CON RAG PARAGUAYO
Formato de texto para Google AI Studio (TXT)

NOTA DE CONVERSIÓN
Este archivo conserva por separado el contenido del segundo documento fuente. Se reorganizaron los saltos de línea y las tablas para facilitar su lectura por un modelo de IA. No se incorporaron normas, hechos ni conclusiones jurídicas nuevas.

============================================================
1. SOLICITUD ORIGINAL Y FUENTES INDICADAS
============================================================

1° Diseña las funciones de productividad.

2° Resuelve cómo estructurar la investigación con RAG y leyes paraguayas. El documento propone utilizar estas fuentes:

- BACN - Leyes Paraguayas: https://www.bacn.gov.py/leyes-paraguayas
- Poder Judicial: https://www.pj.gov.py/
- CSJ - Gestión: https://www.csj.gov.py/gestion/
- CSJ - Portal: https://www.csj.gov.py/portal
- Ingresos Judiciales: https://apps.csj.gov.py/ingresos-judiciales
- CSJ - Jurisprudencia: https://www.csj.gov.py/jurisprudencia/
- CSJ - Legislación: https://www.csj.gov.py/legislacion/

La propuesta consiste en diseñar LexIAPY como un Copilot Jurídico modular: primero hace al abogado más productivo; después convierte la investigación en un sistema RAG sobre fuentes oficiales paraguayas, con citas verificables y trazabilidad total.

============================================================
2. FUNCIONES DE PRODUCTIVIDAD
============================================================

La productividad debe ser el primer módulo porque genera uso diario inmediato: el abogado carga un documento, hace una pregunta y recibe un entregable revisable.

2.1. Núcleo del chat

Chat contextual
Qué hace: conversa dentro de un expediente, cliente, contrato o materia.
Ejemplo de comando: “Resume este contrato y marca los riesgos”.

Carga documental
Qué hace: ingesta de PDF, Word, imágenes, correos, audios y enlaces.
Ejemplo de comando: “Analiza estos tres PDFs”.

Memoria de caso
Qué hace: conserva hechos, partes, fechas, documentos y decisiones del expediente.
Ejemplo de comando: “¿Qué pruebas faltan para la demanda?”.

Borradores
Qué hace: genera contratos, demandas, poderes, cartas, escritos y emails.
Ejemplo de comando: “Prepará una intimación de pago”.

Revisión jurídica
Qué hace: detecta cláusulas, riesgos, vacíos, obligaciones y plazos.
Ejemplo de comando: “¿Qué cláusulas son abusivas?”.

Comparación
Qué hace: compara versiones, contratos, normas o fallos.
Ejemplo de comando: “Compará la versión 1 y 2 del contrato”.

Tareas
Qué hace: crea tareas, responsables y recordatorios desde el chat.
Ejemplo de comando: “Recordame presentar la contestación el 10”.

Exportación
Qué hace: descarga en Word, PDF, email o formato de plantilla.
Ejemplo de comando: “Exportá el borrador en Word”.

Trazabilidad
Qué hace: guarda fuentes, versiones, ediciones y aprobaciones.
Ejemplo de comando: “Mostrame qué fuentes usaste”.

2.2. Flujo de trabajo diario

El abogado debe poder realizar estos flujos sin salir del chat:

1) Cargar un expediente: LexIAPY extrae partes, fechas, pretensiones, pruebas, resoluciones y próximos pasos.
2) Hacer una pregunta jurídica: recibe una respuesta con fundamentos, fuentes y nivel de certeza.
3) Generar un borrador: demanda, contestación, contrato, poder, email o minuta.
4) Revisar y corregir: el abogado edita; el sistema registra la versión final aprobada.
5) Programar acciones: vencimientos, audiencias, tareas y alertas.
6) Guardar conocimiento: la respuesta, la plantilla y las fuentes quedan asociadas al expediente.

2.3. Funciones priorizadas

- Resumen inteligente: resumen ejecutivo, cronología, partes, hechos relevantes, pretensiones, defensas, pruebas y riesgos.
- Extracción estructurada: convierte documentos desordenados en campos útiles: partes, montos, fechas, cláusulas, obligaciones, jurisdicción y vencimientos.
- Redacción asistida: crea borradores a partir de plantillas del estudio, datos del caso y normas recuperadas.
- Revisión de contratos: identifica indemnizaciones, penalidades, garantías, confidencialidad, resolución, jurisdicción, fuerza mayor y cláusulas de responsabilidad.
- Comparador documental: muestra cambios entre versiones y explica su impacto jurídico.
- Preparación de audiencias: genera resumen del caso, preguntas para testigos, puntos a probar, documentos clave y riesgos.
- Emails profesionales: redacta comunicaciones con clientes, contrapartes, juzgados y organismos públicos.
- Biblioteca del estudio: guarda precedentes internos, modelos, cláusulas aprobadas y criterios de la firma.
- Asistente de dictado: convierte notas de voz en minutas, cronologías y borradores.
- Control de calidad: detecta fechas inconsistentes, referencias incompletas, partes no identificadas y afirmaciones sin fuente.

Regla de producto: todo lo que genere IA debe presentarse como borrador preliminar, con botones de “Aceptar”, “Editar”, “Solicitar fuentes” y “Marcar como revisado”.

============================================================
3. INVESTIGACIÓN CON RAG PARAGUAYO
============================================================

La investigación debe basarse en un RAG jurídico sobre fuentes oficiales, no en la memoria general del modelo. El objetivo es que cada respuesta tenga norma, artículo, enlace, extracto y fecha de consulta.

3.1. Fuentes prioritarias

BACN - Leyes Paraguayas
Rol en LexIAPY: base normativa oficial.
Uso: leyes, decretos, modificatorias, derogaciones y texto vigente. Referencia [1].

CSJ - Base Legislativa
Rol en LexIAPY: base normativa complementaria.
Uso: legislación de la República, resultado de un convenio entre la CSJ y la Presidencia, con acceso oficial, gratuito y orientado a seguridad jurídica. Referencia [2].

CSJ - Jurisprudencia
Rol en LexIAPY: precedentes y criterios judiciales.
Uso: fallos, sentencias, resoluciones y jurisprudencia relacionada. Referencias [3], [4] y [5].

Poder Judicial
Rol en LexIAPY: contexto procesal e institucional.
Uso: noticias, acordadas, circulares, servicios y comunicaciones oficiales. Referencia [3].

Ingresos Judiciales
Rol en LexIAPY: consulta y seguimiento de causas.
Uso: identificación de expedientes, partes y actuaciones cuando esté disponible. Referencia [3].

Documentos internos
Rol en LexIAPY: conocimiento propio del estudio.
Uso: contratos, dictámenes, plantillas, precedentes y expedientes confidenciales.

El documento señala que la Base de Jurisprudencia de la CSJ contiene resoluciones de las Salas desde 1995, sistematizadas e indizadas, con búsquedas simple y avanzada, además de normativa y jurisprudencia relacionadas. También señala que la Base Legislativa de la CSJ ofrece acceso oficial y gratuito a información jurídica, con el objetivo de fortalecer la seguridad jurídica y el acceso a la justicia. Referencias [2], [4] y [5].

3.2. Arquitectura RAG

Capa 1: Ingesta
Crear un pipeline que ingiera, normalice y versionalice las fuentes.
- Rastreo programado: BACN, CSJ, Poder Judicial y Gaceta Oficial.
- Detección de cambios: nueva ley, modificación, derogación, reglamentación o nueva sentencia.
- Extracción de texto: OCR para PDF escaneados y procesamiento de documentos oficiales.
- Segmentación inteligente: dividir por ley, capítulo, artículo, considerandos, parte resolutiva y fundamento.
- Metadatos obligatorios: número, título, fecha, órgano, materia, estado, vigencia, fuente, URL, hash del documento y fecha de indexación.
- Control de calidad: detectar duplicados, documentos incompletos, PDFs ilegibles y enlaces rotos.

Capa 2: Indexación
Usar búsqueda híbrida, no solo embeddings.
- Búsqueda semántica: entiende conceptos como “despido injustificado”, “incumplimiento contractual” o “responsabilidad civil”.
- Búsqueda léxica: encuentra números de ley, artículos, expedientes, fechas, palabras exactas y nombres de partes.
- Filtros estructurados: materia, jurisdicción, fecha, órgano, tipo de norma, estado de vigencia y tipo de documento.
- Ranking jurídico: prioriza fuente oficial, vigencia, jerarquía normativa, fecha, relevancia y coincidencia factual.
- Chunking jurídico: no cortar artículos o considerandos a mitad; conservar el contexto de la disposición y su encabezado.

Capa 3: Recuperación
Antes de generar, el sistema debe recuperar evidencia.
1) El usuario formula la pregunta.
2) LexIAPY clasifica la intención: investigación, redacción, análisis contractual, gestión de expediente o cálculo de plazo.
3) Extrae entidades: materia, hecho, partes, norma, fecha, jurisdicción y tipo de documento.
4) Busca en fuentes oficiales y documentos internos.
5) Aplica filtros de vigencia, jurisdicción y confidencialidad.
6) Selecciona los fragmentos más relevantes.
7) Genera la respuesta solo con esos fragmentos.
8) Verifica cada cita antes de mostrarla.

Capa 4: Generación controlada
El modelo no debe “saber derecho” por sí mismo; debe razonar sobre evidencia recuperada.

Prompt base recomendado:
“Actúa como asistente jurídico para abogados en Paraguay. Responde únicamente con base en los fragmentos recuperados. Cita cada afirmación relevante con fuente, artículo, fecha y enlace. Si la información es insuficiente, decláralo. Distingue norma vigente, modificada, derogada y jurisprudencia vinculante o persuasiva. No inventes artículos, fallos, doctrina ni hechos. Presenta la respuesta como análisis preliminar sujeto a revisión letrada.”

Capa 5: Verificación
Cada respuesta debe pasar por un control automático:
- ¿Existe la fuente citada?
- ¿El artículo citado contiene la afirmación?
- ¿La norma está vigente?
- ¿La sentencia fue revocada, aclarada o superada?
- ¿La cita corresponde a la jurisdicción y materia correctas?
- ¿Hay afirmaciones sin respaldo?
- ¿El usuario recibió enlaces y extractos?

El documento advierte que las investigaciones sobre herramientas legales de IA muestran que las afirmaciones de fiabilidad pueden ser excesivas y que la verificación humana de citas y precedentes sigue siendo indispensable. Referencias [6], [7] y [8].

============================================================
4. ESTRUCTURA DE DATOS
============================================================

Crear las siguientes colecciones mínimas:

Colección: normas
Campos clave: número, título, tipo, fecha, órgano, estado, texto, artículos, URL, hash, vigencia.

Colección: articulos
Campos clave: norma_id, número, texto, capítulo, versión, vigencia.

Colección: sentencias
Campos clave: carátula, número, órgano, sala, fecha, materia, resultado, ratio, URL, estado.

Colección: doctrina
Campos clave: autor, título, fecha, editorial, resumen, URL, permisos.

Colección: expedientes
Campos clave: cliente, carátula, juzgado, materia, estado, partes, actuaciones.

Colección: documentos
Campos clave: expediente_id, tipo, fecha, autor, texto, OCR, hash, confidencialidad.

Colección: consultas
Campos clave: usuario, pregunta, fuentes, respuesta, versión, aprobación, fecha.

Colección: plazos
Campos clave: expediente_id, tipo, fecha_base, vencimiento, responsable, estado.

============================================================
5. RESPUESTA IDEAL
============================================================

Una consulta como “¿Qué requisitos tiene una acción de cobro de pesos en Paraguay?” debe devolver:

- Conclusión preliminar: breve y condicionada.
- Hechos necesarios: contrato, factura, mora, intimación, prueba documental y domicilio.
- Normas aplicables: artículos pertinentes, con texto y enlace.
- Jurisprudencia: fallos relevantes de la CSJ, con carátula, fecha y ratio.
- Riesgos: falta de prueba, prescripción, incompetencia, excepciones previsibles.
- Próximos pasos: documentos a reunir, intimación, demanda o negociación.
- Borrador: minuta de demanda o carta de intimación.
- Trazabilidad: fuentes, fecha, usuario y versión.

============================================================
6. REGLAS DE VIGENCIA
============================================================

La vigencia no debe ser una etiqueta estática. Debe ser un grafo normativo:
- Una ley puede tener versión original, modificatorias, derogaciones y reglamentaciones.
- Un decreto puede reglamentar una ley y ser modificado posteriormente.
- Una sentencia puede ser recurrida, confirmada, revocada o aclarada.
- Una consulta debe mostrar la versión vigente, pero permitir consultar el historial normativo.
- Si no hay certeza de vigencia, LexIAPY debe marcar: “requiere verificación manual”.

============================================================
7. MVP DE INVESTIGACIÓN
============================================================

Lanzar primero con este alcance:

1) Indexar BACN y Base Legislativa de la CSJ.
2) Indexar jurisprudencia de la CSJ.
3) Crear búsqueda híbrida por texto, artículo, número, fecha y materia.
4) Responder con citas, enlaces y extractos.
5) Marcar estado de vigencia y alertas de verificación.
6) Permitir carga de documentos internos con permisos por estudio.
7) Guardar cada consulta con sus fuentes.
8) Incluir botón de “Verificar fuente” y “Reportar cita incorrecta”.

No intentar indexar toda la doctrina ni todos los fallos del país en la primera versión. Comenzar con un núcleo confiable: leyes, decretos, jurisprudencia de la CSJ y documentos internos del estudio. Ese núcleo permite crear un producto jurídico útil, verificable y comercialmente diferenciado.

============================================================
8. REFERENCIAS Y ENLACES DEL DOCUMENTO ORIGINAL
============================================================

[1] https://www.bacn.gov.py/leyes-paraguayas
[2] https://www.csj.gov.py/legislacion/
[3] https://www.pj.gov.py/
[4] https://www.pj.gov.py/notas/23994-disponible-base-de-datos-de-jurisprudencia-en-sitio-web-del-poder-judicial
[5] https://www.pj.gov.py/contenido/2753-base-de-jurisprudencia-de-la-corte-suprema-de-justicia/2753
[6] https://arxiv.org/abs/2405.20362
[7] https://reglab.stanford.edu/publications/hallucination-free-assessing-the-reliability-of-leading-ai-legal-research-tools/
[8] https://www.thomsonreuters.com/en-us/posts/wp-content/uploads/sites/20/2026/01/Hallucinations-Report-2026_FINAL.pdf

FIN DEL DOCUMENTO 2
```

## Archivo: `.aistudio/artifacts/brain/29b8f587-ff93-459d-aaf1-4715a17017bd/implementation_plan.md`

````markdown
# LexIAPY Chat — Plan de Implementación

Aplicación Android nativa (Kotlin y Jetpack Compose) de asistencia jurídica académica especializada en la legislación, códigos vigentes y jurisprudencia de la República del Paraguay, diseñada para estudiantes y profesionales del derecho con búsqueda semántica verificable, IA conversacional avanzada y mapa interactivo de sedes judiciales.

---

### Revisión del Usuario y Decisiones Críticas

> [!IMPORTANT] **Decisiones confirmadas y requisitos de configuración**
> A continuación se resumen las definiciones confirmadas en la entrevista inicial y los puntos técnicos que requerirán tu confirmación durante el despliegue.

- **Identidad de la aplicación**: **LexIAPY Chat** (idioma predeterminado en castellano, orientado al rigor académico jurídico paraguayo).
- **Dirección visual confirmada**: Paleta clásica jurídica en **azul marino profundo, marfil papel y bronce sobrio**, con soporte nativo para **modo claro y modo oscuro** intercambiables desde un botón visible en la barra superior.
- **Estrategia de búsqueda e indexación**: **Arquitectura híbrida** que combina un índice vectorial local en el dispositivo (para fragmentos de códigos y documentos que adjuntes), sincronización personal en la nube con **Firebase Firestore**, y verificación web en tiempo real mediante **Google Search Grounding** sobre portales oficiales (BACN, PJ y CSJ).
- **Integración de Google Maps**: **Mapa interactivo de Sedes Judiciales y Juzgados del Paraguay**, organizado por circunscripciones judiciales.
- **Aprovisionamiento Firebase (Siguiente fase)**: Al aprobar este plan, se iniciará el flujo de consentimiento de Firebase para habilitar **Firestore**, **Autenticación con Google** y **Firebase AI Logic** (con App Check, sin necesidad de `GEMINI_API_KEY`).
- **Clave para Google Maps**: Para visualizar los mapas interactivos en ejecución, será necesario configurar `MAPS_API_KEY` en el panel de **Secrets** de AI Studio.

---

### 1. Visión General y Propuesta de Valor

- **Qué hace**: LexIAPY Chat ofrece un entorno jurídico académico compacto y estructurado en cuatro módulos principales mediante pestañas: **Chat Jurídico IA**, **Buscador Vectorial y Códigos**, **Fuentes Oficiales (BACN / CSJ / PJ)** y **Sedes Judiciales (Mapa)**.
- **Público objetivo**: Estudiantes de Derecho, investigadores académicos, procuradores y abogados litigantes de Paraguay que necesitan consultar artículos, comparar doctrina/jurisprudencia y verificar fuentes oficiales con rapidez.
- **Valor diferencial**:
  - **Cero alucinaciones sin respaldo**: Cada respuesta cita artículos, leyes o resoluciones recuperadas del índice vectorial o verificadas con Google Search Grounding, mostrando tarjetas de fuentes clicables.
  - **Modos de razonamiento adaptativos**: Alterna entre respuestas ágiles con búsqueda web en vivo y análisis jurídico profundo (*Thinking Mode* de alta complejidad) para casos constitucionales, civiles, penales o procesales.
  - **Accesibilidad auditiva**: Reproducción por voz de dictámenes, artículos y respuestas del chat mediante síntesis de voz neuronal (TTS).
  - **Preparado para tus documentos**: Incluye un módulo de ingesta documental (archivos de texto/PDF o pegado estructurado) para que, cuando adjuntes la estructura definitiva de tus documentos, puedan fragmentarse, indexarse vectorialmente y consultarse de inmediato.

---

### 2. Experiencia de Usuario y Diseño Visual

- **Flujos principales del usuario**:
  1. **Acceso seguro**: Al iniciar, la app ofrece inicio de sesión con **Google Sign-In (Credential Manager)** para resguardar el historial de chats, marcadores normativos y documentos personales en la nube.
  2. **Navegación compacta y adaptativa**: Barra de navegación inferior en teléfonos y riel lateral (*NavigationRail*) en tabletas/pantallas anchas, evitando listas interminables mediante tarjetas colapsables, chips de filtro y pestañas internas.
  3. **Flujo de Consulta en Chat**:
     - El usuario selecciona el modo de consulta: **Estándar con Fuentes Web** o **Análisis Profundo (Pensamiento Alto)**.
     - Puede adjuntar un fragmento de documento o seleccionar un cuerpo legal como contexto (ej. Constitución Nacional, Código Civil, Código Procesal Civil, Código Penal, Código Laboral).
     - Recibe la respuesta en *streaming* en tiempo real, acompañada de tarjetas de citas verificables, botón de **Escuchar (TTS)**, botón de copiar cita y guardado en favoritos.
  4. **Flujo de Búsqueda Vectorial y Documentos**:
     - Buscador semántico con filtros por fuero/materia (Constitucional, Civil, Penal, Laboral, Niñez, Administrativo) y origen (Base Local / Mis Documentos).
     - Resultados ordenados por puntaje de similitud semántica, con vista previa del artículo y acción directa de *"Consultar en Chat"*.
     - Botón para importar documentos propios mediante el selector nativo del sistema (sin permisos invasivos de almacenamiento).
  5. **Flujo de Portales Oficiales**:
     - Directorio organizado en tarjetas compactas de los 8 enlaces oficiales solicitados (`bacn.gov.py/leyes-paraguayas`, `pj.gov.py`, `csj.gov.py/portal`, `csj.gov.py/gestion`, `csj.gov.py/jurisprudencia`, `csj.gov.py/legislacion`, `apps.csj.gov.py/login`, `apps.csj.gov.py/ingresos-judiciales`), con estado de categoría y apertura segura en navegador integrado (*Custom Tabs* / externo).
  6. **Flujo de Sedes Judiciales (Mapa)**:
     - Mapa de Paraguay centrado en las sedes de las 18 Circunscripciones Judiciales (Palacio de Justicia de Asunción, San Lorenzo, Ciudad del Este, Encarnación, Villarrica, Coronel Oviedo, Pedro Juan Caballero, etc.).
     - Buscador y chips por región; al tocar un marcador se despliega una tarjeta inferior con dirección, teléfonos institucionales (como Infojusticia y mesa central) y acceso directo a indicaciones.

- **Identidad Visual y Tema**:
  - *Dirección estética*: **Clásico Jurídico Editorial** — sobrio, legible y académico, libre de colores estridentes o degradados genéricos.
  - *Paleta de colores*:
    - **Modo Claro (Marfil Editorial)**: Fondo marfil cálido, tarjetas blanco papel con bordes sutiles, primario en azul marino institucional profundo y acentos en bronce sobrio para etiquetas de artículos y badges de verificación.
    - **Modo Oscuro (Azul Nocturno Jurídico)**: Fondo azul pizarra oscuro, superficies elevadas en azul marino carbón, texto en marfil suave y acentos en bronce dorado apagado para reducir la fatiga visual en jornadas de estudio.
  - *Tipografía y jerarquía*: Emparejamiento de una fuente serif editorial clásica (para títulos de secciones y encabezados de códigos/artículos) con una sans-serif limpia de alta legibilidad para mensajes de chat, controles y citas legales, descargadas localmente como recursos estáticos.
  - *Feedback interactivo*: Indicadores sutiles de pensamiento activo durante el razonamiento profundo, estados vacíos informativos con sugerencias de consulta académica, transiciones suaves entre pestañas y control de audio integrado en cada tarjeta de respuesta.

---

### 3. Decisiones Clave de Producto y Compromisos

- **Decisión 1: Búsqueda Vectorial Híbrida (Local + Nube + Web Grounding)**
  - *Enfoque elegido*: Combinar una base de datos local (Room) con almacenamiento de vectores semánticos (embeddings/similitud de coseno + ponderación léxica jurídica) para consultas instantáneas sin conexión sobre códigos indexados y documentos del usuario, complementada con Firestore para sincronizar conversaciones/favoritos y Google Search Grounding para normativa reciente.
  - *Por qué*: Garantiza respuestas rápidas y verificables incluso antes de cargar grandes volúmenes documentales externos, y deja lista la estructura de fragmentación (*chunking*) e indexación para los documentos que adjuntarás más adelante.
  - *Alternativas descartadas*: Depender únicamente de búsqueda web (menos precisa para documentos privados/académicos propios) o únicamente de base local (no detectaría acordadas o leyes promulgadas recientemente en BACN/CSJ).

- **Decisión 2: Orquestación Multi-Modelo de Gemini vía Firebase AI Logic**
  - *Enfoque elegido*: Enrutar cada tarea al modelo especializado correspondiente a través de `Firebase.ai` protegido con App Check:
    - Consultas generales y verificación con `googleSearch`: `gemini-4-hydrogen`.
    - Razonamiento jurídico complejo con `ThinkingLevel.HIGH` (sin límite artificial de tokens de salida): `gemini-4-carbon`.
    - Expansión rápida de términos jurídicos y clasificación de consultas vectoriales: `gemini-3.1-flash-lite`.
    - Lectura en voz alta de respuestas y artículos: `gemini-3.8-flash-tts`.
  - *Por qué*: Optimiza latencia, costo y profundidad analítica sin exponer claves de API de Gemini en el cliente.

- **Decisión 3: Privacidad y Cumplimiento Google Play**
  - *Enfoque elegido*: Usar el selector nativo de documentos del sistema (*Storage Access Framework*) para adjuntar archivos del usuario, evitando permisos amplios de almacenamiento; autenticar usuarios exclusivamente con Google Sign-In mediante Jetpack Credential Manager.
  - *Por qué*: Cumple estrictamente con las políticas de Google Play y las reglas de aislamiento por usuario en Firestore.

---

### 4. Arquitectura Técnica y Estrategia de Datos

- **Diagrama de Arquitectura y Componentes**:

```
┌─────────────────────────────────────────────────────────────────────────┐
│                        INTERFAZ JETPACK COMPOSE                         │
│  ┌──────────────┐  ┌──────────────┐  ┌──────────────┐  ┌─────────────┐  │
│  │ Chat Jurídico│  │   Buscador   │  │   Fuentes    │  │    Sedes    │  │
│  │ (IA + TTS)   │  │  Vectorial   │  │ Oficiales PY │  │ Judiciales  │  │
│  └──────┬───────┘  └──────┬───────┘  └──────┬───────┘  └──────┬──────┘  │
│         │                 │                 │                 │         │
│         └─────────────────┴────────┬────────┴─────────────────┘         │
│                                    ▼                                    │
│                     ViewModels + StateFlow (MVVM)                       │
└───────────────────────────────┬───────────────────────┬─────────────────┘
                                │                       │
           ┌────────────────────▼─────┐         ┌───────▼────────────────┐
           │   MOTOR IA & AUDIO       │         │  CAPA DE DATOS HÍBRIDA │
           │  (Firebase AI Logic)     │         │                        │
           │ • gemini-4-hydrogen      │         │ ┌────────────────────┐ │
           │   (+ Google Search)      │         │ │   Firestore        │ │
           │ • gemini-4-carbon        │         │ │ (Hilos, Favoritos, │ │
           │   (ThinkingLevel.HIGH)   │         │ │  Docs por UID)     │ │
           │ • gemini-3.1-flash-lite  │         │ └────────────────────┘ │
           │   (Expansión semántica)  │         │ ┌────────────────────┐ │
           │ • gemini-3.8-flash-tts   │         │ │ Room + Motor       │ │
           │   (Síntesis de voz)      │         │ │ Vectorial Local    │ │
           │ • App Check (Play/Debug) │         │ │ (Chunks + Coseno)  │ │
           └──────────────────────────┘         │ └────────────────────┘ │
                                                └────────────────────────┘
```

- **Modelo de Datos y Estado**:
  - **Sesión y Preferencias**: Estado de autenticación (`FirebaseAuth`), tema claro/oscuro persistido (`DataStore`), y estado de carga/error encapsulado mediante clases selladas (`UiState`).
  - **Colecciones en Firestore (aisladas por `userId`)**:
    - Conversaciones de chat y mensajes con metadatos de modelo utilizado, modo de pensamiento y fuentes citadas.
    - Citas y artículos guardados por el estudiante o profesional con notas académicas.
    - Registro sincronizado de documentos jurídicos personalizados importados por el usuario.
  - **Base Vectorial Local (Room)**:
    - Fragmentos normativos (*chunks*) con identificador de cuerpo legal, artículo, fuero, texto íntegro, vector numérico normalizado y referencia de fuente oficial (BACN/CSJ).
    - Motor de recuperación híbrido que combina similitud coseno vectorial y coincidencia léxica exacta (números de ley y artículos, ej. *"Ley 1183/85"*, *"Art. 46"*), inyectando los fragmentos más relevantes como contexto verificado en el prompt del chat.

- **Mapeo Interactivo de Componentes y Estado**:
  - **Toggle Claro/Oscuro**: Invierte inmediatamente el `ColorScheme` de Material 3 y guarda la preferencia sin perder la pantalla ni el hilo de chat activo.
  - **Selector de Modo de Chat**: Cambia entre `SearchGrounding` y `HighThinking` en el ViewModel; valida entradas vacías, muestra streaming progresivo y maneja timeouts (60s) o errores de red con reintento explícito.
  - **Botón de Audio (TTS)**: Invoca a `gemini-3.8-flash-tts`, decodifica el flujo de audio devuelto y controla reproducción/pausa por mensaje mediante estado reactivo (`playingMessageId`).
  - **Buscador Vectorial e Importador**: Filtra por materia y texto en tiempo real; al seleccionar un archivo nuevo, extrae texto, genera fragmentos indexados localmente y actualiza la lista de resultados al instante.
  - **Mapa de Sedes**: Mantiene estado de filtro por circunscripción y sede seleccionada; actualiza la cámara del mapa de forma animada al elegir una jurisdicción de la lista rápida.
````

## Archivo: `README.md`

```markdown
<div align="center">
<img width="1200" height="475" alt="GHBanner" src="https://ai.google.dev/static/site-assets/images/share-ais-513315318.png" />
</div>

# Run and deploy your AI Studio app

This contains everything you need to run your app locally.

View your app in AI Studio: https://ai.studio/apps/c3fe40cd-9767-49ad-8634-271b32723499

## Run Locally

**Prerequisites:**  [Android Studio](https://developer.android.com/studio)


1. Open Android Studio
2. Select **Open** and choose the directory containing this project
3. Allow Android Studio to fix any incompatibilities as it imports the project.
4. Create a file named `.env` in the project directory and set `GEMINI_API_KEY` in that file to your Gemini API key (see `.env.example` for an example)
5. Remove this line from the app's `build.gradle.kts` file: `signingConfig = signingConfigs.getByName("debugConfig")`
6. Run the app on an emulator or physical device
7. If you have already published your app in AI Studio, please [request upload key reset](https://support.google.com/googleplay/android-developer/answer/9842756#zippy=%2Crequest-an-upload-key-reset) in Google Play Console.
```

## Archivo: `metadata.json`

```json
{
  "name": "Remix LexIAPY Chat",
  "description": "Asistente jurídico académico con IA para la legislación y jurisprudencia del Paraguay.",
  "requestFramePermissions": [],
  "majorCapabilities": [
    "MAJOR_CAPABILITY_SERVER_SIDE_GEMINI_API"
  ]
}
```

## Archivo: `firebase-blueprint.json`

```json
{
  "entities": {
    "Conversation": {
      "title": "Conversation",
      "description": "Conversación jurídica académica del usuario",
      "type": "object",
      "properties": {
        "userId": { "type": "string", "description": "UID del usuario propietario" },
        "title": { "type": "string", "description": "Título del hilo jurídico" },
        "fuero": { "type": "string", "description": "Materia o fuero jurídico" },
        "mode": {
          "type": "string",
          "enum": ["SEARCH_GROUNDING", "HIGH_THINKING"],
          "description": "Modo de razonamiento del asistente"
        },
        "lastPreview": { "type": "string", "description": "Último extracto del intercambio" },
        "messageCount": { "type": "integer", "description": "Cantidad de mensajes en el hilo" },
        "caseId": { "type": "string", "description": "ID opcional del expediente vinculado" },
        "createdAt": { "type": "string", "format": "date-time", "description": "Timestamp de servidor al crear" },
        "updatedAt": { "type": "string", "format": "date-time", "description": "Timestamp de servidor al actualizar" }
      },
      "required": ["userId", "title", "fuero", "mode", "lastPreview", "messageCount", "createdAt", "updatedAt"]
    },
    "ChatMessage": {
      "title": "ChatMessage",
      "description": "Mensaje dentro de una conversación jurídica",
      "type": "object",
      "properties": {
        "userId": { "type": "string", "description": "UID del propietario" },
        "conversationId": { "type": "string", "description": "ID de la conversación padre" },
        "role": { "type": "string", "enum": ["USER", "ASSISTANT"], "description": "Rol emisor" },
        "text": { "type": "string", "description": "Contenido del mensaje" },
        "thinkingSummary": { "type": "string", "description": "Resumen opcional de razonamiento" },
        "modelUsed": { "type": "string", "description": "Modelo Gemini utilizado" },
        "citations": { "type": "array", "description": "Lista acotada de fuentes y citas" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "conversationId", "role", "text", "modelUsed", "citations", "createdAt", "updatedAt"]
    },
    "SavedCitation": {
      "title": "SavedCitation",
      "description": "Cita normativa o jurisprudencial guardada por el usuario",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "title": { "type": "string" },
        "fuero": { "type": "string" },
        "sourceName": { "type": "string" },
        "sourceUrl": { "type": "string" },
        "excerpt": { "type": "string" },
        "academicNote": { "type": "string" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "title", "fuero", "sourceName", "sourceUrl", "excerpt", "academicNote", "createdAt", "updatedAt"]
    },
    "CustomDocumentRecord": {
      "title": "CustomDocumentRecord",
      "description": "Registro sincronizado de documento jurídico indexado localmente",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "title": { "type": "string" },
        "fuero": { "type": "string" },
        "sourceType": { "type": "string", "enum": ["IMPORTADO", "TEXTO", "ESTRUCTURA"] },
        "chunkCount": { "type": "integer" },
        "charCount": { "type": "integer" },
        "summary": { "type": "string" },
        "caseId": { "type": "string" },
        "confidentiality": { "type": "string", "enum": ["ESTANDAR", "CONFIDENCIAL", "RESERVADO"] },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "title", "fuero", "sourceType", "chunkCount", "charCount", "summary", "createdAt", "updatedAt"]
    },
    "LegalCaseRecord": {
      "title": "LegalCaseRecord",
      "description": "Expediente jurídico digital con memoria de caso y nivel de confidencialidad",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "caratula": { "type": "string" },
        "clientName": { "type": "string" },
        "counterparty": { "type": "string" },
        "court": { "type": "string" },
        "caseNumber": { "type": "string" },
        "fuero": { "type": "string" },
        "status": { "type": "string", "enum": ["ACTIVO", "EN_TRAMITE", "PROBATORIA", "PARA_SENTENCIA", "ARCHIVADO"] },
        "confidentiality": { "type": "string", "enum": ["ESTANDAR", "CONFIDENCIAL", "RESERVADO"] },
        "factsSummary": { "type": "string" },
        "claims": { "type": "string" },
        "defenses": { "type": "string" },
        "evidenceNotes": { "type": "string" },
        "conflictCheckNote": { "type": "string" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "caratula", "clientName", "counterparty", "court", "caseNumber", "fuero", "status", "confidentiality", "factsSummary", "claims", "defenses", "evidenceNotes", "conflictCheckNote", "createdAt", "updatedAt"]
    },
    "CaseActionRecord": {
      "title": "CaseActionRecord",
      "description": "Actuación o hito procesal dentro de la línea de tiempo de un expediente",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "caseId": { "type": "string" },
        "actionType": { "type": "string", "enum": ["ACTUACION", "ESCRITO", "AUDIENCIA", "NOTIFICACION", "RESOLUCION"] },
        "title": { "type": "string" },
        "notes": { "type": "string" },
        "actionDateLabel": { "type": "string" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "caseId", "actionType", "title", "notes", "actionDateLabel", "createdAt", "updatedAt"]
    },
    "LegalDraftRecord": {
      "title": "LegalDraftRecord",
      "description": "Borrador jurídico versionado con flujo de revisión y aprobación humana",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "caseId": { "type": "string" },
        "templateKey": { "type": "string" },
        "title": { "type": "string" },
        "fuero": { "type": "string" },
        "content": { "type": "string" },
        "status": { "type": "string", "enum": ["BORRADOR", "EN_REVISION", "APROBADO"] },
        "version": { "type": "integer" },
        "sourcesSummary": { "type": "string" },
        "reviewNotes": { "type": "string" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "templateKey", "title", "fuero", "content", "status", "version", "sourcesSummary", "reviewNotes", "createdAt", "updatedAt"]
    },
    "LegalTaskRecord": {
      "title": "LegalTaskRecord",
      "description": "Plazo procesal, tarea o audiencia del despacho con cálculo paraguayo",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "caseId": { "type": "string" },
        "title": { "type": "string" },
        "taskType": { "type": "string", "enum": ["PLAZO", "TAREA", "AUDIENCIA"] },
        "ruleName": { "type": "string" },
        "baseDateEpochMs": { "type": "integer" },
        "dueDateEpochMs": { "type": "integer" },
        "businessDays": { "type": "integer" },
        "urgency": { "type": "string", "enum": ["CRITICA", "ALTA", "MEDIA", "BAJA"] },
        "completed": { "type": "boolean" },
        "notes": { "type": "string" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "title", "taskType", "ruleName", "baseDateEpochMs", "dueDateEpochMs", "businessDays", "urgency", "completed", "notes", "createdAt", "updatedAt"]
    },
    "AuditLogRecord": {
      "title": "AuditLogRecord",
      "description": "Bitácora de auditoría, trazabilidad de citas, aprobaciones y borrados",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "actionType": {
          "type": "string",
          "enum": ["CONSULTA_RAG", "VERIFICACION_CITA", "REPORTE_CITA", "BORRADOR_GENERADO", "BORRADOR_APROBADO", "ANALISIS_CONTRATO", "COMPARACION_DOC", "AUDIENCIA_PREP", "EXPORTACION", "ELIMINACION_DATOS", "EXPEDIENTE", "CAPTACION"]
        },
        "summary": { "type": "string" },
        "details": { "type": "string" },
        "sourceRefs": { "type": "string" },
        "targetId": { "type": "string" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "actionType", "summary", "details", "sourceRefs", "createdAt", "updatedAt"]
    },
    "ClientLeadRecord": {
      "title": "ClientLeadRecord",
      "description": "Registro de captación inicial de cliente y triaje preliminar",
      "type": "object",
      "properties": {
        "userId": { "type": "string" },
        "clientName": { "type": "string" },
        "contactInfo": { "type": "string" },
        "legalArea": { "type": "string" },
        "description": { "type": "string" },
        "urgency": { "type": "string", "enum": ["URGENTE", "NORMAL", "CONSULTIVA"] },
        "aiSummary": { "type": "string" },
        "aiGuidance": { "type": "string" },
        "status": { "type": "string", "enum": ["NUEVO", "DIAGNOSTICADO", "AGENDADO", "CONVERTIDO", "DESCARTADO"] },
        "linkedCaseId": { "type": "string" },
        "createdAt": { "type": "string", "format": "date-time" },
        "updatedAt": { "type": "string", "format": "date-time" }
      },
      "required": ["userId", "clientName", "contactInfo", "legalArea", "description", "urgency", "aiSummary", "aiGuidance", "status", "createdAt", "updatedAt"]
    }
  },
  "firestore": {
    "/users/{userId}/conversations/{conversationId}": {
      "schema": { "$ref": "#/entities/Conversation" },
      "description": "Hilos de consulta jurídica del usuario"
    },
    "/users/{userId}/conversations/{conversationId}/messages/{messageId}": {
      "schema": { "$ref": "#/entities/ChatMessage" },
      "description": "Mensajes de cada conversación jurídica"
    },
    "/users/{userId}/savedCitations/{citationId}": {
      "schema": { "$ref": "#/entities/SavedCitation" },
      "description": "Artículos y citas guardadas en la biblioteca personal"
    },
    "/users/{userId}/customDocuments/{documentId}": {
      "schema": { "$ref": "#/entities/CustomDocumentRecord" },
      "description": "Metadatos de documentos jurídicos indexados en el motor vectorial"
    },
    "/users/{userId}/cases/{caseId}": {
      "schema": { "$ref": "#/entities/LegalCaseRecord" },
      "description": "Expedientes digitales del despacho"
    },
    "/users/{userId}/cases/{caseId}/actions/{actionId}": {
      "schema": { "$ref": "#/entities/CaseActionRecord" },
      "description": "Actuaciones y línea de tiempo procesal por expediente"
    },
    "/users/{userId}/legalDrafts/{draftId}": {
      "schema": { "$ref": "#/entities/LegalDraftRecord" },
      "description": "Borradores jurídicos versionados con aprobación humana"
    },
    "/users/{userId}/legalTasks/{taskId}": {
      "schema": { "$ref": "#/entities/LegalTaskRecord" },
      "description": "Plazos procesales, tareas y audiencias"
    },
    "/users/{userId}/auditLogs/{logId}": {
      "schema": { "$ref": "#/entities/AuditLogRecord" },
      "description": "Auditoría de consultas, verificaciones y eventos de seguridad"
    },
    "/users/{userId}/clientLeads/{leadId}": {
      "schema": { "$ref": "#/entities/ClientLeadRecord" },
      "description": "Captación inicial y triaje de potenciales clientes"
    }
  }
}
```

## Archivo: `firestore.rules`

```text
rules_version = '2';

service cloud.firestore {
  match /databases/{database}/documents {

    // Global default-deny safety net
    match /{document=**} {
      allow read, write: if false;
    }

    function isSignedIn() {
      return request.auth != null;
    }

    function isOwner(userId) {
      return isSignedIn() && request.auth.uid == userId;
    }

    function isValidId(id) {
      return id is string && id.size() >= 1 && id.size() <= 128 && id.matches('^[a-zA-Z0-9_\\-]+$');
    }

    function incoming() {
      return request.resource.data;
    }

    function existing() {
      return resource.data;
    }

    function isValidConversation(data, userId) {
      return data.userId is string && data.userId == userId &&
             data.title is string && data.title.size() >= 1 && data.title.size() <= 140 &&
             data.fuero is string && data.fuero.size() >= 1 && data.fuero.size() <= 60 &&
             data.mode in ['SEARCH_GROUNDING', 'HIGH_THINKING'] &&
             data.lastPreview is string && data.lastPreview.size() <= 300 &&
             data.messageCount is int && data.messageCount >= 0 && data.messageCount <= 10000 &&
             (!('caseId' in data) || (data.caseId is string && data.caseId.size() <= 128)) &&
             data.createdAt is timestamp && data.createdAt <= request.time &&
             data.updatedAt is timestamp && data.updatedAt <= request.time;
    }

    function isValidChatMessage(data, userId, conversationId) {
      return data.userId is string && data.userId == userId &&
             data.conversationId is string && data.conversationId == conversationId &&
             data.role in ['USER', 'ASSISTANT'] &&
             data.text is string && data.text.size() >= 1 && data.text.size() <= 20000 &&
             (!('thinkingSummary' in data) || (data.thinkingSummary is string && data.thinkingSummary.size() <= 8000)) &&
             data.modelUsed is string && data.modelUsed.size() >= 1 && data.modelUsed.size() <= 80 &&
             data.citations is list && data.citations.size() <= 15 &&
             (data.citations.size() == 0 || data.citations[0] is string) &&
             data.createdAt is timestamp && data.createdAt <= request.time &&
             data.updatedAt is timestamp && data.updatedAt <= request.time;
    }

    function isValidSavedCitation(data, userId) {
      return data.userId is string && data.userId == userId &&
             data.title is string && data.title.size() >= 1 && data.title.size() <= 180 &&
             data.fuero is string && data.fuero.size() >= 1 && data.fuero.size() <= 60 &&
             data.sourceName is string && data.sourceName.size() >= 1 && data.sourceName.size() <= 120 &&
             data.sourceUrl is string && data.sourceUrl.size() <= 500 &&
             data.excerpt is string && data.excerpt.size() >= 1 && data.excerpt.size() <= 4000 &&
             data.academicNote is string && data.academicNote.size() <= 2000 &&
             data.createdAt is timestamp && data.createdAt <= request.time &&
             data.updatedAt is timestamp && data.updatedAt <= request.time;
    }

    function isValidCustomDocument(data, userId) {
      return data.userId is string && data.userId == userId &&
             data.title is string && data.title.size() >= 1 && data.title.size() <= 180 &&
             data.fuero is string && data.fuero.size() >= 1 && data.fuero.size() <= 60 &&
             data.sourceType in ['IMPORTADO', 'TEXTO', 'ESTRUCTURA'] &&
             data.chunkCount is int && data.chunkCount >= 1 && data.chunkCount <= 500 &&
             data.charCount is int && data.charCount >= 1 && data.charCount <= 2000000 &&
             data.summary is string && data.summary.size() <= 1000 &&
             (!('caseId' in data) || (data.caseId is string && data.caseId.size() <= 128)) &&
             (!('confidentiality' in data) || data.confidentiality in ['ESTANDAR', 'CONFIDENCIAL', 'RESERVADO']) &&
             data.createdAt is timestamp && data.createdAt <= request.time &&
             data.updatedAt is timestamp && data.updatedAt <= request.time;
    }

    function isValidLegalCase(data, userId) {
      return data.userId is string && data.userId == userId &&
             data.caratula is string && data.caratula.size() >= 1 && data.caratula.size() <= 200 &&
             data.clientName is string && data.clientName.size() >= 1 && data.clientName.size() <= 140 &&
             data.counterparty is string && data.counterparty.size() <= 140 &&
             data.court is string && data.court.size() <= 140 &&
             data.caseNumber is string && data.caseNumber.size() <= 80 &&
             data.fuero is string && data.fuero.size() >= 1 && data.fuero.size() <= 60 &&
             data.status in ['ACTIVO', 'EN_TRAMITE', 'PROBATORIA', 'PARA_SENTENCIA', 'ARCHIVADO'] &&
             data.confidentiality in ['ESTANDAR', 'CONFIDENCIAL', 'RESERVADO'] &&
             data.factsSummary is string && data.factsSummary.size() <= 8000 &&
             data.claims is string && data.claims.size() <= 4000 &&
             data.defenses is string && data.defenses.size() <= 4000 &&
             data.evidenceNotes is string && data.evidenceNotes.size() <= 4000 &&
             data.conflictCheckNote is string && data.conflictCheckNote.size() <= 500 &&
             data.createdAt is timestamp && data.createdAt <= request.time &&
             data.updatedAt is timestamp && data.updatedAt <= request.time;
    }

    function isValidCaseAction(data, userId, caseId) {
      return data.userId is string && data.userId == userId &&
             data.caseId is string && data.caseId == caseId &&
             data.actionType in ['ACTUACION', 'ESCRITO', 'AUDIENCIA', 'NOTIFICACION', 'RESOLUCION'] &&
             data.title is string && data.title.size() >= 1 && data.title.size() <= 180 &&
             data.notes is string && data.notes.size() <= 4000 &&
             data.actionDateLabel is string && data.actionDateLabel.size() >= 1 && data.actionDateLabel.size() <= 40 &&
             data.createdAt is timestamp && data.createdAt <= request.time &&
             data.updatedAt is timestamp && data.updatedAt <= request.time;
    }

    function isValidLegalDraft(data, userId) {
      return data.userId is string && data.userId == userId &&
             (!('caseId' in data) || (data.caseId is string && data.caseId.size() <= 128)) &&
             data.templateKey is string && data.templateKey.size() >= 1 && data.templateKey.size() <= 80 &&
             data.title is string && data.title.size() >= 1 && data.title.size() <= 180 &&
             data.fuero is string && data.fuero.size() >= 1 && data.fuero.size() <= 60 &&
             data.content is string && data.content.size() >= 1 && data.content.size() <= 30000 &&
             data.status in ['BORRADOR', 'EN_REVISION', 'APROBADO'] &&
             data.version is int && data.version >= 1 && data.version <= 500 &&
             data.sourcesSummary is string && data.sourcesSummary.size() <= 3000 &&
             data.reviewNotes is string && data.reviewNotes.size() <= 2000 &&
             data.createdAt is timestamp && data.createdAt <= request.time &&
             data.updatedAt is timestamp && data.updatedAt <= request.time;
    }

    function isValidLegalTask(data, userId) {
      return data.userId is string && data.userId == userId &&
             (!('caseId' in data) || (data.caseId is string && data.caseId.size() <= 128)) &&
             data.title is string && data.title.size() >= 1 && data.title.size() <= 180 &&
             data.taskType in ['PLAZO', 'TAREA', 'AUDIENCIA'] &&
             data.ruleName is string && data.ruleName.size() <= 120 &&
             data.baseDateEpochMs is int && data.baseDateEpochMs >= 0 &&
             data.dueDateEpochMs is int && data.dueDateEpochMs >= 0 &&
             data.businessDays is int && data.businessDays >= 0 && data.businessDays <= 3650 &&
             data.urgency in ['CRITICA', 'ALTA', 'MEDIA', 'BAJA'] &&
             data.completed is bool &&
             data.notes is string && data.notes.size() <= 2000 &&
             data.createdAt is timestamp && data.createdAt <= request.time &&
             data.updatedAt is timestamp && data.updatedAt <= request.time;
    }

    function isValidAuditLog(data, userId) {
      return data.userId is string && data.userId == userId &&
             data.actionType in [
               'CONSULTA_RAG', 'VERIFICACION_CITA', 'REPORTE_CITA',
               'BORRADOR_GENERADO', 'BORRADOR_APROBADO', 'ANALISIS_CONTRATO',
               'COMPARACION_DOC', 'AUDIENCIA_PREP', 'EXPORTACION',
               'ELIMINACION_DATOS', 'EXPEDIENTE', 'CAPTACION'
             ] &&
             data.summary is string && data.summary.size() >= 1 && data.summary.size() <= 240 &&
             data.details is string && data.details.size() <= 2000 &&
             data.sourceRefs is string && data.sourceRefs.size() <= 1500 &&
             (!('targetId' in data) || (data.targetId is string && data.targetId.size() <= 128)) &&
             data.createdAt is timestamp && data.createdAt <= request.time &&
             data.updatedAt is timestamp && data.updatedAt <= request.time;
    }

    function isValidClientLead(data, userId) {
      return data.userId is string && data.userId == userId &&
             data.clientName is string && data.clientName.size() >= 1 && data.clientName.size() <= 140 &&
             data.contactInfo is string && data.contactInfo.size() <= 140 &&
             data.legalArea is string && data.legalArea.size() >= 1 && data.legalArea.size() <= 60 &&
             data.description is string && data.description.size() >= 1 && data.description.size() <= 6000 &&
             data.urgency in ['URGENTE', 'NORMAL', 'CONSULTIVA'] &&
             data.aiSummary is string && data.aiSummary.size() <= 4000 &&
             data.aiGuidance is string && data.aiGuidance.size() <= 4000 &&
             data.status in ['NUEVO', 'DIAGNOSTICADO', 'AGENDADO', 'CONVERTIDO', 'DESCARTADO'] &&
             (!('linkedCaseId' in data) || (data.linkedCaseId is string && data.linkedCaseId.size() <= 128)) &&
             data.createdAt is timestamp && data.createdAt <= request.time &&
             data.updatedAt is timestamp && data.updatedAt <= request.time;
    }

    match /users/{userId} {
      allow read, write: if false;

      match /conversations/{conversationId} {
        allow list: if isOwner(userId);
        allow get: if isOwner(userId) && isValidId(conversationId);

        allow create: if isOwner(userId) &&
                         isValidId(conversationId) &&
                         incoming().keys().hasAll(['userId', 'title', 'fuero', 'mode', 'lastPreview', 'messageCount', 'createdAt', 'updatedAt']) &&
                         incoming().keys().hasOnly(['userId', 'title', 'fuero', 'mode', 'lastPreview', 'messageCount', 'caseId', 'createdAt', 'updatedAt']) &&
                         isValidConversation(incoming(), userId);

        allow update: if isOwner(userId) &&
                         isValidId(conversationId) &&
                         incoming().userId == existing().userId &&
                         incoming().createdAt == existing().createdAt &&
                         isValidConversation(incoming(), userId) &&
                         incoming().diff(existing()).affectedKeys().hasOnly(['title', 'fuero', 'mode', 'lastPreview', 'messageCount', 'caseId', 'updatedAt']);

        allow delete: if isOwner(userId) && isValidId(conversationId);

        match /messages/{messageId} {
          allow list: if isOwner(userId) && isValidId(conversationId);
          allow get: if isOwner(userId) && isValidId(conversationId) && isValidId(messageId);

          allow create: if isOwner(userId) &&
                           isValidId(conversationId) &&
                           isValidId(messageId) &&
                           exists(/databases/$(database)/documents/users/$(userId)/conversations/$(conversationId)) &&
                           incoming().keys().hasAll(['userId', 'conversationId', 'role', 'text', 'modelUsed', 'citations', 'createdAt', 'updatedAt']) &&
                           incoming().keys().hasOnly(['userId', 'conversationId', 'role', 'text', 'thinkingSummary', 'modelUsed', 'citations', 'createdAt', 'updatedAt']) &&
                           isValidChatMessage(incoming(), userId, conversationId);

          allow update: if isOwner(userId) &&
                           isValidId(conversationId) &&
                           isValidId(messageId) &&
                           incoming().userId == existing().userId &&
                           incoming().conversationId == existing().conversationId &&
                           incoming().role == existing().role &&
                           incoming().createdAt == existing().createdAt &&
                           isValidChatMessage(incoming(), userId, conversationId) &&
                           incoming().diff(existing()).affectedKeys().hasOnly(['text', 'thinkingSummary', 'modelUsed', 'citations', 'updatedAt']);

          allow delete: if isOwner(userId) && isValidId(conversationId) && isValidId(messageId);
        }
      }

      match /savedCitations/{citationId} {
        allow list: if isOwner(userId);
        allow get: if isOwner(userId) && isValidId(citationId);

        allow create: if isOwner(userId) &&
                         isValidId(citationId) &&
                         incoming().keys().hasAll(['userId', 'title', 'fuero', 'sourceName', 'sourceUrl', 'excerpt', 'academicNote', 'createdAt', 'updatedAt']) &&
                         incoming().keys().hasOnly(['userId', 'title', 'fuero', 'sourceName', 'sourceUrl', 'excerpt', 'academicNote', 'createdAt', 'updatedAt']) &&
                         isValidSavedCitation(incoming(), userId);

        allow update: if isOwner(userId) &&
                         isValidId(citationId) &&
                         incoming().userId == existing().userId &&
                         incoming().createdAt == existing().createdAt &&
                         isValidSavedCitation(incoming(), userId) &&
                         incoming().diff(existing()).affectedKeys().hasOnly(['title', 'fuero', 'sourceName', 'sourceUrl', 'excerpt', 'academicNote', 'updatedAt']);

        allow delete: if isOwner(userId) && isValidId(citationId);
      }

      match /customDocuments/{documentId} {
        allow list: if isOwner(userId);
        allow get: if isOwner(userId) && isValidId(documentId);

        allow create: if isOwner(userId) &&
                         isValidId(documentId) &&
                         incoming().keys().hasAll(['userId', 'title', 'fuero', 'sourceType', 'chunkCount', 'charCount', 'summary', 'createdAt', 'updatedAt']) &&
                         incoming().keys().hasOnly(['userId', 'title', 'fuero', 'sourceType', 'chunkCount', 'charCount', 'summary', 'caseId', 'confidentiality', 'createdAt', 'updatedAt']) &&
                         isValidCustomDocument(incoming(), userId);

        allow update: if isOwner(userId) &&
                         isValidId(documentId) &&
                         incoming().userId == existing().userId &&
                         incoming().createdAt == existing().createdAt &&
                         isValidCustomDocument(incoming(), userId) &&
                         incoming().diff(existing()).affectedKeys().hasOnly(['title', 'fuero', 'sourceType', 'chunkCount', 'charCount', 'summary', 'caseId', 'confidentiality', 'updatedAt']);

        allow delete: if isOwner(userId) && isValidId(documentId);
      }

      match /cases/{caseId} {
        allow list: if isOwner(userId);
        allow get: if isOwner(userId) && isValidId(caseId);

        allow create: if isOwner(userId) &&
                         isValidId(caseId) &&
                         incoming().keys().hasAll(['userId', 'caratula', 'clientName', 'counterparty', 'court', 'caseNumber', 'fuero', 'status', 'confidentiality', 'factsSummary', 'claims', 'defenses', 'evidenceNotes', 'conflictCheckNote', 'createdAt', 'updatedAt']) &&
                         incoming().keys().hasOnly(['userId', 'caratula', 'clientName', 'counterparty', 'court', 'caseNumber', 'fuero', 'status', 'confidentiality', 'factsSummary', 'claims', 'defenses', 'evidenceNotes', 'conflictCheckNote', 'createdAt', 'updatedAt']) &&
                         isValidLegalCase(incoming(), userId);

        allow update: if isOwner(userId) &&
                         isValidId(caseId) &&
                         incoming().userId == existing().userId &&
                         incoming().createdAt == existing().createdAt &&
                         isValidLegalCase(incoming(), userId) &&
                         incoming().diff(existing()).affectedKeys().hasOnly(['caratula', 'clientName', 'counterparty', 'court', 'caseNumber', 'fuero', 'status', 'confidentiality', 'factsSummary', 'claims', 'defenses', 'evidenceNotes', 'conflictCheckNote', 'updatedAt']);

        allow delete: if isOwner(userId) && isValidId(caseId);

        match /actions/{actionId} {
          allow list: if isOwner(userId) && isValidId(caseId);
          allow get: if isOwner(userId) && isValidId(caseId) && isValidId(actionId);

          allow create: if isOwner(userId) &&
                           isValidId(caseId) &&
                           isValidId(actionId) &&
                           exists(/databases/$(database)/documents/users/$(userId)/cases/$(caseId)) &&
                           incoming().keys().hasAll(['userId', 'caseId', 'actionType', 'title', 'notes', 'actionDateLabel', 'createdAt', 'updatedAt']) &&
                           incoming().keys().hasOnly(['userId', 'caseId', 'actionType', 'title', 'notes', 'actionDateLabel', 'createdAt', 'updatedAt']) &&
                           isValidCaseAction(incoming(), userId, caseId);

          allow update: if isOwner(userId) &&
                           isValidId(caseId) &&
                           isValidId(actionId) &&
                           incoming().userId == existing().userId &&
                           incoming().caseId == existing().caseId &&
                           incoming().createdAt == existing().createdAt &&
                           isValidCaseAction(incoming(), userId, caseId) &&
                           incoming().diff(existing()).affectedKeys().hasOnly(['actionType', 'title', 'notes', 'actionDateLabel', 'updatedAt']);

          allow delete: if isOwner(userId) && isValidId(caseId) && isValidId(actionId);
        }
      }

      match /legalDrafts/{draftId} {
        allow list: if isOwner(userId);
        allow get: if isOwner(userId) && isValidId(draftId);

        allow create: if isOwner(userId) &&
                         isValidId(draftId) &&
                         incoming().keys().hasAll(['userId', 'templateKey', 'title', 'fuero', 'content', 'status', 'version', 'sourcesSummary', 'reviewNotes', 'createdAt', 'updatedAt']) &&
                         incoming().keys().hasOnly(['userId', 'caseId', 'templateKey', 'title', 'fuero', 'content', 'status', 'version', 'sourcesSummary', 'reviewNotes', 'createdAt', 'updatedAt']) &&
                         isValidLegalDraft(incoming(), userId);

        allow update: if isOwner(userId) &&
                         isValidId(draftId) &&
                         incoming().userId == existing().userId &&
                         incoming().createdAt == existing().createdAt &&
                         isValidLegalDraft(incoming(), userId) &&
                         incoming().diff(existing()).affectedKeys().hasOnly(['caseId', 'templateKey', 'title', 'fuero', 'content', 'status', 'version', 'sourcesSummary', 'reviewNotes', 'updatedAt']);

        allow delete: if isOwner(userId) && isValidId(draftId);
      }

      match /legalTasks/{taskId} {
        allow list: if isOwner(userId);
        allow get: if isOwner(userId) && isValidId(taskId);

        allow create: if isOwner(userId) &&
                         isValidId(taskId) &&
                         incoming().keys().hasAll(['userId', 'title', 'taskType', 'ruleName', 'baseDateEpochMs', 'dueDateEpochMs', 'businessDays', 'urgency', 'completed', 'notes', 'createdAt', 'updatedAt']) &&
                         incoming().keys().hasOnly(['userId', 'caseId', 'title', 'taskType', 'ruleName', 'baseDateEpochMs', 'dueDateEpochMs', 'businessDays', 'urgency', 'completed', 'notes', 'createdAt', 'updatedAt']) &&
                         isValidLegalTask(incoming(), userId);

        allow update: if isOwner(userId) &&
                         isValidId(taskId) &&
                         incoming().userId == existing().userId &&
                         incoming().createdAt == existing().createdAt &&
                         isValidLegalTask(incoming(), userId) &&
                         incoming().diff(existing()).affectedKeys().hasOnly(['caseId', 'title', 'taskType', 'ruleName', 'baseDateEpochMs', 'dueDateEpochMs', 'businessDays', 'urgency', 'completed', 'notes', 'updatedAt']);

        allow delete: if isOwner(userId) && isValidId(taskId);
      }

      match /auditLogs/{logId} {
        allow list: if isOwner(userId);
        allow get: if isOwner(userId) && isValidId(logId);

        allow create: if isOwner(userId) &&
                         isValidId(logId) &&
                         incoming().keys().hasAll(['userId', 'actionType', 'summary', 'details', 'sourceRefs', 'createdAt', 'updatedAt']) &&
                         incoming().keys().hasOnly(['userId', 'actionType', 'summary', 'details', 'sourceRefs', 'targetId', 'createdAt', 'updatedAt']) &&
                         isValidAuditLog(incoming(), userId);

        allow update: if false;
        allow delete: if isOwner(userId) && isValidId(logId);
      }

      match /clientLeads/{leadId} {
        allow list: if isOwner(userId);
        allow get: if isOwner(userId) && isValidId(leadId);

        allow create: if isOwner(userId) &&
                         isValidId(leadId) &&
                         incoming().keys().hasAll(['userId', 'clientName', 'contactInfo', 'legalArea', 'description', 'urgency', 'aiSummary', 'aiGuidance', 'status', 'createdAt', 'updatedAt']) &&
                         incoming().keys().hasOnly(['userId', 'clientName', 'contactInfo', 'legalArea', 'description', 'urgency', 'aiSummary', 'aiGuidance', 'status', 'linkedCaseId', 'createdAt', 'updatedAt']) &&
                         isValidClientLead(incoming(), userId);

        allow update: if isOwner(userId) &&
                         isValidId(leadId) &&
                         incoming().userId == existing().userId &&
                         incoming().createdAt == existing().createdAt &&
                         isValidClientLead(incoming(), userId) &&
                         incoming().diff(existing()).affectedKeys().hasOnly(['clientName', 'contactInfo', 'legalArea', 'description', 'urgency', 'aiSummary', 'aiGuidance', 'status', 'linkedCaseId', 'updatedAt']);

        allow delete: if isOwner(userId) && isValidId(leadId);
      }
    }
  }
}
```

## Archivo: `firestore.test.js`

```javascript
const {
  initializeTestEnvironment,
  assertFails,
  assertSucceeds,
} = require("@firebase/rules-unit-testing");
const { test, before, after, beforeEach } = require("node:test");
const fs = require("node:fs");

let testEnv;
const PROJECT_ID = process.env.GCP_PROJECT || "demo-no-project";
const ALICE_UID = "alice_py_123";
const BOB_UID = "bob_py_456";

const [emulatorHost, emulatorPortStr] = (
  process.env.FIRESTORE_EMULATOR_HOST || "127.0.0.1:8085"
).split(":");
const emulatorPort = parseInt(emulatorPortStr, 10);

before(async () => {
  const rules = fs.readFileSync("./firestore.rules", "utf8");
  testEnv = await initializeTestEnvironment({
    projectId: PROJECT_ID,
    firestore: {
      rules,
      host: emulatorHost,
      port: emulatorPort,
    },
  });
});

after(async () => {
  if (testEnv) {
    await testEnv.cleanup();
  }
});

beforeEach(async () => {
  if (testEnv) {
    await testEnv.clearFirestore();
  }
});

test("Unauthenticated user cannot read or write any user collection", async () => {
  const unauthDb = testEnv.unauthenticatedContext().firestore();
  const now = new Date(Date.now() - 1000);

  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("conversations").get()
  );
  await assertFails(
    unauthDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("conversations")
      .doc("conv_1")
      .set({
        userId: ALICE_UID,
        title: "Consulta Constitucional",
        fuero: "Constitucional",
        mode: "SEARCH_GROUNDING",
        lastPreview: "Art. 137 CN",
        messageCount: 1,
        createdAt: now,
        updatedAt: now,
      })
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("savedCitations").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("cases").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("legalDrafts").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("legalTasks").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("auditLogs").get()
  );
  await assertFails(
    unauthDb.collection("users").doc(ALICE_UID).collection("clientLeads").get()
  );
});

test("Owner can create, update, list, and delete conversations & messages with Kotlin parity", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);
  const convRef = aliceDb
    .collection("users")
    .doc(ALICE_UID)
    .collection("conversations")
    .doc("conv_01");

  await assertSucceeds(
    convRef.set({
      userId: ALICE_UID,
      title: "Prescripción adquisitiva en el Código Civil",
      fuero: "Civil y Comercial",
      mode: "HIGH_THINKING",
      lastPreview: "Usucapión larga y corta...",
      messageCount: 0,
      caseId: "case_01",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    aliceDb.collection("users").doc(ALICE_UID).collection("conversations").get()
  );

  const msgRef = convRef.collection("messages").doc("msg_01");
  await assertSucceeds(
    msgRef.set({
      userId: ALICE_UID,
      conversationId: "conv_01",
      role: "ASSISTANT",
      text: "Conforme al Art. 1989 del Código Civil Paraguayo...",
      thinkingSummary: "Análisis de plazos de posesión...",
      modelUsed: "gemini-4-carbon",
      citations: ["Código Civil Paraguayo - Art. 1989"],
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    convRef.update({
      lastPreview: "Conforme al Art. 1989 del Código Civil...",
      messageCount: 2,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  await assertFails(
    convRef.update({
      isAdmin: true,
      updatedAt: new Date(Date.now() - 500),
    })
  );

  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("conversations")
      .doc("conv_02")
      .set({
        id: "conv_02",
        userId: ALICE_UID,
        title: "Con ID prohibido",
        fuero: "Penal",
        mode: "SEARCH_GROUNDING",
        lastPreview: "",
        messageCount: 0,
        createdAt: created,
        updatedAt: created,
      })
  );

  await assertFails(
    convRef.update({
      createdAt: new Date(Date.now() - 200),
      updatedAt: new Date(Date.now() - 200),
    })
  );
});

test("Cross-user access is strictly denied across all collections", async () => {
  const bobDb = testEnv.authenticatedContext(BOB_UID).firestore();
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 5000);

  await assertSucceeds(
    bobDb
      .collection("users")
      .doc(BOB_UID)
      .collection("savedCitations")
      .doc("cit_1")
      .set({
        userId: BOB_UID,
        title: "Art. 137 Constitución Nacional",
        fuero: "Constitucional",
        sourceName: "BACN Leyes Paraguayas",
        sourceUrl: "https://www.bacn.gov.py/leyes-paraguayas",
        excerpt: "La ley suprema de la República es la Constitución.",
        academicNote: "Pirámide de Kelsen en Paraguay",
        createdAt: created,
        updatedAt: created,
      })
  );

  await assertSucceeds(
    bobDb
      .collection("users")
      .doc(BOB_UID)
      .collection("cases")
      .doc("case_bob")
      .set({
        userId: BOB_UID,
        caratula: "Pérez c/ Gómez s/ Desalojo",
        clientName: "Juan Pérez",
        counterparty: "Carlos Gómez",
        court: "Juzgado Civil 3er Turno",
        caseNumber: "123/2026",
        fuero: "Civil y Comercial",
        status: "ACTIVO",
        confidentiality: "CONFIDENCIAL",
        factsSummary: "Contrato vencido.",
        claims: "Restitución de inmueble",
        defenses: "Retención por mejoras",
        evidenceNotes: "Contrato autenticado",
        conflictCheckNote: "Sin conflictos detectados",
        createdAt: created,
        updatedAt: created,
      })
  );

  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("savedCitations").get()
  );
  await assertFails(
    aliceDb
      .collection("users")
      .doc(BOB_UID)
      .collection("savedCitations")
      .doc("cit_1")
      .delete()
  );
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("cases").get()
  );
  await assertFails(
    aliceDb.collection("users").doc(BOB_UID).collection("cases").doc("case_bob").get()
  );
});

test("Cases, CaseActions parent check, LegalDrafts, LegalTasks, AuditLogs & ClientLeads enforce schema parity", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 4000);
  const caseRef = aliceDb.collection("users").doc(ALICE_UID).collection("cases").doc("case_01");

  // Action without parent case fails
  await assertFails(
    caseRef.collection("actions").doc("act_orphan").set({
      userId: ALICE_UID,
      caseId: "case_01",
      actionType: "ACTUACION",
      title: "Inicio de demanda",
      notes: "Escrito inicial",
      actionDateLabel: "2026-11-27",
      createdAt: created,
      updatedAt: created,
    })
  );

  // Create valid case
  await assertSucceeds(
    caseRef.set({
      userId: ALICE_UID,
      caratula: "Benítez c/ Logística Sur S.A. s/ Cobro de Guaraníes",
      clientName: "María Benítez",
      counterparty: "Logística Sur S.A.",
      court: "Juzgado Civil 5to Turno",
      caseNumber: "450/2026",
      fuero: "Civil y Comercial",
      status: "EN_TRAMITE",
      confidentiality: "RESERVADO",
      factsSummary: "Incumplimiento de pagaré vencido.",
      claims: "Gs. 85.000.000 más intereses",
      defenses: "Excepción de espera",
      evidenceNotes: "Pagaré original y protesto",
      conflictCheckNote: "Verificado sin conflictos",
      createdAt: created,
      updatedAt: created,
    })
  );

  // Action with parent case succeeds
  await assertSucceeds(
    caseRef.collection("actions").doc("act_01").set({
      userId: ALICE_UID,
      caseId: "case_01",
      actionType: "NOTIFICACION",
      title: "Cédula de notificación de traslado",
      notes: "Recibida en secretaría",
      actionDateLabel: "2026-11-27",
      createdAt: created,
      updatedAt: created,
    })
  );

  // Partial update on case
  await assertSucceeds(
    caseRef.update({
      status: "PROBATORIA",
      updatedAt: new Date(Date.now() - 500),
    })
  );

  // LegalDraft with optional caseId omitted succeeds
  const draftRef = aliceDb.collection("users").doc(ALICE_UID).collection("legalDrafts").doc("draft_01");
  await assertSucceeds(
    draftRef.set({
      userId: ALICE_UID,
      templateKey: "demanda_civil",
      title: "Demanda Ejecutiva - Benítez",
      fuero: "Civil y Comercial",
      content: "SEÑOR JUEZ DE PRIMERA INSTANCIA...",
      status: "BORRADOR",
      version: 1,
      sourcesSummary: "Art. 439 CPC Paraguay",
      reviewNotes: "Pendiente verificación de montos",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    draftRef.update({
      status: "APROBADO",
      version: 2,
      reviewNotes: "Aprobado por abogado titular",
      updatedAt: new Date(Date.now() - 400),
    })
  );

  // LegalTask using completed (not isCompleted)
  const taskRef = aliceDb.collection("users").doc(ALICE_UID).collection("legalTasks").doc("task_01");
  await assertSucceeds(
    taskRef.set({
      userId: ALICE_UID,
      caseId: "case_01",
      title: "Contestar traslado de demanda civil",
      taskType: "PLAZO",
      ruleName: "Contestación de demanda ordinaria (Art. 222 CPC)",
      baseDateEpochMs: 1795651200000,
      dueDateEpochMs: 1797292800000,
      businessDays: 18,
      urgency: "ALTA",
      completed: false,
      notes: "Cómputo días hábiles judiciales",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    taskRef.update({
      completed: true,
      updatedAt: new Date(Date.now() - 300),
    })
  );

  // AuditLog create succeeds, update is strictly blocked, delete succeeds for retention
  const logRef = aliceDb.collection("users").doc(ALICE_UID).collection("auditLogs").doc("log_01");
  await assertSucceeds(
    logRef.set({
      userId: ALICE_UID,
      actionType: "VERIFICACION_CITA",
      summary: "Verificación de Art. 222 CPC",
      details: "Fuente contrastada con BACN",
      sourceRefs: "https://www.bacn.gov.py/leyes-paraguayas",
      targetId: "case_01",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertFails(
    logRef.update({
      summary: "Alterado",
      updatedAt: new Date(Date.now() - 200),
    })
  );

  await assertSucceeds(logRef.delete());

  // ClientLead intake & conversion
  const leadRef = aliceDb.collection("users").doc(ALICE_UID).collection("clientLeads").doc("lead_01");
  await assertSucceeds(
    leadRef.set({
      userId: ALICE_UID,
      clientName: "Carlos Acosta",
      contactInfo: "+595 981 000 111",
      legalArea: "Laboral",
      description: "Despido injustificado tras 4 años de antigüedad.",
      urgency: "URGENTE",
      aiSummary: "Posible reclamo por indemnización y preaviso.",
      aiGuidance: "Evaluar conciliación ante MTESS y verificar liquidación.",
      status: "DIAGNOSTICADO",
      createdAt: created,
      updatedAt: created,
    })
  );

  await assertSucceeds(
    leadRef.update({
      status: "CONVERTIDO",
      linkedCaseId: "case_01",
      updatedAt: new Date(Date.now() - 100),
    })
  );
});

test("SavedCitation and CustomDocumentRecord validation rejects oversized, future timestamp, or invalid enum payloads", async () => {
  const aliceDb = testEnv.authenticatedContext(ALICE_UID).firestore();
  const created = new Date(Date.now() - 2000);

  await assertSucceeds(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("customDocuments")
      .doc("doc_1")
      .set({
        userId: ALICE_UID,
        title: "Acordada CSJ 1500",
        fuero: "Administrativo",
        sourceType: "IMPORTADO",
        chunkCount: 12,
        charCount: 14500,
        summary: "Reglamento de gestión electrónica.",
        caseId: "case_01",
        confidentiality: "CONFIDENCIAL",
        createdAt: created,
        updatedAt: created,
      })
  );

  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("customDocuments")
      .doc("doc_2")
      .set({
        userId: ALICE_UID,
        title: "Doc inválido",
        fuero: "Penal",
        sourceType: "UNKNOWN_TYPE",
        chunkCount: 1,
        charCount: 100,
        summary: "Resumen",
        createdAt: created,
        updatedAt: created,
      })
  );

  await assertFails(
    aliceDb
      .collection("users")
      .doc(ALICE_UID)
      .collection("savedCitations")
      .doc("cit_future")
      .set({
        userId: ALICE_UID,
        title: "Art. 1",
        fuero: "Civil",
        sourceName: "BACN",
        sourceUrl: "https://www.bacn.gov.py/leyes-paraguayas",
        excerpt: "Texto",
        academicNote: "",
        createdAt: new Date(Date.now() + 60000),
        updatedAt: new Date(Date.now() + 60000),
      })
  );
});
```

## Archivo: `.aistudio/artifacts/brain/29b8f587-ff93-459d-aaf1-4715a17017bd/implementation_plan.md.metadata.json`

```json
{
  "summary":  "Plan de implementacion integral para LexIAPY Chat: asistente juridico academico en Android para legislacion paraguaya con IA Gemini (Thinking Mode, Search Grounding, TTS), busqueda vectorial hibrida, Firebase Auth/Firestore y mapa de sedes judiciales.",
  "updatedAt":  "2026-11-24T10:24:54.466573775Z",
  "requestFeedback":  true,
  "userFacing":  true
}
```

## Archivo: `app/build.gradle.kts`

```kotlin
import com.google.gms.googleservices.GoogleServicesPlugin.MissingGoogleServicesStrategy

plugins {
  alias(libs.plugins.android.application)
  alias(libs.plugins.kotlin.compose)
  alias(libs.plugins.google.devtools.ksp)
  alias(libs.plugins.secrets)
  alias(libs.plugins.google.services)
}

android {
  namespace = "com.example"
  compileSdk { version = release(36) { minorApiLevel = 1 } }

  defaultConfig {
    applicationId = "com.aistudio.applet.tinmoj"
    minSdk = 24
    targetSdk = 36
    versionCode = 1
    versionName = "1.0"

    testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
  }

  // Do not remove or modify these signingConfigs. They are necessary for building, installing,
  // and updating Android apps in AI Studio.
  signingConfigs {
    create("release") {
      val keystorePath = System.getenv("KEYSTORE_PATH") ?: "${rootDir}/my-upload-key.jks"
      storeFile = file(keystorePath)
      storePassword = System.getenv("STORE_PASSWORD")
      keyAlias = "upload"
      keyPassword = System.getenv("KEY_PASSWORD")
    }
    create("debugConfig") {
      storeFile = file("${rootDir}/debug.keystore")
      storePassword = "android"
      keyAlias = "androiddebugkey"
      keyPassword = "android"
    }
  }

  buildTypes {
    release {
      isCrunchPngs = false
      isMinifyEnabled = false
      proguardFiles(getDefaultProguardFile("proguard-android-optimize.txt"), "proguard-rules.pro")
      // Do not remove or modify this signingConfig assignment. It is necessary for Android apps in
      // AI Studio.
      signingConfig = signingConfigs.getByName("release")
    }
    debug {
      // Do not remove or modify this signingConfig assignment. It is necessary for Android apps in
      // AI Studio.
      signingConfig = signingConfigs.getByName("debugConfig")
    }
  }
  compileOptions {
    sourceCompatibility = JavaVersion.VERSION_11
    targetCompatibility = JavaVersion.VERSION_11
  }
  buildFeatures {
    compose = true
    buildConfig = true
  }
  testOptions { unitTests { isIncludeAndroidResources = true } }
  dependenciesInfo {
    includeInApk = false
    includeInBundle = true
  }
}

// Configure the Secrets Gradle Plugin to use .env and .env.example files
// to match the convention used in Web projects.
secrets {
  propertiesFileName = ".env"
  defaultPropertiesFileName = ".env.example"
  ignoreList.add("FIREBASE_APPCHECK_DEBUG_TOKEN")
}

googleServices { missingGoogleServicesStrategy = MissingGoogleServicesStrategy.WARN }

// Some unused dependencies are commented out below instead of being removed.
// This makes it easy to add them back in the future if needed.
dependencies {
  implementation(platform(libs.androidx.compose.bom))
  implementation(platform(libs.firebase.bom))
  // implementation(libs.accompanist.permissions)
  implementation(libs.androidx.activity.compose)
  // implementation(libs.androidx.camera.camera2)
  // implementation(libs.androidx.camera.core)
  // implementation(libs.androidx.camera.lifecycle)
  // implementation(libs.androidx.camera.view)
  implementation(libs.androidx.compose.material.icons.core)
  implementation(libs.androidx.compose.material.icons.extended)
  implementation(libs.androidx.compose.material3)
  implementation(libs.androidx.compose.ui)
  implementation(libs.androidx.compose.ui.graphics)
  implementation(libs.androidx.compose.ui.tooling.preview)
  implementation(libs.androidx.core.ktx)
  implementation(libs.androidx.datastore.preferences)
  implementation(libs.androidx.lifecycle.runtime.compose)
  implementation(libs.androidx.lifecycle.runtime.ktx)
  implementation(libs.androidx.lifecycle.viewmodel.compose)
  // implementation(libs.androidx.navigation.compose)
  implementation(libs.androidx.room.ktx)
  implementation(libs.androidx.room.runtime)
  // implementation(libs.coil.compose)
  // implementation(libs.converter.moshi)
  implementation(libs.firebase.ai)
  implementation(libs.firebase.firestore)
  implementation(libs.firebase.auth)
  implementation(libs.androidx.credentials)
  implementation(libs.androidx.credentials.play.services)
  implementation(libs.googleid)
  implementation(libs.firebase.appcheck.recaptcha)
  implementation(libs.firebase.appcheck.debug)
  implementation(libs.kotlinx.coroutines.android)
  implementation(libs.kotlinx.coroutines.core)
  // implementation(libs.logging.interceptor)
  // implementation(libs.moshi.kotlin)
  // implementation(libs.okhttp)
  // implementation(libs.play.services.location)
  // implementation(libs.retrofit)
  // implementation(libs.maps.compose)
  testImplementation(libs.androidx.compose.ui.test.junit4)
  testImplementation(libs.androidx.core)
  testImplementation(libs.androidx.junit)
  testImplementation(libs.junit)
  testImplementation(libs.kotlinx.coroutines.test)
  testImplementation(libs.robolectric)
  androidTestImplementation(platform(libs.androidx.compose.bom))
  androidTestImplementation(libs.androidx.compose.ui.test.junit4)
  androidTestImplementation(libs.androidx.espresso.core)
  androidTestImplementation(libs.androidx.junit)
  androidTestImplementation(libs.androidx.runner)
  debugImplementation(libs.androidx.compose.ui.test.manifest)
  debugImplementation(libs.androidx.compose.ui.tooling)
  "ksp"(libs.androidx.room.compiler)
  // "ksp"(libs.moshi.kotlin.codegen)
}
```

## Archivo: `app/proguard-rules.pro`

```text
# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# If your project uses WebView with JS, uncomment the following
# and specify the fully qualified class name to the JavaScript interface
# class:
#-keepclassmembers class fqcn.of.javascript.interface.for.webview {
#   public *;
#}

# Uncomment this to preserve the line number information for
# debugging stack traces.
#-keepattributes SourceFile,LineNumberTable

# If you keep the line number information, uncomment this to
# hide the original source file name.
#-renamesourcefileattribute SourceFile
```

## Archivo: `app/src/androidTest/java/com/example/ExampleInstrumentedTest.kt`

```kotlin
package com.example

import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.test.platform.app.InstrumentationRegistry
import org.junit.Assert.*
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Instrumented test, which will execute on an Android device.
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
@RunWith(AndroidJUnit4::class)
class ExampleInstrumentedTest {
  @Test
  fun useAppContext() {
    // Context of the app under test.
    val appContext = InstrumentationRegistry.getInstrumentation().targetContext
    assertEquals(BuildConfig.APPLICATION_ID, appContext.packageName)
  }
}
```

## Archivo: `app/src/main/AndroidManifest.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:tools="http://schemas.android.com/tools">

    <uses-permission android:name="android.permission.INTERNET" />
    <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE" />

    <application
        android:allowBackup="true"
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.MyApplication">

        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:label="@string/app_name"
            android:theme="@style/Theme.MyApplication"
            android:windowSoftInputMode="adjustResize">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />

                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>

</manifest>
```

## Archivo: `app/src/main/java/com/example/MainActivity.kt`

```kotlin
package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.Logout
import androidx.compose.material.icons.filled.Balance
import androidx.compose.material.icons.filled.FolderShared
import androidx.compose.material.icons.filled.Forum
import androidx.compose.material.icons.filled.ManageSearch
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.AddComment
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.FolderShared
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.ManageSearch
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.data.ai.LegalAiService
import com.example.data.ai.LegalTtsPlayer
import com.example.data.local.LegalVectorDatabase
import com.example.data.local.LegalVectorRepository
import com.example.data.preferences.ThemePreferences
import com.example.data.remote.ConversationRecord
import com.example.data.remote.LegalFirestoreRepository
import com.example.data.remote.authStateFlow
import com.example.data.remote.configureAppCheck
import com.example.data.remote.signOutUser
import com.example.ui.ChatViewModel
import com.example.ui.DespachoViewModel
import com.example.ui.LexiaViewModel
import com.example.ui.ParaguayanLawChatViewModel
import com.example.ui.UiState
import com.example.ui.components.CsjBackdropContainer
import com.example.ui.components.LexiaMonogramBadge
import com.example.ui.components.ThemeTogglePill
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.DespachoWorkspaceScreen
import com.example.ui.screens.LexIapyChatScreen
import com.example.ui.screens.OfficialPortalsScreen
import com.example.ui.screens.VectorSearchScreen
import com.example.ui.theme.LexiaPyTheme
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.SourceSans3FontFamily
import com.example.ui.theme.lexiaColors
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.launch

enum class LexiaTab(
    val labelRes: Int,
    val shortLabel: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
) {
    CHAT(R.string.nav_chat, "Consulta", Icons.Filled.Forum, Icons.Outlined.Forum, "nav_tab_chat"),
    LEXIAPY(R.string.nav_lexiapy, "LexIAPY", Icons.Filled.Balance, Icons.Outlined.Balance, "nav_tab_lexiapy"),
    VECTOR(R.string.nav_vector, "Índice", Icons.Filled.ManageSearch, Icons.Outlined.ManageSearch, "nav_tab_vector"),
    CASES(R.string.nav_cases, "Despacho", Icons.Filled.FolderShared, Icons.Outlined.FolderShared, "nav_tab_cases"),
    PORTALS(R.string.nav_sources, "Portales", Icons.Filled.MenuBook, Icons.Outlined.MenuBook, "nav_tab_portals")
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Obligatorio: App Check antes de Compose UI, ViewModels o llamadas Firebase
        configureAppCheck(this, intent)

        enableEdgeToEdge()
        val themePrefs = ThemePreferences(applicationContext)

        setContent {
            val systemDark = isSystemInDarkTheme()
            val isDarkTheme by themePrefs.observeDarkTheme(systemDark)
                .collectAsStateWithLifecycle(initialValue = systemDark)
            val scope = rememberCoroutineScope()

            LexiaPyTheme(darkTheme = isDarkTheme) {
                LexiaAppRoot(
                    isDarkTheme = isDarkTheme,
                    onToggleTheme = {
                        scope.launch {
                            themePrefs.setDarkTheme(!isDarkTheme)
                        }
                    }
                )
            }
        }
    }
}

@Composable
private fun LexiaAppRoot(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val auth = Firebase.auth
    val currentUser by auth.authStateFlow()
        .collectAsStateWithLifecycle(initialValue = auth.currentUser)

    val user = currentUser
    if (user == null) {
        AuthScreen(
            isDarkTheme = isDarkTheme,
            onToggleTheme = onToggleTheme,
            onAuthSuccess = { /* AuthStateListener actualiza currentUser automáticamente */ }
        )
    } else {
        key(user.uid) {
            LexiaAuthenticatedShell(
                currentUserId = user.uid,
                userDisplayName = user.displayName ?: user.email.orEmpty(),
                isDarkTheme = isDarkTheme,
                onToggleTheme = onToggleTheme
            )
        }
    }
}

@Composable
private fun LexiaAuthenticatedShell(
    currentUserId: String,
    userDisplayName: String,
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val extra = MaterialTheme.lexiaColors

    val viewModel: LexiaViewModel = viewModel(
        key = currentUserId,
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                LexiaViewModel(
                    firestoreRepo = LegalFirestoreRepository(db),
                    vectorRepo = LegalVectorRepository(LegalVectorDatabase.getInstance(app)),
                    aiService = LegalAiService(),
                    ttsPlayer = LegalTtsPlayer(app),
                    currentUserId = currentUserId
                )
            }
        }
    )

    val despachoViewModel: DespachoViewModel = viewModel(
        key = "despacho_$currentUserId",
        factory = viewModelFactory {
            initializer {
                val app = checkNotNull(this[APPLICATION_KEY]) {
                    "APPLICATION_KEY missing from CreationExtras"
                }
                val databaseId = app.getString(R.string.firestore_database_id)
                val db = FirebaseFirestore.getInstance(databaseId)
                DespachoViewModel(
                    firestoreRepo = LegalFirestoreRepository(db),
                    vectorRepo = LegalVectorRepository(LegalVectorDatabase.getInstance(app)),
                    aiService = LegalAiService(),
                    currentUserId = currentUserId
                )
            }
        }
    )

    val chatViewModel: ChatViewModel = viewModel(key = "structured_$currentUserId")
    val structuredUiState by chatViewModel.uiState.collectAsStateWithLifecycle()

    val paraguayanLawChatViewModel: ParaguayanLawChatViewModel = viewModel(key = "lexiapy_$currentUserId")
    val lexIapyChatState by paraguayanLawChatViewModel.uiState.collectAsStateWithLifecycle()
    val lexIapySelectedFuero by paraguayanLawChatViewModel.selectedFuero.collectAsStateWithLifecycle()

    var currentTab by rememberSaveable { mutableStateOf(LexiaTab.CHAT) }
    var isStructuredMode by rememberSaveable { mutableStateOf(false) }
    var prefilledChatPrompt by rememberSaveable { mutableStateOf<String?>(null) }

    val conversationsState by viewModel.conversationsState.collectAsStateWithLifecycle()
    val activeConversationId by viewModel.activeConversationId.collectAsStateWithLifecycle()
    val casesState by viewModel.casesState.collectAsStateWithLifecycle()
    val activeCase by viewModel.selectedCase.collectAsStateWithLifecycle()
    val citationVerificationState by viewModel.citationVerificationState.collectAsStateWithLifecycle()
    val messagesState by viewModel.messagesState.collectAsStateWithLifecycle()
    val temporaryMessages by viewModel.temporaryMessages.collectAsStateWithLifecycle()
    val isTemporaryChat by viewModel.isTemporaryChat.collectAsStateWithLifecycle()
    val selectedAnalysisOption by viewModel.selectedAnalysisOption.collectAsStateWithLifecycle()
    val selectedFuero by viewModel.selectedFuero.collectAsStateWithLifecycle()
    val pendingAttachment by viewModel.pendingAttachment.collectAsStateWithLifecycle()
    val savedCitationsState by viewModel.savedCitationsState.collectAsStateWithLifecycle()
    val customDocumentsState by viewModel.customDocumentsState.collectAsStateWithLifecycle()
    val streamingState by viewModel.streamingState.collectAsStateWithLifecycle()
    val vectorSearchState by viewModel.vectorSearchState.collectAsStateWithLifecycle()
    val ttsState by viewModel.ttsState.collectAsStateWithLifecycle()
    val statusBanner by viewModel.statusBanner.collectAsStateWithLifecycle()
    val despachoFeedback by despachoViewModel.despachoFeedback.collectAsStateWithLifecycle()

    val snackbarHostState = remember { SnackbarHostState() }
    LaunchedEffect(statusBanner) {
        val msg = statusBanner
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            viewModel.clearStatusBanner()
        }
    }
    LaunchedEffect(despachoFeedback) {
        val msg = despachoFeedback
        if (!msg.isNullOrBlank()) {
            snackbarHostState.showSnackbar(msg)
            despachoViewModel.clearFeedback()
        }
    }

    // BackHandler en pestañas secundarias para volver a la pantalla principal de Consulta
    BackHandler(enabled = currentTab != LexiaTab.CHAT) {
        currentTab = LexiaTab.CHAT
    }

    val openDrawer: () -> Unit = {
        scope.launch { drawerState.open() }
    }

    val conversations = (conversationsState as? UiState.Success)?.data.orEmpty()

    val signOutAction: () -> Unit = {
        signOutUser(
            credentialManager = credentialManager,
            scope = scope,
            onBeforeSignOut = { viewModel.stopAllAudio() }
        )
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        gesturesEnabled = true,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = extra.sidebarBg,
                drawerContentColor = extra.sidebarText,
                windowInsets = WindowInsets(0, 0, 0, 0),
                modifier = Modifier.widthIn(max = 312.dp)
            ) {
                SidebarContent(
                    currentTab = currentTab,
                    userDisplayName = userDisplayName,
                    isDarkTheme = isDarkTheme,
                    conversations = conversations,
                    activeConversationId = activeConversationId,
                    isTemporaryChat = isTemporaryChat,
                    isStructuredMode = isStructuredMode,
                    onSelectTab = { tab ->
                        currentTab = tab
                        scope.launch { drawerState.close() }
                    },
                    onToggleTheme = onToggleTheme,
                    onNewConversation = {
                        isStructuredMode = false
                        viewModel.startNewConversation()
                        currentTab = LexiaTab.CHAT
                        scope.launch { drawerState.close() }
                    },
                    onSelectConversation = { conv ->
                        isStructuredMode = false
                        viewModel.selectConversation(conv)
                        currentTab = LexiaTab.CHAT
                        scope.launch { drawerState.close() }
                    },
                    onSignOut = signOutAction,
                    showHistoryInline = true
                )
            }
        }
    ) {
        BoxWithConstraints(
            modifier = Modifier
                .fillMaxSize()
                .background(extra.ivory)
        ) {
            val isDesktop = maxWidth >= 840.dp

            val screenContent: @Composable (Modifier) -> Unit = { contentModifier ->
                Box(modifier = contentModifier) {
                    when (currentTab) {
                        LexiaTab.CHAT -> {
                            val availableCases = (casesState as? UiState.Success)?.data.orEmpty()
                            ChatScreen(
                                messagesState = messagesState,
                                temporaryMessages = temporaryMessages,
                                isTemporaryChat = isTemporaryChat,
                                streamingState = streamingState,
                                selectedAnalysisOption = selectedAnalysisOption,
                                selectedFuero = selectedFuero,
                                pendingAttachment = pendingAttachment,
                                ttsState = ttsState,
                                prefilledPrompt = prefilledChatPrompt,
                                structuredUiState = structuredUiState,
                                isStructuredMode = isStructuredMode,
                                isDarkTheme = isDarkTheme,
                                onOpenDrawer = openDrawer,
                                onToggleTemporaryChat = viewModel::toggleTemporaryChat,
                                onToggleTheme = onToggleTheme,
                                onToggleStructuredMode = { isStructuredMode = it },
                                onSendStructuredPrompt = { prompt ->
                                    chatViewModel.sendLegalQuery(prompt, selectedFuero)
                                },
                                onRetryStructured = {
                                    chatViewModel.retryLastQuery(selectedFuero)
                                },
                                onClearStructuredConversation = {
                                    chatViewModel.clearConversation()
                                },
                                onClearPrefilledPrompt = { prefilledChatPrompt = null },
                                onSelectAnalysisOption = viewModel::selectAnalysisOption,
                                onSelectFuero = viewModel::setFuero,
                                onNewConversation = viewModel::startNewConversation,
                                onAttachImage = viewModel::attachImage,
                                onAttachTextDocument = viewModel::attachTextDocument,
                                onAttachBinaryDocument = viewModel::attachBinaryDocument,
                                onClearAttachment = viewModel::clearAttachment,
                                onSendPrompt = viewModel::sendChatPrompt,
                                onToggleTts = viewModel::toggleSpeechForMessage,
                                onSaveCitation = { title, fuero, srcName, srcUrl, excerpt ->
                                    viewModel.saveCitation(title, fuero, srcName, srcUrl, excerpt)
                                },
                                availableCases = availableCases,
                                activeCase = activeCase,
                                onSelectActiveCase = viewModel::selectActiveCase,
                                citationVerificationState = citationVerificationState,
                                onVerifyCitations = viewModel::verifyMessageCitations,
                                onDismissCitationVerification = viewModel::dismissCitationVerification,
                                onReportCitationIssue = viewModel::reportCitationIssue,
                                onSaveAsDraft = viewModel::saveMessageAsDraft,
                                onCreateTaskFromChat = viewModel::createTaskFromChat
                            )
                        }

                        LexiaTab.LEXIAPY -> {
                            LexIapyChatScreen(
                                uiState = lexIapyChatState,
                                selectedFuero = lexIapySelectedFuero,
                                onSelectFuero = paraguayanLawChatViewModel::selectFuero,
                                onSendMessage = paraguayanLawChatViewModel::sendMessage,
                                onRetry = paraguayanLawChatViewModel::retryLastMessage,
                                onClearConversation = paraguayanLawChatViewModel::clearConversation,
                                onFeedback = { msg ->
                                    scope.launch { snackbarHostState.showSnackbar(msg) }
                                }
                            )
                        }

                        LexiaTab.VECTOR -> {
                            VectorSearchScreen(
                                searchState = vectorSearchState,
                                savedCitationsState = savedCitationsState,
                                customDocumentsState = customDocumentsState,
                                onSearch = viewModel::searchVectorDatabase,
                                onImportDocument = viewModel::indexCustomDocument,
                                onAskInChat = { prompt ->
                                    prefilledChatPrompt = prompt
                                    currentTab = LexiaTab.CHAT
                                },
                                onSaveCitation = { title, fuero, srcName, srcUrl, excerpt ->
                                    viewModel.saveCitation(title, fuero, srcName, srcUrl, excerpt)
                                },
                                onDeleteCitation = viewModel::deleteCitation,
                                onFeedback = { msg ->
                                    scope.launch { snackbarHostState.showSnackbar(msg) }
                                },
                                onSearchWithFilters = viewModel::searchVectorDatabase,
                                onDeleteCustomDocument = viewModel::deleteCustomDocument
                            )
                        }

                        LexiaTab.CASES -> {
                            DespachoWorkspaceScreen(
                                despachoViewModel = despachoViewModel,
                                activeCase = activeCase,
                                onSelectActiveCaseForChat = { caseId ->
                                    viewModel.selectActiveCase(caseId)
                                },
                                onImportCaseDocument = { title, fuero, rawText, caseId, confidentiality ->
                                    viewModel.indexCustomDocument(
                                        title = title,
                                        fuero = fuero,
                                        rawText = rawText,
                                        sourceType = "IMPORTADO",
                                        caseId = caseId,
                                        confidentiality = confidentiality
                                    )
                                },
                                onAskInChat = { prompt ->
                                    prefilledChatPrompt = prompt
                                    currentTab = LexiaTab.CHAT
                                }
                            )
                        }

                        LexiaTab.PORTALS -> {
                            OfficialPortalsScreen(
                                onConsultPortalInChat = { prompt ->
                                    prefilledChatPrompt = prompt
                                    currentTab = LexiaTab.CHAT
                                }
                            )
                        }
                    }
                }
            }

            if (isDesktop) {
                // Diseño escritorio/tablet fiel al HTML: <aside class="w-[288px]"> + fondo CSJ
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.TopCenter
                ) {
                    Row(
                        modifier = Modifier
                            .widthIn(max = 1500.dp)
                            .fillMaxSize()
                    ) {
                        Box(
                            modifier = Modifier
                                .width(288.dp)
                                .fillMaxHeight()
                                .background(extra.sidebarBg)
                        ) {
                            SidebarContent(
                                currentTab = currentTab,
                                userDisplayName = userDisplayName,
                                isDarkTheme = isDarkTheme,
                                conversations = conversations,
                                activeConversationId = activeConversationId,
                                isTemporaryChat = isTemporaryChat,
                                isStructuredMode = isStructuredMode,
                                onSelectTab = { currentTab = it },
                                onToggleTheme = onToggleTheme,
                                onNewConversation = {
                                    isStructuredMode = false
                                    viewModel.startNewConversation()
                                    currentTab = LexiaTab.CHAT
                                },
                                onSelectConversation = { conv ->
                                    isStructuredMode = false
                                    viewModel.selectConversation(conv)
                                    currentTab = LexiaTab.CHAT
                                },
                                onSignOut = signOutAction,
                                showHistoryInline = false,
                                onOpenHistoryDrawer = openDrawer
                            )
                        }

                        CsjBackdropContainer(
                            isDarkTheme = isDarkTheme,
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight()
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .statusBarsPadding()
                                    .navigationBarsPadding()
                            ) {
                                screenContent(Modifier.fillMaxSize())
                                SnackbarHost(
                                    hostState = snackbarHostState,
                                    modifier = Modifier
                                        .align(Alignment.TopCenter)
                                        .padding(16.dp)
                                )
                            }
                        }
                    }
                }
            } else {
                // Diseño móvil fiel al HTML: <header> compacto + fondo CSJ + <nav> inferior fijo
                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    containerColor = Color.Transparent,
                    contentWindowInsets = WindowInsets(0, 0, 0, 0),
                    snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                    topBar = {
                        MobileTopHeader(
                            isDarkTheme = isDarkTheme,
                            onOpenDrawer = openDrawer,
                            onToggleTheme = onToggleTheme
                        )
                    },
                    bottomBar = {
                        MobileBottomNavBar(
                            currentTab = currentTab,
                            onSelectTab = { currentTab = it }
                        )
                    }
                ) { innerPadding ->
                    CsjBackdropContainer(
                        isDarkTheme = isDarkTheme,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        screenContent(
                            Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                                .consumeWindowInsets(innerPadding)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun SidebarContent(
    currentTab: LexiaTab,
    userDisplayName: String,
    isDarkTheme: Boolean,
    conversations: List<ConversationRecord>,
    activeConversationId: String?,
    isTemporaryChat: Boolean,
    isStructuredMode: Boolean,
    onSelectTab: (LexiaTab) -> Unit,
    onToggleTheme: () -> Unit,
    onNewConversation: () -> Unit,
    onSelectConversation: (ConversationRecord) -> Unit,
    onSignOut: () -> Unit,
    showHistoryInline: Boolean,
    onOpenHistoryDrawer: (() -> Unit)? = null
) {
    val extra = MaterialTheme.lexiaColors

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding()
            .navigationBarsPadding()
    ) {
        // Bloque de marca fiel al HTML (monograma L + LexIAPY + PARAGUAY · DERECHO)
        Column(
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 24.dp, bottom = 18.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                LexiaMonogramBadge(size = 44.dp, cornerRadius = 10.dp, fontSize = 22.sp)
                Column {
                    Text(
                        text = "LexIAPY",
                        style = TextStyle(
                            fontFamily = LibreBaskervilleFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 26.sp,
                            lineHeight = 26.sp
                        ),
                        color = Color.White
                    )
                    Text(
                        text = "PARAGUAY · DERECHO",
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            letterSpacing = 1.8.sp
                        ),
                        color = extra.sidebarMuted,
                        modifier = Modifier.padding(top = 3.dp)
                    )
                }
            }

            Text(
                text = "Chat jurídico con citas y control de fuentes",
                style = TextStyle(
                    fontFamily = SourceSans3FontFamily,
                    fontSize = 14.sp,
                    lineHeight = 21.sp
                ),
                color = extra.sidebarDim,
                modifier = Modifier.padding(top = 16.dp)
            )
        }

        // Navegación principal
        Column(modifier = Modifier.padding(horizontal = 12.dp)) {
            LexiaTab.entries.forEach { tab ->
                val selected = currentTab == tab
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 4.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(if (selected) extra.chipActiveBg else Color.Transparent)
                        .clickable(role = Role.Tab) { onSelectTab(tab) }
                        .padding(horizontal = 12.dp, vertical = 12.dp)
                        .testTag(tab.testTag),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                        contentDescription = null,
                        tint = if (selected) extra.chipActiveText else extra.sidebarText,
                        modifier = Modifier.size(19.dp)
                    )
                    Text(
                        text = tab.shortLabel,
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 15.sp
                        ),
                        color = if (selected) extra.chipActiveText else extra.sidebarText,
                        modifier = Modifier.weight(1f)
                    )
                    if (selected) {
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(CircleShape)
                                .background(extra.bronze)
                        )
                    }
                }
            }

            // Botón de modo oscuro/claro en el sidebar (idéntico al HTML Ui("sidebar"))
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .background(extra.sidebarToggleBg)
                    .border(1.dp, extra.sidebarToggleBorder, RoundedCornerShape(12.dp))
                    .clickable(role = Role.Button, onClick = onToggleTheme)
                    .padding(horizontal = 12.dp, vertical = 12.dp)
                    .testTag("theme_toggle_button"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = if (isDarkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                    contentDescription = null,
                    tint = extra.sidebarToggleText,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = if (isDarkTheme) "Modo claro" else "Modo oscuro",
                    style = TextStyle(
                        fontFamily = SourceSans3FontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 15.sp
                    ),
                    color = extra.sidebarToggleText
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Acción Nueva consulta
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(12.dp))
                    .clickable(role = Role.Button, onClick = onNewConversation)
                    .padding(horizontal = 12.dp, vertical = 10.dp)
                    .testTag("new_conversation_chip"),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Icon(
                    imageVector = Icons.Outlined.AddComment,
                    contentDescription = null,
                    tint = extra.bronzeSoft,
                    modifier = Modifier.size(18.dp)
                )
                Text(
                    text = stringResource(R.string.chat_new_thread),
                    style = TextStyle(
                        fontFamily = SourceSans3FontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp
                    ),
                    color = extra.sidebarText
                )
            }

            if (!showHistoryInline && onOpenHistoryDrawer != null) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(role = Role.Button, onClick = onOpenHistoryDrawer)
                        .padding(horizontal = 12.dp, vertical = 10.dp)
                        .testTag("desktop_history_button"),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.History,
                        contentDescription = null,
                        tint = extra.sidebarMuted,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = "Historial (${conversations.size})",
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        ),
                        color = extra.sidebarText
                    )
                }
            }
        }

        if (showHistoryInline && conversations.isNotEmpty()) {
            HorizontalDivider(
                color = extra.sidebarCardBorder,
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
            )
            Text(
                text = "CONSULTAS RECIENTES",
                style = TextStyle(
                    fontFamily = SourceSans3FontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 11.sp,
                    letterSpacing = 1.2.sp
                ),
                color = extra.sidebarSubtle,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
            )
            LazyColumn(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp)
            ) {
                items(conversations, key = { it.id }) { conv ->
                    val isSelected = !isTemporaryChat &&
                        !isStructuredMode &&
                        currentTab == LexiaTab.CHAT &&
                        conv.id == activeConversationId
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 2.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .background(if (isSelected) extra.sidebarCardBg else Color.Transparent)
                            .clickable { onSelectConversation(conv) }
                            .padding(horizontal = 12.dp, vertical = 9.dp)
                            .testTag("conversation_chip_${conv.id}"),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.History,
                            contentDescription = null,
                            tint = if (isSelected) extra.bronzeSoft else extra.sidebarMuted,
                            modifier = Modifier.size(16.dp)
                        )
                        Text(
                            text = conv.title,
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isSelected) Color.White else extra.sidebarText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        } else {
            Spacer(modifier = Modifier.weight(1f))
        }

        // Tarjeta inferior "Orientación académica." + usuario / cerrar sesión
        Column(
            modifier = Modifier.padding(start = 18.dp, end = 18.dp, bottom = 18.dp, top = 8.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Surface(
                color = extra.sidebarCardBg,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, extra.sidebarCardBorder),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(14.dp)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.VerifiedUser,
                            contentDescription = null,
                            tint = extra.bronzeSoft,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Orientación académica.",
                            style = TextStyle(
                                fontFamily = SourceSans3FontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            ),
                            color = extra.bronzeSoft
                        )
                    }
                    Text(
                        text = "No es patrocinio. Verificá siempre la fuente original antes de usar una cita.",
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontSize = 12.5.sp,
                            lineHeight = 18.sp
                        ),
                        color = extra.sidebarMuted,
                        modifier = Modifier.padding(top = 6.dp)
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "Corpus controlado · Fuentes oficiales",
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontSize = 11.sp
                        ),
                        color = extra.sidebarSubtle,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    if (userDisplayName.isNotBlank()) {
                        Text(
                            text = userDisplayName,
                            style = TextStyle(
                                fontFamily = SourceSans3FontFamily,
                                fontWeight = FontWeight.SemiBold,
                                fontSize = 12.sp
                            ),
                            color = extra.sidebarDim,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                IconButton(
                    onClick = onSignOut,
                    modifier = Modifier.testTag("sign_out_button")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Outlined.Logout,
                        contentDescription = stringResource(R.string.sign_out),
                        tint = extra.sidebarText,
                        modifier = Modifier.size(19.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun MobileTopHeader(
    isDarkTheme: Boolean,
    onOpenDrawer: () -> Unit,
    onToggleTheme: () -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(extra.paper)
            .statusBarsPadding()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 8.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            IconButton(
                onClick = onOpenDrawer,
                modifier = Modifier
                    .size(44.dp)
                    .testTag("chat_hamburger_button")
            ) {
                Icon(
                    imageVector = Icons.Rounded.Menu,
                    contentDescription = stringResource(R.string.chat_menu_open),
                    tint = extra.text
                )
            }

            LexiaMonogramBadge(size = 40.dp, cornerRadius = 8.dp, fontSize = 19.sp)

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "LexIAPY",
                    style = TextStyle(
                        fontFamily = LibreBaskervilleFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 19.sp,
                        lineHeight = 20.sp
                    ),
                    color = extra.text
                )
                Text(
                    text = "Chat jurídico con citas y control de fuentes",
                    style = TextStyle(
                        fontFamily = SourceSans3FontFamily,
                        fontSize = 11.sp
                    ),
                    color = extra.muted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }

            ThemeTogglePill(
                isDarkTheme = isDarkTheme,
                onToggle = onToggleTheme,
                modifier = Modifier.testTag("secondary_theme_toggle_button")
            )
        }
        HorizontalDivider(color = extra.line, thickness = 1.dp)
    }
}

@Composable
private fun MobileBottomNavBar(
    currentTab: LexiaTab,
    onSelectTab: (LexiaTab) -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(extra.paper)
            .navigationBarsPadding()
    ) {
        HorizontalDivider(color = extra.line, thickness = 1.dp)
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp, vertical = 4.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            LexiaTab.entries.forEach { tab ->
                val selected = currentTab == tab
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .heightIn(min = 52.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .clickable(role = Role.Tab) { onSelectTab(tab) }
                        .padding(vertical = 6.dp)
                        .testTag(tab.testTag),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(3.dp)
                ) {
                    Icon(
                        imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                        contentDescription = null,
                        tint = if (selected) extra.bronze else extra.muted,
                        modifier = Modifier.size(19.dp)
                    )
                    Text(
                        text = tab.shortLabel,
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        ),
                        color = if (selected) extra.bronze else extra.muted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Box(
                        modifier = Modifier
                            .width(24.dp)
                            .height(4.dp)
                            .clip(CircleShape)
                            .background(if (selected) extra.bronze else Color.Transparent)
                    )
                }
            }
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/data/ai/LegalAiService.kt`

```kotlin
package com.example.data.ai

import android.graphics.Bitmap
import android.util.Log
import com.example.data.catalog.LegalTemplateSpec
import com.example.data.local.VectorSearchMatch
import com.example.data.remote.LegalCaseRecord
import com.example.data.remote.LegalQueryMode
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Content
import com.google.firebase.ai.type.InlineDataPart
import com.google.firebase.ai.type.PublicPreviewAPI
import com.google.firebase.ai.type.ResponseModality
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.SpeechConfig
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.Tool
import com.google.firebase.ai.type.Voice
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout
import org.json.JSONArray
import org.json.JSONObject

data class AiStreamChunk(
    val accumulatedText: String,
    val thinkingText: String = "",
    val groundingSources: List<String> = emptyList(),
    val isFinal: Boolean = false
)

data class GeneratedAudioPayload(
    val bytes: ByteArray,
    val mimeType: String
)

data class ContractRiskClause(
    val clauseName: String,
    val severity: String, // CRITICO, ALTO, MEDIO, BAJO
    val legalFinding: String,
    val paraguayReference: String,
    val suggestedRedline: String
)

data class ContractReviewReport(
    val executiveSummary: String,
    val overallRiskLevel: String,
    val missingClauses: List<String>,
    val riskyClauses: List<ContractRiskClause>,
    val recommendations: List<String>
)

data class DocumentComparisonReport(
    val summary: String,
    val legalImpact: String,
    val addedPoints: List<String>,
    val removedPoints: List<String>,
    val modifiedPoints: List<String>,
    val actionChecklist: List<String>
)

data class GeneratedDraftPayload(
    val title: String,
    val content: String,
    val sourcesSummary: String,
    val humanReviewChecklist: List<String>
)

data class HearingPrepReport(
    val strategySummary: String,
    val keyArguments: List<String>,
    val strategicQuestions: List<String>,
    val anticipatedObjections: List<String>,
    val evidenceChecklist: List<String>
)

data class CaseExtractionReport(
    val parties: List<String>,
    val keyDatesAndDeadlines: List<String>,
    val monetaryAmountsAndObligations: List<String>,
    val factsSummary: String,
    val suggestedFuero: String,
    val proceduralRisks: List<String>
)

data class ClientLeadTriage(
    val urgency: String, // URGENTE, NORMAL, CONSULTIVA
    val lawyerSummary: String,
    val followUpQuestions: List<String>,
    val informativeGuidance: String
)

@OptIn(PublicPreviewAPI::class)
class LegalAiService {

    companion object {
        private const val TAG = "LegalAiService"
        private const val STREAM_TIMEOUT_MS = 60_000L
        private const val FAST_TIMEOUT_MS = 35_000L

        const val MODEL_SEARCH_GROUNDING = "gemini-4-hydrogen"
        const val MODEL_HIGH_THINKING = "gemini-4-carbon"
        const val MODEL_FAST_QUERY = "gemini-3.1-flash-lite"
        const val MODEL_TTS = "gemini-3.8-flash-tts"

        private val ACADEMIC_SYSTEM_PROMPT = """
            Eres LexIAPY Chat, un copiloto jurídico especializado exclusivamente en el derecho positivo, jurisprudencia y práctica forense de la República del Paraguay.
            Reglas obligatorias de rigor jurídico:
            1. Responde siempre en castellano claro, técnico, sobrio y estructurado (Base normativa -> Análisis jurídico y vigencia -> Citas y fuentes verificables).
            2. Prioriza como fuentes oficiales de verificación: Biblioteca y Archivo del Congreso Nacional (bacn.gov.py/leyes-paraguayas), Poder Judicial (pj.gov.py), Corte Suprema de Justicia (csj.gov.py/portal, csj.gov.py/gestion/, csj.gov.py/jurisprudencia/, csj.gov.py/legislacion/, apps.csj.gov.py).
            3. Cuando recibas fragmentos del Índice Vectorial Local, documentos del usuario o Memoria del Expediente activo, cítalos explícitamente indicando el cuerpo legal, el número de artículo y su estado de vigencia cuando conste.
            4. Nunca inventes números de leyes, artículos, expedientes ni acuerdos y sentencias. Si un dato normativo requiere verificación adicional o no consta con certeza en el contexto ni en la búsqueda, decláralo con honestidad profesional.
            5. Todo análisis o borrador requiere revisión y aprobación de un abogado matriculado antes de su presentación o firma. No garantices resultados procesales.
        """.trimIndent()
    }

    private val searchGroundedModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_SEARCH_GROUNDING,
            tools = listOf(Tool.googleSearch()),
            systemInstruction = content { text(ACADEMIC_SYSTEM_PROMPT) }
        )
    }

    private val highThinkingModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_HIGH_THINKING,
            generationConfig = generationConfig {
                thinkingConfig = thinkingConfig {
                    thinkingLevel = ThinkingLevel.HIGH
                }
            },
            systemInstruction = content { text(ACADEMIC_SYSTEM_PROMPT) }
        )
    }

    private val fastQueryModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_FAST_QUERY,
            generationConfig = generationConfig {
                temperature = 0.2f
            }
        )
    }

    private val ttsModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_TTS,
            generationConfig = generationConfig {
                responseModalities = listOf(ResponseModality.AUDIO)
                speechConfig = SpeechConfig(voice = Voice("KORE"))
            }
        )
    }

    private val contractSchema = Schema.obj(
        properties = mapOf(
            "executiveSummary" to Schema.string("Resumen ejecutivo del contrato y balance de riesgos"),
            "overallRiskLevel" to Schema.string("Nivel global: CRITICO, ALTO, MEDIO o BAJO"),
            "missingClauses" to Schema.array(Schema.string(), "Cláusulas omitidas recomendadas bajo derecho paraguayo"),
            "riskyClauses" to Schema.array(
                Schema.obj(
                    properties = mapOf(
                        "clauseName" to Schema.string(),
                        "severity" to Schema.string("CRITICO, ALTO, MEDIO o BAJO"),
                        "legalFinding" to Schema.string(),
                        "paraguayReference" to Schema.string(),
                        "suggestedRedline" to Schema.string()
                    )
                )
            ),
            "recommendations" to Schema.array(Schema.string())
        )
    )

    private val comparisonSchema = Schema.obj(
        properties = mapOf(
            "summary" to Schema.string(),
            "legalImpact" to Schema.string(),
            "addedPoints" to Schema.array(Schema.string()),
            "removedPoints" to Schema.array(Schema.string()),
            "modifiedPoints" to Schema.array(Schema.string()),
            "actionChecklist" to Schema.array(Schema.string())
        )
    )

    private val draftSchema = Schema.obj(
        properties = mapOf(
            "title" to Schema.string(),
            "content" to Schema.string("Texto completo del escrito o contrato listo para revisión profesional"),
            "sourcesSummary" to Schema.string("Normativa paraguaya citada"),
            "humanReviewChecklist" to Schema.array(Schema.string())
        )
    )

    private val hearingSchema = Schema.obj(
        properties = mapOf(
            "strategySummary" to Schema.string(),
            "keyArguments" to Schema.array(Schema.string()),
            "strategicQuestions" to Schema.array(Schema.string()),
            "anticipatedObjections" to Schema.array(Schema.string()),
            "evidenceChecklist" to Schema.array(Schema.string())
        )
    )

    private val extractionSchema = Schema.obj(
        properties = mapOf(
            "parties" to Schema.array(Schema.string()),
            "keyDatesAndDeadlines" to Schema.array(Schema.string()),
            "monetaryAmountsAndObligations" to Schema.array(Schema.string()),
            "factsSummary" to Schema.string(),
            "suggestedFuero" to Schema.string(),
            "proceduralRisks" to Schema.array(Schema.string())
        )
    )

    private val leadTriageSchema = Schema.obj(
        properties = mapOf(
            "urgency" to Schema.string("URGENTE, NORMAL o CONSULTIVA"),
            "lawyerSummary" to Schema.string(),
            "followUpQuestions" to Schema.array(Schema.string()),
            "informativeGuidance" to Schema.string("Orientación preliminar no vinculante sin prometer resultado")
        )
    )

    private fun structuredJsonModel(schema: Schema) = Firebase.ai.generativeModel(
        modelName = MODEL_SEARCH_GROUNDING,
        generationConfig = generationConfig {
            temperature = 0.2f
            responseMimeType = "application/json"
            responseSchema = schema
        },
        systemInstruction = content { text(ACADEMIC_SYSTEM_PROMPT) }
    )

    suspend fun expandLegalSearchQuery(rawQuery: String): String {
        if (rawQuery.isBlank()) return ""
        return try {
            withTimeout(FAST_TIMEOUT_MS) {
                val prompt = """
                    Expande brevemente en una sola línea (máximo 15 palabras, sin explicaciones) los sinónimos jurídicos y números de códigos paraguayos relevantes para buscar: "$rawQuery"
                """.trimIndent()
                fastQueryModel.generateContent(prompt).text.orEmpty().trim()
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.w(TAG, "Query expansion skipped: ${e.message}")
            ""
        }
    }

    fun streamLegalAnswer(
        userPrompt: String,
        fuero: String,
        mode: LegalQueryMode,
        vectorContext: List<VectorSearchMatch>,
        conversationHistory: List<Pair<String, String>>,
        analysisInstruction: String = "",
        activeCase: LegalCaseRecord? = null,
        attachmentName: String? = null,
        attachmentText: String? = null,
        attachmentImage: Bitmap? = null,
        attachmentBinaryBytes: ByteArray? = null,
        attachmentBinaryMimeType: String? = null
    ): Flow<AiStreamChunk> = flow {
        val activeModel = when (mode) {
            LegalQueryMode.SEARCH_GROUNDING -> searchGroundedModel
            LegalQueryMode.HIGH_THINKING -> highThinkingModel
        }

        val caseMemoryBlock = activeCase?.let { c ->
            buildString {
                appendLine("=== MEMORIA DEL EXPEDIENTE ACTIVO (${c.confidentiality}) ===")
                appendLine("Carátula: ${c.caratula}")
                appendLine("Cliente: ${c.clientName} | Contraparte: ${c.counterparty.ifBlank { "No consignada" }}")
                if (c.court.isNotBlank() || c.caseNumber.isNotBlank()) {
                    appendLine("Juzgado/Tribunal: ${c.court} | N°: ${c.caseNumber}")
                }
                appendLine("Fuero: ${c.fuero} | Estado: ${c.status}")
                if (c.factsSummary.isNotBlank()) appendLine("Hechos clave: ${c.factsSummary}")
                if (c.claims.isNotBlank()) appendLine("Pretensiones: ${c.claims}")
                if (c.defenses.isNotBlank()) appendLine("Defensas/Excepciones: ${c.defenses}")
                if (c.evidenceNotes.isNotBlank()) appendLine("Pruebas inventariadas: ${c.evidenceNotes}")
                appendLine()
            }
        }.orEmpty()

        val contextBlock = if (vectorContext.isNotEmpty()) {
            buildString {
                appendLine("=== FRAGMENTOS RECUPERADOS DEL ÍNDICE VECTORIAL ===")
                vectorContext.take(5).forEachIndexed { index, match ->
                    val ch = match.chunk
                    appendLine("[${index + 1}] ${ch.documentTitle} | ${ch.articleRef} | Vigencia: ${ch.vigenciaStatus} | Fuente: ${ch.sourceName} (${ch.sourceUrl})")
                    if (ch.relatedNorms.isNotBlank()) {
                        appendLine("Concordancias/Reformas: ${ch.relatedNorms}")
                    }
                    appendLine(ch.content)
                    appendLine()
                }
            }
        } else {
            ""
        }

        val historyContents: List<Content> = conversationHistory
            .takeLast(8)
            .map { (role, msgText) ->
                val mappedRole = if (role == "USER") "user" else "model"
                content(mappedRole) { text(msgText) }
            }

        val enrichedPrompt = buildString {
            appendLine("Fuero / Materia seleccionada: $fuero")
            if (analysisInstruction.isNotBlank()) {
                appendLine("Enfoque de análisis solicitado: $analysisInstruction")
            }
            if (caseMemoryBlock.isNotBlank()) {
                appendLine(caseMemoryBlock)
            }
            if (contextBlock.isNotBlank()) {
                appendLine(contextBlock)
            }
            if (!attachmentName.isNullOrBlank()) {
                appendLine("=== DOCUMENTO / ARCHIVO ADJUNTO: $attachmentName ===")
                if (!attachmentText.isNullOrBlank()) {
                    appendLine(attachmentText.take(16_000))
                }
                appendLine()
            }
            appendLine("Consulta jurídica del usuario:")
            appendLine(userPrompt)
            if (mode == LegalQueryMode.SEARCH_GROUNDING) {
                appendLine("\nVerifica normativa vigente y jurisprudencia paraguaya en bacn.gov.py, pj.gov.py y csj.gov.py cuando corresponda.")
            }
        }

        val userTurnContent = content("user") {
            text(enrichedPrompt)
            if (attachmentImage != null) {
                image(attachmentImage)
            }
            if (attachmentBinaryBytes != null && !attachmentBinaryMimeType.isNullOrBlank()) {
                inlineData(attachmentBinaryBytes, attachmentBinaryMimeType)
            }
        }

        val accumulated = StringBuilder()
        val thinkingAccumulated = StringBuilder()
        val collectedSources = linkedSetOf<String>()

        vectorContext.take(4).forEach { match ->
            collectedSources.add("${match.chunk.documentTitle} · ${match.chunk.articleRef}")
        }
        if (activeCase != null) {
            collectedSources.add("Expediente: ${activeCase.caratula}")
        }
        if (!attachmentName.isNullOrBlank()) {
            collectedSources.add("Adjunto: $attachmentName")
        }

        val chat = activeModel.startChat(history = historyContents)

        withTimeout(STREAM_TIMEOUT_MS) {
            chat.sendMessageStream(userTurnContent).collect { chunk ->
                val chunkText = chunk.text.orEmpty()
                if (chunkText.isNotEmpty()) {
                    accumulated.append(chunkText)
                }

                chunk.candidates.firstOrNull()?.content?.parts?.forEach { part ->
                    try {
                        val isThoughtMethod = part::class.java.methods.firstOrNull { it.name == "isThought" || it.name == "getThought" }
                        val isThought = (isThoughtMethod?.invoke(part) as? Boolean) == true
                        if (isThought) {
                            val textMethod = part::class.java.methods.firstOrNull { it.name == "getText" }
                            val t = textMethod?.invoke(part) as? String
                            if (!t.isNullOrBlank()) thinkingAccumulated.append(t)
                        }
                    } catch (_: Exception) {
                    }
                }

                chunk.candidates.firstOrNull()?.groundingMetadata?.groundingChunks?.forEach { gChunk ->
                    gChunk.web?.let { web ->
                        val label = listOfNotNull(
                            web.title?.takeIf { it.isNotBlank() },
                            web.uri?.takeIf { it.isNotBlank() }
                        ).joinToString(" — ")
                        if (label.isNotBlank()) collectedSources.add(label)
                    }
                }

                emit(
                    AiStreamChunk(
                        accumulatedText = accumulated.toString(),
                        thinkingText = thinkingAccumulated.toString(),
                        groundingSources = collectedSources.toList(),
                        isFinal = false
                    )
                )
            }
        }

        if (accumulated.isBlank()) {
            throw IllegalStateException("El modelo devolvió una respuesta vacía.")
        }

        emit(
            AiStreamChunk(
                accumulatedText = accumulated.toString(),
                thinkingText = thinkingAccumulated.toString(),
                groundingSources = collectedSources.toList(),
                isFinal = true
            )
        )
    }

    suspend fun analyzeContractRisks(
        contractText: String,
        fuero: String,
        activeCase: LegalCaseRecord? = null
    ): ContractReviewReport = withTimeout(STREAM_TIMEOUT_MS) {
        val model = structuredJsonModel(contractSchema)
        val prompt = buildString {
            appendLine("Realiza una revisión contractual exhaustiva bajo el Código Civil Paraguayo (Ley N° 1183/85), Ley de Defensa del Consumidor N° 1334/98 y normativa aplicable al fuero $fuero.")
            if (activeCase != null) {
                appendLine("Contexto del expediente: ${activeCase.caratula} (Cliente: ${activeCase.clientName}, Pretensiones: ${activeCase.claims})")
            }
            appendLine("Clasifica cada cláusula riesgosa con severidad CRITICO, ALTO, MEDIO o BAJO, señala omisiones y propón redacción alternativa.")
            appendLine("\n=== TEXTO DEL CONTRATO ===\n${contractText.take(18_000)}")
        }
        val rawJson = model.generateContent(prompt).text
            ?: throw IllegalStateException("Respuesta vacía del revisor contractual.")
        val json = JSONObject(rawJson)
        val clausesArr = json.optJSONArray("riskyClauses") ?: JSONArray()
        val clauses = (0 until clausesArr.length()).mapNotNull { i ->
            clausesArr.optJSONObject(i)?.let { obj ->
                ContractRiskClause(
                    clauseName = obj.optString("clauseName", "Cláusula observada"),
                    severity = obj.optString("severity", "MEDIO").uppercase(),
                    legalFinding = obj.optString("legalFinding", ""),
                    paraguayReference = obj.optString("paraguayReference", ""),
                    suggestedRedline = obj.optString("suggestedRedline", "")
                )
            }
        }
        ContractReviewReport(
            executiveSummary = json.optString("executiveSummary", ""),
            overallRiskLevel = json.optString("overallRiskLevel", "MEDIO").uppercase(),
            missingClauses = json.optStringList("missingClauses"),
            riskyClauses = clauses,
            recommendations = json.optStringList("recommendations")
        )
    }

    suspend fun compareLegalDocuments(
        versionATitle: String,
        versionAText: String,
        versionBTitle: String,
        versionBText: String,
        fuero: String
    ): DocumentComparisonReport = withTimeout(STREAM_TIMEOUT_MS) {
        val model = structuredJsonModel(comparisonSchema)
        val prompt = buildString {
            appendLine("Compara jurídicamente estas dos versiones contractuales o escritos procesales en el ordenamiento paraguayo ($fuero).")
            appendLine("=== VERSIÓN A ($versionATitle) ===\n${versionAText.take(10_000)}")
            appendLine("=== VERSIÓN B ($versionBTitle) ===\n${versionBText.take(10_000)}")
        }
        val rawJson = model.generateContent(prompt).text
            ?: throw IllegalStateException("Respuesta vacía del comparador.")
        val json = JSONObject(rawJson)
        DocumentComparisonReport(
            summary = json.optString("summary", ""),
            legalImpact = json.optString("legalImpact", ""),
            addedPoints = json.optStringList("addedPoints"),
            removedPoints = json.optStringList("removedPoints"),
            modifiedPoints = json.optStringList("modifiedPoints"),
            actionChecklist = json.optStringList("actionChecklist")
        )
    }

    suspend fun generateLegalDraft(
        template: LegalTemplateSpec,
        factsAndInstructions: String,
        fuero: String,
        activeCase: LegalCaseRecord? = null,
        vectorContext: List<VectorSearchMatch> = emptyList()
    ): GeneratedDraftPayload = withTimeout(STREAM_TIMEOUT_MS) {
        val model = structuredJsonModel(draftSchema)
        val prompt = buildString {
            appendLine("Redacta un borrador jurídico completo en castellano jurídico paraguayo siguiendo esta plantilla oficial:")
            appendLine("Plantilla: ${template.title} | Fuero: $fuero")
            appendLine("Referencias base: ${template.normativeRefs}")
            appendLine("Estructura base:\n${template.skeleton}")
            if (activeCase != null) {
                appendLine("\nDatos del Expediente activo:")
                appendLine("Carátula: ${activeCase.caratula} | Juzgado: ${activeCase.court} | N°: ${activeCase.caseNumber}")
                appendLine("Cliente: ${activeCase.clientName} | Contraparte: ${activeCase.counterparty}")
                appendLine("Hechos: ${activeCase.factsSummary}")
                appendLine("Pretensiones: ${activeCase.claims}")
                appendLine("Pruebas: ${activeCase.evidenceNotes}")
            }
            if (vectorContext.isNotEmpty()) {
                appendLine("\nFragmentos RAG relevantes:")
                vectorContext.take(3).forEach { m ->
                    appendLine("- ${m.chunk.documentTitle} ${m.chunk.articleRef}: ${m.chunk.content.take(300)}")
                }
            }
            appendLine("\nInstrucciones y hechos específicos del usuario:\n${factsAndInstructions.take(8000)}")
            appendLine("\nIncluye espacios entre corchetes [DATO A VERIFICAR] para datos no provistos y una lista de verificación para aprobación humana.")
        }
        val rawJson = model.generateContent(prompt).text
            ?: throw IllegalStateException("Respuesta vacía del generador de borradores.")
        val json = JSONObject(rawJson)
        GeneratedDraftPayload(
            title = json.optString("title", template.title),
            content = json.optString("content", ""),
            sourcesSummary = json.optString("sourcesSummary", template.normativeRefs),
            humanReviewChecklist = json.optStringList("humanReviewChecklist")
        )
    }

    suspend fun prepareHearingBrief(
        hearingTopic: String,
        fuero: String,
        activeCase: LegalCaseRecord? = null,
        vectorContext: List<VectorSearchMatch> = emptyList()
    ): HearingPrepReport = withTimeout(STREAM_TIMEOUT_MS) {
        val model = structuredJsonModel(hearingSchema)
        val prompt = buildString {
            appendLine("Prepara un guion estratégico completo para audiencia judicial/conciliatoria en Paraguay ($fuero).")
            if (activeCase != null) {
                appendLine("Expediente: ${activeCase.caratula} | Cliente: ${activeCase.clientName} | Contraparte: ${activeCase.counterparty}")
                appendLine("Hechos: ${activeCase.factsSummary} | Pretensiones: ${activeCase.claims} | Defensas: ${activeCase.defenses}")
                appendLine("Pruebas: ${activeCase.evidenceNotes}")
            }
            if (vectorContext.isNotEmpty()) {
                appendLine("Soporte normativo local:")
                vectorContext.take(3).forEach { appendLine("- ${it.chunk.documentTitle} ${it.chunk.articleRef}") }
            }
            appendLine("Objetivo de la audiencia / situación:\n${hearingTopic.take(6000)}")
        }
        val rawJson = model.generateContent(prompt).text
            ?: throw IllegalStateException("Respuesta vacía de preparación de audiencias.")
        val json = JSONObject(rawJson)
        HearingPrepReport(
            strategySummary = json.optString("strategySummary", ""),
            keyArguments = json.optStringList("keyArguments"),
            strategicQuestions = json.optStringList("strategicQuestions"),
            anticipatedObjections = json.optStringList("anticipatedObjections"),
            evidenceChecklist = json.optStringList("evidenceChecklist")
        )
    }

    suspend fun extractCaseFactsFromText(
        documentTitle: String,
        rawText: String,
        fuero: String
    ): CaseExtractionReport = withTimeout(STREAM_TIMEOUT_MS) {
        val model = structuredJsonModel(extractionSchema)
        val prompt = """
            Extrae entidades jurídicas estructuradas de este documento paraguayo ($fuero) titulado "$documentTitle":
            partes intervinientes, fechas y plazos procesales/contractuales, montos y obligaciones, resumen de hechos, fuero sugerido y riesgos detectados.

            === DOCUMENTO ===
            ${rawText.take(18_000)}
        """.trimIndent()
        val rawJson = model.generateContent(prompt).text
            ?: throw IllegalStateException("No se pudieron extraer entidades.")
        val json = JSONObject(rawJson)
        CaseExtractionReport(
            parties = json.optStringList("parties"),
            keyDatesAndDeadlines = json.optStringList("keyDatesAndDeadlines"),
            monetaryAmountsAndObligations = json.optStringList("monetaryAmountsAndObligations"),
            factsSummary = json.optString("factsSummary", ""),
            suggestedFuero = json.optString("suggestedFuero", fuero),
            proceduralRisks = json.optStringList("proceduralRisks")
        )
    }

    suspend fun classifyClientLead(
        clientName: String,
        legalArea: String,
        description: String
    ): ClientLeadTriage = withTimeout(FAST_TIMEOUT_MS) {
        val model = structuredJsonModel(leadTriageSchema)
        val prompt = """
            Realiza un triaje preliminar de admisión de cliente en Paraguay para el área "$legalArea".
            Consultante: $clientName
            Relato inicial: ${description.take(5000)}
            Regla ética: clasifica urgencia (URGENTE, NORMAL, CONSULTIVA), elabora resumen estructurado para el abogado, lista preguntas de entrevista inicial y redacta una orientación informativa preliminar SIN emitir dictamen definitivo ni prometer resultados judiciales.
        """.trimIndent()
        val rawJson = model.generateContent(prompt).text
            ?: throw IllegalStateException("No se pudo clasificar la consulta inicial.")
        val json = JSONObject(rawJson)
        ClientLeadTriage(
            urgency = json.optString("urgency", "NORMAL").uppercase(),
            lawyerSummary = json.optString("lawyerSummary", ""),
            followUpQuestions = json.optStringList("followUpQuestions"),
            informativeGuidance = json.optString("informativeGuidance", "")
        )
    }

    suspend fun findAnalogousCases(
        caseSummary: String,
        fuero: String,
        vectorContext: List<VectorSearchMatch>
    ): String = withTimeout(STREAM_TIMEOUT_MS) {
        val prompt = buildString {
            appendLine("Identifica líneas jurisprudenciales análogas de la Corte Suprema de Justicia del Paraguay y precedentes normativos relevantes para el fuero $fuero.")
            appendLine("Caso de análisis:\n${caseSummary.take(4000)}")
            if (vectorContext.isNotEmpty()) {
                appendLine("\nContexto del índice controlado:")
                vectorContext.take(4).forEach {
                    appendLine("- ${it.chunk.documentTitle} (${it.chunk.articleRef}): ${it.chunk.content.take(280)}")
                }
            }
            appendLine("\nContrasta siempre la fuente oficial en https://www.csj.gov.py/jurisprudencia/ y evita inventar números de Acuerdos y Sentencias si no constan en la búsqueda.")
        }
        searchGroundedModel.generateContent(prompt).text.orEmpty().trim()
            .ifEmpty { "No se obtuvieron criterios análogos. Verificá directamente en https://www.csj.gov.py/jurisprudencia/." }
    }

    suspend fun synthesizeSpeech(text: String): GeneratedAudioPayload {
        val clipped = text.trim().take(1800)
        require(clipped.isNotEmpty()) { "No hay texto para sintetizar." }
        return withTimeout(STREAM_TIMEOUT_MS) {
            val response = ttsModel.generateContent(
                "Lee en voz alta con tono jurídico académico, claro y pausado en español paraguayo el siguiente texto:\n\n$clipped"
            )
            val audioPart = response.candidates.firstOrNull()?.content?.parts
                ?.filterIsInstance<InlineDataPart>()
                ?.firstOrNull { it.mimeType.contains("audio", ignoreCase = true) }
                ?: throw IllegalStateException("El modelo TTS no devolvió audio compatible.")
            GeneratedAudioPayload(
                bytes = audioPart.inlineData,
                mimeType = audioPart.mimeType
            )
        }
    }

    private fun JSONObject.optStringList(key: String): List<String> {
        val arr = optJSONArray(key) ?: return emptyList()
        return (0 until arr.length()).mapNotNull { i ->
            arr.optString(i).takeIf { it.isNotBlank() }
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/data/ai/LegalTtsPlayer.kt`

```kotlin
package com.example.data.ai

import android.content.Context
import android.media.AudioAttributes
import android.media.AudioFormat
import android.media.AudioTrack
import android.media.MediaPlayer
import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import java.io.File

class LegalTtsPlayer(private val context: Context) {

    private var audioTrack: AudioTrack? = null
    private var mediaPlayer: MediaPlayer? = null

    suspend fun play(payload: GeneratedAudioPayload, onFinished: () -> Unit) {
        stop()
        withContext(Dispatchers.IO) {
            val mime = payload.mimeType.lowercase()
            if (mime.contains("pcm") || mime.contains("l16") || mime.contains("raw")) {
                playPcm(payload.bytes, parseSampleRate(mime), onFinished)
            } else {
                playEncodedFile(payload.bytes, mime, onFinished)
            }
        }
    }

    private fun parseSampleRate(mime: String): Int {
        val match = Regex("rate=(\\d+)").find(mime)
        return match?.groupValues?.getOrNull(1)?.toIntOrNull() ?: 24000
    }

    private fun playPcm(bytes: ByteArray, sampleRate: Int, onFinished: () -> Unit) {
        val minBuf = AudioTrack.getMinBufferSize(
            sampleRate,
            AudioFormat.CHANNEL_OUT_MONO,
            AudioFormat.ENCODING_PCM_16BIT
        ).coerceAtLeast(bytes.size.coerceAtMost(65536)).coerceAtLeast(4096)

        val track = AudioTrack.Builder()
            .setAudioAttributes(
                AudioAttributes.Builder()
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                    .build()
            )
            .setAudioFormat(
                AudioFormat.Builder()
                    .setEncoding(AudioFormat.ENCODING_PCM_16BIT)
                    .setSampleRate(sampleRate)
                    .setChannelMask(AudioFormat.CHANNEL_OUT_MONO)
                    .build()
            )
            .setBufferSizeInBytes(minBuf)
            .setTransferMode(AudioTrack.MODE_STREAM)
            .build()

        audioTrack = track
        try {
            track.play()
            var offset = 0
            while (offset < bytes.size && audioTrack != null) {
                val chunk = minOf(8192, bytes.size - offset)
                val written = track.write(bytes, offset, chunk)
                if (written <= 0) break
                offset += written
            }
        } catch (e: Exception) {
            Log.e("LegalTtsPlayer", "AudioTrack playback error", e)
        } finally {
            stop()
            onFinished()
        }
    }

    private fun playEncodedFile(bytes: ByteArray, mime: String, onFinished: () -> Unit) {
        val ext = when {
            mime.contains("wav") -> "wav"
            mime.contains("ogg") -> "ogg"
            mime.contains("aac") -> "aac"
            else -> "mp3"
        }
        val tempFile = File.createTempFile("lexiapy_tts_", ".$ext", context.cacheDir)
        try {
            tempFile.writeBytes(bytes)
            val player = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .setContentType(AudioAttributes.CONTENT_TYPE_SPEECH)
                        .build()
                )
                setDataSource(tempFile.absolutePath)
                setOnCompletionListener {
                    tempFile.delete()
                    stop()
                    onFinished()
                }
                setOnErrorListener { _, _, _ ->
                    tempFile.delete()
                    stop()
                    onFinished()
                    true
                }
                prepare()
                start()
            }
            mediaPlayer = player
        } catch (e: Exception) {
            Log.e("LegalTtsPlayer", "MediaPlayer failed, trying PCM fallback", e)
            tempFile.delete()
            playPcm(bytes, 24000, onFinished)
        }
    }

    fun stop() {
        try {
            audioTrack?.let {
                if (it.playState == AudioTrack.PLAYSTATE_PLAYING) {
                    it.stop()
                }
                it.release()
            }
        } catch (_: Exception) {
        } finally {
            audioTrack = null
        }

        try {
            mediaPlayer?.let {
                if (it.isPlaying) it.stop()
                it.release()
            }
        } catch (_: Exception) {
        } finally {
            mediaPlayer = null
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/data/catalog/ParaguayLegalCatalog.kt`

```kotlin
package com.example.data.catalog

data class OfficialLegalPortal(
    val id: String,
    val title: String,
    val institution: String,
    val category: String,
    val url: String,
    val description: String
)

data class LegalTemplateSpec(
    val key: String,
    val title: String,
    val fuero: String,
    val category: String,
    val summary: String,
    val requiredFactsHint: String,
    val normativeRefs: String,
    val skeleton: String
)

enum class DeadlineDayType(val label: String) {
    HABILES("Días hábiles judiciales"),
    CORRIDOS("Días corridos")
}

data class DeadlineRuleSpec(
    val key: String,
    val title: String,
    val fuero: String,
    val codeRef: String,
    val days: Int,
    val dayType: DeadlineDayType,
    val notes: String
)

object ParaguayLegalCatalog {

    val fueros = listOf(
        "Todos",
        "Constitucional",
        "Civil y Comercial",
        "Penal",
        "Laboral",
        "Niñez y Adolescencia",
        "Administrativo"
    )

    val vigenciaOptions = listOf(
        "Todas",
        "VIGENTE",
        "MODIFICADA",
        "REGLAMENTADA",
        "DEROGADA",
        "REQUIERE_VERIFICACION"
    )

    val sourceCategories = listOf(
        "Todas",
        "BACN",
        "CSJ",
        "Poder Judicial",
        "Propios"
    )

    val officialDomains = listOf(
        "bacn.gov.py",
        "pj.gov.py",
        "csj.gov.py",
        "apps.csj.gov.py"
    )

    val officialPortals = listOf(
        OfficialLegalPortal(
            id = "bacn",
            title = "BACN — Leyes Paraguayas",
            institution = "Biblioteca y Archivo del Congreso Nacional",
            category = "Legislación",
            url = "https://www.bacn.gov.py/leyes-paraguayas",
            description = "Repositorio oficial de leyes vigentes, Constitución Nacional y códigos de la República del Paraguay."
        ),
        OfficialLegalPortal(
            id = "pj_home",
            title = "Portal del Poder Judicial",
            institution = "Poder Judicial del Paraguay",
            category = "Institucional",
            url = "https://www.pj.gov.py/",
            description = "Portal central de noticias judiciales, circunscripciones, acordadas y servicios al ciudadano."
        ),
        OfficialLegalPortal(
            id = "csj_portal",
            title = "CSJ — Portal Ciudadano y Profesional",
            institution = "Corte Suprema de Justicia",
            category = "Gestión",
            url = "https://www.csj.gov.py/portal",
            description = "Acceso unificado a trámites en línea, consultas de causas y sistemas de la Corte Suprema."
        ),
        OfficialLegalPortal(
            id = "csj_gestion",
            title = "CSJ — Gestión Jurisdiccional",
            institution = "Corte Suprema de Justicia",
            category = "Gestión",
            url = "https://www.csj.gov.py/gestion/",
            description = "Herramientas de seguimiento de expedientes, estadísticas y gestión administrativa judicial."
        ),
        OfficialLegalPortal(
            id = "csj_jurisprudencia",
            title = "CSJ — Jurisprudencia",
            institution = "Corte Suprema de Justicia",
            category = "Jurisprudencia",
            url = "https://www.csj.gov.py/jurisprudencia/",
            description = "Buscador oficial de Acuerdos y Sentencias de las Salas Constitucional, Civil y Penal."
        ),
        OfficialLegalPortal(
            id = "csj_legislacion",
            title = "CSJ — Legislación y Acordadas",
            institution = "Corte Suprema de Justicia",
            category = "Legislación",
            url = "https://www.csj.gov.py/legislacion/",
            description = "Digesto normativo de acordadas reglamentarias, resoluciones y legislación compilada por la CSJ."
        ),
        OfficialLegalPortal(
            id = "csj_login",
            title = "Expediente Judicial Electrónico",
            institution = "Aplicaciones CSJ",
            category = "Trámites",
            url = "https://apps.csj.gov.py/login",
            description = "Acceso autenticado para abogados y auxiliares de justicia al sistema de trámites electrónicos."
        ),
        OfficialLegalPortal(
            id = "csj_ingresos",
            title = "Ingresos Judiciales CSJ",
            institution = "Aplicaciones CSJ",
            category = "Trámites",
            url = "https://apps.csj.gov.py/ingresos-judiciales",
            description = "Liquidación y pago de tasas judiciales, antecedentes y aranceles del Poder Judicial."
        )
    )

    val legalTemplates: List<LegalTemplateSpec> = listOf(
        LegalTemplateSpec(
            key = "demanda_civil",
            title = "Demanda Civil Ordinaria / Ejecutiva",
            fuero = "Civil y Comercial",
            category = "Escritos Judiciales",
            summary = "Escrito inicial conforme al Art. 215 del Código Procesal Civil del Paraguay.",
            requiredFactsHint = "Actor, demandado, domicilio real y procesal, objeto/monto, hechos cronológicos, pruebas documentales y petitorio.",
            normativeRefs = "Arts. 215, 219 CPC (Ley N° 1337/88); Código Civil (Ley N° 1183/85).",
            skeleton = "OBJETO: PROMOVER DEMANDA ORDINARIA DE [OBJETO].\n\nSEÑOR JUEZ DE PRIMERA INSTANCIA EN LO CIVIL Y COMERCIAL:\n\n[NOMBRE DEL PROFESIONAL], abogado de la matrícula N° [...], en representación de [CLIENTE]...\n\nI. OBJETO\nII. HECHOS\nIII. DERECHO (Arts. 215 CPC y concordantes)\nIV. PRUEBAS\nV. PETITORIO"
        ),
        LegalTemplateSpec(
            key = "contestacion_demanda",
            title = "Contestación de Demanda y Excepciones",
            fuero = "Civil y Comercial",
            category = "Escritos Judiciales",
            summary = "Replica hechos, opone defensas y acompaña instrumental dentro del plazo de 18 días (Art. 235 CPC).",
            requiredFactsHint = "Carátula, juzgado, fecha de notificación, negativa categórica de hechos, excepciones, versión de hechos y pruebas.",
            normativeRefs = "Arts. 222, 224, 235 CPC (Ley N° 1337/88).",
            skeleton = "OBJETO: CONTESTAR DEMANDA Y OPONER DEFENSAS.\n\nSEÑOR JUEZ:\n\nI. PERSONERÍA Y DOMICILIO\nII. NEGATIVA GENERAL Y ESPECÍFICA\nIII. RELATO DEFENSIVO DE LOS HECHOS\nIV. DERECHO Y JURISPRUDENCIA CSJ\nV. OFRECIMIENTO DE PRUEBAS\nVI. PETITORIO"
        ),
        LegalTemplateSpec(
            key = "recurso_reposicion",
            title = "Recurso de Reposición (con Apelación en Subsidio)",
            fuero = "Civil y Comercial",
            category = "Recursos",
            summary = "Impugna providencia o auto interlocutorio que causa gravamen dentro de 3 días (Arts. 390–394 CPC).",
            requiredFactsHint = "Resolución impugnada, fecha de notificación, agravio concreto y solución jurídica pretendida.",
            normativeRefs = "Arts. 390, 391, 392, 394 CPC (Ley N° 1337/88).",
            skeleton = "OBJETO: INTERPONER RECURSO DE REPOSICIÓN Y APELACIÓN EN SUBSIDIO.\n\nSEÑOR JUEZ:\n\nI. TEMPORANEIDAD\nII. RESOLUCIÓN IMPUGNADA\nIII. FUNDAMENTACIÓN DEL AGRAVIO\nIV. PETITORIO"
        ),
        LegalTemplateSpec(
            key = "recurso_apelacion",
            title = "Recurso de Apelación y Expresión de Agravios",
            fuero = "Civil y Comercial",
            category = "Recursos",
            summary = "Fundamentación ante Tribunal de Apelaciones señalando errores in judicando o in procedendo.",
            requiredFactsHint = "Sentencia Definitiva o A.I. apelado, puntos agraviantes, prueba mal valorada y norma infringida.",
            normativeRefs = "Arts. 395, 396, 419, 420 CPC (Ley N° 1337/88).",
            skeleton = "OBJETO: EXPRESAR AGRAVIOS.\n\nEXCMA. CÁMARA DE APELACIONES:\n\nI. SÍNTESIS DE LA RESOLUCIÓN RECURRIDA\nII. PRIMER AGRAVIO\nIII. SEGUNDO AGRAVIO\nIV. PETITORIO (Revocatoria / Nulidad)"
        ),
        LegalTemplateSpec(
            key = "accion_amparo",
            title = "Acción de Amparo Constitucional",
            fuero = "Constitucional",
            category = "Garantías Constitucionales",
            summary = "Garantía sumaria y urgente frente a acto u omisión manifiestamente ilegítimo (Art. 134 CN).",
            requiredFactsHint = "Derecho constitucional lesionado, autoridad o particular demandado, urgencia e inexistencia de vía ordinaria idónea.",
            normativeRefs = "Art. 134 Constitución Nacional (1992); Arts. 565–588 CPC.",
            skeleton = "OBJETO: PROMOVER ACCIÓN DE AMPARO CONSTITUCIONAL.\n\nSEÑOR JUEZ:\n\nI. LEGITIMACIÓN Y COMPETENCIA\nII. ACTO U OMISIÓN MANIFIESTAMENTE ILEGÍTIMO\nIII. GRAVEDAD, INMINENCIA Y URGENCIA\nIV. DERECHO CONSTITUCIONAL VULNERADO (Art. 134 CN)\nV. MEDIDA DE URGENCIA Y PETITORIO"
        ),
        LegalTemplateSpec(
            key = "accion_inconstitucionalidad",
            title = "Acción de Inconstitucionalidad ante la CSJ",
            fuero = "Constitucional",
            category = "Garantías Constitucionales",
            summary = "Impugnación ante la Sala Constitucional de la CSJ contra normas o resoluciones (Art. 132 CN).",
            requiredFactsHint = "Ley/resolución impugnada, fecha de notificación, artículos constitucionales violados y arbitrariedad concreta.",
            normativeRefs = "Arts. 132, 260 Constitución Nacional; Arts. 550–564 CPC; Ley N° 609/95.",
            skeleton = "OBJETO: PROMOVER ACCIÓN DE INCONSTITUCIONALIDAD.\n\nEXCMA. CORTE SUPREMA DE JUSTICIA (SALA CONSTITUCIONAL):\n\nI. REQUISITOS FORMALES Y PLAZO\nII. ANTECEDENTES DEL CASO\nIII. NORMAS CONSTITUCIONALES CONCULCADAS\nIV. DOCTRINA DE LA ARBITRARIEDAD Y JURISPRUDENCIA CSJ\nV. PETITORIO"
        ),
        LegalTemplateSpec(
            key = "contrato_locacion",
            title = "Contrato de Locación / Arrendamiento Urbano",
            fuero = "Civil y Comercial",
            category = "Contratos",
            summary = "Contrato privado con cláusulas de plazo, canon en Gs., garantía, mejoras, rescisión y jurisdicción.",
            requiredFactsHint = "Locador, locatario, datos registrales del inmueble, plazo, canon mensual, reajuste y codeudor/depósito.",
            normativeRefs = "Arts. 803–844 Código Civil Paraguayo (Ley N° 1183/85).",
            skeleton = "CONTRATO DE LOCACIÓN DE INMUEBLE URBANO\n\nPRIMERA: PARTES Y OBJETO\nSEGUNDA: DESTINO Y PLAZO\nTERCERA: CANON Y MORA\nCUARTA: CONSERVACIÓN Y MEJORAS\nQUINTA: GARANTÍA Y RESCISIÓN\nSEXTA: DOMICILIO Y JURISDICCIÓN (Asunción/Circunscripción)"
        ),
        LegalTemplateSpec(
            key = "contrato_servicios",
            title = "Contrato de Prestación de Servicios Profesionales",
            fuero = "Civil y Comercial",
            category = "Contratos",
            summary = "Locación de servicios con delimitación de entregables, confidencialidad y exclusión de vínculo laboral.",
            requiredFactsHint = "Comitente, prestador, RUC, alcance del servicio, honorarios, propiedad intelectual y confidencialidad.",
            normativeRefs = "Arts. 845–851 Código Civil Paraguayo; Ley N° 6822/21 (Firma Electrónica si aplica).",
            skeleton = "CONTRATO DE PRESTACIÓN DE SERVICIOS\n\nPRIMERA: ANTECEDENTES Y OBJETO\nSEGUNDA: ALCANCE DE ENTREGABLES Y PLAZOS\nTERCERA: HONORARIOS Y FACTURACIÓN\nCUARTA: CONFIDENCIALIDAD Y PROPIEDAD INTELECTUAL\nQUINTA: NATURALEZA CIVIL Y TERMINACIÓN"
        ),
        LegalTemplateSpec(
            key = "intimacion_telegrama",
            title = "Intimación Prejudicial / Telegrama Colacionado",
            fuero = "Civil y Comercial",
            category = "Prejudicial",
            summary = "Constitución en mora fehaciente con plazo perentorio bajo apercibimiento de acciones judiciales.",
            requiredFactsHint = "Destinatario, domicilio, obligación incumplida, monto o prestación exigida y plazo otorgado (ej. 48 o 72 hs).",
            normativeRefs = "Arts. 424, 725 Código Civil Paraguayo.",
            skeleton = "INTIMACIÓN FEHACIENTE DE PAGO / CUMPLIMIENTO\n\nPor la presente intimo a usted en el plazo perentorio e improrrogable de [PLAZO] a [...], bajo apercibimiento de iniciar las acciones judiciales pertinentes con imposición de costas."
        ),
        LegalTemplateSpec(
            key = "liquidacion_laboral",
            title = "Reclamo / Liquidación de Haberes Laborales",
            fuero = "Laboral",
            category = "Laboral",
            summary = "Detalle de preaviso, indemnización por despido injustificado, aguinaldo proporcional y vacaciones.",
            requiredFactsHint = "Fecha de ingreso, fecha de salida, salario promedio últimos 6 meses, causal invocada e IPS.",
            normativeRefs = "Arts. 87, 91, 92, 218, 243 Código del Trabajo (Ley N° 213/93 y Ley N° 496/95); Art. 634 CPT.",
            skeleton = "CARTA / DEMANDA DE RECLAMO LABORAL Y LIQUIDACIÓN\n\nI. DATOS DE LA RELACIÓN LABORAL\nII. DESPIDO INJUSTIFICADO\nIII. DETALLE DE RUBROS RECLAMADOS (Preaviso, Indemnización, Vacaciones, Aguinaldo)\nIV. INTIMACIÓN / PETITORIO ANTE JUZGADO LABORAL"
        )
    )

    val deadlineRules: List<DeadlineRuleSpec> = listOf(
        DeadlineRuleSpec(
            key = "cpc_reposicion",
            title = "Recurso de Reposición (CPC)",
            fuero = "Civil y Comercial",
            codeRef = "Art. 391 CPC (Ley N° 1337/88)",
            days = 3,
            dayType = DeadlineDayType.HABILES,
            notes = "Se interpone dentro de los 3 días siguientes a la notificación de la providencia o auto."
        ),
        DeadlineRuleSpec(
            key = "cpc_apelacion_sentencia",
            title = "Apelación de Sentencia o A.I. (CPC)",
            fuero = "Civil y Comercial",
            codeRef = "Art. 396 CPC (Ley N° 1337/88)",
            days = 5,
            dayType = DeadlineDayType.HABILES,
            notes = "Plazo de 5 días para sentencias definitivas y 3 días para autos interlocutorios en juicio sumario."
        ),
        DeadlineRuleSpec(
            key = "cpc_excepciones_previas",
            title = "Excepciones Previas / Ejecutivas (CPC)",
            fuero = "Civil y Comercial",
            codeRef = "Arts. 223 y 460 CPC (Ley N° 1337/88)",
            days = 5,
            dayType = DeadlineDayType.HABILES,
            notes = "5 días en juicio ejecutivo (Art. 460 CPC). En ordinario, dentro del plazo para contestar (9/18 días)."
        ),
        DeadlineRuleSpec(
            key = "cpc_traslado_simple",
            title = "Traslado General / Vistas (CPC)",
            fuero = "Civil y Comercial",
            codeRef = "Art. 146 CPC (Ley N° 1337/88)",
            days = 5,
            dayType = DeadlineDayType.HABILES,
            notes = "Plazo general de 5 días hábiles cuando la ley o el juez no fijen uno distinto."
        ),
        DeadlineRuleSpec(
            key = "cpc_contestacion_ordinaria",
            title = "Contestación de Demanda Ordinaria (CPC)",
            fuero = "Civil y Comercial",
            codeRef = "Art. 222 CPC (Ley N° 1337/88)",
            days = 18,
            dayType = DeadlineDayType.HABILES,
            notes = "18 días hábiles desde la notificación del traslado (ampliable por distancia según Art. 149 CPC)."
        ),
        DeadlineRuleSpec(
            key = "cpc_expresion_agravios",
            title = "Expresión de Agravios Ordinario (CPC)",
            fuero = "Civil y Comercial",
            codeRef = "Art. 419 CPC (Ley N° 1337/88)",
            days = 18,
            dayType = DeadlineDayType.HABILES,
            notes = "18 días hábiles en recurso concedido libremente contra Sentencia Definitiva."
        ),
        DeadlineRuleSpec(
            key = "csj_inconstitucionalidad",
            title = "Acción de Inconstitucionalidad contra Resolución",
            fuero = "Constitucional",
            codeRef = "Art. 557 CPC (Ley N° 1337/88)",
            days = 9,
            dayType = DeadlineDayType.HABILES,
            notes = "9 días hábiles desde la notificación de la resolución judicial impugnada ante la Sala Constitucional CSJ."
        ),
        DeadlineRuleSpec(
            key = "cpt_contestacion_laboral",
            title = "Contestación de Demanda Laboral (CPT)",
            fuero = "Laboral",
            codeRef = "Art. 114 Código Procesal del Trabajo (Ley N° 742/61)",
            days = 6,
            dayType = DeadlineDayType.HABILES,
            notes = "6 días hábiles judiciales para contestar demanda y reconvenir en el fuero laboral."
        ),
        DeadlineRuleSpec(
            key = "cpp_apelacion_general",
            title = "Apelación General Penal (CPP)",
            fuero = "Penal",
            codeRef = "Art. 462 Código Procesal Penal (Ley N° 1286/98)",
            days = 5,
            dayType = DeadlineDayType.HABILES,
            notes = "5 días desde la notificación del auto interlocutorio en el proceso penal (10 días para sentencia definitiva, Art. 468)."
        ),
        DeadlineRuleSpec(
            key = "cpp_apelacion_sentencia",
            title = "Apelación Especial de Sentencia Penal (CPP)",
            fuero = "Penal",
            codeRef = "Art. 468 Código Procesal Penal (Ley N° 1286/98)",
            days = 10,
            dayType = DeadlineDayType.HABILES,
            notes = "10 días desde la notificación de la sentencia definitiva fundada."
        ),
        DeadlineRuleSpec(
            key = "cna_apelacion",
            title = "Apelación en Niñez y Adolescencia (CNA)",
            fuero = "Niñez y Adolescencia",
            codeRef = "Art. 179 Código de la Niñez y Adolescencia (Ley N° 1680/01)",
            days = 3,
            dayType = DeadlineDayType.HABILES,
            notes = "Plazo abreviado de 3 días en tutela especial de niñez y adolescencia."
        ),
        DeadlineRuleSpec(
            key = "contencioso_adm",
            title = "Demanda Contencioso-Administrativa",
            fuero = "Administrativo",
            codeRef = "Art. 4 Ley N° 1462/35 (y mod. Ley N° 4046/10)",
            days = 18,
            dayType = DeadlineDayType.HABILES,
            notes = "18 días hábiles desde la notificación de la resolución administrativa definitiva que agota la vía."
        )
    )
}
```

## Archivo: `app/src/main/java/com/example/data/domain/CitationVerificationService.kt`

```kotlin
package com.example.data.domain

import com.example.data.catalog.ParaguayLegalCatalog
import com.example.data.local.LegalChunkEntity
import com.example.data.remote.ClientLeadRecord
import com.example.data.remote.LegalCaseRecord
import java.text.Normalizer

enum class CitationVerificationStatus(val label: String) {
    VERIFICADA_CORPUS("Verificada en Corpus"),
    RESPALDO_WEB_OFICIAL("Respaldo Web Oficial"),
    NORMA_CON_REFORMA("Vigente con Reforma / Atención"),
    REQUIERE_VERIFICACION("Requiere Verificación Manual")
}

data class VerifiedCitationItem(
    val detectedReference: String,
    val status: CitationVerificationStatus,
    val matchedDocumentTitle: String,
    val matchedArticle: String,
    val vigenciaStatus: String,
    val officialUrl: String,
    val excerpt: String,
    val diagnosticNote: String
)

data class DiffSegment(
    val changeType: String, // ADDED, REMOVED, UNCHANGED
    val lineText: String
)

data class ConflictCheckResult(
    val hasConflict: Boolean,
    val warnings: List<String>
)

object CitationVerificationService {

    private val articleRegex = Regex(
        """Art(?:ículo|\.)?\s*\d+[°º]?(?:\s+(?:de\s+la|del)\s+(?:Constituci[oó]n(?:\s+Nacional)?|C[oó]digo\s+(?:Civil(?:\s+Paraguayo)?|Penal(?:\s+Paraguayo)?|Procesal\s+Civil|Procesal\s+Penal|del\s+Trabajo|de\s+la\s+Ni[ñn]ez(?:\s+y\s+la\s+Adolescencia)?|Electoral|Aduanero|Sanitario|de\s+Organizaci[oó]n\s+Judicial)|Ley\s*(?:N[°º]?\s*)?\d{2,5}/\d{2,4}|CPC|CPP|CPT|CC|CP|CT|CN|CNA))?""",
        RegexOption.IGNORE_CASE
    )
    private val lawRegex = Regex(
        """Ley\s*(?:N[°º]?\s*)?\d{2,5}/\d{2,4}""",
        RegexOption.IGNORE_CASE
    )
    private val acordadaRegex = Regex(
        """Acordada\s*(?:N[°º]?\s*)?\d{2,5}""",
        RegexOption.IGNORE_CASE
    )
    private val urlRegex = Regex("""https?://[^\s)\]>]+""")

    fun verifyCitations(
        responseText: String,
        groundingSources: List<String>,
        corpusChunks: List<LegalChunkEntity>
    ): List<VerifiedCitationItem> {
        val candidates = linkedSetOf<String>()

        lawRegex.findAll(responseText).forEach { candidates.add(it.value.trim()) }
        articleRegex.findAll(responseText).forEach { candidates.add(it.value.trim()) }
        acordadaRegex.findAll(responseText).forEach { candidates.add(it.value.trim()) }
        groundingSources.forEach { src ->
            if (src.isNotBlank()) candidates.add(src.trim())
        }

        if (candidates.isEmpty()) {
            return listOf(
                VerifiedCitationItem(
                    detectedReference = "Texto sin cita normativa explícita",
                    status = CitationVerificationStatus.REQUIERE_VERIFICACION,
                    matchedDocumentTitle = "Sin coincidencia directa",
                    matchedArticle = "-",
                    vigenciaStatus = "REQUIERE_VERIFICACION",
                    officialUrl = "https://www.bacn.gov.py/leyes-paraguayas",
                    excerpt = "No se detectaron artículos ni leyes numeradas en esta respuesta. Contrastá manualmente en BACN o CSJ.",
                    diagnosticNote = "Cautela académica: validá norma aplicable antes de usar en escritos."
                )
            )
        }

        return candidates.take(12).map { ref ->
            val normRef = normalize(ref)
            val extractedNum = Regex("""\d{1,5}(?:/\d{2,4})?""").find(normRef)?.value

            val bestChunk = corpusChunks.maxByOrNull { chunk ->
                val chunkSearch = normalize("${chunk.documentTitle} ${chunk.articleRef} ${chunk.normNumber} ${chunk.content}")
                var score = 0
                if (normRef.isNotBlank() && chunkSearch.contains(normRef)) score += 10
                if (extractedNum != null && chunkSearch.contains(extractedNum)) score += 6
                val words = normRef.split(" ").filter { it.length >= 4 }
                score += words.count { chunkSearch.contains(it) } * 2
                score
            }?.takeIf { chunk ->
                val chunkSearch = normalize("${chunk.documentTitle} ${chunk.articleRef} ${chunk.normNumber}")
                (extractedNum != null && chunkSearch.contains(extractedNum)) ||
                    (normRef.length >= 6 && chunkSearch.contains(normRef))
            }

            val detectedUrl = urlRegex.find(ref)?.value

            val isOfficialDomain = (detectedUrl ?: bestChunk?.sourceUrl.orEmpty()).let { url ->
                ParaguayLegalCatalog.officialDomains.any { dom -> url.contains(dom, ignoreCase = true) }
            }

            when {
                bestChunk != null && bestChunk.vigenciaStatus in listOf("MODIFICADA", "DEROGADA") -> {
                    VerifiedCitationItem(
                        detectedReference = ref,
                        status = CitationVerificationStatus.NORMA_CON_REFORMA,
                        matchedDocumentTitle = bestChunk.documentTitle,
                        matchedArticle = bestChunk.articleRef,
                        vigenciaStatus = bestChunk.vigenciaStatus,
                        officialUrl = bestChunk.sourceUrl,
                        excerpt = bestChunk.content.take(320),
                        diagnosticNote = "Atención de vigencia (${bestChunk.vigenciaStatus}): ${bestChunk.relatedNorms.ifBlank { "Revisar reformas en BACN" }}."
                    )
                }

                bestChunk != null -> {
                    VerifiedCitationItem(
                        detectedReference = ref,
                        status = CitationVerificationStatus.VERIFICADA_CORPUS,
                        matchedDocumentTitle = bestChunk.documentTitle,
                        matchedArticle = bestChunk.articleRef,
                        vigenciaStatus = bestChunk.vigenciaStatus,
                        officialUrl = bestChunk.sourceUrl,
                        excerpt = bestChunk.content.take(320),
                        diagnosticNote = "Coincidencia exacta con fragmento controlado (${bestChunk.sourceName})."
                    )
                }

                isOfficialDomain && detectedUrl != null -> {
                    VerifiedCitationItem(
                        detectedReference = ref,
                        status = CitationVerificationStatus.RESPALDO_WEB_OFICIAL,
                        matchedDocumentTitle = ref.substringBefore(" — "),
                        matchedArticle = "Fuente web oficial paraguaya",
                        vigenciaStatus = "VIGENTE",
                        officialUrl = detectedUrl,
                        excerpt = "Referenciada mediante búsqueda en dominio oficial del Paraguay ($detectedUrl).",
                        diagnosticNote = "Abrir enlace oficial para confirmar texto literal completo."
                    )
                }

                else -> {
                    VerifiedCitationItem(
                        detectedReference = ref,
                        status = CitationVerificationStatus.REQUIERE_VERIFICACION,
                        matchedDocumentTitle = "No localizada en índice local",
                        matchedArticle = ref,
                        vigenciaStatus = "REQUIERE_VERIFICACION",
                        officialUrl = "https://www.csj.gov.py/legislacion/",
                        excerpt = "Esta referencia no coincide literalmente con el corpus local ni con URL oficial adjunta.",
                        diagnosticNote = "Verificar en BACN o CSJ Legislación antes de presentar ante juzgado."
                    )
                }
            }
        }
    }

    fun computeTextDiffSummary(versionA: String, versionB: String): List<DiffSegment> {
        val linesA = versionA.lines().map { it.trim() }.filter { it.isNotEmpty() }
        val linesB = versionB.lines().map { it.trim() }.filter { it.isNotEmpty() }
        val setA = linesA.toSet()
        val setB = linesB.toSet()
        val result = mutableListOf<DiffSegment>()

        linesA.forEach { line ->
            if (line !in setB) {
                result.add(DiffSegment("REMOVED", line))
            }
        }
        linesB.forEach { line ->
            if (line in setA) {
                result.add(DiffSegment("UNCHANGED", line))
            } else {
                result.add(DiffSegment("ADDED", line))
            }
        }
        return result.take(80)
    }

    fun detectConflictOfInterest(
        proposedClient: String,
        proposedCounterparty: String,
        existingCases: List<LegalCaseRecord>,
        existingLeads: List<ClientLeadRecord>,
        ignoreCaseId: String? = null
    ): ConflictCheckResult {
        val normClient = normalize(proposedClient)
        val normCounter = normalize(proposedCounterparty)
        if (normClient.length < 3 && normCounter.length < 3) {
            return ConflictCheckResult(false, emptyList())
        }

        val warnings = mutableListOf<String>()
        existingCases.filter { it.id != ignoreCaseId && it.status != "ARCHIVADO" }.forEach { c ->
            val existingClient = normalize(c.clientName)
            val existingCounter = normalize(c.counterparty)
            if (normCounter.length >= 3 && existingClient.contains(normCounter)) {
                warnings.add("Posible conflicto: la contraparte propuesta ('$proposedCounterparty') figura como cliente activo en '${c.caratula}'.")
            }
            if (normClient.length >= 3 && existingCounter.length >= 3 && existingCounter.contains(normClient)) {
                warnings.add("Posible conflicto: el cliente propuesto ('$proposedClient') figura como contraparte en '${c.caratula}'.")
            }
        }

        existingLeads.filter { it.status != "DESCARTADO" }.forEach { l ->
            val leadName = normalize(l.clientName)
            if (normCounter.length >= 3 && leadName.contains(normCounter)) {
                warnings.add("Alerta en captación: '$proposedCounterparty' ya realizó una consulta previa (${l.legalArea}).")
            }
        }

        return ConflictCheckResult(
            hasConflict = warnings.isNotEmpty(),
            warnings = warnings.distinct()
        )
    }

    private fun normalize(raw: String): String {
        val decomposed = Normalizer.normalize(raw.lowercase(), Normalizer.Form.NFD)
        return decomposed.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "").trim()
    }
}
```

## Archivo: `app/src/main/java/com/example/data/domain/ParaguayDeadlineCalculator.kt`

```kotlin
package com.example.data.domain

import com.example.data.catalog.DeadlineDayType
import com.example.data.catalog.DeadlineRuleSpec
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.TimeZone

data class DeadlineCalculationResult(
    val ruleTitle: String,
    val codeRef: String,
    val baseDateEpochMs: Long,
    val dueDateEpochMs: Long,
    val formattedBaseDate: String,
    val formattedDueDate: String,
    val daysRequested: Int,
    val dayType: DeadlineDayType,
    val skippedHolidaysAndWeekends: List<String>,
    val remainingCalendarDays: Int,
    val urgency: String
)

object ParaguayDeadlineCalculator {

    private val paraguayTz: TimeZone = TimeZone.getTimeZone("America/Asuncion")

    // Feriados nacionales fijos del Paraguay (Mes 0-indexed en java.util.Calendar)
    private val fixedHolidays: Map<Pair<Int, Int>, String> = mapOf(
        (Calendar.JANUARY to 1) to "Año Nuevo",
        (Calendar.MARCH to 1) to "Día de los Héroes",
        (Calendar.MAY to 1) to "Día del Trabajo",
        (Calendar.MAY to 14) to "Independencia Nacional (14 de Mayo)",
        (Calendar.MAY to 15) to "Independencia Nacional (15 de Mayo)",
        (Calendar.JUNE to 12) to "Paz del Chaco",
        (Calendar.AUGUST to 15) to "Fundación de Asunción",
        (Calendar.SEPTEMBER to 29) to "Victoria de Boquerón",
        (Calendar.DECEMBER to 8) to "Virgen de Caacupé",
        (Calendar.DECEMBER to 25) to "Navidad"
    )

    // Feria judicial enero en Paraguay (Art. acordada CSJ — referencial cuando coincide)
    private fun easterSunday(year: Int): Calendar {
        val a = year % 19
        val b = year / 100
        val c = year % 100
        val d = b / 4
        val e = b % 4
        val f = (b + 8) / 25
        val g = (b - f + 1) / 3
        val h = (19 * a + b - d - g + 15) % 30
        val i = c / 4
        val k = c % 4
        val l = (32 + 2 * e + 2 * i - h - k) % 7
        val m = (a + 11 * h + 22 * l) / 451
        val month = (h + l - 7 * m + 114) / 31 // 3=March, 4=April
        val day = ((h + l - 7 * m + 114) % 31) + 1
        return Calendar.getInstance(paraguayTz).apply {
            clear()
            set(year, month - 1, day, 12, 0, 0)
        }
    }

    fun getParaguayHolidayName(cal: Calendar): String? {
        val month = cal.get(Calendar.MONTH)
        val day = cal.get(Calendar.DAY_OF_MONTH)
        fixedHolidays[month to day]?.let { return it }

        val year = cal.get(Calendar.YEAR)
        val easter = easterSunday(year)
        val maundyThursday = (easter.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -3) }
        val goodFriday = (easter.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, -2) }

        return when {
            isSameDate(cal, maundyThursday) -> "Jueves Santo"
            isSameDate(cal, goodFriday) -> "Viernes Santo"
            else -> null
        }
    }

    fun isBusinessDay(cal: Calendar): Boolean {
        val dow = cal.get(Calendar.DAY_OF_WEEK)
        if (dow == Calendar.SATURDAY || dow == Calendar.SUNDAY) return false
        return getParaguayHolidayName(cal) == null
    }

    fun calculateDeadline(
        rule: DeadlineRuleSpec,
        baseDateEpochMs: Long,
        nowEpochMs: Long = System.currentTimeMillis()
    ): DeadlineCalculationResult {
        return calculateCustomDeadline(
            title = rule.title,
            codeRef = rule.codeRef,
            days = rule.days,
            dayType = rule.dayType,
            baseDateEpochMs = baseDateEpochMs,
            nowEpochMs = nowEpochMs
        )
    }

    fun calculateCustomDeadline(
        title: String,
        codeRef: String,
        days: Int,
        dayType: DeadlineDayType,
        baseDateEpochMs: Long,
        nowEpochMs: Long = System.currentTimeMillis()
    ): DeadlineCalculationResult {
        val safeDays = days.coerceIn(1, 3650)
        val cursor = Calendar.getInstance(paraguayTz).apply {
            timeInMillis = baseDateEpochMs
            set(Calendar.HOUR_OF_DAY, 12)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val normalizedBaseMs = cursor.timeInMillis
        val skipped = mutableListOf<String>()

        if (dayType == DeadlineDayType.CORRIDOS) {
            cursor.add(Calendar.DAY_OF_YEAR, safeDays)
            while (!isBusinessDay(cursor)) {
                val reason = getParaguayHolidayName(cursor) ?: "Fin de semana"
                skipped.add("${formatShortDate(cursor.timeInMillis)} ($reason · prórroga Art. 147 CPC)")
                cursor.add(Calendar.DAY_OF_YEAR, 1)
            }
        } else {
            // Regla procesal paraguaya: los plazos empiezan a correr desde el día siguiente hábil
            var counted = 0
            while (counted < safeDays) {
                cursor.add(Calendar.DAY_OF_YEAR, 1)
                val dow = cursor.get(Calendar.DAY_OF_WEEK)
                val holiday = getParaguayHolidayName(cursor)
                if (dow == Calendar.SATURDAY || dow == Calendar.SUNDAY) {
                    skipped.add("${formatShortDate(cursor.timeInMillis)} (Fin de semana)")
                } else if (holiday != null) {
                    skipped.add("${formatShortDate(cursor.timeInMillis)} ($holiday)")
                } else {
                    counted++
                }
            }
        }

        val dueMs = cursor.timeInMillis
        val diffDays = ((dueMs - normalizeToNoon(nowEpochMs)) / (24L * 60 * 60 * 1000)).toInt()
        val urgency = when {
            diffDays <= 2 -> "CRITICA"
            diffDays <= 5 -> "ALTA"
            diffDays <= 12 -> "MEDIA"
            else -> "BAJA"
        }

        return DeadlineCalculationResult(
            ruleTitle = title,
            codeRef = codeRef,
            baseDateEpochMs = normalizedBaseMs,
            dueDateEpochMs = dueMs,
            formattedBaseDate = formatLongDate(normalizedBaseMs),
            formattedDueDate = formatLongDate(dueMs),
            daysRequested = safeDays,
            dayType = dayType,
            skippedHolidaysAndWeekends = skipped,
            remainingCalendarDays = diffDays,
            urgency = urgency
        )
    }

    private fun normalizeToNoon(epochMs: Long): Long {
        val cal = Calendar.getInstance(paraguayTz).apply {
            timeInMillis = epochMs
            set(Calendar.HOUR_OF_DAY, 12)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        return cal.timeInMillis
    }

    private fun isSameDate(a: Calendar, b: Calendar): Boolean =
        a.get(Calendar.YEAR) == b.get(Calendar.YEAR) &&
            a.get(Calendar.DAY_OF_YEAR) == b.get(Calendar.DAY_OF_YEAR)

    fun formatLongDate(epochMs: Long): String {
        val sdf = SimpleDateFormat("EEEE dd/MM/yyyy", Locale("es", "PY")).apply {
            timeZone = paraguayTz
        }
        return sdf.format(Date(epochMs)).replaceFirstChar { it.uppercase() }
    }

    fun formatShortDate(epochMs: Long): String {
        val sdf = SimpleDateFormat("dd/MM/yyyy", Locale("es", "PY")).apply {
            timeZone = paraguayTz
        }
        return sdf.format(Date(epochMs))
    }
}
```

## Archivo: `app/src/main/java/com/example/data/local/LegalVectorDatabase.kt`

```kotlin
package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.withContext
import java.security.MessageDigest
import java.text.Normalizer
import kotlin.math.sqrt

@Entity(tableName = "legal_chunks")
data class LegalChunkEntity(
    @PrimaryKey val id: String,
    val documentId: String,
    val documentTitle: String,
    val fuero: String,
    val articleRef: String,
    val sourceName: String,
    val sourceUrl: String,
    val content: String,
    val customDoc: Boolean,
    val embeddingSerialized: String,
    val createdAtEpochMs: Long,
    val normNumber: String = "",
    val normDate: String = "",
    val organo: String = "",
    val vigenciaStatus: String = "VIGENTE",
    val normType: String = "LEY",
    val relatedNorms: String = "",
    val documentHash: String = "",
    val caseId: String = "",
    val confidentialityLevel: String = "ESTANDAR"
)

data class VectorSearchMatch(
    val chunk: LegalChunkEntity,
    val score: Float
)

@Dao
interface LegalChunkDao {
    @Query("SELECT * FROM legal_chunks ORDER BY customDoc DESC, createdAtEpochMs DESC")
    fun observeAllChunks(): Flow<List<LegalChunkEntity>>

    @Query("SELECT * FROM legal_chunks")
    suspend fun getAllChunksOnce(): List<LegalChunkEntity>

    @Query("SELECT id FROM legal_chunks WHERE customDoc = 0")
    suspend fun getSeedIds(): List<String>

    @Query("SELECT COUNT(*) FROM legal_chunks")
    suspend fun countChunks(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(chunks: List<LegalChunkEntity>)

    @Query("DELETE FROM legal_chunks WHERE documentId = :documentId AND customDoc = 1")
    suspend fun deleteCustomDocument(documentId: String)

    @Query("DELETE FROM legal_chunks WHERE caseId = :caseId AND customDoc = 1")
    suspend fun deleteCustomDocumentsByCase(caseId: String)

    @Query("DELETE FROM legal_chunks WHERE customDoc = 1")
    suspend fun purgeAllCustomDocuments()
}

@Database(entities = [LegalChunkEntity::class], version = 2, exportSchema = false)
abstract class LegalVectorDatabase : RoomDatabase() {
    abstract fun legalChunkDao(): LegalChunkDao

    companion object {
        @Volatile
        private var INSTANCE: LegalVectorDatabase? = null

        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE legal_chunks ADD COLUMN normNumber TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE legal_chunks ADD COLUMN normDate TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE legal_chunks ADD COLUMN organo TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE legal_chunks ADD COLUMN vigenciaStatus TEXT NOT NULL DEFAULT 'VIGENTE'")
                db.execSQL("ALTER TABLE legal_chunks ADD COLUMN normType TEXT NOT NULL DEFAULT 'LEY'")
                db.execSQL("ALTER TABLE legal_chunks ADD COLUMN relatedNorms TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE legal_chunks ADD COLUMN documentHash TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE legal_chunks ADD COLUMN caseId TEXT NOT NULL DEFAULT ''")
                db.execSQL("ALTER TABLE legal_chunks ADD COLUMN confidentialityLevel TEXT NOT NULL DEFAULT 'ESTANDAR'")
            }
        }

        fun getInstance(context: Context): LegalVectorDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    LegalVectorDatabase::class.java,
                    "lexiapy_vector_db"
                )
                    .addMigrations(MIGRATION_1_2)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}

object VectorMath {
    private const val DIMENSIONS = 128

    private val stopWords = setOf(
        "el", "la", "los", "las", "de", "del", "en", "y", "o", "a", "un", "una",
        "por", "para", "con", "sin", "sobre", "entre", "que", "se", "su", "sus",
        "al", "lo", "como", "mas", "pero", "si", "no", "es", "son", "ser", "esta"
    )

    fun normalizeText(input: String): String {
        val decomposed = Normalizer.normalize(input.lowercase(), Normalizer.Form.NFD)
        return decomposed.replace(Regex("\\p{InCombiningDiacriticalMarks}+"), "")
    }

    fun tokenize(input: String): List<String> {
        return normalizeText(input)
            .split(Regex("[^a-z0-9]+"))
            .filter { it.length >= 2 && it !in stopWords }
    }

    fun embed(text: String): FloatArray {
        val vec = FloatArray(DIMENSIONS)
        val tokens = tokenize(text)
        if (tokens.isEmpty()) return vec

        // Unigram + character trigram + bigram semantic hashing for Spanish legal morphology
        for (i in tokens.indices) {
            val token = tokens[i]
            addHashedFeature(vec, token, 1.5f)
            if (token.length >= 5) {
                for (j in 0..token.length - 3) {
                    val trigram = token.substring(j, j + 3)
                    addHashedFeature(vec, trigram, 0.45f)
                }
            }
            if (i + 1 < tokens.size) {
                addHashedFeature(vec, "${token}_${tokens[i + 1]}", 1.2f)
            }
        }

        var norm = 0f
        for (v in vec) norm += v * v
        val denom = sqrt(norm)
        if (denom > 1e-6f) {
            for (i in vec.indices) vec[i] /= denom
        }
        return vec
    }

    private fun addHashedFeature(vec: FloatArray, feature: String, weight: Float) {
        val h1 = feature.hashCode()
        val idx = ((h1 and 0x7FFFFFFF) % DIMENSIONS)
        val sign = if ((h1 ushr 31) == 0) 1f else -1f
        vec[idx] += sign * weight
    }

    fun serialize(vec: FloatArray): String = vec.joinToString(",") { "%.5f".format(it) }

    fun deserialize(raw: String): FloatArray {
        if (raw.isBlank()) return FloatArray(DIMENSIONS)
        val parts = raw.split(",")
        return FloatArray(DIMENSIONS) { idx ->
            parts.getOrNull(idx)?.toFloatOrNull() ?: 0f
        }
    }

    fun cosineSimilarity(a: FloatArray, b: FloatArray): Float {
        val len = minOf(a.size, b.size)
        var dot = 0f
        for (i in 0 until len) dot += a[i] * b[i]
        return dot.coerceIn(-1f, 1f)
    }

    fun sha256Short(text: String): String {
        val digest = MessageDigest.getInstance("SHA-256").digest(text.toByteArray(Charsets.UTF_8))
        return digest.take(8).joinToString("") { "%02x".format(it) }
    }
}

class LegalVectorRepository(private val database: LegalVectorDatabase) {
    private val dao = database.legalChunkDao()

    fun observeAllChunks(): Flow<List<LegalChunkEntity>> = dao.observeAllChunks()

    suspend fun getAllChunksOnce(): List<LegalChunkEntity> = withContext(Dispatchers.IO) {
        ensureSeeded()
        dao.getAllChunksOnce()
    }

    suspend fun ensureSeeded() = withContext(Dispatchers.IO) {
        val seedCorpus = buildSeedCorpus()
        val existingSeedIds = dao.getSeedIds().toSet()
        val missingOrUpgraded = seedCorpus.filter { it.id !in existingSeedIds }
        if (missingOrUpgraded.isNotEmpty() || existingSeedIds.size < seedCorpus.size) {
            // Actualiza metadatos de vigencia en semillas oficiales sin tocar customDoc = 1
            dao.insertAll(seedCorpus)
        }
    }

    suspend fun searchHybrid(
        query: String,
        expandedTerms: String = "",
        fueroFilter: String = "Todos",
        onlyCustom: Boolean = false,
        vigenciaFilter: String = "Todas",
        sourceCategoryFilter: String = "Todas",
        activeCaseId: String? = null,
        limit: Int = 12
    ): List<VectorSearchMatch> = withContext(Dispatchers.IO) {
        ensureSeeded()
        val all = dao.getAllChunksOnce().filter { chunk ->
            val fueroOk = fueroFilter == "Todos" || chunk.fuero.equals(fueroFilter, ignoreCase = true)
            val customOk = !onlyCustom || chunk.customDoc
            val vigenciaOk = vigenciaFilter == "Todas" || chunk.vigenciaStatus.equals(vigenciaFilter, ignoreCase = true)
            val sourceOk = when (sourceCategoryFilter) {
                "Todas" -> true
                "BACN" -> chunk.sourceName.contains("BACN", ignoreCase = true)
                "CSJ" -> chunk.sourceName.contains("CSJ", ignoreCase = true)
                "Poder Judicial" -> chunk.sourceName.contains("Poder Judicial", ignoreCase = true) || chunk.sourceName.contains("PJ", ignoreCase = true)
                "Propios" -> chunk.customDoc
                else -> true
            }
            // Aislamiento estricto por expediente: documentos de un caso privado solo se recuperan si el caso está activo
            val caseIsolationOk = chunk.caseId.isBlank() || (!activeCaseId.isNullOrBlank() && chunk.caseId == activeCaseId)
            fueroOk && customOk && vigenciaOk && sourceOk && caseIsolationOk
        }

        if (query.isBlank()) {
            return@withContext all.take(limit).map { VectorSearchMatch(it, 1.0f) }
        }

        val combinedQuery = if (expandedTerms.isBlank()) query else "$query $expandedTerms"
        val queryVec = VectorMath.embed(combinedQuery)
        val queryTokens = VectorMath.tokenize(query).toSet()
        val normalizedQuery = VectorMath.normalizeText(query)

        all.map { chunk ->
            val chunkVec = VectorMath.deserialize(chunk.embeddingSerialized)
            val cosine = VectorMath.cosineSimilarity(queryVec, chunkVec).coerceAtLeast(0f)

            val searchable = VectorMath.normalizeText(
                "${chunk.documentTitle} ${chunk.articleRef} ${chunk.normNumber} ${chunk.relatedNorms} ${chunk.content}"
            )
            val exactPhraseBoost = if (searchable.contains(normalizedQuery)) 0.35f else 0f
            val overlapCount = queryTokens.count { searchable.contains(it) }
            val lexicalScore = if (queryTokens.isNotEmpty()) overlapCount.toFloat() / queryTokens.size else 0f
            val caseBoost = if (!activeCaseId.isNullOrBlank() && chunk.caseId == activeCaseId) 0.12f else 0f

            val totalScore = (cosine * 0.55f + lexicalScore * 0.30f + exactPhraseBoost + caseBoost).coerceIn(0f, 1f)
            VectorSearchMatch(chunk, totalScore)
        }
            .filter { it.score > 0.08f }
            .sortedByDescending { it.score }
            .take(limit)
    }

    suspend fun indexCustomDocument(
        documentId: String,
        title: String,
        fuero: String,
        rawText: String,
        sourceLabel: String = "Documento del Usuario",
        caseId: String = "",
        confidentialityLevel: String = "ESTANDAR"
    ): Int = withContext(Dispatchers.IO) {
        val cleanText = rawText.trim()
        require(cleanText.isNotEmpty()) { "El documento no contiene texto legible." }

        val blocks = splitIntoLegalChunks(cleanText)
        val now = System.currentTimeMillis()
        val docHash = VectorMath.sha256Short(cleanText)
        val entities = blocks.mapIndexed { idx, (articleHint, chunkBody) ->
            val embedSource = "$title $fuero $articleHint $chunkBody"
            val vec = VectorMath.embed(embedSource)
            LegalChunkEntity(
                id = "${documentId}_chunk_${idx + 1}",
                documentId = documentId,
                documentTitle = title,
                fuero = fuero,
                articleRef = articleHint.ifBlank { "Sección ${idx + 1}" },
                sourceName = sourceLabel,
                sourceUrl = "local://document/$documentId",
                content = chunkBody,
                customDoc = true,
                embeddingSerialized = VectorMath.serialize(vec),
                createdAtEpochMs = now + idx,
                normNumber = "",
                normDate = "",
                organo = sourceLabel,
                vigenciaStatus = "VIGENTE",
                normType = if (caseId.isNotBlank()) "EXPEDIENTE" else "DOCUMENTO_PROPIO",
                relatedNorms = if (caseId.isNotBlank()) "Vinculado al expediente $caseId" else "",
                documentHash = docHash,
                caseId = caseId,
                confidentialityLevel = confidentialityLevel
            )
        }
        dao.insertAll(entities)
        entities.size
    }

    suspend fun deleteCustomDocument(documentId: String) = withContext(Dispatchers.IO) {
        dao.deleteCustomDocument(documentId)
    }

    suspend fun deleteCustomDocumentsByCase(caseId: String) = withContext(Dispatchers.IO) {
        dao.deleteCustomDocumentsByCase(caseId)
    }

    suspend fun purgeAllCustomDocuments() = withContext(Dispatchers.IO) {
        dao.purgeAllCustomDocuments()
    }

    private fun splitIntoLegalChunks(text: String): List<Pair<String, String>> {
        val normalized = text.replace("\r\n", "\n")
        val articleRegex = Regex(
            "(?m)(?=^(?:Art(?:ículo|\\.)?\\s*\\d+[^\\n]*|CAP[ÍI]TULO[^\\n]*|SECCI[ÓO]N[^\\n]*|CL[ÁA]USULA[^\\n]*))",
            RegexOption.IGNORE_CASE
        )
        val rawSections = normalized.split(articleRegex).map { it.trim() }.filter { it.isNotEmpty() }

        val chunks = mutableListOf<Pair<String, String>>()
        val targetMaxChars = 650
        for (section in rawSections) {
            val firstLine = section.lineSequence().firstOrNull().orEmpty().trim()
            val header = if (firstLine.length <= 68 && firstLine.contains(Regex("Art|Cap|Sec|Ley|Acordada|Cláusula|Clausula", RegexOption.IGNORE_CASE))) {
                firstLine
            } else {
                ""
            }
            if (section.length <= targetMaxChars) {
                chunks.add(header to section)
            } else {
                val paragraphs = section.split(Regex("\n{2,}"))
                val buffer = StringBuilder()
                for (p in paragraphs) {
                    if (buffer.length + p.length + 2 > targetMaxChars && buffer.isNotEmpty()) {
                        chunks.add(header to buffer.toString().trim())
                        buffer.clear()
                    }
                    if (buffer.isNotEmpty()) buffer.append("\n\n")
                    buffer.append(p.trim())
                }
                if (buffer.isNotEmpty()) {
                    chunks.add(header to buffer.toString().trim())
                }
            }
        }
        return chunks.take(500)
    }

    private fun buildSeedCorpus(): List<LegalChunkEntity> {
        val now = 1700000000000L
        data class SeedSpec(
            val id: String,
            val docId: String,
            val docTitle: String,
            val fuero: String,
            val articleRef: String,
            val sourceName: String,
            val sourceUrl: String,
            val content: String,
            val normNumber: String = "",
            val normDate: String = "",
            val organo: String = "",
            val vigenciaStatus: String = "VIGENTE",
            val normType: String = "LEY",
            val relatedNorms: String = ""
        )

        val seeds = listOf(
            SeedSpec(
                "cn_137", "cn_1992", "Constitución Nacional de la República del Paraguay (1992)",
                "Constitucional", "Art. 137 — De la supremacía de la Constitución",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "La ley suprema de la República es la Constitución. Esta, los tratados, convenios y acuerdos internacionales aprobados y ratificados, las leyes dictadas por el Congreso y otras disposiciones jurídicas de inferior jerarquía, sancionadas en consecuencia, integran el derecho positivo nacional en el orden de prelación enunciado. Carecen de validez todas las disposiciones o actos de autoridad opuestos a lo establecido en esta Constitución.",
                normNumber = "Constitución 1992", normDate = "20/06/1992", organo = "Convención Nacional Constituyente",
                vigenciaStatus = "VIGENTE", normType = "CONSTITUCION", relatedNorms = "Art. 132 CN, Art. 260 CN"
            ),
            SeedSpec(
                "cn_134", "cn_1992", "Constitución Nacional de la República del Paraguay (1992)",
                "Constitucional", "Art. 134 — Del Amparo",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "Toda persona que por un acto u omisión, manifiestamente ilegítimo, de una autoridad o de un particular, se considere lesionada gravemente, o en peligro inminente de serlo en derechos o garantías consagrados en esta Constitución o en la ley, y que debido a la urgencia del caso no pudiera remediarse por la vía ordinaria, puede promover amparo ante el magistrado competente. El procedimiento será breve, sumario, gratuito, y de acción popular para los casos previstos en la ley.",
                normNumber = "Constitución 1992", normDate = "20/06/1992", organo = "Convención Nacional Constituyente",
                vigenciaStatus = "REGLAMENTADA", normType = "CONSTITUCION", relatedNorms = "Reglamentada por Arts. 565–588 CPC"
            ),
            SeedSpec(
                "cn_132", "cn_1992", "Constitución Nacional de la República del Paraguay (1992)",
                "Constitucional", "Art. 132 — De la inconstitucionalidad",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "La Corte Suprema de Justicia tiene facultad para declarar la inconstitucionalidad de las normas jurídicas y de las resoluciones judiciales, en la forma y con los alcances establecidos en esta Constitución y en la ley.",
                normNumber = "Constitución 1992", normDate = "20/06/1992", organo = "Convención Nacional Constituyente",
                vigenciaStatus = "REGLAMENTADA", normType = "CONSTITUCION", relatedNorms = "Arts. 259, 260 CN; Ley N° 609/95; Arts. 550–564 CPC"
            ),
            SeedSpec(
                "cn_16", "cn_1992", "Constitución Nacional de la República del Paraguay (1992)",
                "Constitucional", "Art. 16 — De la defensa en juicio",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "La defensa en juicio de las personas y de sus derechos es inviolable. Toda persona tiene derecho a ser juzgada por tribunales y jueces competentes, independientes e imparciales.",
                normNumber = "Constitución 1992", normDate = "20/06/1992", organo = "Convención Nacional Constituyente",
                vigenciaStatus = "VIGENTE", normType = "CONSTITUCION", relatedNorms = "Art. 17 CN (Derechos procesales)"
            ),
            SeedSpec(
                "cn_256", "cn_1992", "Constitución Nacional de la República del Paraguay (1992)",
                "Constitucional", "Art. 256 — De la forma de los juicios y fundamentación",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "Los juicios podrán ser orales y públicos, en la forma y en la medida que la ley determine. Toda sentencia judicial debe estar fundada en esta Constitución y en la ley. La crítica a los fallos es libre.",
                normNumber = "Constitución 1992", normDate = "20/06/1992", organo = "Convención Nacional Constituyente",
                vigenciaStatus = "VIGENTE", normType = "CONSTITUCION", relatedNorms = "Art. 15 CPC (Deber de fundar)"
            ),
            SeedSpec(
                "ley_609_95", "ley_609_95", "Ley N° 609/95 — Que organiza la Corte Suprema de Justicia",
                "Constitucional", "Arts. 11–14 — Competencia de la Sala Constitucional",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "Corresponde a la Sala Constitucional conocer y resolver sobre la inconstitucionalidad de las leyes y otros instrumentos normativos, así como declarar la inconstitucionalidad de resoluciones judiciales por vía de acción o excepción, con efecto inter partes salvo derogación legislativa.",
                normNumber = "Ley N° 609/95", normDate = "23/06/1995", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "LEY", relatedNorms = "Arts. 259, 260 CN; Arts. 550–564 CPC"
            ),
            SeedSpec(
                "cc_1989", "ley_1183_85", "Código Civil Paraguayo (Ley N° 1183/85)",
                "Civil y Comercial", "Art. 1989 — Prescripción adquisitiva larga (Usucapión)",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "El que poseyere ininterrumpidamente un inmueble durante veinte años sin oposición y sin distinción entre presentes y ausentes, adquiere el dominio de él sin necesidad de título ni de buena fe, la que en este caso se presume. Podrá pedir al juez que así lo declare por sentencia, la que servirá de título de propiedad para su inscripción en el Registro de Inmuebles.",
                normNumber = "Ley N° 1183/85", normDate = "18/12/1985", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 1990 CC; Art. 1992 CC"
            ),
            SeedSpec(
                "cc_1990", "ley_1183_85", "Código Civil Paraguayo (Ley N° 1183/85)",
                "Civil y Comercial", "Art. 1990 — Prescripción adquisitiva corta",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "Quien hubiere adquirido un inmueble de buena fe y con justo título, obtendrá el dominio del mismo por la posesión continua de diez años.",
                normNumber = "Ley N° 1183/85", normDate = "18/12/1985", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 1989 CC"
            ),
            SeedSpec(
                "cc_1833", "ley_1183_85", "Código Civil Paraguayo (Ley N° 1183/85)",
                "Civil y Comercial", "Art. 1833 — Responsabilidad civil por hecho ilícito",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "El que comete un acto ilícito queda obligado a resarcir el daño. Si no mediare culpa, se debe igualmente indemnización en los casos previstos por la ley, directa o indirectamente.",
                normNumber = "Ley N° 1183/85", normDate = "18/12/1985", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Arts. 1834–1856 CC; Art. 1846 responsabilidad objetiva"
            ),
            SeedSpec(
                "cc_715", "ley_1183_85", "Código Civil Paraguayo (Ley N° 1183/85)",
                "Civil y Comercial", "Art. 715 — Fuerza obligatoria de los contratos y buena fe",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "Las convenciones hechas en los contratos forman para las partes una regla a la cual deben someterse como a la ley misma, y deben ser cumplidas de buena fe. Ellas obligan a lo que esté expresado, y a todas las consecuencias virtualmente comprendidas.",
                normNumber = "Ley N° 1183/85", normDate = "18/12/1985", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 689 CC (autonomía de la voluntad); Art. 372 CC"
            ),
            SeedSpec(
                "cc_424", "ley_1183_85", "Código Civil Paraguayo (Ley N° 1183/85)",
                "Civil y Comercial", "Art. 424 — Constitución en mora del deudor",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "En las obligaciones a plazo la mora se produce por el solo vencimiento de aquel. Si el plazo no estuviere expresamente convenido, pero resultare de la naturaleza y circunstancias de la obligación, el acreedor deberá interpelar al deudor para constituirlo en mora.",
                normNumber = "Ley N° 1183/85", normDate = "18/12/1985", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 423 CC; Art. 475 CC intereses moratorios"
            ),
            SeedSpec(
                "cpc_215", "ley_1337_88", "Código Procesal Civil (Ley N° 1337/88)",
                "Civil y Comercial", "Art. 215 — Requisitos de la demanda",
                "CSJ Legislación", "https://www.csj.gov.py/legislacion/",
                "La demanda será deducida por escrito y contendrá: el nombre y domicilio real del demandante; el nombre y domicilio del demandado; la cosa demandada, designándola con exactitud; los hechos en que se funde, explicados claramente; el derecho expuesto sucintamente; y la petición en términos claros y positivos.",
                normNumber = "Ley N° 1337/88", normDate = "04/11/1988", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 219 CPC (agregación documental)"
            ),
            SeedSpec(
                "cpc_222", "ley_1337_88", "Código Procesal Civil (Ley N° 1337/88)",
                "Civil y Comercial", "Art. 222 — Traslado de la demanda ordinaria (18 días)",
                "CSJ Legislación", "https://www.csj.gov.py/legislacion/",
                "Presentada la demanda en la forma prescripta, el juez dará traslado de ella al demandado, citándolo y emplazándolo para que la conteste dentro del plazo de diez y ocho días.",
                normNumber = "Ley N° 1337/88", normDate = "04/11/1988", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 147 CPC (cómputo); Art. 235 CPC (contestación)"
            ),
            SeedSpec(
                "cpc_147", "ley_1337_88", "Código Procesal Civil (Ley N° 1337/88)",
                "Civil y Comercial", "Art. 147 — Cómputo de los plazos procesales",
                "CSJ Legislación", "https://www.csj.gov.py/legislacion/",
                "Los plazos procesales comenzarán a correr desde el día siguiente hábil al de la notificación, salvo disposición en contrario. Solo se computarán los días hábiles judiciales, excluyendo sábados, domingos y feriados nacionales o asuetos decretados por la Corte Suprema de Justicia.",
                normNumber = "Ley N° 1337/88", normDate = "04/11/1988", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 145 CPC (perentoriedad); Art. 149 CPC (ampliación)"
            ),
            SeedSpec(
                "cpc_439", "ley_1337_88", "Código Procesal Civil (Ley N° 1337/88)",
                "Civil y Comercial", "Art. 439 — Procedencia y títulos del Juicio Ejecutivo",
                "CSJ Legislación", "https://www.csj.gov.py/legislacion/",
                "Procederá la ejecución siempre que en virtud de un título que traiga aparejada ejecución se demande por obligación exigible de dar cantidad líquida de dinero. Traen aparejada ejecución los instrumentos públicos, instrumentos privados reconocidos, letras de cambio, pagarés y cheques rechazados.",
                normNumber = "Ley N° 1337/88", normDate = "04/11/1988", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Arts. 448, 460, 462 CPC (excepciones ejecutivas)"
            ),
            SeedSpec(
                "cpc_550", "ley_1337_88", "Código Procesal Civil (Ley N° 1337/88)",
                "Constitucional", "Art. 550 — Impugnación de inconstitucionalidad ante la CSJ",
                "CSJ Jurisprudencia", "https://www.csj.gov.py/jurisprudencia/",
                "Toda persona lesionada en sus legítimos derechos por leyes, decretos, reglamentos, ordenanzas municipales, resoluciones u otros actos administrativos que infrinjan en su aplicación los principios o normas de la Constitución, tendrá facultad de promover ante la Corte Suprema de Justicia la acción de inconstitucionalidad en el modo establecido por las disposiciones de este Capítulo.",
                normNumber = "Ley N° 1337/88", normDate = "04/11/1988", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 557 CPC (plazo 9 días); Art. 132 CN"
            ),
            SeedSpec(
                "cp_14", "ley_1160_97", "Código Penal Paraguayo (Ley N° 1160/97)",
                "Penal", "Art. 14 — Definiciones legales y clasificación de hechos punibles",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "Son crímenes los hechos punibles cuya sanción legal sea pena privativa de libertad mayor de cinco años. Son delitos los hechos punibles cuya sanción legal sea pena privativa de libertad de hasta cinco años, o multa. Para esta clasificación no se considerarán las circunstancias agravantes o atenuantes.",
                normNumber = "Ley N° 1160/97", normDate = "26/11/1997", organo = "Congreso Nacional",
                vigenciaStatus = "MODIFICADA", normType = "CODIGO", relatedNorms = "Modificado parcialmente por Ley N° 3440/08 en tipos penales específicos"
            ),
            SeedSpec(
                "cpp_301", "ley_1286_98", "Código Procesal Penal (Ley N° 1286/98)",
                "Penal", "Art. 301 — Acta de imputación del Ministerio Público",
                "Poder Judicial PY", "https://www.pj.gov.py/",
                "Cuando existan suficientes sospechas sobre la existencia del hecho y la participación del imputado, el representante del Ministerio Público formulará la imputación en un acta por la cual se informará al juez penal competente los datos del imputado, la relación sucinta del hecho que se le atribuye, los elementos de convicción existentes y el tiempo que estima necesario para formular acusación.",
                normNumber = "Ley N° 1286/98", normDate = "08/07/1998", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 302 CPP; Art. 242 CPP (audiencia imposición de medidas)"
            ),
            SeedSpec(
                "cpp_245", "ley_1286_98", "Código Procesal Penal (Ley N° 1286/98)",
                "Penal", "Art. 245 — Medidas alternativas o sustitutivas a la prisión preventiva",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "Siempre que el peligro de fuga o de obstrucción pueda ser evitado por la aplicación de otra medida menos gravosa para la libertad del imputado, el juez impondrá arresto domiciliario, obligación de presentarse periódicamente, prohibición de salir del país o caución real o personal.",
                normNumber = "Ley N° 1286/98", normDate = "08/07/1998", organo = "Congreso Nacional",
                vigenciaStatus = "MODIFICADA", normType = "CODIGO", relatedNorms = "Modificado por Ley N° 4431/11 y Ley N° 6350/19 (criterios de aplicación)"
            ),
            SeedSpec(
                "ct_81", "ley_213_93", "Código del Trabajo del Paraguay (Ley N° 213/93)",
                "Laboral", "Art. 81 — Causas justificadas de despido por el empleador",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "Enumera las causas justificadas de terminación del contrato por voluntad unilateral del empleador, entre ellas el engaño mediante certificados falsos, hurto o robo, actos de violencia contra el empleador o compañeros, daño material intencional y abandono o inasistencia injustificada consecutiva conforme al régimen legal.",
                normNumber = "Ley N° 213/93", normDate = "29/10/1993", organo = "Congreso Nacional",
                vigenciaStatus = "MODIFICADA", normType = "CODIGO", relatedNorms = "Modificado y complementado por Ley N° 496/95; Art. 91 CT (indemnización)"
            ),
            SeedSpec(
                "ct_91", "ley_213_93", "Código del Trabajo del Paraguay (Ley N° 213/93)",
                "Laboral", "Art. 91 — Indemnización por despido injustificado",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "En caso de despido sin justa causa dispuesto por el empleador, habiendo o no mediado preaviso, éste deberá abonar al trabajador una indemnización equivalente a quince salarios diarios por cada año de servicio o fracción superior a seis meses, calculada sobre el promedio de salarios de los últimos seis meses.",
                normNumber = "Ley N° 213/93", normDate = "29/10/1993", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 87 CT (preaviso); Art. 95 CT (estabilidad a los 10 años)"
            ),
            SeedSpec(
                "cna_3", "ley_1680_01", "Código de la Niñez y la Adolescencia (Ley N° 1680/01)",
                "Niñez y Adolescencia", "Art. 3 — Principio del Interés Superior",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "Toda medida que se adopte respecto al niño o adolescente estará fundada en su interés superior. Este principio estará dirigido a asegurar el desarrollo integral del niño o adolescente, así como el ejercicio y disfrute pleno de sus derechos y garantías.",
                normNumber = "Ley N° 1680/01", normDate = "30/05/2001", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "CODIGO", relatedNorms = "Art. 54 CN; Art. 185 CNA (asistencia alimenticia)"
            ),
            SeedSpec(
                "ley_6822_21", "ley_6822_21", "Ley N° 6822/21 — De los Servicios de Confianza y Transacciones Electrónicas",
                "Civil y Comercial", "Arts. 20–24 — Firma Electrónica Cualificada y Valor Probatorio",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "La firma electrónica cualificada tendrá el mismo valor jurídico y probatorio que la firma manuscrita respecto de los datos consignados en forma electrónica, siempre que cumpla los requisitos de autenticidad e integridad emitidos por un prestador acreditado.",
                normNumber = "Ley N° 6822/21", normDate = "30/12/2021", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "LEY", relatedNorms = "Deroga Ley N° 4017/10; Art. 375 CC; Acordadas CSJ sobre expediente electrónico"
            ),
            SeedSpec(
                "ley_6534_20", "ley_6534_20", "Ley N° 6534/20 — De Protección de Datos Personales Crediticios",
                "Administrativo", "Arts. 4–10 — Consentimiento, Confidencialidad y Derecho al Olvido",
                "BACN Leyes Paraguayas", "https://www.bacn.gov.py/leyes-paraguayas",
                "Toda persona tiene derecho a conocer, actualizar, rectificar o suprimir sus datos personales crediticios y a exigir reserva y finalidad lícita en el tratamiento automatizado de información sensible.",
                normNumber = "Ley N° 6534/20", normDate = "27/10/2020", organo = "Congreso Nacional",
                vigenciaStatus = "VIGENTE", normType = "LEY", relatedNorms = "Art. 135 CN (Habeas Data)"
            ),
            SeedSpec(
                "csj_exp_elec", "acordada_csj_eje", "Acordadas CSJ — Expediente y Trámite Judicial Electrónico",
                "Administrativo", "Acordada Reglamentaria — Notificaciones y Presentaciones Electrónicas",
                "CSJ Gestión", "https://www.csj.gov.py/gestion/",
                "El sistema de gestión electrónica de la Corte Suprema de Justicia habilita la presentación de escritos digitales, cédulas de notificación electrónica y liquidación de tasas a través del Portal de Gestión y Aplicaciones CSJ, garantizando trazabilidad horaria e integridad documental.",
                normNumber = "Acordadas EJE CSJ", normDate = "2020-2025", organo = "Corte Suprema de Justicia",
                vigenciaStatus = "REGLAMENTADA", normType = "ACORDADA", relatedNorms = "Ley N° 6822/21; Portal apps.csj.gov.py"
            ),
            SeedSpec(
                "csj_jur_sent_256", "csj_jur_const", "Jurisprudencia CSJ — Sala Constitucional sobre Sentencia Arbitraria",
                "Constitucional", "Doctrina CSJ — Motivación suficiente y congruencia (Art. 256 CN)",
                "CSJ Jurisprudencia", "https://www.csj.gov.py/jurisprudencia/",
                "La Sala Constitucional de la Corte Suprema de Justicia sostiene de manera reiterada que deviene arbitraria toda resolución judicial que prescinde de pruebas decisivas incorporadas válidamente al proceso, omite pronunciarse sobre defensas conducentes o carece de fundamentación normativa suficiente conforme al Art. 256 de la Constitución Nacional.",
                normNumber = "Criterio Jurisprudencial CSJ", normDate = "Doctrina consolidada", organo = "Sala Constitucional CSJ",
                vigenciaStatus = "VIGENTE", normType = "JURISPRUDENCIA", relatedNorms = "Art. 256 CN; Art. 15 CPC"
            )
        )

        return seeds.mapIndexed { idx, s ->
            val vec = VectorMath.embed("${s.docTitle} ${s.fuero} ${s.articleRef} ${s.normNumber} ${s.content}")
            LegalChunkEntity(
                id = s.id,
                documentId = s.docId,
                documentTitle = s.docTitle,
                fuero = s.fuero,
                articleRef = s.articleRef,
                sourceName = s.sourceName,
                sourceUrl = s.sourceUrl,
                content = s.content,
                customDoc = false,
                embeddingSerialized = VectorMath.serialize(vec),
                createdAtEpochMs = now + idx,
                normNumber = s.normNumber,
                normDate = s.normDate,
                organo = s.organo,
                vigenciaStatus = s.vigenciaStatus,
                normType = s.normType,
                relatedNorms = s.relatedNorms,
                documentHash = VectorMath.sha256Short(s.content),
                caseId = "",
                confidentialityLevel = "ESTANDAR"
            )
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/data/preferences/ThemePreferences.kt`

```kotlin
package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.themeDataStore: DataStore<Preferences> by preferencesDataStore(name = "lexiapy_prefs")

class ThemePreferences(private val context: Context) {
    private val darkThemeKey = booleanPreferencesKey("dark_theme_enabled")

    fun observeDarkTheme(systemDefault: Boolean): Flow<Boolean> =
        context.themeDataStore.data.map { prefs ->
            prefs[darkThemeKey] ?: systemDefault
        }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.themeDataStore.edit { prefs ->
            prefs[darkThemeKey] = enabled
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/data/remote/AppCheckInitializer.kt`

```kotlin
package com.example.data.remote

import android.content.Context
import android.content.Intent
import android.util.Log
import com.example.BuildConfig
import com.google.firebase.FirebaseApp
import com.google.firebase.appcheck.FirebaseAppCheck
import com.google.firebase.appcheck.debug.DebugAppCheckProviderFactory
import com.google.firebase.appcheck.recaptcha.RecaptchaAppCheckProviderFactory

private const val TAG = "AppCheckInit"
private const val DEBUG_TOKEN_EXTRA = "FIREBASE_APPCHECK_DEBUG_TOKEN"
private const val DEBUG_STORE_PREFIX = "com.google.firebase.appcheck.debug.store."
private const val DEBUG_SECRET_KEY = "com.google.firebase.appcheck.debug.DEBUG_SECRET"
private const val RECAPTCHA_SITE_KEY_RES = "recaptcha_site_key"

fun configureAppCheck(context: Context, intent: Intent?) {
    try {
        if (FirebaseApp.getApps(context).isEmpty()) {
            FirebaseApp.initializeApp(context)
        }

        if (BuildConfig.DEBUG) {
            val debugToken = intent?.getStringExtra(DEBUG_TOKEN_EXTRA)
            if (!debugToken.isNullOrEmpty()) {
                val persistenceKey = FirebaseApp.getInstance().persistenceKey
                val prefs = context.getSharedPreferences(
                    "$DEBUG_STORE_PREFIX$persistenceKey",
                    Context.MODE_PRIVATE
                )
                prefs.edit()
                    .putString(DEBUG_SECRET_KEY, debugToken)
                    .commit()
                Log.d(TAG, "App Check debug secret configured successfully.")
            } else {
                Log.w(TAG, "No debug token found in Intent extra.")
            }

            FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
                DebugAppCheckProviderFactory.getInstance()
            )
            Log.d(TAG, "DebugAppCheckProviderFactory installed.")
        } else {
            val resId = context.resources.getIdentifier(
                RECAPTCHA_SITE_KEY_RES,
                "string",
                context.packageName
            )
            if (resId != 0) {
                val siteKey = context.getString(resId)
                if (siteKey.isNotBlank()) {
                    FirebaseAppCheck.getInstance().installAppCheckProviderFactory(
                        RecaptchaAppCheckProviderFactory.getInstance(siteKey)
                    )
                    Log.d(TAG, "RecaptchaAppCheckProviderFactory installed.")
                } else {
                    Log.e(TAG, "recaptcha_site_key resource string is blank.")
                }
            } else {
                Log.e(TAG, "recaptcha_site_key string resource not found in package.")
            }
        }
    } catch (e: Exception) {
        Log.e(TAG, "Failed to initialize Firebase App Check", e)
    }
}
```

## Archivo: `app/src/main/java/com/example/data/remote/FirebaseAuthHelper.kt`

```kotlin
package com.example.data.remote

import android.app.Activity
import android.content.Context
import android.util.Log
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.credentials.exceptions.NoCredentialException
import com.example.R
import com.google.android.libraries.identity.googleid.GetGoogleIdOption
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.Companion.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull

private const val AUTH_TAG = "Auth"

fun FirebaseAuth.authStateFlow(): Flow<FirebaseUser?> = callbackFlow {
    val listener = FirebaseAuth.AuthStateListener { auth ->
        trySend(auth.currentUser)
    }
    addAuthStateListener(listener)
    awaitClose { removeAuthStateListener(listener) }
}

fun attemptAutoSignIn(
    context: Context,
    credentialManager: CredentialManager,
    onAuthSuccess: () -> Unit,
    onUnauthenticated: () -> Unit,
    scope: CoroutineScope
) {
    if (Firebase.auth.currentUser != null) {
        onAuthSuccess()
        return
    }
    val clientId = try {
        context.getString(R.string.default_web_client_id)
    } catch (_: Exception) {
        onUnauthenticated()
        return
    }
    val googleIdOption = GetGoogleIdOption.Builder()
        .setFilterByAuthorizedAccounts(true)
        .setServerClientId(clientId)
        .setAutoSelectEnabled(true)
        .build()
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(googleIdOption)
        .build()
    scope.launch {
        try {
            val result = withTimeoutOrNull(2500L) {
                credentialManager.getCredential(context, request)
            }
            val cred = result?.credential
            if (cred is CustomCredential && cred.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                val token = GoogleIdTokenCredential.createFrom(cred.data).idToken
                Firebase.auth.signInWithCredential(GoogleAuthProvider.getCredential(token, null)).await()
                onAuthSuccess()
            } else {
                onUnauthenticated()
            }
        } catch (_: NoCredentialException) {
            onUnauthenticated()
        } catch (_: Exception) {
            onUnauthenticated()
        }
    }
}

fun onGoogleSignInClicked(
    context: Context,
    credentialManager: CredentialManager,
    onAuthSuccess: () -> Unit,
    onAuthError: (String) -> Unit,
    scope: CoroutineScope,
    onAuthCancelled: () -> Unit = {}
) {
    val clientId = try {
        context.getString(R.string.default_web_client_id)
    } catch (_: Exception) {
        onAuthError("Falta configuración de Google Sign-In (default_web_client_id)")
        return
    }
    val signInOption = GetSignInWithGoogleOption.Builder(serverClientId = clientId).build()
    val request = GetCredentialRequest.Builder()
        .addCredentialOption(signInOption)
        .build()
    scope.launch {
        try {
            val activity = context as? Activity
                ?: throw IllegalStateException("Se requiere un contexto Activity para iniciar sesión.")
            val cred = credentialManager.getCredential(activity, request).credential
            if (cred is CustomCredential && cred.type == TYPE_GOOGLE_ID_TOKEN_CREDENTIAL) {
                val token = GoogleIdTokenCredential.createFrom(cred.data).idToken
                Firebase.auth.signInWithCredential(GoogleAuthProvider.getCredential(token, null)).await()
                onAuthSuccess()
            } else {
                onAuthError("Tipo de credencial inesperado.")
            }
        } catch (e: GetCredentialCancellationException) {
            Log.w(AUTH_TAG, "Google Sign-In flow cancelled or dismissed: ${e.message}", e)
            onAuthCancelled()
        } catch (e: NoCredentialException) {
            Log.w(AUTH_TAG, "No Google credential available on device: ${e.message}")
            onAuthError("No se encontró una cuenta de Google configurada en este dispositivo.")
        } catch (e: Exception) {
            Log.e(AUTH_TAG, "Google Sign-In failed", e)
            onAuthError(e.localizedMessage ?: "No se pudo iniciar sesión con Google.")
        }
    }
}

fun signOutUser(
    credentialManager: CredentialManager,
    scope: CoroutineScope,
    onBeforeSignOut: () -> Unit = {},
    onSignOutComplete: () -> Unit = {}
) {
    scope.launch {
        withContext(NonCancellable) {
            try {
                onBeforeSignOut()
                credentialManager.clearCredentialState(ClearCredentialStateRequest())
            } catch (e: Exception) {
                Log.w(AUTH_TAG, "Failed to clear credential state: ${e.message}")
            } finally {
                Firebase.auth.signOut()
                onSignOutComplete()
            }
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/data/remote/FirestoreErrorHandler.kt`

```kotlin
package com.example.data.remote

import android.util.Log
import com.google.firebase.Firebase
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import org.json.JSONArray
import org.json.JSONObject

enum class OperationType(val value: String) {
    CREATE("create"),
    UPDATE("update"),
    DELETE("delete"),
    LIST("list"),
    GET("get"),
    WRITE("write"),
}

fun handleFirestoreError(
    exception: Throwable,
    operationType: OperationType,
    path: String?
): String {
    val causes = generateSequence(exception) { it.cause }
    val rootError = causes.firstOrNull { it is FirebaseFirestoreException }
        ?: causes.firstOrNull { it !is CancellationException }
        ?: exception

    val currentUser = Firebase.auth.currentUser
    val providerInfoList = currentUser?.providerData?.map { provider ->
        JSONObject().apply {
            put("providerId", provider.providerId)
            put("email", provider.email)
        }
    } ?: emptyList()

    val authInfoJson = JSONObject().apply {
        put("userId", currentUser?.uid)
        put("email", currentUser?.email)
        put("emailVerified", currentUser?.isEmailVerified)
        put("tenantId", currentUser?.tenantId)
        put("providerInfo", JSONArray(providerInfoList))
    }

    val errorInfoJson = JSONObject().apply {
        put("error", rootError.message ?: rootError.toString())
        put("operationType", operationType.value)
        put("path", path)
        put("authInfo", authInfoJson)
    }

    val jsonString = errorInfoJson.toString()
    Log.e("FirestoreError", "Firestore Error: $jsonString")
    return jsonString
}
```

## Archivo: `app/src/main/java/com/example/data/remote/FirestoreModels.kt`

```kotlin
package com.example.data.remote

import androidx.annotation.Keep
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

enum class LegalQueryMode(val label: String, val modelLabel: String) {
    SEARCH_GROUNDING("Fuentes Web CSJ/BACN", "gemini-4-hydrogen"),
    HIGH_THINKING("Pensamiento Profundo", "gemini-4-carbon");

    companion object {
        fun safeFrom(raw: String): LegalQueryMode =
            entries.firstOrNull { it.name == raw } ?: SEARCH_GROUNDING
    }
}

@Keep
@IgnoreExtraProperties
data class ConversationRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val fuero: String = "General",
    val mode: String = LegalQueryMode.SEARCH_GROUNDING.name,
    val lastPreview: String = "",
    val messageCount: Long = 0L,
    val caseId: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ChatMessageRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val conversationId: String = "",
    val role: String = "USER",
    val text: String = "",
    val thinkingSummary: String? = null,
    val modelUsed: String = "",
    val citations: List<String> = emptyList(),
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class SavedCitationRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val fuero: String = "",
    val sourceName: String = "",
    val sourceUrl: String = "",
    val excerpt: String = "",
    val academicNote: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CustomDocumentRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val title: String = "",
    val fuero: String = "",
    val sourceType: String = "IMPORTADO",
    val chunkCount: Long = 1L,
    val charCount: Long = 0L,
    val summary: String = "",
    val caseId: String? = null,
    val confidentiality: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class LegalCaseRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val caratula: String = "",
    val clientName: String = "",
    val counterparty: String = "",
    val court: String = "",
    val caseNumber: String = "",
    val fuero: String = "Civil y Comercial",
    val status: String = "ACTIVO",
    val confidentiality: String = "CONFIDENCIAL",
    val factsSummary: String = "",
    val claims: String = "",
    val defenses: String = "",
    val evidenceNotes: String = "",
    val conflictCheckNote: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CaseActionRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val caseId: String = "",
    val actionType: String = "ACTUACION",
    val title: String = "",
    val notes: String = "",
    val actionDateLabel: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class LegalDraftRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val caseId: String? = null,
    val templateKey: String = "demanda_civil",
    val title: String = "",
    val fuero: String = "Civil y Comercial",
    val content: String = "",
    val status: String = "BORRADOR",
    val version: Long = 1L,
    val sourcesSummary: String = "",
    val reviewNotes: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class LegalTaskRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val caseId: String? = null,
    val title: String = "",
    val taskType: String = "PLAZO",
    val ruleName: String = "",
    val baseDateEpochMs: Long = 0L,
    val dueDateEpochMs: Long = 0L,
    val businessDays: Long = 0L,
    val urgency: String = "MEDIA",
    val completed: Boolean = false,
    val notes: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class AuditLogRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val actionType: String = "CONSULTA_RAG",
    val summary: String = "",
    val details: String = "",
    val sourceRefs: String = "",
    val targetId: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class ClientLeadRecord(
    @DocumentId val id: String = "",
    val userId: String = "",
    val clientName: String = "",
    val contactInfo: String = "",
    val legalArea: String = "Civil y Comercial",
    val description: String = "",
    val urgency: String = "NORMAL",
    val aiSummary: String = "",
    val aiGuidance: String = "",
    val status: String = "NUEVO",
    val linkedCaseId: String? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)
```

## Archivo: `app/src/main/java/com/example/data/remote/LegalFirestoreRepository.kt`

```kotlin
package com.example.data.remote

import android.content.Context
import com.example.R
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.auth
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.snapshots
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.tasks.await

class LegalFirestoreRepository(
    private val db: FirebaseFirestore,
    private val auth: FirebaseAuth = Firebase.auth
) {
    constructor(context: Context) : this(
        FirebaseFirestore.getInstance(
            context.applicationContext.getString(R.string.firestore_database_id)
        )
    )

    private fun requireUserId(): String {
        return auth.currentUser?.uid
            ?: throw IllegalStateException("Debes iniciar sesión con Google antes de acceder a Firestore.")
    }

    private fun <T> observeUserCollection(
        userId: String,
        collectionName: String,
        orderField: String = "updatedAt",
        direction: Query.Direction = Query.Direction.DESCENDING,
        clazz: Class<T>
    ): Flow<List<T>> = flow {
        require(userId.isNotBlank()) { "El identificador de usuario no puede estar vacío." }
        val path = "users/$userId/$collectionName"
        emitAll(
            db.collection("users").document(userId).collection(collectionName)
                .orderBy(orderField, direction)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        clazz,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeConversations(userId: String): Flow<List<ConversationRecord>> =
        observeUserCollection(userId, "conversations", "updatedAt", Query.Direction.DESCENDING, ConversationRecord::class.java)

    fun observeMessages(userId: String, conversationId: String): Flow<List<ChatMessageRecord>> = flow {
        require(userId.isNotBlank() && conversationId.isNotBlank())
        val path = "users/$userId/conversations/$conversationId/messages"
        emitAll(
            db.collection("users").document(userId)
                .collection("conversations").document(conversationId)
                .collection("messages")
                .orderBy("createdAt", Query.Direction.ASCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        ChatMessageRecord::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeSavedCitations(userId: String): Flow<List<SavedCitationRecord>> =
        observeUserCollection(userId, "savedCitations", "createdAt", Query.Direction.DESCENDING, SavedCitationRecord::class.java)

    fun observeCustomDocuments(userId: String): Flow<List<CustomDocumentRecord>> =
        observeUserCollection(userId, "customDocuments", "createdAt", Query.Direction.DESCENDING, CustomDocumentRecord::class.java)

    fun observeCases(userId: String): Flow<List<LegalCaseRecord>> =
        observeUserCollection(userId, "cases", "updatedAt", Query.Direction.DESCENDING, LegalCaseRecord::class.java)

    fun observeCaseActions(userId: String, caseId: String): Flow<List<CaseActionRecord>> = flow {
        require(userId.isNotBlank() && caseId.isNotBlank())
        val path = "users/$userId/cases/$caseId/actions"
        emitAll(
            db.collection("users").document(userId)
                .collection("cases").document(caseId)
                .collection("actions")
                .orderBy("createdAt", Query.Direction.DESCENDING)
                .snapshots()
                .map { snapshot ->
                    snapshot.toObjects(
                        CaseActionRecord::class.java,
                        DocumentSnapshot.ServerTimestampBehavior.ESTIMATE
                    )
                }
                .catch { error ->
                    val firestoreError = generateSequence(error) { it.cause }
                        .filterIsInstance<FirebaseFirestoreException>()
                        .firstOrNull()
                    if (firestoreError == null && error is CancellationException) throw error
                    val exceptionToLog = firestoreError ?: (error as? Exception)
                    if (exceptionToLog != null && auth.currentUser?.uid == userId) {
                        handleFirestoreError(exceptionToLog, OperationType.LIST, path)
                    }
                    throw error
                }
        )
    }

    fun observeLegalDrafts(userId: String): Flow<List<LegalDraftRecord>> =
        observeUserCollection(userId, "legalDrafts", "updatedAt", Query.Direction.DESCENDING, LegalDraftRecord::class.java)

    fun observeLegalTasks(userId: String): Flow<List<LegalTaskRecord>> =
        observeUserCollection(userId, "legalTasks", "dueDateEpochMs", Query.Direction.ASCENDING, LegalTaskRecord::class.java)

    fun observeAuditLogs(userId: String): Flow<List<AuditLogRecord>> =
        observeUserCollection(userId, "auditLogs", "createdAt", Query.Direction.DESCENDING, AuditLogRecord::class.java)

    fun observeClientLeads(userId: String): Flow<List<ClientLeadRecord>> =
        observeUserCollection(userId, "clientLeads", "updatedAt", Query.Direction.DESCENDING, ClientLeadRecord::class.java)

    suspend fun createConversation(
        title: String,
        fuero: String,
        mode: LegalQueryMode,
        lastPreview: String = "",
        caseId: String? = null
    ): Result<String> {
        var docPath = "users/unauthenticated/conversations"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("conversations").document()
            docPath = docRef.path
            val safeTitle = title.trim().ifEmpty { "Consulta jurídica" }.take(140)
            val safeFuero = fuero.trim().ifEmpty { "General" }.take(60)
            val safePreview = lastPreview.trim().take(300)
            val payload = mapOf(
                "userId" to uid,
                "title" to safeTitle,
                "fuero" to safeFuero,
                "mode" to mode.name,
                "lastPreview" to safePreview,
                "messageCount" to 0L,
                "caseId" to caseId?.trim()?.takeIf { it.isNotEmpty() }?.take(128),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null } as Map<String, Any>
            docRef.set(payload).await()
            Result.success(docRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun addMessage(
        conversationId: String,
        role: String,
        text: String,
        modelUsed: String,
        citations: List<String>,
        thinkingSummary: String? = null
    ): Result<String> {
        var docPath = "users/unauthenticated/conversations/$conversationId/messages"
        return try {
            val uid = requireUserId()
            require(conversationId.isNotBlank())
            val convRef = db.collection("users").document(uid)
                .collection("conversations").document(conversationId)
            val msgRef = convRef.collection("messages").document()
            docPath = msgRef.path

            val cleanText = text.trim().ifEmpty { "Sin contenido" }.take(20000)
            val cleanCitations = citations.map { it.trim().take(500) }.filter { it.isNotEmpty() }.take(15)
            val cleanThinking = thinkingSummary?.trim()?.takeIf { it.isNotEmpty() }?.take(8000)
            val payload = mapOf(
                "userId" to uid,
                "conversationId" to conversationId,
                "role" to if (role == "ASSISTANT") "ASSISTANT" else "USER",
                "text" to cleanText,
                "thinkingSummary" to cleanThinking,
                "modelUsed" to modelUsed.trim().ifEmpty { "gemini-4-hydrogen" }.take(80),
                "citations" to cleanCitations,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null } as Map<String, Any>

            msgRef.set(payload).await()
            convRef.update(
                mapOf(
                    "lastPreview" to cleanText.take(280),
                    "messageCount" to FieldValue.increment(1L),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(msgRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateConversationMode(
        conversationId: String,
        mode: LegalQueryMode,
        fuero: String
    ): Result<Unit> {
        var docPath = "users/unauthenticated/conversations/$conversationId"
        return try {
            val uid = requireUserId()
            val convRef = db.collection("users").document(uid)
                .collection("conversations").document(conversationId)
            docPath = convRef.path
            convRef.update(
                mapOf(
                    "mode" to mode.name,
                    "fuero" to fuero.trim().ifEmpty { "General" }.take(60),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteConversation(conversationId: String): Result<Unit> {
        var docPath = "users/unauthenticated/conversations/$conversationId"
        return try {
            val uid = requireUserId()
            val convRef = db.collection("users").document(uid)
                .collection("conversations").document(conversationId)
            docPath = convRef.path
            val messagesSnap = convRef.collection("messages").get().await()
            messagesSnap.documents.forEach { it.reference.delete().await() }
            convRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveCitation(
        title: String,
        fuero: String,
        sourceName: String,
        sourceUrl: String,
        excerpt: String,
        academicNote: String = ""
    ): Result<String> {
        var docPath = "users/unauthenticated/savedCitations"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("savedCitations").document()
            docPath = docRef.path
            val payload = mapOf(
                "userId" to uid,
                "title" to title.trim().ifEmpty { "Cita jurídica" }.take(180),
                "fuero" to fuero.trim().ifEmpty { "General" }.take(60),
                "sourceName" to sourceName.trim().ifEmpty { "LexIAPY" }.take(120),
                "sourceUrl" to sourceUrl.trim().take(500),
                "excerpt" to excerpt.trim().ifEmpty { "Sin extracto" }.take(4000),
                "academicNote" to academicNote.trim().take(2000),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(docRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteCitation(citationId: String): Result<Unit> {
        var docPath = "users/unauthenticated/savedCitations/$citationId"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid)
                .collection("savedCitations").document(citationId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveCustomDocumentMetadata(
        documentId: String,
        title: String,
        fuero: String,
        sourceType: String,
        chunkCount: Long,
        charCount: Long,
        summary: String,
        caseId: String? = null,
        confidentiality: String? = null
    ): Result<Unit> {
        var docPath = "users/unauthenticated/customDocuments/$documentId"
        return try {
            val uid = requireUserId()
            val safeId = documentId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(120)
            val docRef = db.collection("users").document(uid)
                .collection("customDocuments").document(safeId)
            docPath = docRef.path
            val safeSourceType = if (sourceType in listOf("IMPORTADO", "TEXTO", "ESTRUCTURA")) {
                sourceType
            } else {
                "IMPORTADO"
            }
            val safeConf = confidentiality?.takeIf { it in listOf("ESTANDAR", "CONFIDENCIAL", "RESERVADO") }
            val payload = mapOf(
                "userId" to uid,
                "title" to title.trim().ifEmpty { "Documento jurídico" }.take(180),
                "fuero" to fuero.trim().ifEmpty { "General" }.take(60),
                "sourceType" to safeSourceType,
                "chunkCount" to chunkCount.coerceIn(1L, 500L),
                "charCount" to charCount.coerceIn(1L, 2_000_000L),
                "summary" to summary.trim().take(1000),
                "caseId" to caseId?.trim()?.takeIf { it.isNotEmpty() }?.take(128),
                "confidentiality" to safeConf,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null } as Map<String, Any>
            docRef.set(payload).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteCustomDocumentMetadata(documentId: String): Result<Unit> {
        var docPath = "users/unauthenticated/customDocuments/$documentId"
        return try {
            val uid = requireUserId()
            val safeId = documentId.replace(Regex("[^a-zA-Z0-9_\\-]"), "_").take(120)
            val docRef = db.collection("users").document(uid)
                .collection("customDocuments").document(safeId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveLegalCase(
        existingCaseId: String? = null,
        caratula: String,
        clientName: String,
        counterparty: String,
        court: String,
        caseNumber: String,
        fuero: String,
        status: String,
        confidentiality: String,
        factsSummary: String,
        claims: String,
        defenses: String,
        evidenceNotes: String,
        conflictCheckNote: String
    ): Result<String> {
        var docPath = "users/unauthenticated/cases"
        return try {
            val uid = requireUserId()
            val col = db.collection("users").document(uid).collection("cases")
            val isUpdate = !existingCaseId.isNullOrBlank()
            val docRef = if (isUpdate) col.document(existingCaseId!!) else col.document()
            docPath = docRef.path

            val safeStatus = if (status in listOf("ACTIVO", "EN_TRAMITE", "PROBATORIA", "PARA_SENTENCIA", "ARCHIVADO")) status else "ACTIVO"
            val safeConf = if (confidentiality in listOf("ESTANDAR", "CONFIDENCIAL", "RESERVADO")) confidentiality else "CONFIDENCIAL"

            if (isUpdate) {
                docRef.update(
                    mapOf(
                        "caratula" to caratula.trim().ifEmpty { "Expediente sin carátula" }.take(200),
                        "clientName" to clientName.trim().ifEmpty { "Cliente" }.take(140),
                        "counterparty" to counterparty.trim().take(140),
                        "court" to court.trim().take(140),
                        "caseNumber" to caseNumber.trim().take(80),
                        "fuero" to fuero.trim().ifEmpty { "Civil y Comercial" }.take(60),
                        "status" to safeStatus,
                        "confidentiality" to safeConf,
                        "factsSummary" to factsSummary.trim().take(8000),
                        "claims" to claims.trim().take(4000),
                        "defenses" to defenses.trim().take(4000),
                        "evidenceNotes" to evidenceNotes.trim().take(4000),
                        "conflictCheckNote" to conflictCheckNote.trim().take(500),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            } else {
                docRef.set(
                    mapOf(
                        "userId" to uid,
                        "caratula" to caratula.trim().ifEmpty { "Expediente sin carátula" }.take(200),
                        "clientName" to clientName.trim().ifEmpty { "Cliente" }.take(140),
                        "counterparty" to counterparty.trim().take(140),
                        "court" to court.trim().take(140),
                        "caseNumber" to caseNumber.trim().take(80),
                        "fuero" to fuero.trim().ifEmpty { "Civil y Comercial" }.take(60),
                        "status" to safeStatus,
                        "confidentiality" to safeConf,
                        "factsSummary" to factsSummary.trim().take(8000),
                        "claims" to claims.trim().take(4000),
                        "defenses" to defenses.trim().take(4000),
                        "evidenceNotes" to evidenceNotes.trim().take(4000),
                        "conflictCheckNote" to conflictCheckNote.trim().take(500),
                        "createdAt" to FieldValue.serverTimestamp(),
                        "updatedAt" to FieldValue.serverTimestamp()
                    )
                ).await()
            }
            Result.success(docRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteLegalCase(caseId: String): Result<Unit> {
        var docPath = "users/unauthenticated/cases/$caseId"
        return try {
            val uid = requireUserId()
            val caseRef = db.collection("users").document(uid).collection("cases").document(caseId)
            docPath = caseRef.path
            val actionsSnap = caseRef.collection("actions").get().await()
            actionsSnap.documents.forEach { it.reference.delete().await() }
            caseRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun addCaseAction(
        caseId: String,
        actionType: String,
        title: String,
        notes: String,
        actionDateLabel: String
    ): Result<String> {
        var docPath = "users/unauthenticated/cases/$caseId/actions"
        return try {
            val uid = requireUserId()
            require(caseId.isNotBlank())
            val actionRef = db.collection("users").document(uid)
                .collection("cases").document(caseId)
                .collection("actions").document()
            docPath = actionRef.path
            val safeType = if (actionType in listOf("ACTUACION", "ESCRITO", "AUDIENCIA", "NOTIFICACION", "RESOLUCION")) actionType else "ACTUACION"
            actionRef.set(
                mapOf(
                    "userId" to uid,
                    "caseId" to caseId,
                    "actionType" to safeType,
                    "title" to title.trim().ifEmpty { "Actuación procesal" }.take(180),
                    "notes" to notes.trim().take(4000),
                    "actionDateLabel" to actionDateLabel.trim().ifEmpty { "Hoy" }.take(40),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(actionRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveLegalDraft(
        existingDraftId: String? = null,
        caseId: String? = null,
        templateKey: String,
        title: String,
        fuero: String,
        content: String,
        status: String,
        version: Long,
        sourcesSummary: String,
        reviewNotes: String
    ): Result<String> {
        var docPath = "users/unauthenticated/legalDrafts"
        return try {
            val uid = requireUserId()
            val col = db.collection("users").document(uid).collection("legalDrafts")
            val isUpdate = !existingDraftId.isNullOrBlank()
            val docRef = if (isUpdate) col.document(existingDraftId!!) else col.document()
            docPath = docRef.path

            val safeStatus = if (status in listOf("BORRADOR", "EN_REVISION", "APROBADO")) status else "BORRADOR"
            val safeCaseId = caseId?.trim()?.takeIf { it.isNotEmpty() }?.take(128)
            val safeContent = content.trim().ifEmpty { "Contenido en preparación" }.take(30000)

            if (isUpdate) {
                val updateMap = mutableMapOf<String, Any>(
                    "templateKey" to templateKey.trim().ifEmpty { "libre" }.take(80),
                    "title" to title.trim().ifEmpty { "Borrador jurídico" }.take(180),
                    "fuero" to fuero.trim().ifEmpty { "Civil y Comercial" }.take(60),
                    "content" to safeContent,
                    "status" to safeStatus,
                    "version" to version.coerceIn(1L, 500L),
                    "sourcesSummary" to sourcesSummary.trim().take(3000),
                    "reviewNotes" to reviewNotes.trim().take(2000),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
                if (safeCaseId != null) updateMap["caseId"] = safeCaseId
                docRef.update(updateMap).await()
            } else {
                val payload = mapOf(
                    "userId" to uid,
                    "caseId" to safeCaseId,
                    "templateKey" to templateKey.trim().ifEmpty { "libre" }.take(80),
                    "title" to title.trim().ifEmpty { "Borrador jurídico" }.take(180),
                    "fuero" to fuero.trim().ifEmpty { "Civil y Comercial" }.take(60),
                    "content" to safeContent,
                    "status" to safeStatus,
                    "version" to version.coerceIn(1L, 500L),
                    "sourcesSummary" to sourcesSummary.trim().take(3000),
                    "reviewNotes" to reviewNotes.trim().take(2000),
                    "createdAt" to FieldValue.serverTimestamp(),
                    "updatedAt" to FieldValue.serverTimestamp()
                ).filterValues { it != null } as Map<String, Any>
                docRef.set(payload).await()
            }
            Result.success(docRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.WRITE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateDraftStatus(draftId: String, status: String, reviewNotes: String): Result<Unit> {
        var docPath = "users/unauthenticated/legalDrafts/$draftId"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("legalDrafts").document(draftId)
            docPath = docRef.path
            val safeStatus = if (status in listOf("BORRADOR", "EN_REVISION", "APROBADO")) status else "EN_REVISION"
            docRef.update(
                mapOf(
                    "status" to safeStatus,
                    "reviewNotes" to reviewNotes.trim().take(2000),
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteLegalDraft(draftId: String): Result<Unit> {
        var docPath = "users/unauthenticated/legalDrafts/$draftId"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("legalDrafts").document(draftId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveLegalTask(
        caseId: String? = null,
        title: String,
        taskType: String,
        ruleName: String,
        baseDateEpochMs: Long,
        dueDateEpochMs: Long,
        businessDays: Long,
        urgency: String,
        notes: String
    ): Result<String> {
        var docPath = "users/unauthenticated/legalTasks"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("legalTasks").document()
            docPath = docRef.path
            val safeType = if (taskType in listOf("PLAZO", "TAREA", "AUDIENCIA")) taskType else "TAREA"
            val safeUrgency = if (urgency in listOf("CRITICA", "ALTA", "MEDIA", "BAJA")) urgency else "MEDIA"
            val payload = mapOf(
                "userId" to uid,
                "caseId" to caseId?.trim()?.takeIf { it.isNotEmpty() }?.take(128),
                "title" to title.trim().ifEmpty { "Plazo / Tarea jurídica" }.take(180),
                "taskType" to safeType,
                "ruleName" to ruleName.trim().take(120),
                "baseDateEpochMs" to baseDateEpochMs.coerceAtLeast(0L),
                "dueDateEpochMs" to dueDateEpochMs.coerceAtLeast(0L),
                "businessDays" to businessDays.coerceIn(0L, 3650L),
                "urgency" to safeUrgency,
                "completed" to false,
                "notes" to notes.trim().take(2000),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null } as Map<String, Any>
            docRef.set(payload).await()
            Result.success(docRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun toggleTaskCompleted(taskId: String, completed: Boolean): Result<Unit> {
        var docPath = "users/unauthenticated/legalTasks/$taskId"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("legalTasks").document(taskId)
            docPath = docRef.path
            docRef.update(
                mapOf(
                    "completed" to completed,
                    "updatedAt" to FieldValue.serverTimestamp()
                )
            ).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteLegalTask(taskId: String): Result<Unit> {
        var docPath = "users/unauthenticated/legalTasks/$taskId"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("legalTasks").document(taskId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun logAuditEvent(
        actionType: String,
        summary: String,
        details: String = "",
        sourceRefs: String = "",
        targetId: String? = null
    ): Result<String> {
        var docPath = "users/unauthenticated/auditLogs"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("auditLogs").document()
            docPath = docRef.path
            val allowedTypes = setOf(
                "CONSULTA_RAG", "VERIFICACION_CITA", "REPORTE_CITA",
                "BORRADOR_GENERADO", "BORRADOR_APROBADO", "ANALISIS_CONTRATO",
                "COMPARACION_DOC", "AUDIENCIA_PREP", "EXPORTACION",
                "ELIMINACION_DATOS", "EXPEDIENTE", "CAPTACION"
            )
            val safeType = if (actionType in allowedTypes) actionType else "CONSULTA_RAG"
            val payload = mapOf(
                "userId" to uid,
                "actionType" to safeType,
                "summary" to summary.trim().ifEmpty { "Evento de auditoría" }.take(240),
                "details" to details.trim().take(2000),
                "sourceRefs" to sourceRefs.trim().take(1500),
                "targetId" to targetId?.trim()?.takeIf { it.isNotEmpty() }?.take(128),
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            ).filterValues { it != null } as Map<String, Any>
            docRef.set(payload).await()
            Result.success(docRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun saveClientLead(
        clientName: String,
        contactInfo: String,
        legalArea: String,
        description: String,
        urgency: String,
        aiSummary: String,
        aiGuidance: String,
        status: String
    ): Result<String> {
        var docPath = "users/unauthenticated/clientLeads"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("clientLeads").document()
            docPath = docRef.path
            val safeUrgency = if (urgency in listOf("URGENTE", "NORMAL", "CONSULTIVA")) urgency else "NORMAL"
            val safeStatus = if (status in listOf("NUEVO", "DIAGNOSTICADO", "AGENDADO", "CONVERTIDO", "DESCARTADO")) status else "DIAGNOSTICADO"
            val payload = mapOf(
                "userId" to uid,
                "clientName" to clientName.trim().ifEmpty { "Consultante" }.take(140),
                "contactInfo" to contactInfo.trim().take(140),
                "legalArea" to legalArea.trim().ifEmpty { "Civil y Comercial" }.take(60),
                "description" to description.trim().ifEmpty { "Consulta inicial" }.take(6000),
                "urgency" to safeUrgency,
                "aiSummary" to aiSummary.trim().take(4000),
                "aiGuidance" to aiGuidance.trim().take(4000),
                "status" to safeStatus,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp()
            )
            docRef.set(payload).await()
            Result.success(docRef.id)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.CREATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun updateClientLeadStatus(
        leadId: String,
        status: String,
        linkedCaseId: String? = null
    ): Result<Unit> {
        var docPath = "users/unauthenticated/clientLeads/$leadId"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("clientLeads").document(leadId)
            docPath = docRef.path
            val safeStatus = if (status in listOf("NUEVO", "DIAGNOSTICADO", "AGENDADO", "CONVERTIDO", "DESCARTADO")) status else "DIAGNOSTICADO"
            val updateMap = mutableMapOf<String, Any>(
                "status" to safeStatus,
                "updatedAt" to FieldValue.serverTimestamp()
            )
            val cleanCase = linkedCaseId?.trim()?.takeIf { it.isNotEmpty() }?.take(128)
            if (cleanCase != null) updateMap["linkedCaseId"] = cleanCase
            docRef.update(updateMap).await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.UPDATE, docPath)
            Result.failure(e)
        }
    }

    suspend fun deleteClientLead(leadId: String): Result<Unit> {
        var docPath = "users/unauthenticated/clientLeads/$leadId"
        return try {
            val uid = requireUserId()
            val docRef = db.collection("users").document(uid).collection("clientLeads").document(leadId)
            docPath = docRef.path
            docRef.delete().await()
            Result.success(Unit)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }

    suspend fun purgeAuditLogs(): Result<Int> {
        var docPath = "users/unauthenticated/auditLogs"
        return try {
            val uid = requireUserId()
            val col = db.collection("users").document(uid).collection("auditLogs")
            docPath = col.path
            val snap = col.get().await()
            snap.documents.forEach { it.reference.delete().await() }
            Result.success(snap.size())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            handleFirestoreError(e, OperationType.DELETE, docPath)
            Result.failure(e)
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/ChatViewModel.kt`

```kotlin
package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.Schema
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout
import org.json.JSONObject

data class StructuredLegalAnswer(
    val titulo: String,
    val resumenEjecutivo: String,
    val normativaAplicable: List<String>,
    val analisisJuridico: String,
    val fuentesOficiales: List<String>,
    val advertenciaAcademica: String
)

data class StructuredChatMessage(
    val id: String,
    val isFromUser: Boolean,
    val rawText: String,
    val structuredAnswer: StructuredLegalAnswer? = null
)

sealed interface ChatUiState {
    data object Idle : ChatUiState
    data class Loading(val pendingMessages: List<StructuredChatMessage>) : ChatUiState
    data class Success(val messages: List<StructuredChatMessage>) : ChatUiState
    data class Error(
        val message: String,
        val previousMessages: List<StructuredChatMessage>
    ) : ChatUiState
}

class ChatViewModel : ViewModel() {

    private companion object {
        const val TAG = "ChatViewModel"
        const val MODEL_NAME = "gemini-4-hydrogen"
        const val TIMEOUT_MS = 60_000L
    }

    private val legalResponseSchema = Schema.obj(
        properties = mapOf(
            "titulo" to Schema.string(description = "Título jurídico breve de la consulta en castellano"),
            "resumenEjecutivo" to Schema.string(description = "Síntesis directa de la respuesta jurídica"),
            "normativaAplicable" to Schema.array(
                items = Schema.string(),
                description = "Lista de artículos, leyes y códigos paraguayos aplicables"
            ),
            "analisisJuridico" to Schema.string(description = "Desarrollo doctrinal, procesal y sistemático"),
            "fuentesOficiales" to Schema.array(
                items = Schema.string(),
                description = "Referencias oficiales de BACN, Poder Judicial o Corte Suprema de Justicia"
            ),
            "advertenciaAcademica" to Schema.string(description = "Nota de alcance académico")
        ),
        optionalProperties = listOf("advertenciaAcademica")
    )

    private val structuredModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            generationConfig = generationConfig {
                temperature = 0.2f
                responseMimeType = "application/json"
                responseSchema = legalResponseSchema
            },
            systemInstruction = content {
                text(
                    """
                    Eres LexIAPY Chat en modo Dictamen Jurídico Estructurado, especializado exclusivamente en la legislación, códigos vigentes y jurisprudencia de la República del Paraguay.
                    Responde siempre en castellano jurídico académico y preciso.
                    Cita únicamente artículos y leyes existentes del ordenamiento paraguayo (Constitución Nacional, Código Civil Ley 1183/85, Código Procesal Civil Ley 1337/88, Código Penal Ley 1160/97, Código del Trabajo Ley 213/93, Acordadas CSJ) e incluye como fuentes portales oficiales (bacn.gov.py, pj.gov.py, csj.gov.py).
                    """.trimIndent()
                )
            }
        )
    }

    private val chatSession by lazy { structuredModel.startChat() }

    private val messageHistory = mutableListOf<StructuredChatMessage>()
    private var lastFailedPrompt: String? = null

    private val _uiState = MutableStateFlow<ChatUiState>(ChatUiState.Idle)
    val uiState: StateFlow<ChatUiState> = _uiState.asStateFlow()

    fun sendLegalQuery(rawQuery: String, fuero: String = "General") {
        val query = rawQuery.trim()
        if (query.isEmpty() || _uiState.value is ChatUiState.Loading) return

        val userMsg = StructuredChatMessage(
            id = "u_${System.currentTimeMillis()}",
            isFromUser = true,
            rawText = query
        )
        messageHistory.add(userMsg)
        lastFailedPrompt = query

        executeStructuredCall(
            promptForModel = "Fuero / Materia: $fuero\nConsulta jurídica académica: $query"
        )
    }

    fun retryLastQuery(fuero: String = "General") {
        val retryPrompt = lastFailedPrompt ?: return
        if (_uiState.value is ChatUiState.Loading) return
        executeStructuredCall(
            promptForModel = "Fuero / Materia: $fuero\nConsulta jurídica académica: $retryPrompt"
        )
    }

    fun clearConversation() {
        messageHistory.clear()
        lastFailedPrompt = null
        _uiState.value = ChatUiState.Idle
    }

    private fun executeStructuredCall(promptForModel: String) {
        viewModelScope.launch {
            _uiState.value = ChatUiState.Loading(messageHistory.toList())
            try {
                val response = withTimeout(TIMEOUT_MS) {
                    chatSession.sendMessage(promptForModel)
                }
                val jsonString = response.text
                    ?: throw IllegalStateException("El modelo devolvió una respuesta JSON vacía.")

                val parsed = parseStructuredAnswer(jsonString)
                val assistantMsg = StructuredChatMessage(
                    id = "a_${System.currentTimeMillis()}",
                    isFromUser = false,
                    rawText = buildPlainSummary(parsed),
                    structuredAnswer = parsed
                )
                messageHistory.add(assistantMsg)
                lastFailedPrompt = null
                _uiState.value = ChatUiState.Success(messageHistory.toList())
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Structured legal query timed out after 60s", e)
                _uiState.value = ChatUiState.Error(
                    message = "La consulta superó el tiempo límite de 60 segundos. Intenta nuevamente.",
                    previousMessages = messageHistory.toList()
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Structured legal query failed", e)
                _uiState.value = ChatUiState.Error(
                    message = e.localizedMessage ?: "No se pudo procesar la consulta legal estructurada.",
                    previousMessages = messageHistory.toList()
                )
            }
        }
    }

    private fun parseStructuredAnswer(jsonString: String): StructuredLegalAnswer {
        val json = JSONObject(jsonString)
        val normasArray = json.optJSONArray("normativaAplicable")
        val normas = if (normasArray != null) {
            (0 until normasArray.length()).mapNotNull { idx ->
                normasArray.optString(idx).takeIf { it.isNotBlank() }
            }
        } else {
            emptyList()
        }

        val fuentesArray = json.optJSONArray("fuentesOficiales")
        val fuentes = if (fuentesArray != null) {
            (0 until fuentesArray.length()).mapNotNull { idx ->
                fuentesArray.optString(idx).takeIf { it.isNotBlank() }
            }
        } else {
            emptyList()
        }

        return StructuredLegalAnswer(
            titulo = json.optString("titulo", "Dictamen Jurídico"),
            resumenEjecutivo = json.optString("resumenEjecutivo", ""),
            normativaAplicable = normas,
            analisisJuridico = json.optString("analisisJuridico", ""),
            fuentesOficiales = fuentes,
            advertenciaAcademica = json.optString(
                "advertenciaAcademica",
                "Orientación jurídica académica basada en normativa paraguaya; no sustituye patrocinio letrado."
            )
        )
    }

    private fun buildPlainSummary(answer: StructuredLegalAnswer): String = buildString {
        appendLine(answer.titulo)
        appendLine()
        appendLine(answer.resumenEjecutivo)
        if (answer.normativaAplicable.isNotEmpty()) {
            appendLine()
            appendLine("Normativa aplicable:")
            answer.normativaAplicable.forEach { appendLine("• $it") }
        }
        appendLine()
        appendLine(answer.analisisJuridico)
    }.trim()
}
```

## Archivo: `app/src/main/java/com/example/ui/DespachoViewModel.kt`

```kotlin
package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.CaseExtractionReport
import com.example.data.ai.ContractReviewReport
import com.example.data.ai.DocumentComparisonReport
import com.example.data.ai.HearingPrepReport
import com.example.data.ai.LegalAiService
import com.example.data.catalog.DeadlineDayType
import com.example.data.catalog.DeadlineRuleSpec
import com.example.data.catalog.LegalTemplateSpec
import com.example.data.domain.CitationVerificationService
import com.example.data.domain.ConflictCheckResult
import com.example.data.domain.DeadlineCalculationResult
import com.example.data.domain.DiffSegment
import com.example.data.domain.ParaguayDeadlineCalculator
import com.example.data.local.LegalVectorRepository
import com.example.data.remote.AuditLogRecord
import com.example.data.remote.CaseActionRecord
import com.example.data.remote.ClientLeadRecord
import com.example.data.remote.LegalCaseRecord
import com.example.data.remote.LegalDraftRecord
import com.example.data.remote.LegalFirestoreRepository
import com.example.data.remote.LegalTaskRecord
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class DespachoViewModel(
    private val firestoreRepo: LegalFirestoreRepository,
    private val vectorRepo: LegalVectorRepository,
    private val aiService: LegalAiService,
    private val currentUserId: String
) : ViewModel() {

    private companion object {
        const val TAG = "DespachoViewModel"
        const val STOP_TIMEOUT_MS = 5000L
    }

    private fun Throwable.unwrapFirestoreError(): Throwable {
        val firestoreError = generateSequence(this) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && this is CancellationException) throw this
        return firestoreError ?: this
    }

    val casesState: StateFlow<UiState<List<LegalCaseRecord>>> =
        firestoreRepo.observeCases(currentUserId)
            .map<List<LegalCaseRecord>, UiState<List<LegalCaseRecord>>> { UiState.Success(it) }
            .catch { error ->
                val root = error.unwrapFirestoreError()
                Log.w(TAG, "Error observing cases", root)
                emit(UiState.Error(root.message ?: "Error al cargar expedientes."))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    private val _selectedTimelineCaseId = MutableStateFlow<String?>(null)
    val selectedTimelineCaseId: StateFlow<String?> = _selectedTimelineCaseId.asStateFlow()

    val caseActionsState: StateFlow<UiState<List<CaseActionRecord>>> =
        _selectedTimelineCaseId
            .flatMapLatest { caseId ->
                if (caseId.isNullOrBlank()) {
                    flowOf<UiState<List<CaseActionRecord>>>(UiState.Success(emptyList()))
                } else {
                    firestoreRepo.observeCaseActions(currentUserId, caseId)
                        .map<List<CaseActionRecord>, UiState<List<CaseActionRecord>>> { UiState.Success(it) }
                        .catch { error ->
                            val root = error.unwrapFirestoreError()
                            emit(UiState.Error(root.message ?: "Error al cargar actuaciones."))
                        }
                }
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Success(emptyList()))

    val draftsState: StateFlow<UiState<List<LegalDraftRecord>>> =
        firestoreRepo.observeLegalDrafts(currentUserId)
            .map<List<LegalDraftRecord>, UiState<List<LegalDraftRecord>>> { UiState.Success(it) }
            .catch { error ->
                val root = error.unwrapFirestoreError()
                emit(UiState.Error(root.message ?: "Error al cargar borradores."))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    val tasksState: StateFlow<UiState<List<LegalTaskRecord>>> =
        firestoreRepo.observeLegalTasks(currentUserId)
            .map<List<LegalTaskRecord>, UiState<List<LegalTaskRecord>>> { UiState.Success(it) }
            .catch { error ->
                val root = error.unwrapFirestoreError()
                emit(UiState.Error(root.message ?: "Error al cargar plazos y tareas."))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    val auditLogsState: StateFlow<UiState<List<AuditLogRecord>>> =
        firestoreRepo.observeAuditLogs(currentUserId)
            .map<List<AuditLogRecord>, UiState<List<AuditLogRecord>>> { UiState.Success(it) }
            .catch { error ->
                val root = error.unwrapFirestoreError()
                emit(UiState.Error(root.message ?: "Error al cargar auditoría."))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    val leadsState: StateFlow<UiState<List<ClientLeadRecord>>> =
        firestoreRepo.observeClientLeads(currentUserId)
            .map<List<ClientLeadRecord>, UiState<List<ClientLeadRecord>>> { UiState.Success(it) }
            .catch { error ->
                val root = error.unwrapFirestoreError()
                emit(UiState.Error(root.message ?: "Error al cargar prospectos."))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    // Productivity UI states
    private val _isBusyAi = MutableStateFlow(false)
    val isBusyAi: StateFlow<Boolean> = _isBusyAi.asStateFlow()

    private val _contractReport = MutableStateFlow<ContractReviewReport?>(null)
    val contractReport: StateFlow<ContractReviewReport?> = _contractReport.asStateFlow()

    private val _comparisonReport = MutableStateFlow<DocumentComparisonReport?>(null)
    val comparisonReport: StateFlow<DocumentComparisonReport?> = _comparisonReport.asStateFlow()

    private val _diffSegments = MutableStateFlow<List<DiffSegment>>(emptyList())
    val diffSegments: StateFlow<List<DiffSegment>> = _diffSegments.asStateFlow()

    private val _hearingReport = MutableStateFlow<HearingPrepReport?>(null)
    val hearingReport: StateFlow<HearingPrepReport?> = _hearingReport.asStateFlow()

    private val _extractionReport = MutableStateFlow<CaseExtractionReport?>(null)
    val extractionReport: StateFlow<CaseExtractionReport?> = _extractionReport.asStateFlow()

    private val _analogousResult = MutableStateFlow<String?>(null)
    val analogousResult: StateFlow<String?> = _analogousResult.asStateFlow()

    private val _deadlinePreview = MutableStateFlow<DeadlineCalculationResult?>(null)
    val deadlinePreview: StateFlow<DeadlineCalculationResult?> = _deadlinePreview.asStateFlow()

    private val _despachoFeedback = MutableStateFlow<String?>(null)
    val despachoFeedback: StateFlow<String?> = _despachoFeedback.asStateFlow()

    fun clearFeedback() {
        _despachoFeedback.value = null
    }

    fun selectTimelineCase(caseId: String?) {
        _selectedTimelineCaseId.value = caseId
    }

    fun checkConflict(clientName: String, counterparty: String, ignoreCaseId: String? = null): ConflictCheckResult {
        val cases = (casesState.value as? UiState.Success)?.data.orEmpty()
        val leads = (leadsState.value as? UiState.Success)?.data.orEmpty()
        return CitationVerificationService.detectConflictOfInterest(
            proposedClient = clientName,
            proposedCounterparty = counterparty,
            existingCases = cases,
            existingLeads = leads,
            ignoreCaseId = ignoreCaseId
        )
    }

    fun saveLegalCase(
        existingCaseId: String? = null,
        caratula: String,
        clientName: String,
        counterparty: String,
        court: String,
        caseNumber: String,
        fuero: String,
        status: String,
        confidentiality: String,
        factsSummary: String,
        claims: String,
        defenses: String,
        evidenceNotes: String
    ) {
        viewModelScope.launch {
            val conflict = checkConflict(clientName, counterparty, existingCaseId)
            val conflictNote = if (conflict.hasConflict) {
                conflict.warnings.joinToString(" | ").take(480)
            } else {
                "Sin conflicto de interés detectado"
            }
            val result = firestoreRepo.saveLegalCase(
                existingCaseId = existingCaseId,
                caratula = caratula,
                clientName = clientName,
                counterparty = counterparty,
                court = court,
                caseNumber = caseNumber,
                fuero = fuero,
                status = status,
                confidentiality = confidentiality,
                factsSummary = factsSummary,
                claims = claims,
                defenses = defenses,
                evidenceNotes = evidenceNotes,
                conflictCheckNote = conflictNote
            )
            if (result.isSuccess) {
                val id = result.getOrNull().orEmpty()
                _selectedTimelineCaseId.value = id
                firestoreRepo.logAuditEvent(
                    actionType = "EXPEDIENTE",
                    summary = "${if (existingCaseId == null) "Creado" else "Actualizado"} expediente: ${caratula.take(100)}",
                    details = "Fuero: $fuero | Confidencialidad: $confidentiality | $conflictNote",
                    targetId = id
                )
                _despachoFeedback.value = if (conflict.hasConflict) {
                    "Expediente guardado con alerta de conflicto de interés."
                } else {
                    "Expediente guardado correctamente."
                }
            } else {
                _despachoFeedback.value = result.exceptionOrNull()?.localizedMessage ?: "No se pudo guardar el expediente."
            }
        }
    }

    fun deleteLegalCase(caseId: String, caratula: String) {
        viewModelScope.launch {
            vectorRepo.deleteCustomDocumentsByCase(caseId)
            val result = firestoreRepo.deleteLegalCase(caseId)
            if (result.isSuccess) {
                if (_selectedTimelineCaseId.value == caseId) _selectedTimelineCaseId.value = null
                firestoreRepo.logAuditEvent(
                    actionType = "ELIMINACION_DATOS",
                    summary = "Expediente eliminado con aislamiento documental: ${caratula.take(100)}",
                    targetId = caseId
                )
                _despachoFeedback.value = "Expediente y documentos privados asociados eliminados."
            } else {
                _despachoFeedback.value = result.exceptionOrNull()?.localizedMessage ?: "Error al eliminar expediente."
            }
        }
    }

    fun addCaseAction(
        caseId: String,
        actionType: String,
        title: String,
        notes: String,
        actionDateLabel: String
    ) {
        viewModelScope.launch {
            val result = firestoreRepo.addCaseAction(caseId, actionType, title, notes, actionDateLabel)
            if (result.isSuccess) {
                firestoreRepo.logAuditEvent(
                    actionType = "EXPEDIENTE",
                    summary = "Actuación registrada ($actionType): ${title.take(100)}",
                    targetId = caseId
                )
                _despachoFeedback.value = "Actuación incorporada al historial procesal."
            } else {
                _despachoFeedback.value = result.exceptionOrNull()?.localizedMessage ?: "Error al registrar actuación."
            }
        }
    }

    fun generateDraftFromTemplate(
        template: LegalTemplateSpec,
        instructions: String,
        activeCase: LegalCaseRecord?
    ) {
        if (_isBusyAi.value) return
        viewModelScope.launch {
            _isBusyAi.value = true
            try {
                val matches = vectorRepo.searchHybrid(
                    query = "${template.title} $instructions",
                    fueroFilter = template.fuero,
                    activeCaseId = activeCase?.id,
                    limit = 4
                )
                val generated = aiService.generateLegalDraft(
                    template = template,
                    factsAndInstructions = instructions,
                    fuero = template.fuero,
                    activeCase = activeCase,
                    vectorContext = matches
                )
                val saveRes = firestoreRepo.saveLegalDraft(
                    caseId = activeCase?.id,
                    templateKey = template.key,
                    title = generated.title,
                    fuero = template.fuero,
                    content = generated.content,
                    status = "BORRADOR",
                    version = 1L,
                    sourcesSummary = generated.sourcesSummary,
                    reviewNotes = "Checklist revisión: " + generated.humanReviewChecklist.joinToString(" | ")
                )
                if (saveRes.isSuccess) {
                    firestoreRepo.logAuditEvent(
                        actionType = "BORRADOR_GENERADO",
                        summary = "Borrador IA (${template.title})",
                        sourceRefs = generated.sourcesSummary,
                        targetId = saveRes.getOrNull()
                    )
                    _despachoFeedback.value = "Borrador generado en estado BORRADOR. Revisalo antes de aprobar."
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _despachoFeedback.value = e.localizedMessage ?: "No se pudo generar el borrador."
            } finally {
                _isBusyAi.value = false
            }
        }
    }

    fun updateDraftRevision(
        draft: LegalDraftRecord,
        newContent: String,
        newStatus: String,
        reviewNotes: String,
        incrementVersion: Boolean
    ) {
        viewModelScope.launch {
            val nextVer = if (incrementVersion) draft.version + 1L else draft.version
            val result = firestoreRepo.saveLegalDraft(
                existingDraftId = draft.id,
                caseId = draft.caseId,
                templateKey = draft.templateKey,
                title = draft.title,
                fuero = draft.fuero,
                content = newContent,
                status = newStatus,
                version = nextVer,
                sourcesSummary = draft.sourcesSummary,
                reviewNotes = reviewNotes
            )
            if (result.isSuccess) {
                if (newStatus == "APROBADO") {
                    firestoreRepo.logAuditEvent(
                        actionType = "BORRADOR_APROBADO",
                        summary = "Borrador aprobado v$nextVer: ${draft.title}",
                        details = reviewNotes,
                        sourceRefs = draft.sourcesSummary,
                        targetId = draft.id
                    )
                }
                _despachoFeedback.value = "Borrador actualizado (v$nextVer · $newStatus)."
            } else {
                _despachoFeedback.value = result.exceptionOrNull()?.localizedMessage ?: "No se pudo actualizar el borrador."
            }
        }
    }

    fun deleteDraft(draftId: String, title: String) {
        viewModelScope.launch {
            val res = firestoreRepo.deleteLegalDraft(draftId)
            if (res.isSuccess) {
                firestoreRepo.logAuditEvent(
                    actionType = "ELIMINACION_DATOS",
                    summary = "Borrador eliminado: ${title.take(100)}",
                    targetId = draftId
                )
            }
        }
    }

    fun logExportAction(title: String, targetId: String?) {
        viewModelScope.launch {
            firestoreRepo.logAuditEvent(
                actionType = "EXPORTACION",
                summary = "Exportación/Compartido de documento: ${title.take(120)}",
                targetId = targetId
            )
        }
    }

    fun runContractAnalysis(contractText: String, fuero: String, activeCase: LegalCaseRecord?) {
        if (_isBusyAi.value || contractText.isBlank()) return
        viewModelScope.launch {
            _isBusyAi.value = true
            try {
                val report = aiService.analyzeContractRisks(contractText, fuero, activeCase)
                _contractReport.value = report
                firestoreRepo.logAuditEvent(
                    actionType = "ANALISIS_CONTRATO",
                    summary = "Análisis contractual · Riesgo ${report.overallRiskLevel}",
                    details = report.executiveSummary.take(400),
                    targetId = activeCase?.id
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _despachoFeedback.value = e.localizedMessage ?: "Error al analizar contrato."
            } finally {
                _isBusyAi.value = false
            }
        }
    }

    fun runDocumentComparison(
        versionATitle: String,
        versionAText: String,
        versionBTitle: String,
        versionBText: String,
        fuero: String
    ) {
        if (_isBusyAi.value || versionAText.isBlank() || versionBText.isBlank()) return
        viewModelScope.launch {
            _isBusyAi.value = true
            try {
                _diffSegments.value = CitationVerificationService.computeTextDiffSummary(versionAText, versionBText)
                val report = aiService.compareLegalDocuments(
                    versionATitle.ifBlank { "Versión A" },
                    versionAText,
                    versionBTitle.ifBlank { "Versión B" },
                    versionBText,
                    fuero
                )
                _comparisonReport.value = report
                firestoreRepo.logAuditEvent(
                    actionType = "COMPARACION_DOC",
                    summary = "Comparación jurídica ($versionATitle vs $versionBTitle)",
                    details = report.legalImpact.take(400)
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _despachoFeedback.value = e.localizedMessage ?: "Error al comparar versiones."
            } finally {
                _isBusyAi.value = false
            }
        }
    }

    fun runHearingPrep(topic: String, fuero: String, activeCase: LegalCaseRecord?) {
        if (_isBusyAi.value || topic.isBlank()) return
        viewModelScope.launch {
            _isBusyAi.value = true
            try {
                val matches = vectorRepo.searchHybrid(topic, fueroFilter = fuero, activeCaseId = activeCase?.id, limit = 3)
                val report = aiService.prepareHearingBrief(topic, fuero, activeCase, matches)
                _hearingReport.value = report
                firestoreRepo.logAuditEvent(
                    actionType = "AUDIENCIA_PREP",
                    summary = "Preparación de audiencia ($fuero)",
                    details = report.strategySummary.take(400),
                    targetId = activeCase?.id
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _despachoFeedback.value = e.localizedMessage ?: "Error al preparar audiencia."
            } finally {
                _isBusyAi.value = false
            }
        }
    }

    fun runFactExtraction(title: String, rawText: String, fuero: String) {
        if (_isBusyAi.value || rawText.isBlank()) return
        viewModelScope.launch {
            _isBusyAi.value = true
            try {
                _extractionReport.value = aiService.extractCaseFactsFromText(
                    documentTitle = title.ifBlank { "Documento del caso" },
                    rawText = rawText,
                    fuero = fuero
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _despachoFeedback.value = e.localizedMessage ?: "Error al extraer entidades."
            } finally {
                _isBusyAi.value = false
            }
        }
    }

    fun runAnalogousCaseSearch(querySummary: String, fuero: String, activeCase: LegalCaseRecord?) {
        if (_isBusyAi.value || querySummary.isBlank()) return
        viewModelScope.launch {
            _isBusyAi.value = true
            try {
                val matches = vectorRepo.searchHybrid(querySummary, fueroFilter = fuero, activeCaseId = activeCase?.id, limit = 4)
                _analogousResult.value = aiService.findAnalogousCases(querySummary, fuero, matches)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _despachoFeedback.value = e.localizedMessage ?: "Error en búsqueda de casos análogos."
            } finally {
                _isBusyAi.value = false
            }
        }
    }

    fun previewDeadline(rule: DeadlineRuleSpec?, customDays: Int, dayType: DeadlineDayType, baseDateMs: Long, customTitle: String) {
        _deadlinePreview.value = if (rule != null) {
            ParaguayDeadlineCalculator.calculateDeadline(rule, baseDateMs)
        } else {
            ParaguayDeadlineCalculator.calculateCustomDeadline(
                title = customTitle.ifBlank { "Plazo procesal" },
                codeRef = "Cómputo manual (${dayType.label})",
                days = customDays,
                dayType = dayType,
                baseDateEpochMs = baseDateMs
            )
        }
    }

    fun saveCalculatedTask(
        caseId: String?,
        title: String,
        taskType: String,
        calc: DeadlineCalculationResult,
        notes: String
    ) {
        viewModelScope.launch {
            val res = firestoreRepo.saveLegalTask(
                caseId = caseId,
                title = title.ifBlank { calc.ruleTitle },
                taskType = taskType,
                ruleName = calc.codeRef,
                baseDateEpochMs = calc.baseDateEpochMs,
                dueDateEpochMs = calc.dueDateEpochMs,
                businessDays = calc.daysRequested.toLong(),
                urgency = calc.urgency,
                notes = notes.ifBlank { "Vence ${calc.formattedDueDate} (${calc.dayType.label})" }
            )
            _despachoFeedback.value = if (res.isSuccess) {
                "Plazo guardado: vence ${calc.formattedDueDate}."
            } else {
                res.exceptionOrNull()?.localizedMessage ?: "No se pudo guardar el plazo."
            }
        }
    }

    fun toggleTaskCompleted(taskId: String, completed: Boolean) {
        viewModelScope.launch {
            firestoreRepo.toggleTaskCompleted(taskId, completed)
        }
    }

    fun deleteTask(taskId: String) {
        viewModelScope.launch {
            firestoreRepo.deleteLegalTask(taskId)
        }
    }

    fun submitClientLead(clientName: String, contactInfo: String, legalArea: String, description: String) {
        if (_isBusyAi.value || clientName.isBlank() || description.isBlank()) return
        viewModelScope.launch {
            _isBusyAi.value = true
            try {
                val triage = aiService.classifyClientLead(clientName, legalArea, description)
                val fullGuidance = buildString {
                    appendLine(triage.informativeGuidance)
                    if (triage.followUpQuestions.isNotEmpty()) {
                        appendLine("\nPreguntas de entrevista:")
                        triage.followUpQuestions.forEach { appendLine("• $it") }
                    }
                }.trim()
                val res = firestoreRepo.saveClientLead(
                    clientName = clientName,
                    contactInfo = contactInfo,
                    legalArea = legalArea,
                    description = description,
                    urgency = triage.urgency,
                    aiSummary = triage.lawyerSummary,
                    aiGuidance = fullGuidance,
                    status = "DIAGNOSTICADO"
                )
                if (res.isSuccess) {
                    firestoreRepo.logAuditEvent(
                        actionType = "CAPTACION",
                        summary = "Triaje inicial: $clientName ($legalArea · ${triage.urgency})",
                        targetId = res.getOrNull()
                    )
                    _despachoFeedback.value = "Consulta clasificada (${triage.urgency}) y registrada en Captación."
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                _despachoFeedback.value = e.localizedMessage ?: "No se pudo diagnosticar la consulta inicial."
            } finally {
                _isBusyAi.value = false
            }
        }
    }

    fun updateLeadStatus(leadId: String, status: String) {
        viewModelScope.launch {
            firestoreRepo.updateClientLeadStatus(leadId, status)
        }
    }

    fun convertLeadToCase(lead: ClientLeadRecord) {
        viewModelScope.launch {
            val conflict = checkConflict(lead.clientName, "")
            val conflictNote = if (conflict.hasConflict) {
                conflict.warnings.joinToString(" | ").take(480)
            } else {
                "Convertido desde Captación sin conflicto detectado"
            }
            val caseRes = firestoreRepo.saveLegalCase(
                caratula = "${lead.clientName} — Consulta ${lead.legalArea}",
                clientName = lead.clientName,
                counterparty = "A definir",
                court = "Por asignar",
                caseNumber = "Ingreso inicial",
                fuero = lead.legalArea,
                status = "ACTIVO",
                confidentiality = "CONFIDENCIAL",
                factsSummary = "${lead.description}\n\nResumen triaje IA:\n${lead.aiSummary}",
                claims = "",
                defenses = "",
                evidenceNotes = "",
                conflictCheckNote = conflictNote
            )
            if (caseRes.isSuccess) {
                val caseId = caseRes.getOrNull().orEmpty()
                firestoreRepo.updateClientLeadStatus(lead.id, "CONVERTIDO", linkedCaseId = caseId)
                _selectedTimelineCaseId.value = caseId
                firestoreRepo.logAuditEvent(
                    actionType = "CAPTACION",
                    summary = "Prospecto convertido a Expediente: ${lead.clientName}",
                    targetId = caseId
                )
                _despachoFeedback.value = "Prospecto convertido en Expediente activo."
            } else {
                _despachoFeedback.value = caseRes.exceptionOrNull()?.localizedMessage ?: "Error al convertir prospecto."
            }
        }
    }

    fun deleteLead(leadId: String) {
        viewModelScope.launch {
            firestoreRepo.deleteClientLead(leadId)
        }
    }

    fun purgeLocalAndAuditRetention() {
        viewModelScope.launch {
            vectorRepo.purgeAllCustomDocuments()
            val deletedLogs = firestoreRepo.purgeAuditLogs().getOrDefault(0)
            firestoreRepo.logAuditEvent(
                actionType = "ELIMINACION_DATOS",
                summary = "Purga de retención ejecutada por el usuario",
                details = "Documentos locales purgados y $deletedLogs registros anteriores depurados."
            )
            _despachoFeedback.value = "Depuración de retención completada."
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/LexiaViewModel.kt`

```kotlin
package com.example.ui

import android.graphics.Bitmap
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ai.LegalAiService
import com.example.data.ai.LegalTtsPlayer
import com.example.data.catalog.DeadlineDayType
import com.example.data.domain.CitationVerificationService
import com.example.data.domain.ParaguayDeadlineCalculator
import com.example.data.domain.VerifiedCitationItem
import com.example.data.local.LegalChunkEntity
import com.example.data.local.LegalVectorRepository
import com.example.data.local.VectorSearchMatch
import com.example.data.remote.ChatMessageRecord
import com.example.data.remote.ConversationRecord
import com.example.data.remote.CustomDocumentRecord
import com.example.data.remote.LegalCaseRecord
import com.example.data.remote.LegalFirestoreRepository
import com.example.data.remote.LegalQueryMode
import com.example.data.remote.SavedCitationRecord
import com.google.firebase.Timestamp
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

sealed interface UiState<out T> {
    data object Loading : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
    data class Error(val message: String) : UiState<Nothing>
}

sealed interface StreamingChatState {
    data object Idle : StreamingChatState
    data object Preparing : StreamingChatState
    data class Streaming(
        val text: String,
        val thinkingText: String,
        val sources: List<String>
    ) : StreamingChatState
    data class Error(val message: String) : StreamingChatState
}

enum class AnalysisOption(
    val label: String,
    val description: String,
    val instruction: String,
    val queryMode: LegalQueryMode
) {
    WEB_SEARCH(
        label = "Búsqueda web",
        description = "Verifica leyes y jurisprudencia en fuentes oficiales CSJ/BACN",
        instruction = "Prioriza la verificación con fuentes web oficiales paraguayas (BACN, PJ, CSJ).",
        queryMode = LegalQueryMode.SEARCH_GROUNDING
    ),
    EXPLAIN(
        label = "Explicar",
        description = "Explica conceptos jurídicos de forma clara, didáctica y con ejemplos",
        instruction = "Explica de forma didáctica, clara y paso a paso, con ejemplos prácticos aplicados al derecho paraguayo.",
        queryMode = LegalQueryMode.SEARCH_GROUNDING
    ),
    DEEP_RESEARCH(
        label = "Investigación profunda",
        description = "Análisis doctrinal y procesal exhaustivo con razonamiento avanzado",
        instruction = "Realiza una investigación jurídica profunda, sistemática y exhaustiva con doctrina, artículos concordantes y análisis procesal.",
        queryMode = LegalQueryMode.HIGH_THINKING
    ),
    CONTRACT_REVIEW(
        label = "Analizar contrato",
        description = "Detecta cláusulas riesgosas, omisiones y riesgos bajo el Código Civil",
        instruction = "Analiza cláusula por cláusula señalando riesgos (CRÍTICO/ALTO/MEDIO/BAJO), desequilibrios y mejoras de redacción bajo derecho paraguayo.",
        queryMode = LegalQueryMode.HIGH_THINKING
    ),
    DRAFT_PREP(
        label = "Estructurar escrito",
        description = "Genera esquema forense con citas y requisitos del CPC/CPT/CPP",
        instruction = "Estructura un borrador procesal paraguayo completo con Objeto, Hechos, Derecho, Pruebas y Petitorio, marcando entre corchetes los datos a completar.",
        queryMode = LegalQueryMode.SEARCH_GROUNDING
    ),
    CASE_SUMMARY(
        label = "Resumir expediente",
        description = "Extrae partes, plazos, pretensiones y riesgos del texto o caso",
        instruction = "Resume ejecutivamente hechos, partes, montos, plazos críticos, pretensiones, defensas y riesgos procesales en derecho paraguayo.",
        queryMode = LegalQueryMode.SEARCH_GROUNDING
    )
}

data class PendingAttachment(
    val name: String,
    val textContent: String? = null,
    val imageBitmap: Bitmap? = null,
    val binaryBytes: ByteArray? = null,
    val mimeType: String? = null
)

data class VectorSearchUiState(
    val query: String = "",
    val fueroFilter: String = "Todos",
    val onlyCustom: Boolean = false,
    val vigenciaFilter: String = "Todas",
    val sourceCategoryFilter: String = "Todas",
    val aiExpansionEnabled: Boolean = true,
    val expandedTerms: String = "",
    val isSearching: Boolean = false,
    val matches: List<VectorSearchMatch> = emptyList()
)

data class TtsPlaybackState(
    val activeMessageId: String? = null,
    val isLoading: Boolean = false,
    val isPlaying: Boolean = false
)

data class CitationVerificationDialogState(
    val messageId: String,
    val modelUsed: String,
    val items: List<VerifiedCitationItem>
)

@OptIn(ExperimentalCoroutinesApi::class)
class LexiaViewModel(
    private val firestoreRepo: LegalFirestoreRepository,
    private val vectorRepo: LegalVectorRepository,
    private val aiService: LegalAiService,
    private val ttsPlayer: LegalTtsPlayer,
    private val currentUserId: String
) : ViewModel() {

    private companion object {
        const val TAG = "LexiaViewModel"
        const val STOP_TIMEOUT_MS = 5000L
    }

    private fun Throwable.unwrapFirestoreError(): Throwable {
        val firestoreError = generateSequence(this) { it.cause }
            .filterIsInstance<FirebaseFirestoreException>()
            .firstOrNull()
        if (firestoreError == null && this is CancellationException) throw this
        return firestoreError ?: this
    }

    val conversationsState: StateFlow<UiState<List<ConversationRecord>>> =
        firestoreRepo.observeConversations(currentUserId)
            .map<List<ConversationRecord>, UiState<List<ConversationRecord>>> { UiState.Success(it) }
            .catch { error ->
                val root = error.unwrapFirestoreError()
                Log.w(TAG, "Error observing conversations", root)
                emit(UiState.Error(root.message ?: "No se pudieron cargar las conversaciones."))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    val casesState: StateFlow<UiState<List<LegalCaseRecord>>> =
        firestoreRepo.observeCases(currentUserId)
            .map<List<LegalCaseRecord>, UiState<List<LegalCaseRecord>>> { UiState.Success(it) }
            .catch { error ->
                val root = error.unwrapFirestoreError()
                Log.w(TAG, "Error observing cases", root)
                emit(UiState.Error(root.message ?: "No se pudieron cargar los expedientes."))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    private val _activeCaseId = MutableStateFlow<String?>(null)
    val activeCaseId: StateFlow<String?> = _activeCaseId.asStateFlow()

    val selectedCase: StateFlow<LegalCaseRecord?> =
        combine(casesState, _activeCaseId) { state, caseId ->
            val list = (state as? UiState.Success)?.data.orEmpty()
            list.firstOrNull { it.id == caseId }
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), null)

    private val _activeConversationId = MutableStateFlow<String?>(null)
    val activeConversationId: StateFlow<String?> = _activeConversationId.asStateFlow()

    val messagesState: StateFlow<UiState<List<ChatMessageRecord>>> =
        _activeConversationId
            .flatMapLatest { convId ->
                if (convId.isNullOrBlank()) {
                    flowOf<UiState<List<ChatMessageRecord>>>(UiState.Success(emptyList()))
                } else {
                    firestoreRepo.observeMessages(currentUserId, convId)
                        .map<List<ChatMessageRecord>, UiState<List<ChatMessageRecord>>> { UiState.Success(it) }
                        .catch { error ->
                            val root = error.unwrapFirestoreError()
                            Log.w(TAG, "Error observing messages", root)
                            emit(UiState.Error(root.message ?: "No se pudieron cargar los mensajes."))
                        }
                }
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Success(emptyList()))

    private val _isTemporaryChat = MutableStateFlow(false)
    val isTemporaryChat: StateFlow<Boolean> = _isTemporaryChat.asStateFlow()

    private val _temporaryMessages = MutableStateFlow<List<ChatMessageRecord>>(emptyList())
    val temporaryMessages: StateFlow<List<ChatMessageRecord>> = _temporaryMessages.asStateFlow()

    private val _selectedAnalysisOption = MutableStateFlow(AnalysisOption.WEB_SEARCH)
    val selectedAnalysisOption: StateFlow<AnalysisOption> = _selectedAnalysisOption.asStateFlow()

    private val _pendingAttachment = MutableStateFlow<PendingAttachment?>(null)
    val pendingAttachment: StateFlow<PendingAttachment?> = _pendingAttachment.asStateFlow()

    val savedCitationsState: StateFlow<UiState<List<SavedCitationRecord>>> =
        firestoreRepo.observeSavedCitations(currentUserId)
            .map<List<SavedCitationRecord>, UiState<List<SavedCitationRecord>>> { UiState.Success(it) }
            .catch { error ->
                val root = error.unwrapFirestoreError()
                Log.w(TAG, "Error observing saved citations", root)
                emit(UiState.Error(root.message ?: "No se pudieron cargar las citas guardadas."))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    val customDocumentsState: StateFlow<UiState<List<CustomDocumentRecord>>> =
        firestoreRepo.observeCustomDocuments(currentUserId)
            .map<List<CustomDocumentRecord>, UiState<List<CustomDocumentRecord>>> { UiState.Success(it) }
            .catch { error ->
                val root = error.unwrapFirestoreError()
                Log.w(TAG, "Error observing custom documents", root)
                emit(UiState.Error(root.message ?: "No se pudieron cargar los documentos."))
            }
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), UiState.Loading)

    val localChunks: StateFlow<List<LegalChunkEntity>> =
        vectorRepo.observeAllChunks()
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(STOP_TIMEOUT_MS), emptyList())

    private val _selectedMode = MutableStateFlow(LegalQueryMode.SEARCH_GROUNDING)
    val selectedMode: StateFlow<LegalQueryMode> = _selectedMode.asStateFlow()

    private val _selectedFuero = MutableStateFlow("General")
    val selectedFuero: StateFlow<String> = _selectedFuero.asStateFlow()

    private val _streamingState = MutableStateFlow<StreamingChatState>(StreamingChatState.Idle)
    val streamingState: StateFlow<StreamingChatState> = _streamingState.asStateFlow()

    private val _vectorSearchState = MutableStateFlow(VectorSearchUiState())
    val vectorSearchState: StateFlow<VectorSearchUiState> = _vectorSearchState.asStateFlow()

    private val _ttsState = MutableStateFlow(TtsPlaybackState())
    val ttsState: StateFlow<TtsPlaybackState> = _ttsState.asStateFlow()

    private val _citationVerificationState = MutableStateFlow<CitationVerificationDialogState?>(null)
    val citationVerificationState: StateFlow<CitationVerificationDialogState?> = _citationVerificationState.asStateFlow()

    private val _statusBanner = MutableStateFlow<String?>(null)
    val statusBanner: StateFlow<String?> = _statusBanner.asStateFlow()

    init {
        viewModelScope.launch {
            vectorRepo.ensureSeeded()
            searchVectorDatabase(
                query = "",
                fueroFilter = "Todos",
                onlyCustom = false,
                useAiExpansion = false
            )
        }
    }

    fun clearStatusBanner() {
        _statusBanner.value = null
    }

    fun selectActiveCase(caseId: String?) {
        _activeCaseId.value = caseId?.takeIf { it.isNotBlank() }
        val active = ((casesState.value as? UiState.Success)?.data.orEmpty()).firstOrNull { it.id == caseId }
        if (active != null) {
            _selectedFuero.value = active.fuero.ifBlank { "General" }
            _statusBanner.value = "Memoria activa del expediente: ${active.caratula}"
        } else if (caseId == null) {
            _statusBanner.value = "Memoria de expediente desactivada."
        }
        searchVectorDatabase(
            query = _vectorSearchState.value.query,
            fueroFilter = _vectorSearchState.value.fueroFilter,
            onlyCustom = _vectorSearchState.value.onlyCustom,
            useAiExpansion = false,
            vigenciaFilter = _vectorSearchState.value.vigenciaFilter,
            sourceCategoryFilter = _vectorSearchState.value.sourceCategoryFilter
        )
    }

    fun selectAnalysisOption(option: AnalysisOption) {
        _selectedAnalysisOption.value = option
        setMode(option.queryMode)
    }

    fun toggleTemporaryChat(): Boolean {
        val next = !_isTemporaryChat.value
        _isTemporaryChat.value = next
        _temporaryMessages.value = emptyList()
        _streamingState.value = StreamingChatState.Idle
        if (next) {
            _activeConversationId.value = null
        }
        return next
    }

    fun attachImage(name: String, bitmap: Bitmap) {
        _pendingAttachment.value = PendingAttachment(
            name = name,
            imageBitmap = bitmap
        )
    }

    fun attachTextDocument(name: String, content: String) {
        _pendingAttachment.value = PendingAttachment(
            name = name,
            textContent = content
        )
    }

    fun attachBinaryDocument(name: String, bytes: ByteArray, mimeType: String) {
        _pendingAttachment.value = PendingAttachment(
            name = name,
            binaryBytes = bytes,
            mimeType = mimeType
        )
    }

    fun clearAttachment() {
        _pendingAttachment.value = null
    }

    fun setMode(mode: LegalQueryMode) {
        _selectedMode.value = mode
        if (_isTemporaryChat.value) return
        val convId = _activeConversationId.value ?: return
        viewModelScope.launch {
            firestoreRepo.updateConversationMode(convId, mode, _selectedFuero.value)
        }
    }

    fun setFuero(fuero: String) {
        _selectedFuero.value = fuero
        if (_isTemporaryChat.value) return
        val convId = _activeConversationId.value ?: return
        viewModelScope.launch {
            firestoreRepo.updateConversationMode(convId, _selectedMode.value, fuero)
        }
    }

    fun selectConversation(conversation: ConversationRecord) {
        _isTemporaryChat.value = false
        _temporaryMessages.value = emptyList()
        _activeConversationId.value = conversation.id
        _selectedMode.value = LegalQueryMode.safeFrom(conversation.mode)
        _selectedAnalysisOption.value = when (_selectedMode.value) {
            LegalQueryMode.HIGH_THINKING -> AnalysisOption.DEEP_RESEARCH
            LegalQueryMode.SEARCH_GROUNDING -> AnalysisOption.WEB_SEARCH
        }
        _selectedFuero.value = conversation.fuero.ifBlank { "General" }
        _activeCaseId.value = conversation.caseId?.takeIf { it.isNotBlank() }
        _streamingState.value = StreamingChatState.Idle
    }

    fun startNewConversation() {
        if (_isTemporaryChat.value) {
            _temporaryMessages.value = emptyList()
        } else {
            _activeConversationId.value = null
        }
        _streamingState.value = StreamingChatState.Idle
    }

    fun sendChatPrompt(rawPrompt: String) {
        val attachment = _pendingAttachment.value
        val prompt = rawPrompt.trim().ifEmpty {
            if (attachment != null) "Analiza el documento o imagen adjunto (${attachment.name}) bajo la legislación paraguaya." else ""
        }
        if (prompt.isEmpty() || _streamingState.value is StreamingChatState.Streaming || _streamingState.value is StreamingChatState.Preparing) {
            return
        }

        val analyzeOption = _selectedAnalysisOption.value
        val mode = analyzeOption.queryMode
        val fuero = _selectedFuero.value
        val temporary = _isTemporaryChat.value
        val activeCase = selectedCase.value
        _pendingAttachment.value = null

        val displayUserText = if (attachment != null) {
            "[Adjunto: ${attachment.name}]\n$prompt"
        } else {
            prompt
        }

        viewModelScope.launch {
            _streamingState.value = StreamingChatState.Preparing
            try {
                val historyPairs: List<Pair<String, String>>
                var convId: String? = null

                if (temporary) {
                    historyPairs = _temporaryMessages.value.map { it.role to it.text }
                    val localUserMsg = ChatMessageRecord(
                        id = "tmp_u_${System.currentTimeMillis()}",
                        role = "USER",
                        text = displayUserText,
                        modelUsed = mode.modelLabel,
                        createdAt = Timestamp.now(),
                        updatedAt = Timestamp.now()
                    )
                    _temporaryMessages.value = _temporaryMessages.value + localUserMsg
                } else {
                    convId = _activeConversationId.value
                    if (convId.isNullOrBlank()) {
                        val created = firestoreRepo.createConversation(
                            title = prompt.take(80),
                            fuero = fuero,
                            mode = mode,
                            lastPreview = prompt,
                            caseId = activeCase?.id
                        )
                        convId = created.getOrElse { err ->
                            _streamingState.value = StreamingChatState.Error(
                                err.localizedMessage ?: "No se pudo crear la conversación en Firestore."
                            )
                            return@launch
                        }
                        _activeConversationId.value = convId
                    }

                    val currentMessages = (messagesState.value as? UiState.Success)?.data.orEmpty()
                    historyPairs = currentMessages.map { it.role to it.text }

                    val userMsgResult = firestoreRepo.addMessage(
                        conversationId = convId,
                        role = "USER",
                        text = displayUserText,
                        modelUsed = mode.modelLabel,
                        citations = emptyList()
                    )
                    if (userMsgResult.isFailure) {
                        _streamingState.value = StreamingChatState.Error(
                            userMsgResult.exceptionOrNull()?.localizedMessage
                                ?: "No se pudo guardar la consulta en Firestore."
                        )
                        return@launch
                    }
                }

                // Recuperación híbrida respetando aislamiento de expediente
                val expanded = aiService.expandLegalSearchQuery(prompt)
                val vectorMatches = vectorRepo.searchHybrid(
                    query = prompt,
                    expandedTerms = expanded,
                    fueroFilter = if (fuero == "General") "Todos" else fuero,
                    activeCaseId = activeCase?.id,
                    limit = 5
                )

                var finalAnswer = ""
                var finalThinking = ""
                var finalSources = emptyList<String>()

                aiService.streamLegalAnswer(
                    userPrompt = prompt,
                    fuero = fuero,
                    mode = mode,
                    vectorContext = vectorMatches,
                    conversationHistory = historyPairs,
                    analysisInstruction = analyzeOption.instruction,
                    activeCase = activeCase,
                    attachmentName = attachment?.name,
                    attachmentText = attachment?.textContent,
                    attachmentImage = attachment?.imageBitmap,
                    attachmentBinaryBytes = attachment?.binaryBytes,
                    attachmentBinaryMimeType = attachment?.mimeType
                ).collect { chunk ->
                    finalAnswer = chunk.accumulatedText
                    finalThinking = chunk.thinkingText
                    finalSources = chunk.groundingSources
                    _streamingState.value = StreamingChatState.Streaming(
                        text = chunk.accumulatedText,
                        thinkingText = chunk.thinkingText,
                        sources = chunk.groundingSources
                    )
                }

                if (temporary) {
                    val localAssistantMsg = ChatMessageRecord(
                        id = "tmp_a_${System.currentTimeMillis()}",
                        role = "ASSISTANT",
                        text = finalAnswer,
                        thinkingSummary = finalThinking.takeIf { it.isNotBlank() },
                        modelUsed = "${mode.modelLabel} · ${analyzeOption.label}",
                        citations = finalSources,
                        createdAt = Timestamp.now(),
                        updatedAt = Timestamp.now()
                    )
                    _temporaryMessages.value = _temporaryMessages.value + localAssistantMsg
                } else if (!convId.isNullOrBlank()) {
                    val assistantResult = firestoreRepo.addMessage(
                        conversationId = convId,
                        role = "ASSISTANT",
                        text = finalAnswer,
                        modelUsed = mode.modelLabel,
                        citations = finalSources,
                        thinkingSummary = finalThinking.takeIf { it.isNotBlank() }
                    )
                    if (assistantResult.isFailure) {
                        _statusBanner.value = "Respuesta generada, pero no se pudo sincronizar en Firestore."
                    }
                    firestoreRepo.logAuditEvent(
                        actionType = "CONSULTA_RAG",
                        summary = "Consulta (${analyzeOption.label}) · $fuero",
                        details = prompt.take(240),
                        sourceRefs = finalSources.take(5).joinToString(" | "),
                        targetId = activeCase?.id
                    )
                }
                _streamingState.value = StreamingChatState.Idle
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "AI chat request timed out", e)
                _streamingState.value = StreamingChatState.Error(
                    "La consulta superó los 60 segundos. Intenta nuevamente o divide la pregunta."
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "AI chat request failed", e)
                _streamingState.value = StreamingChatState.Error(
                    e.localizedMessage ?: "Error al consultar el modelo jurídico de Gemini."
                )
            }
        }
    }

    fun verifyMessageCitations(message: ChatMessageRecord) {
        viewModelScope.launch {
            val corpus = vectorRepo.getAllChunksOnce()
            val results = CitationVerificationService.verifyCitations(
                responseText = message.text,
                groundingSources = message.citations,
                corpusChunks = corpus
            )
            _citationVerificationState.value = CitationVerificationDialogState(
                messageId = message.id,
                modelUsed = message.modelUsed,
                items = results
            )
            firestoreRepo.logAuditEvent(
                actionType = "VERIFICACION_CITA",
                summary = "Verificación de ${results.size} referencias en respuesta",
                details = results.joinToString("; ") { "${it.detectedReference}: ${it.status.label}" }.take(800),
                sourceRefs = results.mapNotNull { it.officialUrl.takeIf { u -> u.isNotBlank() } }.distinct().joinToString(", "),
                targetId = message.id
            )
        }
    }

    fun dismissCitationVerification() {
        _citationVerificationState.value = null
    }

    fun reportCitationIssue(item: VerifiedCitationItem, reason: String) {
        viewModelScope.launch {
            firestoreRepo.logAuditEvent(
                actionType = "REPORTE_CITA",
                summary = "Reporte de cita: ${item.detectedReference.take(120)}",
                details = "Motivo: $reason | Estado detectado: ${item.status.label}",
                sourceRefs = item.officialUrl
            )
            _statusBanner.value = "Reporte de cita registrado en Auditoría para revisión."
        }
    }

    fun saveMessageAsDraft(message: ChatMessageRecord) {
        viewModelScope.launch {
            val firstLine = message.text.lineSequence().firstOrNull().orEmpty().trim().take(120)
                .ifBlank { "Borrador desde Consulta" }
            val result = firestoreRepo.saveLegalDraft(
                caseId = _activeCaseId.value,
                templateKey = "consulta_chat",
                title = firstLine,
                fuero = _selectedFuero.value.takeIf { it != "General" } ?: "Civil y Comercial",
                content = message.text,
                status = "BORRADOR",
                version = 1L,
                sourcesSummary = message.citations.joinToString(" · "),
                reviewNotes = "Importado desde respuesta de Chat · pendiente revisión humana."
            )
            if (result.isSuccess) {
                firestoreRepo.logAuditEvent(
                    actionType = "BORRADOR_GENERADO",
                    summary = "Borrador guardado desde Chat: $firstLine",
                    sourceRefs = message.citations.take(4).joinToString(" · "),
                    targetId = result.getOrNull()
                )
                _statusBanner.value = "Guardado como borrador en Despacho -> Productividad."
            } else {
                _statusBanner.value = result.exceptionOrNull()?.localizedMessage ?: "No se pudo guardar el borrador."
            }
        }
    }

    fun createTaskFromChat(title: String, days: Int, fuero: String, ruleName: String) {
        viewModelScope.launch {
            val calc = ParaguayDeadlineCalculator.calculateCustomDeadline(
                title = title,
                codeRef = ruleName,
                days = days,
                dayType = DeadlineDayType.HABILES,
                baseDateEpochMs = System.currentTimeMillis()
            )
            val result = firestoreRepo.saveLegalTask(
                caseId = _activeCaseId.value,
                title = title,
                taskType = "PLAZO",
                ruleName = ruleName,
                baseDateEpochMs = calc.baseDateEpochMs,
                dueDateEpochMs = calc.dueDateEpochMs,
                businessDays = days.toLong(),
                urgency = calc.urgency,
                notes = "Creado desde Chat ($fuero) · Vence ${calc.formattedDueDate}"
            )
            if (result.isSuccess) {
                firestoreRepo.logAuditEvent(
                    actionType = "EXPEDIENTE",
                    summary = "Plazo creado desde Chat: $title",
                    details = "Vencimiento calculado: ${calc.formattedDueDate}",
                    targetId = result.getOrNull()
                )
                _statusBanner.value = "Plazo agregado (${calc.formattedDueDate}) en Despacho -> Plazos y Tareas."
            } else {
                _statusBanner.value = result.exceptionOrNull()?.localizedMessage ?: "No se pudo guardar el plazo."
            }
        }
    }

    fun toggleSpeechForMessage(messageId: String, text: String) {
        val current = _ttsState.value
        if (current.activeMessageId == messageId && (current.isPlaying || current.isLoading)) {
            ttsPlayer.stop()
            _ttsState.value = TtsPlaybackState()
            return
        }

        viewModelScope.launch {
            _ttsState.value = TtsPlaybackState(
                activeMessageId = messageId,
                isLoading = true,
                isPlaying = false
            )
            try {
                val audio = aiService.synthesizeSpeech(text)
                _ttsState.value = TtsPlaybackState(
                    activeMessageId = messageId,
                    isLoading = false,
                    isPlaying = true
                )
                ttsPlayer.play(audio) {
                    _ttsState.value = TtsPlaybackState()
                }
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "TTS failed", e)
                _ttsState.value = TtsPlaybackState()
                _statusBanner.value = e.localizedMessage ?: "No se pudo sintetizar el audio con gemini-3.8-flash-tts."
            }
        }
    }

    fun saveCitation(
        title: String,
        fuero: String,
        sourceName: String,
        sourceUrl: String,
        excerpt: String,
        academicNote: String = ""
    ) {
        viewModelScope.launch {
            val result = firestoreRepo.saveCitation(
                title = title,
                fuero = fuero,
                sourceName = sourceName,
                sourceUrl = sourceUrl,
                excerpt = excerpt,
                academicNote = academicNote
            )
            _statusBanner.value = if (result.isSuccess) {
                "Cita guardada en tu biblioteca personal."
            } else {
                result.exceptionOrNull()?.localizedMessage ?: "No se pudo guardar la cita."
            }
        }
    }

    fun deleteCitation(citationId: String) {
        viewModelScope.launch {
            val result = firestoreRepo.deleteCitation(citationId)
            if (result.isFailure) {
                _statusBanner.value = result.exceptionOrNull()?.localizedMessage
                    ?: "No se pudo eliminar la cita."
            }
        }
    }

    fun searchVectorDatabase(
        query: String,
        fueroFilter: String = _vectorSearchState.value.fueroFilter,
        onlyCustom: Boolean = _vectorSearchState.value.onlyCustom,
        useAiExpansion: Boolean = _vectorSearchState.value.aiExpansionEnabled,
        vigenciaFilter: String = _vectorSearchState.value.vigenciaFilter,
        sourceCategoryFilter: String = _vectorSearchState.value.sourceCategoryFilter
    ) {
        viewModelScope.launch {
            _vectorSearchState.value = _vectorSearchState.value.copy(
                query = query,
                fueroFilter = fueroFilter,
                onlyCustom = onlyCustom,
                vigenciaFilter = vigenciaFilter,
                sourceCategoryFilter = sourceCategoryFilter,
                aiExpansionEnabled = useAiExpansion,
                isSearching = true
            )
            try {
                val expanded = if (useAiExpansion && query.trim().length >= 4) {
                    aiService.expandLegalSearchQuery(query)
                } else {
                    ""
                }
                val results = vectorRepo.searchHybrid(
                    query = query,
                    expandedTerms = expanded,
                    fueroFilter = fueroFilter,
                    onlyCustom = onlyCustom,
                    vigenciaFilter = vigenciaFilter,
                    sourceCategoryFilter = sourceCategoryFilter,
                    activeCaseId = _activeCaseId.value,
                    limit = 20
                )
                _vectorSearchState.value = _vectorSearchState.value.copy(
                    expandedTerms = expanded,
                    isSearching = false,
                    matches = results
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Vector search error", e)
                _vectorSearchState.value = _vectorSearchState.value.copy(isSearching = false)
                _statusBanner.value = e.localizedMessage ?: "Error en el buscador vectorial."
            }
        }
    }

    fun indexCustomDocument(
        title: String,
        fuero: String,
        rawText: String,
        sourceType: String,
        caseId: String? = _activeCaseId.value,
        confidentiality: String = "CONFIDENCIAL"
    ) {
        val cleanText = rawText.trim()
        if (cleanText.isEmpty()) {
            _statusBanner.value = "El documento está vacío."
            return
        }
        viewModelScope.launch {
            try {
                val docId = "doc_${System.currentTimeMillis()}"
                val safeCaseId = caseId?.trim().orEmpty()
                val chunkCount = vectorRepo.indexCustomDocument(
                    documentId = docId,
                    title = title.trim().ifEmpty { "Documento Jurídico" },
                    fuero = fuero,
                    rawText = cleanText,
                    sourceLabel = if (sourceType == "ESTRUCTURA") "Estructura Adjunta" else "Documento Propio",
                    caseId = safeCaseId,
                    confidentialityLevel = confidentiality
                )
                firestoreRepo.saveCustomDocumentMetadata(
                    documentId = docId,
                    title = title.trim().ifEmpty { "Documento Jurídico" },
                    fuero = fuero,
                    sourceType = sourceType,
                    chunkCount = chunkCount.toLong(),
                    charCount = cleanText.length.toLong(),
                    summary = cleanText.take(280),
                    caseId = safeCaseId.takeIf { it.isNotEmpty() },
                    confidentiality = confidentiality
                )
                firestoreRepo.logAuditEvent(
                    actionType = "EXPEDIENTE",
                    summary = "Documento indexado: ${title.trim().take(100)}",
                    details = "Fragmentos: $chunkCount | Confidencialidad: $confidentiality | Caso: ${safeCaseId.ifBlank { "General" }}",
                    targetId = docId
                )
                _statusBanner.value = "Indexado en base vectorial ($chunkCount fragmentos)."
                searchVectorDatabase(
                    query = _vectorSearchState.value.query,
                    fueroFilter = _vectorSearchState.value.fueroFilter,
                    onlyCustom = _vectorSearchState.value.onlyCustom,
                    useAiExpansion = false
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Custom document indexing error", e)
                _statusBanner.value = e.localizedMessage ?: "No se pudo indexar el documento."
            }
        }
    }

    fun deleteCustomDocument(documentId: String, title: String) {
        viewModelScope.launch {
            vectorRepo.deleteCustomDocument(documentId)
            firestoreRepo.deleteCustomDocumentMetadata(documentId)
            firestoreRepo.logAuditEvent(
                actionType = "ELIMINACION_DATOS",
                summary = "Documento propio eliminado: ${title.take(120)}",
                targetId = documentId
            )
            _statusBanner.value = "Documento eliminado del índice vectorial y de Firestore."
            searchVectorDatabase(
                query = _vectorSearchState.value.query,
                fueroFilter = _vectorSearchState.value.fueroFilter,
                onlyCustom = _vectorSearchState.value.onlyCustom,
                useAiExpansion = false
            )
        }
    }

    fun stopAllAudio() {
        ttsPlayer.stop()
        _ttsState.value = TtsPlaybackState()
    }

    override fun onCleared() {
        super.onCleared()
        ttsPlayer.stop()
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/ParaguayanLawChatViewModel.kt`

```kotlin
package com.example.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.Firebase
import com.google.firebase.ai.Chat
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.PublicPreviewAPI
import com.google.firebase.ai.type.Tool
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withTimeout

data class LexIapyChatMessage(
    val id: String,
    val isFromUser: Boolean,
    val text: String,
    val fuero: String,
    val sources: List<String> = emptyList(),
    val timestampMillis: Long = System.currentTimeMillis()
)

sealed interface ParaguayanLawChatUiState {
    data object Idle : ParaguayanLawChatUiState
    data class Loading(val messages: List<LexIapyChatMessage>) : ParaguayanLawChatUiState
    data class Streaming(
        val messages: List<LexIapyChatMessage>,
        val partialText: String,
        val sources: List<String>
    ) : ParaguayanLawChatUiState
    data class Success(val messages: List<LexIapyChatMessage>) : ParaguayanLawChatUiState
    data class Error(
        val errorMessage: String,
        val messages: List<LexIapyChatMessage>
    ) : ParaguayanLawChatUiState
}

@OptIn(PublicPreviewAPI::class)
class ParaguayanLawChatViewModel : ViewModel() {

    private companion object {
        const val TAG = "ParaguayanLawChatVM"
        const val MODEL_NAME = "gemini-3.8-flash"
        const val TIMEOUT_MS = 60_000L

        val PARAGUAY_LAW_SYSTEM_PROMPT = """
            Eres LexIAPY, un asistente jurídico académico especializado exclusivamente en la legislación, doctrina y jurisprudencia de la República del Paraguay.
            Reglas de respuesta:
            1. Responde siempre en castellano jurídico claro, preciso y estructurado (Base normativa -> Análisis jurídico -> Fuentes oficiales).
            2. Fundamenta tus respuestas en el derecho positivo paraguayo vigente: Constitución Nacional de 1992, Código Civil (Ley 1183/85), Código Procesal Civil (Ley 1337/88), Código Penal (Ley 1160/97), Código Procesal Penal (Ley 1286/98), Código del Trabajo (Ley 213/93), Código de la Niñez y la Adolescencia (Ley 1680/01) y Acordadas de la Corte Suprema de Justicia.
            3. Referencia portales oficiales verificables cuando corresponda: BACN (bacn.gov.py/leyes-paraguayas), Poder Judicial (pj.gov.py) y Corte Suprema de Justicia (csj.gov.py).
            4. Nunca inventes números de leyes, artículos ni fallos; si algo requiere verificación adicional en gaceta o expediente, indícalo con claridad.
            5. Cierra con una breve nota académica aclarando que la orientación es informativa y no sustituye patrocinio profesional.
        """.trimIndent()
    }

    private val generativeModel by lazy {
        Firebase.ai.generativeModel(
            modelName = MODEL_NAME,
            tools = listOf(Tool.googleSearch()),
            generationConfig = generationConfig {
                temperature = 0.25f
            },
            systemInstruction = content { text(PARAGUAY_LAW_SYSTEM_PROMPT) }
        )
    }

    private var chatSession: Chat? = null
    private val messageHistory = mutableListOf<LexIapyChatMessage>()
    private var lastSubmittedPrompt: String? = null
    private var lastSubmittedFuero: String = "General"

    private val _selectedFuero = MutableStateFlow("General")
    val selectedFuero: StateFlow<String> = _selectedFuero.asStateFlow()

    private val _uiState = MutableStateFlow<ParaguayanLawChatUiState>(ParaguayanLawChatUiState.Idle)
    val uiState: StateFlow<ParaguayanLawChatUiState> = _uiState.asStateFlow()

    fun selectFuero(fuero: String) {
        _selectedFuero.value = fuero
    }

    fun sendMessage(rawMessage: String) {
        val text = rawMessage.trim()
        val current = _uiState.value
        if (text.isEmpty() ||
            current is ParaguayanLawChatUiState.Loading ||
            current is ParaguayanLawChatUiState.Streaming
        ) {
            return
        }

        val fuero = _selectedFuero.value
        val userMessage = LexIapyChatMessage(
            id = "usr_${System.currentTimeMillis()}_${messageHistory.size}",
            isFromUser = true,
            text = text,
            fuero = fuero
        )
        messageHistory.add(userMessage)
        lastSubmittedPrompt = text
        lastSubmittedFuero = fuero

        streamResponse(prompt = text, fuero = fuero)
    }

    fun retryLastMessage() {
        val prompt = lastSubmittedPrompt ?: return
        val current = _uiState.value
        if (current is ParaguayanLawChatUiState.Loading ||
            current is ParaguayanLawChatUiState.Streaming
        ) {
            return
        }
        streamResponse(prompt = prompt, fuero = lastSubmittedFuero)
    }

    fun clearConversation() {
        messageHistory.clear()
        lastSubmittedPrompt = null
        chatSession = null
        _uiState.value = ParaguayanLawChatUiState.Idle
    }

    private fun getOrCreateSession(): Chat {
        return chatSession ?: generativeModel.startChat().also { chatSession = it }
    }

    private fun streamResponse(prompt: String, fuero: String) {
        viewModelScope.launch {
            _uiState.value = ParaguayanLawChatUiState.Loading(messageHistory.toList())
            val contextualPrompt = "Fuero / Materia: $fuero\nConsulta sobre derecho paraguayo: $prompt"
            val accumulated = StringBuilder()
            val sources = linkedSetOf<String>()

            try {
                val session = getOrCreateSession()
                withTimeout(TIMEOUT_MS) {
                    session.sendMessageStream(contextualPrompt).collect { chunk ->
                        val chunkText = chunk.text.orEmpty()
                        if (chunkText.isNotEmpty()) {
                            accumulated.append(chunkText)
                        }
                        chunk.candidates.firstOrNull()?.groundingMetadata?.groundingChunks?.forEach { gChunk ->
                            gChunk.web?.let { web ->
                                val label = listOfNotNull(
                                    web.title?.takeIf { it.isNotBlank() },
                                    web.uri?.takeIf { it.isNotBlank() }
                                ).joinToString(" — ")
                                if (label.isNotBlank()) sources.add(label)
                            }
                        }

                        if (accumulated.isNotEmpty()) {
                            _uiState.value = ParaguayanLawChatUiState.Streaming(
                                messages = messageHistory.toList(),
                                partialText = accumulated.toString(),
                                sources = sources.toList()
                            )
                        }
                    }
                }

                val finalText = accumulated.toString().trim()
                if (finalText.isEmpty()) {
                    _uiState.value = ParaguayanLawChatUiState.Error(
                        errorMessage = "El modelo Gemini no devolvió contenido. Intenta reformular tu consulta.",
                        messages = messageHistory.toList()
                    )
                    return@launch
                }

                val assistantMessage = LexIapyChatMessage(
                    id = "ast_${System.currentTimeMillis()}_${messageHistory.size}",
                    isFromUser = false,
                    text = finalText,
                    fuero = fuero,
                    sources = sources.toList()
                )
                messageHistory.add(assistantMessage)
                lastSubmittedPrompt = null
                _uiState.value = ParaguayanLawChatUiState.Success(messageHistory.toList())
            } catch (e: TimeoutCancellationException) {
                Log.e(TAG, "Gemini request timed out after 60s", e)
                _uiState.value = ParaguayanLawChatUiState.Error(
                    errorMessage = "La consulta superó el tiempo límite de 60 segundos. Intenta nuevamente.",
                    messages = messageHistory.toList()
                )
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                Log.e(TAG, "Gemini request failed", e)
                _uiState.value = ParaguayanLawChatUiState.Error(
                    errorMessage = e.localizedMessage
                        ?: "No se pudo obtener respuesta de Gemini para la consulta jurídica.",
                    messages = messageHistory.toList()
                )
            }
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/components/LexiaChrome.kt`

```kotlin
package com.example.ui.components

import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.SourceSans3FontFamily
import com.example.ui.theme.lexiaColors

@Composable
fun CsjBackdropContainer(
    isDarkTheme: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    val overlayColor by animateColorAsState(
        targetValue = extra.backdropOverlay,
        animationSpec = tween(durationMillis = 400),
        label = "csj_overlay_color"
    )

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(extra.ivory)
    ) {
        Crossfade(
            targetState = isDarkTheme,
            animationSpec = tween(durationMillis = 400),
            label = "csj_backdrop_crossfade"
        ) { dark ->
            Image(
                painter = painterResource(
                    id = if (dark) R.drawable.bg_csj_night else R.drawable.bg_csj_day
                ),
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(overlayColor)
        )
        content()
    }
}

@Composable
fun LexiaMonogramBadge(
    size: Dp = 44.dp,
    cornerRadius: Dp = 10.dp,
    fontSize: TextUnit = 22.sp,
    modifier: Modifier = Modifier
) {
    val extra = MaterialTheme.lexiaColors
    Box(
        modifier = modifier
            .size(size)
            .clip(RoundedCornerShape(cornerRadius))
            .background(extra.bronze),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "L",
            style = TextStyle(
                fontFamily = LibreBaskervilleFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = fontSize,
                lineHeight = fontSize
            ),
            color = extra.onBronze
        )
    }
}

@Composable
fun ThemeTogglePill(
    isDarkTheme: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
    compactLabel: Boolean = false
) {
    val extra = MaterialTheme.lexiaColors
    val label = if (isDarkTheme) "Modo claro" else "Modo oscuro"
    val a11y = if (isDarkTheme) {
        stringResource(R.string.toggle_theme_to_light)
    } else {
        stringResource(R.string.toggle_theme_to_dark)
    }

    Surface(
        color = extra.paper,
        shape = CircleShape,
        border = BorderStroke(1.dp, extra.line),
        modifier = modifier
            .heightIn(min = 40.dp)
            .clip(CircleShape)
            .semantics { contentDescription = a11y }
            .clickable(role = Role.Button, onClick = onToggle)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = if (isDarkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                contentDescription = null,
                tint = extra.text,
                modifier = Modifier.size(16.dp)
            )
            if (!compactLabel) {
                Text(
                    text = label,
                    style = TextStyle(
                        fontFamily = SourceSans3FontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 12.sp
                    ),
                    color = extra.text,
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun SectionHeaderBlock(
    eyebrow: String,
    title: String,
    subtitle: String,
    modifier: Modifier = Modifier,
    compactTitle: Boolean = false,
    trailing: (@Composable () -> Unit)? = null
) {
    val extra = MaterialTheme.lexiaColors
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = eyebrow.uppercase(),
                style = TextStyle(
                    fontFamily = SourceSans3FontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp,
                    letterSpacing = 2.1.sp
                ),
                color = extra.bronze
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = title,
                style = TextStyle(
                    fontFamily = LibreBaskervilleFontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = if (compactTitle) 20.sp else 28.sp,
                    lineHeight = if (compactTitle) 24.sp else 32.sp
                ),
                color = extra.text
            )
            if (subtitle.isNotBlank()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = extra.muted
                )
            }
        }
        if (trailing != null) {
            Spacer(modifier = Modifier.width(12.dp))
            trailing()
        }
    }
}

@Composable
fun FueroPillRow(
    fueros: List<String>,
    selectedFuero: String,
    onSelectFuero: (String) -> Unit,
    modifier: Modifier = Modifier,
    showActiveIndexBadge: Boolean = false,
    testTagPrefix: String = "fuero_pill"
) {
    val extra = MaterialTheme.lexiaColors
    Row(
        modifier = modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "FUERO",
            style = TextStyle(
                fontFamily = SourceSans3FontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 12.sp,
                letterSpacing = 1.sp
            ),
            color = extra.muted,
            modifier = Modifier.padding(end = 2.dp)
        )

        fueros.forEach { fuero ->
            val selected = selectedFuero == fuero
            Surface(
                color = if (selected) extra.chipActiveBg else extra.paper,
                shape = CircleShape,
                border = if (selected) null else BorderStroke(1.dp, extra.line),
                shadowElevation = if (selected) 2.dp else 0.dp,
                modifier = Modifier
                    .heightIn(min = 38.dp)
                    .clip(CircleShape)
                    .clickable(role = Role.RadioButton) { onSelectFuero(fuero) }
                    .testTag("${testTagPrefix}_$fuero")
            ) {
                Box(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = fuero,
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.SemiBold,
                            fontSize = 14.sp
                        ),
                        color = if (selected) extra.chipActiveText else extra.text,
                        maxLines = 1
                    )
                }
            }
        }

        if (showActiveIndexBadge) {
            Spacer(modifier = Modifier.width(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(8.dp)
                        .clip(CircleShape)
                        .background(extra.emeraldActiveDot)
                )
                Text(
                    text = "Índice de trabajo activo",
                    style = MaterialTheme.typography.bodySmall,
                    color = extra.muted,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}

@Composable
fun SearchPillField(
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    modifier: Modifier = Modifier,
    onSearchAction: (() -> Unit)? = null
) {
    val extra = MaterialTheme.lexiaColors
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = {
            Text(
                text = placeholder,
                style = MaterialTheme.typography.bodyMedium,
                color = extra.placeholder,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        },
        leadingIcon = {
            Icon(
                imageVector = Icons.Outlined.Search,
                contentDescription = null,
                tint = extra.muted,
                modifier = Modifier.size(19.dp)
            )
        },
        singleLine = true,
        shape = CircleShape,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onSearchAction?.invoke() }),
        colors = OutlinedTextFieldDefaults.colors(
            focusedContainerColor = extra.paper,
            unfocusedContainerColor = extra.paper,
            focusedBorderColor = extra.steel,
            unfocusedBorderColor = extra.line,
            focusedTextColor = extra.text,
            unfocusedTextColor = extra.text,
            cursorColor = extra.bronze
        ),
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = 50.dp)
    )
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/AuthScreen.kt`

```kotlin
package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.ManageSearch
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material.icons.rounded.Login
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.credentials.CredentialManager
import com.example.R
import com.example.data.remote.attemptAutoSignIn
import com.example.data.remote.onGoogleSignInClicked
import com.example.ui.components.CsjBackdropContainer
import com.example.ui.components.LexiaMonogramBadge
import com.example.ui.components.ThemeTogglePill
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.SourceSans3FontFamily
import com.example.ui.theme.lexiaColors

@Composable
fun AuthScreen(
    isDarkTheme: Boolean,
    onToggleTheme: () -> Unit,
    onAuthSuccess: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    val extra = MaterialTheme.lexiaColors

    var isLoading by remember { mutableStateOf(false) }
    var isAutoChecking by remember { mutableStateOf(true) }
    var errorMessage by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(Unit) {
        attemptAutoSignIn(
            context = context,
            credentialManager = credentialManager,
            onAuthSuccess = {
                isAutoChecking = false
                onAuthSuccess()
            },
            onUnauthenticated = {
                isAutoChecking = false
            },
            scope = scope
        )
    }

    CsjBackdropContainer(isDarkTheme = isDarkTheme) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 540.dp)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        LexiaMonogramBadge(size = 40.dp, cornerRadius = 10.dp, fontSize = 20.sp)
                        Column {
                            Text(
                                text = "LexIAPY",
                                style = TextStyle(
                                    fontFamily = LibreBaskervilleFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 22.sp,
                                    lineHeight = 24.sp
                                ),
                                color = extra.text
                            )
                            Text(
                                text = "PARAGUAY · DERECHO",
                                style = TextStyle(
                                    fontFamily = SourceSans3FontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp,
                                    letterSpacing = 1.6.sp
                                ),
                                color = extra.bronze
                            )
                        }
                    }

                    ThemeTogglePill(
                        isDarkTheme = isDarkTheme,
                        onToggle = onToggleTheme,
                        modifier = Modifier.testTag("auth_theme_toggle_button")
                    )
                }

                Card(
                    shape = RoundedCornerShape(22.dp),
                    colors = CardDefaults.cardColors(containerColor = extra.paper),
                    border = BorderStroke(1.dp, extra.line),
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(5.dp)
                                .background(extra.bronze)
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(106.dp)
                        ) {
                            Image(
                                painter = painterResource(
                                    id = if (isDarkTheme) R.drawable.bg_csj_night else R.drawable.bg_csj_day
                                ),
                                contentDescription = stringResource(R.string.auth_headline),
                                contentScale = ContentScale.Crop,
                                modifier = Modifier.fillMaxSize()
                            )
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .background(
                                        Brush.verticalGradient(
                                            colors = listOf(
                                                extra.navy.copy(alpha = 0.25f),
                                                extra.navy.copy(alpha = 0.90f)
                                            )
                                        )
                                    )
                                    .padding(horizontal = 16.dp, vertical = 12.dp),
                                contentAlignment = Alignment.BottomStart
                            ) {
                                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                                    Text(
                                        text = "ACCESO ACADÉMICO",
                                        style = TextStyle(
                                            fontFamily = SourceSans3FontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp,
                                            letterSpacing = 1.8.sp
                                        ),
                                        color = extra.bronzeSoft
                                    )
                                    Text(
                                        text = stringResource(R.string.auth_headline),
                                        style = MaterialTheme.typography.titleLarge,
                                        color = extra.methodText
                                    )
                                }
                            }
                        }

                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Text(
                                text = stringResource(R.string.auth_description),
                                style = MaterialTheme.typography.bodySmall,
                                color = extra.muted
                            )

                            val cancelledMsg = stringResource(R.string.auth_error_cancelled)
                            Button(
                                onClick = {
                                    errorMessage = null
                                    isLoading = true
                                    onGoogleSignInClicked(
                                        context = context,
                                        credentialManager = credentialManager,
                                        onAuthSuccess = {
                                            isLoading = false
                                            onAuthSuccess()
                                        },
                                        onAuthError = { msg ->
                                            isLoading = false
                                            errorMessage = msg
                                        },
                                        scope = scope,
                                        onAuthCancelled = {
                                            isLoading = false
                                            errorMessage = cancelledMsg
                                        }
                                    )
                                },
                                enabled = !isLoading,
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = extra.bronze,
                                    contentColor = extra.onBronze,
                                    disabledContainerColor = extra.bronze.copy(alpha = 0.55f),
                                    disabledContentColor = extra.onBronze
                                ),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(50.dp)
                                    .testTag("google_sign_in_button")
                            ) {
                                if (isLoading) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(20.dp),
                                        color = extra.onBronze,
                                        strokeWidth = 2.dp
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = stringResource(R.string.auth_loading),
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Rounded.Login,
                                        contentDescription = null,
                                        modifier = Modifier.size(20.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = stringResource(R.string.auth_google_button),
                                        style = MaterialTheme.typography.labelLarge
                                    )
                                }
                            }

                            if (isAutoChecking && !isLoading) {
                                Text(
                                    text = "Verificando sesión guardada…",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = extra.muted
                                )
                            }

                            if (errorMessage != null) {
                                Surface(
                                    color = extra.errorBg,
                                    shape = RoundedCornerShape(14.dp),
                                    border = BorderStroke(1.dp, extra.errorText.copy(alpha = 0.28f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = errorMessage.orEmpty(),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = extra.errorText,
                                        modifier = Modifier.padding(10.dp)
                                    )
                                }
                            }

                            HorizontalDivider(color = extra.line)

                            FeatureHighlightRow(
                                icon = Icons.Outlined.AutoAwesome,
                                title = "Chat IA con Fuentes BACN/CSJ",
                                subtitle = "Verificación web en tiempo real y pensamiento profundo."
                            )
                            FeatureHighlightRow(
                                icon = Icons.Outlined.ManageSearch,
                                title = "Índice Vectorial + Documentos",
                                subtitle = "Códigos paraguayos y tus propios textos jurídicos."
                            )
                            FeatureHighlightRow(
                                icon = Icons.Outlined.Public,
                                title = "Portales Oficiales Verificados",
                                subtitle = "Acceso directo a BACN, Poder Judicial y Corte Suprema."
                            )

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.VerifiedUser,
                                    contentDescription = null,
                                    tint = extra.bronze,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = "Orientación académica. No es patrocinio.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extra.muted
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun FeatureHighlightRow(
    icon: ImageVector,
    title: String,
    subtitle: String
) {
    val extra = MaterialTheme.lexiaColors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(RoundedCornerShape(9.dp))
                .background(extra.ivory)
                .border(1.dp, extra.line, RoundedCornerShape(9.dp)),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = extra.bronze,
                modifier = Modifier.size(16.dp)
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = extra.text
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = extra.muted
            )
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/ChatScreen.kt`

```kotlin
package com.example.ui.screens

import android.app.Activity
import android.content.ActivityNotFoundException
import android.content.Intent
import android.graphics.BitmapFactory
import android.net.Uri
import android.provider.OpenableColumns
import android.speech.RecognizerIntent
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.PickVisualMediaRequest
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.filled.HistoryToggleOff
import androidx.compose.material.icons.outlined.AddComment
import androidx.compose.material.icons.outlined.Article
import androidx.compose.material.icons.outlined.AttachFile
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.Check
import androidx.compose.material.icons.outlined.Close
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DarkMode
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material.icons.outlined.ExpandLess
import androidx.compose.material.icons.outlined.ExpandMore
import androidx.compose.material.icons.outlined.FactCheck
import androidx.compose.material.icons.outlined.Flag
import androidx.compose.material.icons.outlined.FolderOpen
import androidx.compose.material.icons.outlined.FolderShared
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.HistoryToggleOff
import androidx.compose.material.icons.outlined.LightMode
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.OpenInBrowser
import androidx.compose.material.icons.outlined.Policy
import androidx.compose.material.icons.outlined.PostAdd
import androidx.compose.material.icons.outlined.Psychology
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.School
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material.icons.outlined.Smartphone
import androidx.compose.material.icons.outlined.StopCircle
import androidx.compose.material.icons.outlined.Summarize
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material.icons.rounded.Mic
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.catalog.ParaguayLegalCatalog
import com.example.data.domain.CitationVerificationStatus
import com.example.data.domain.VerifiedCitationItem
import com.example.data.remote.ChatMessageRecord
import com.example.data.remote.LegalCaseRecord
import com.example.ui.AnalysisOption
import com.example.ui.ChatUiState
import com.example.ui.CitationVerificationDialogState
import com.example.ui.PendingAttachment
import com.example.ui.StreamingChatState
import com.example.ui.TtsPlaybackState
import com.example.ui.UiState
import com.example.ui.components.FueroPillRow
import com.example.ui.components.SectionHeaderBlock
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.MicCircleBlack
import com.example.ui.theme.OnMicCircleBlack
import com.example.ui.theme.SourceSans3FontFamily
import com.example.ui.theme.lexiaColors
import com.google.firebase.Timestamp
import kotlinx.coroutines.delay
import java.io.BufferedReader
import java.io.InputStreamReader
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun ChatScreen(
    messagesState: UiState<List<ChatMessageRecord>>,
    temporaryMessages: List<ChatMessageRecord>,
    isTemporaryChat: Boolean,
    streamingState: StreamingChatState,
    selectedAnalysisOption: AnalysisOption,
    selectedFuero: String,
    pendingAttachment: PendingAttachment?,
    ttsState: TtsPlaybackState,
    prefilledPrompt: String?,
    structuredUiState: ChatUiState,
    isStructuredMode: Boolean,
    isDarkTheme: Boolean,
    onOpenDrawer: () -> Unit,
    onToggleTemporaryChat: () -> Boolean,
    onToggleTheme: () -> Unit,
    onToggleStructuredMode: (Boolean) -> Unit,
    onSendStructuredPrompt: (String) -> Unit,
    onRetryStructured: () -> Unit,
    onClearStructuredConversation: () -> Unit,
    onClearPrefilledPrompt: () -> Unit,
    onSelectAnalysisOption: (AnalysisOption) -> Unit,
    onSelectFuero: (String) -> Unit,
    onNewConversation: () -> Unit,
    onAttachImage: (String, android.graphics.Bitmap) -> Unit,
    onAttachTextDocument: (String, String) -> Unit,
    onAttachBinaryDocument: (String, ByteArray, String) -> Unit,
    onClearAttachment: () -> Unit,
    onSendPrompt: (String) -> Unit,
    onToggleTts: (String, String) -> Unit,
    onSaveCitation: (title: String, fuero: String, sourceName: String, sourceUrl: String, excerpt: String) -> Unit,
    availableCases: List<LegalCaseRecord> = emptyList(),
    activeCase: LegalCaseRecord? = null,
    onSelectActiveCase: (String?) -> Unit = {},
    citationVerificationState: CitationVerificationDialogState? = null,
    onVerifyCitations: (ChatMessageRecord) -> Unit = {},
    onDismissCitationVerification: () -> Unit = {},
    onReportCitationIssue: (VerifiedCitationItem, String) -> Unit = { _, _ -> },
    onSaveAsDraft: (ChatMessageRecord) -> Unit = {},
    onCreateTaskFromChat: (title: String, days: Int, fuero: String, ruleName: String) -> Unit = { _, _, _, _ -> }
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val extra = MaterialTheme.lexiaColors

    var inputText by rememberSaveable { mutableStateOf("") }
    var temporaryHint by remember { mutableStateOf<String?>(null) }

    var attachMenuExpanded by remember { mutableStateOf(false) }
    var analyzeMenuExpanded by remember { mutableStateOf(false) }
    var moreMenuExpanded by remember { mutableStateOf(false) }
    var fueroSubmenuExpanded by remember { mutableStateOf(false) }
    var caseSelectorExpanded by remember { mutableStateOf(false) }
    var taskDialogSeed by remember { mutableStateOf<String?>(null) }

    val listState = rememberLazyListState()

    val showTemporaryHint: (String) -> Unit = { hint ->
        temporaryHint = hint
    }

    LaunchedEffect(temporaryHint) {
        if (temporaryHint != null) {
            delay(2800L)
            temporaryHint = null
        }
    }

    LaunchedEffect(prefilledPrompt) {
        if (!prefilledPrompt.isNullOrBlank()) {
            inputText = prefilledPrompt
            onClearPrefilledPrompt()
        }
    }

    // Selector de imagen desde el dispositivo (Photo Picker sin permisos)
    val deviceImagePicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.PickVisualMedia()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val fileName = resolveFileName(context, uri) ?: "Imagen del dispositivo"
                val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                val bitmap = bytes?.let { BitmapFactory.decodeByteArray(it, 0, it.size) }
                if (bitmap != null) {
                    onAttachImage(fileName, bitmap)
                    showTemporaryHint("Imagen adjuntada desde el dispositivo: $fileName")
                } else {
                    showTemporaryHint("No se pudo decodificar la imagen seleccionada.")
                }
            } catch (e: Exception) {
                showTemporaryHint("Error al leer imagen: ${e.localizedMessage ?: "desconocido"}")
            }
        }
    }

    // Selector de archivos desde el almacenamiento (SAF sin permisos)
    val storageDocumentPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val fileName = resolveFileName(context, uri) ?: "Documento del almacenamiento"
                val mimeType = context.contentResolver.getType(uri).orEmpty()
                if (mimeType.startsWith("image/")) {
                    val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    val bitmap = bytes?.let { BitmapFactory.decodeByteArray(it, 0, it.size) }
                    if (bitmap != null) {
                        onAttachImage(fileName, bitmap)
                        showTemporaryHint("Imagen adjuntada: $fileName")
                    }
                } else if (mimeType == "application/pdf") {
                    val bytes = context.contentResolver.openInputStream(uri)?.use { it.readBytes() }
                    if (bytes != null && bytes.size <= 18 * 1024 * 1024) {
                        onAttachBinaryDocument(fileName, bytes, "application/pdf")
                        showTemporaryHint("PDF adjuntado desde el almacenamiento: $fileName")
                    } else {
                        showTemporaryHint("El PDF supera el límite de 18 MB.")
                    }
                } else {
                    val text = context.contentResolver.openInputStream(uri)?.use { stream ->
                        BufferedReader(InputStreamReader(stream)).readText()
                    }.orEmpty()
                    if (text.isNotBlank()) {
                        onAttachTextDocument(fileName, text)
                        showTemporaryHint("Documento adjuntado: $fileName")
                    } else {
                        showTemporaryHint("El archivo seleccionado no contiene texto legible.")
                    }
                }
            } catch (e: Exception) {
                showTemporaryHint("No se pudo abrir el archivo: ${e.localizedMessage ?: "error"}")
            }
        }
    }

    // Dictado por voz del sistema
    val speechLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val spoken = result.data
                ?.getStringArrayListExtra(RecognizerIntent.EXTRA_RESULTS)
                ?.firstOrNull()
                ?.trim()
            if (!spoken.isNullOrBlank()) {
                inputText = if (inputText.isBlank()) spoken else "$inputText $spoken"
                showTemporaryHint("Texto dictado agregado a la consulta.")
            }
        }
    }

    val displayedMessages = if (isTemporaryChat) {
        temporaryMessages
    } else {
        (messagesState as? UiState.Success)?.data.orEmpty()
    }

    val streamingTextPreview = (streamingState as? StreamingChatState.Streaming)?.text.orEmpty()

    LaunchedEffect(displayedMessages.size, streamingState, streamingTextPreview) {
        val extraItem = if (streamingState !is StreamingChatState.Idle) 1 else 0
        val total = displayedMessages.size + extraItem
        if (total > 0) {
            listState.animateScrollToItem(total - 1)
        }
    }

    val isBusy = if (isStructuredMode) {
        structuredUiState is ChatUiState.Loading
    } else {
        streamingState is StreamingChatState.Preparing || streamingState is StreamingChatState.Streaming
    }

    val sendCurrentPrompt = {
        if (!isBusy && (inputText.isNotBlank() || pendingAttachment != null)) {
            val toSend = inputText
            inputText = ""
            if (isStructuredMode) {
                onSendStructuredPrompt(toSend)
            } else {
                onSendPrompt(toSend)
            }
        }
    }

    val fueroOptions = remember {
        listOf("General") + ParaguayLegalCatalog.fueros.filter { it != "Todos" }
    }

    BoxWithConstraints(
        modifier = Modifier
            .fillMaxSize()
            .imePadding()
    ) {
        val isWide = maxWidth >= 640.dp
        val horizontalPad = if (isWide) 28.dp else 12.dp
        val verticalPad = if (isWide) 20.dp else 10.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = horizontalPad, vertical = verticalPad),
            verticalArrangement = Arrangement.spacedBy(if (isWide) 14.dp else 10.dp)
        ) {
            // Encabezado fiel al HTML ("CONSULTA" + "¿Qué querés consultar hoy?" + acciones)
            SectionHeaderBlock(
                eyebrow = "Consulta",
                title = "¿Qué querés consultar hoy?",
                subtitle = if (isWide) {
                    "Formulá tu pregunta. LexIAPY responde con fragmentos del índice y la fuente de cada afirmación."
                } else {
                    ""
                },
                compactTitle = !isWide,
                trailing = {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Botón Chat temporal (estilo pill del HTML)
                        Surface(
                            color = if (isTemporaryChat) extra.chipActiveBg else extra.paper,
                            shape = CircleShape,
                            border = if (isTemporaryChat) null else BorderStroke(1.dp, extra.line),
                            modifier = Modifier
                                .heightIn(min = 38.dp)
                                .clip(CircleShape)
                                .clickable(role = Role.Button) {
                                    val active = onToggleTemporaryChat()
                                    showTemporaryHint(
                                        if (active) {
                                            "Chat temporal activado: esta sesión no se guardará en el historial."
                                        } else {
                                            "Chat temporal desactivado: historial sincronizado activo."
                                        }
                                    )
                                }
                                .testTag("chat_temporary_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = if (isTemporaryChat) {
                                        Icons.Filled.HistoryToggleOff
                                    } else {
                                        Icons.Outlined.HistoryToggleOff
                                    },
                                    contentDescription = stringResource(R.string.chat_temp_toggle),
                                    tint = if (isTemporaryChat) extra.chipActiveText else extra.text,
                                    modifier = Modifier.size(15.dp)
                                )
                                if (isWide || isTemporaryChat) {
                                    Text(
                                        text = if (isTemporaryChat) "Temporal" else "Efímero",
                                        style = TextStyle(
                                            fontFamily = SourceSans3FontFamily,
                                            fontWeight = FontWeight.SemiBold,
                                            fontSize = 13.sp
                                        ),
                                        color = if (isTemporaryChat) extra.chipActiveText else extra.text
                                    )
                                }
                            }
                        }

                        // Botón Limpiar / Nueva consulta (fiel al botón Limpiar del HTML)
                        Surface(
                            color = extra.paper,
                            shape = CircleShape,
                            border = BorderStroke(1.dp, extra.line),
                            modifier = Modifier
                                .heightIn(min = 38.dp)
                                .clip(CircleShape)
                                .clickable(role = Role.Button) {
                                    if (isStructuredMode) {
                                        onClearStructuredConversation()
                                    } else {
                                        onNewConversation()
                                    }
                                    showTemporaryHint("Nueva consulta iniciada.")
                                }
                                .testTag("chat_clear_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.DeleteSweep,
                                    contentDescription = "Limpiar",
                                    tint = extra.text,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = "Limpiar",
                                    style = TextStyle(
                                        fontFamily = SourceSans3FontFamily,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 13.sp
                                    ),
                                    color = extra.text
                                )
                            }
                        }
                    }
                }
            )

            // Tira horizontal de Fueros + indicador verde "Índice de trabajo activo"
            FueroPillRow(
                fueros = fueroOptions,
                selectedFuero = selectedFuero,
                onSelectFuero = { fuero ->
                    onSelectFuero(fuero)
                    showTemporaryHint("Fuero seleccionado: $fuero")
                },
                showActiveIndexBadge = isWide,
                testTagPrefix = "chat_fuero_pill"
            )

            // Selector compacto de Memoria de Expediente activo (aislamiento y contexto del caso)
            if (availableCases.isNotEmpty() || activeCase != null) {
                Box {
                    Surface(
                        color = if (activeCase != null) extra.successBg else extra.paper,
                        shape = CircleShape,
                        border = BorderStroke(
                            1.dp,
                            if (activeCase != null) extra.successText.copy(alpha = 0.45f) else extra.line
                        ),
                        modifier = Modifier
                            .clip(CircleShape)
                            .clickable(role = Role.Button) { caseSelectorExpanded = true }
                            .testTag("chat_case_memory_button")
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FolderShared,
                                contentDescription = "Memoria de expediente",
                                tint = if (activeCase != null) extra.successText else extra.bronze,
                                modifier = Modifier.size(16.dp)
                            )
                            Text(
                                text = if (activeCase != null) {
                                    "Expediente: ${activeCase.caratula} (${activeCase.confidentiality})"
                                } else {
                                    "Vincular expediente (${availableCases.size})"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = if (activeCase != null) extra.successText else extra.text,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.widthIn(max = 280.dp)
                            )
                        }
                    }

                    DropdownMenu(
                        expanded = caseSelectorExpanded,
                        onDismissRequest = { caseSelectorExpanded = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Sin expediente vinculado (consulta general)") },
                            trailingIcon = if (activeCase == null) {
                                { Icon(Icons.Outlined.Check, contentDescription = null) }
                            } else {
                                null
                            },
                            onClick = {
                                caseSelectorExpanded = false
                                onSelectActiveCase(null)
                            }
                        )
                        availableCases.forEach { legalCase ->
                            DropdownMenuItem(
                                text = { Text("${legalCase.caratula} · ${legalCase.fuero}") },
                                trailingIcon = if (activeCase?.id == legalCase.id) {
                                    { Icon(Icons.Outlined.Check, contentDescription = null) }
                                } else {
                                    null
                                },
                                onClick = {
                                    caseSelectorExpanded = false
                                    onSelectActiveCase(legalCase.id)
                                }
                            )
                        }
                    }
                }
            }

            // Contenedor principal de conversación redondeado 22dp (idéntico al HTML)
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = extra.paper),
                border = BorderStroke(1.dp, extra.line),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    // Área de mensajes scrollable
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        if (isStructuredMode) {
                            StructuredChatPanel(
                                uiState = structuredUiState,
                                ttsState = ttsState,
                                onPickStarter = { inputText = it },
                                onRetry = onRetryStructured,
                                onToggleTts = onToggleTts,
                                onSaveCitation = { title, sourceName, excerpt ->
                                    onSaveCitation(
                                        title,
                                        selectedFuero,
                                        sourceName,
                                        "https://www.bacn.gov.py/leyes-paraguayas",
                                        excerpt.take(2500)
                                    )
                                },
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                            )
                        } else {
                            when {
                                !isTemporaryChat && messagesState is UiState.Error -> {
                                    Surface(
                                        color = extra.errorBg,
                                        shape = RoundedCornerShape(16.dp),
                                        border = BorderStroke(1.dp, extra.errorText.copy(alpha = 0.35f)),
                                        modifier = Modifier
                                            .align(Alignment.Center)
                                            .padding(20.dp)
                                    ) {
                                        Text(
                                            text = messagesState.message,
                                            color = extra.errorText,
                                            style = MaterialTheme.typography.bodyMedium,
                                            modifier = Modifier.padding(16.dp)
                                        )
                                    }
                                }

                                displayedMessages.isEmpty() && streamingState is StreamingChatState.Idle -> {
                                    ChatEmptyState(
                                        selectedAnalysisOption = selectedAnalysisOption,
                                        selectedFuero = selectedFuero,
                                        isTemporaryChat = isTemporaryChat,
                                        onPickStarter = { starter ->
                                            inputText = starter
                                        }
                                    )
                                }

                                else -> {
                                    LazyColumn(
                                        state = listState,
                                        modifier = Modifier
                                            .fillMaxSize()
                                            .testTag("chat_message_list"),
                                        contentPadding = PaddingValues(
                                            horizontal = if (isWide) 24.dp else 14.dp,
                                            vertical = 16.dp
                                        ),
                                        verticalArrangement = Arrangement.spacedBy(14.dp)
                                    ) {
                                        items(displayedMessages, key = { it.id }) { msg ->
                                            val timeLabel = formatMessageTime(msg.createdAt)
                                            if (msg.role == "USER") {
                                                UserMessageBubble(
                                                    text = msg.text,
                                                    timestampLabel = timeLabel
                                                )
                                            } else {
                                                AssistantMessageCard(
                                                    message = msg,
                                                    timestampLabel = timeLabel,
                                                    ttsState = ttsState,
                                                    onToggleTts = {
                                                        showTemporaryHint("Reproducción de voz jurídica")
                                                        onToggleTts(msg.id, msg.text)
                                                    },
                                                    onCopy = {
                                                        clipboard.setText(AnnotatedString(msg.text))
                                                        showTemporaryHint("Respuesta copiada al portapapeles.")
                                                    },
                                                    onSaveCitation = {
                                                        showTemporaryHint("Guardando cita en tu biblioteca…")
                                                        onSaveCitation(
                                                            msg.text.lineSequence().firstOrNull().orEmpty().take(90)
                                                                .ifBlank { "Consulta jurídica" },
                                                            selectedFuero,
                                                            msg.citations.firstOrNull() ?: "LexIAPY (${msg.modelUsed})",
                                                            "https://www.bacn.gov.py/leyes-paraguayas",
                                                            msg.text.take(2500)
                                                        )
                                                    },
                                                    onVerifyCitations = {
                                                        showTemporaryHint("Verificando citas y vigencia normativa…")
                                                        onVerifyCitations(msg)
                                                    },
                                                    onSaveAsDraft = {
                                                        onSaveAsDraft(msg)
                                                    },
                                                    onCreateTask = {
                                                        taskDialogSeed = msg.text.lineSequence().firstOrNull().orEmpty().take(90)
                                                            .ifBlank { "Seguimiento jurídico" }
                                                    },
                                                    onShareText = {
                                                        val sendIntent = Intent(Intent.ACTION_SEND).apply {
                                                            type = "text/plain"
                                                            putExtra(Intent.EXTRA_SUBJECT, "LexIAPY Paraguay · Consulta")
                                                            putExtra(Intent.EXTRA_TEXT, msg.text)
                                                        }
                                                        context.startActivity(Intent.createChooser(sendIntent, "Exportar análisis jurídico"))
                                                    }
                                                )
                                            }
                                        }

                                        when (streamingState) {
                                            is StreamingChatState.Preparing -> {
                                                item(key = "streaming_preparing") {
                                                    StreamingStatusCard(
                                                        label = "${selectedAnalysisOption.label} · Consultando derecho paraguayo…",
                                                        text = "",
                                                        sources = emptyList()
                                                    )
                                                }
                                            }

                                            is StreamingChatState.Streaming -> {
                                                item(key = "streaming_active") {
                                                    StreamingStatusCard(
                                                        label = "${selectedAnalysisOption.label} · Redactando respuesta…",
                                                        text = streamingState.text,
                                                        sources = streamingState.sources
                                                    )
                                                }
                                            }

                                            is StreamingChatState.Error -> {
                                                item(key = "streaming_error") {
                                                    Surface(
                                                        color = extra.errorBg,
                                                        shape = RoundedCornerShape(16.dp),
                                                        border = BorderStroke(1.dp, extra.errorText.copy(alpha = 0.35f)),
                                                        modifier = Modifier.fillMaxWidth()
                                                    ) {
                                                        Text(
                                                            text = streamingState.message,
                                                            color = extra.errorText,
                                                            style = MaterialTheme.typography.bodyMedium,
                                                            modifier = Modifier.padding(14.dp)
                                                        )
                                                    }
                                                }
                                            }

                                            StreamingChatState.Idle -> Unit
                                        }
                                    }
                                }
                            }
                        }

                        // Aviso temporal flotante de interacciones
                        androidx.compose.animation.AnimatedVisibility(
                            visible = !temporaryHint.isNullOrBlank(),
                            enter = fadeIn(),
                            exit = fadeOut(),
                            modifier = Modifier
                                .align(Alignment.BottomCenter)
                                .padding(horizontal = 14.dp, vertical = 8.dp)
                        ) {
                            Surface(
                                color = extra.navy,
                                shape = CircleShape,
                                shadowElevation = 4.dp
                            ) {
                                Text(
                                    text = temporaryHint.orEmpty(),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = Color.White,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }

                    HorizontalDivider(color = extra.line, thickness = 1.dp)

                    // Dock de formulario inferior dentro de la tarjeta (idéntico al HTML)
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(extra.paper)
                            .padding(horizontal = 14.dp, vertical = 10.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        // Chip del adjunto pendiente
                        if (pendingAttachment != null) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = extra.warningBg,
                                    shape = CircleShape,
                                    border = BorderStroke(1.dp, extra.line)
                                ) {
                                    Row(
                                        verticalAlignment = Alignment.CenterVertically,
                                        modifier = Modifier.padding(start = 12.dp, end = 4.dp, top = 4.dp, bottom = 4.dp)
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.AttachFile,
                                            contentDescription = null,
                                            tint = extra.warningText,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = pendingAttachment.name,
                                            style = MaterialTheme.typography.labelMedium,
                                            color = extra.warningText,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                            modifier = Modifier.widthIn(max = 220.dp)
                                        )
                                        IconButton(
                                            onClick = {
                                                onClearAttachment()
                                                showTemporaryHint("Adjunto eliminado.")
                                            },
                                            modifier = Modifier.size(28.dp)
                                        ) {
                                            Icon(
                                                imageVector = Icons.Outlined.Close,
                                                contentDescription = "Quitar adjunto",
                                                tint = extra.warningText,
                                                modifier = Modifier.size(15.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Caja de texto redondeada 16dp (--input-bg) + botón circular bronce de envío
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = inputText,
                                onValueChange = { inputText = it },
                                placeholder = {
                                    Text(
                                        text = "Preguntá sobre la Constitución, códigos o jerarquía…",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = extra.placeholder,
                                        maxLines = 2
                                    )
                                },
                                minLines = 1,
                                maxLines = 5,
                                shape = RoundedCornerShape(16.dp),
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                                keyboardActions = KeyboardActions(onSend = { sendCurrentPrompt() }),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = extra.inputBg,
                                    unfocusedContainerColor = extra.inputBg,
                                    focusedBorderColor = extra.steel,
                                    unfocusedBorderColor = extra.line,
                                    focusedTextColor = extra.text,
                                    unfocusedTextColor = extra.text,
                                    cursorColor = extra.bronze
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("chat_prompt_input")
                            )

                            val canSend = !isBusy && (inputText.isNotBlank() || pendingAttachment != null)
                            IconButton(
                                onClick = sendCurrentPrompt,
                                enabled = canSend,
                                colors = IconButtonDefaults.iconButtonColors(
                                    containerColor = extra.bronze,
                                    contentColor = extra.onBronze,
                                    disabledContainerColor = extra.bronze.copy(alpha = 0.40f),
                                    disabledContentColor = extra.onBronze.copy(alpha = 0.70f)
                                ),
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .testTag("chat_send_button")
                            ) {
                                if (isBusy) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(20.dp),
                                        strokeWidth = 2.dp,
                                        color = extra.onBronze
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.Send,
                                        contentDescription = stringResource(R.string.chat_send),
                                        modifier = Modifier.size(19.dp)
                                    )
                                }
                            }
                        }

                        // Fila compacta de herramientas (Adjuntar, Analizar, Más opciones, Micrófono circular negro)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            // Izquierda: Botón Adjuntar (solo icono clip)
                            Box {
                                IconButton(
                                    onClick = {
                                        attachMenuExpanded = true
                                        showTemporaryHint("Adjuntar archivo o imagen para analizar")
                                    },
                                    modifier = Modifier
                                        .size(48.dp)
                                        .testTag("chat_attach_button")
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.AttachFile,
                                        contentDescription = stringResource(R.string.chat_attach_button),
                                        tint = extra.muted
                                    )
                                }

                                DropdownMenu(
                                    expanded = attachMenuExpanded,
                                    onDismissRequest = { attachMenuExpanded = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.chat_attach_device)) },
                                        leadingIcon = {
                                            Icon(Icons.Outlined.Smartphone, contentDescription = null)
                                        },
                                        onClick = {
                                            attachMenuExpanded = false
                                            showTemporaryHint("Selecciona una imagen desde tu dispositivo")
                                            deviceImagePicker.launch(
                                                PickVisualMediaRequest(ActivityResultContracts.PickVisualMedia.ImageOnly)
                                            )
                                        }
                                    )
                                    DropdownMenuItem(
                                        text = { Text(stringResource(R.string.chat_attach_storage)) },
                                        leadingIcon = {
                                            Icon(Icons.Outlined.FolderOpen, contentDescription = null)
                                        },
                                        onClick = {
                                            attachMenuExpanded = false
                                            showTemporaryHint("Selecciona un PDF o documento del almacenamiento")
                                            storageDocumentPicker.launch(
                                                arrayOf("application/pdf", "text/*", "application/json")
                                            )
                                        }
                                    )
                                }
                            }

                            // Centro: Botón Analizar + Botón Más Opciones (...)
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Box {
                                    val analyzeIcon = when (selectedAnalysisOption) {
                                        AnalysisOption.WEB_SEARCH -> Icons.Outlined.Public
                                        AnalysisOption.EXPLAIN -> Icons.Outlined.School
                                        AnalysisOption.DEEP_RESEARCH -> Icons.Outlined.Psychology
                                        AnalysisOption.CONTRACT_REVIEW -> Icons.Outlined.Policy
                                        AnalysisOption.DRAFT_PREP -> Icons.Outlined.EditNote
                                        AnalysisOption.CASE_SUMMARY -> Icons.Outlined.Summarize
                                    }
                                    IconButton(
                                        onClick = {
                                            analyzeMenuExpanded = true
                                            showTemporaryHint("Analizar: elige el modo de trabajo jurídico")
                                        },
                                        colors = IconButtonDefaults.iconButtonColors(
                                            containerColor = extra.ivory,
                                            contentColor = extra.bronze
                                        ),
                                        modifier = Modifier
                                            .size(48.dp)
                                            .border(1.dp, extra.line, CircleShape)
                                            .testTag("chat_analyze_button")
                                    ) {
                                        Icon(
                                            imageVector = analyzeIcon,
                                            contentDescription = stringResource(R.string.chat_analyze_button)
                                        )
                                    }

                                    DropdownMenu(
                                        expanded = analyzeMenuExpanded,
                                        onDismissRequest = { analyzeMenuExpanded = false }
                                    ) {
                                        AnalysisOption.entries.forEach { option ->
                                            val icon = when (option) {
                                                AnalysisOption.WEB_SEARCH -> Icons.Outlined.Public
                                                AnalysisOption.EXPLAIN -> Icons.Outlined.School
                                                AnalysisOption.DEEP_RESEARCH -> Icons.Outlined.Psychology
                                                AnalysisOption.CONTRACT_REVIEW -> Icons.Outlined.Policy
                                                AnalysisOption.DRAFT_PREP -> Icons.Outlined.EditNote
                                                AnalysisOption.CASE_SUMMARY -> Icons.Outlined.Summarize
                                            }
                                            DropdownMenuItem(
                                                text = { Text(option.label) },
                                                leadingIcon = { Icon(icon, contentDescription = null) },
                                                trailingIcon = if (selectedAnalysisOption == option) {
                                                    { Icon(Icons.Outlined.Check, contentDescription = null) }
                                                } else {
                                                    null
                                                },
                                                onClick = {
                                                    analyzeMenuExpanded = false
                                                    onToggleStructuredMode(false)
                                                    onSelectAnalysisOption(option)
                                                    showTemporaryHint("${option.label}: ${option.description}")
                                                }
                                            )
                                        }
                                    }
                                }

                                Box {
                                    IconButton(
                                        onClick = {
                                            moreMenuExpanded = true
                                            showTemporaryHint("Más opciones: fuero, dictamen, nueva consulta o tema")
                                        },
                                        modifier = Modifier
                                            .size(48.dp)
                                            .testTag("chat_more_options_button")
                                    ) {
                                        Icon(
                                            imageVector = Icons.Outlined.MoreHoriz,
                                            contentDescription = stringResource(R.string.chat_more_options),
                                            tint = extra.muted
                                        )
                                    }

                                    DropdownMenu(
                                        expanded = moreMenuExpanded,
                                        onDismissRequest = {
                                            moreMenuExpanded = false
                                            fueroSubmenuExpanded = false
                                        }
                                    ) {
                                        if (!fueroSubmenuExpanded) {
                                            DropdownMenuItem(
                                                text = { Text("Fuero: $selectedFuero") },
                                                leadingIcon = {
                                                    Icon(Icons.Outlined.Gavel, contentDescription = null)
                                                },
                                                onClick = { fueroSubmenuExpanded = true }
                                            )
                                            DropdownMenuItem(
                                                text = {
                                                    Text(
                                                        if (isStructuredMode) {
                                                            "Salir de Dictamen estructurado"
                                                        } else {
                                                            "Dictamen estructurado"
                                                        }
                                                    )
                                                },
                                                leadingIcon = {
                                                    Icon(Icons.Outlined.Article, contentDescription = null)
                                                },
                                                onClick = {
                                                    moreMenuExpanded = false
                                                    val next = !isStructuredMode
                                                    onToggleStructuredMode(next)
                                                    showTemporaryHint(
                                                        if (next) {
                                                            "Dictamen estructurado activado: respuestas en secciones jurídicas."
                                                        } else {
                                                            "Modo conversación continua activado."
                                                        }
                                                    )
                                                }
                                            )
                                            DropdownMenuItem(
                                                text = { Text(stringResource(R.string.chat_new_thread)) },
                                                leadingIcon = {
                                                    Icon(Icons.Outlined.AddComment, contentDescription = null)
                                                },
                                                onClick = {
                                                    moreMenuExpanded = false
                                                    if (isStructuredMode) {
                                                        onClearStructuredConversation()
                                                    } else {
                                                        onNewConversation()
                                                    }
                                                    showTemporaryHint("Nueva consulta iniciada.")
                                                }
                                            )
                                            DropdownMenuItem(
                                                text = {
                                                    Text(if (isDarkTheme) "Cambiar a modo claro" else "Cambiar a modo oscuro")
                                                },
                                                leadingIcon = {
                                                    Icon(
                                                        imageVector = if (isDarkTheme) Icons.Outlined.LightMode else Icons.Outlined.DarkMode,
                                                        contentDescription = null
                                                    )
                                                },
                                                onClick = {
                                                    moreMenuExpanded = false
                                                    onToggleTheme()
                                                    showTemporaryHint(
                                                        if (isDarkTheme) "Modo claro activado" else "Modo oscuro activado"
                                                    )
                                                }
                                            )
                                        } else {
                                            fueroOptions.forEach { fuero ->
                                                DropdownMenuItem(
                                                    text = { Text(fuero) },
                                                    trailingIcon = if (selectedFuero == fuero) {
                                                        { Icon(Icons.Outlined.Check, contentDescription = null) }
                                                    } else {
                                                        null
                                                    },
                                                    onClick = {
                                                        fueroSubmenuExpanded = false
                                                        moreMenuExpanded = false
                                                        onSelectFuero(fuero)
                                                        showTemporaryHint("Fuero seleccionado: $fuero")
                                                    }
                                                )
                                            }
                                        }
                                    }
                                }
                            }

                            // Derecha: Botón de micrófono circular negro (solo icono)
                            Box(
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .background(MicCircleBlack)
                                    .clickable {
                                        showTemporaryHint("Dictado por voz en castellano (Paraguay)")
                                        val intent = Intent(RecognizerIntent.ACTION_RECOGNIZE_SPEECH).apply {
                                            putExtra(
                                                RecognizerIntent.EXTRA_LANGUAGE_MODEL,
                                                RecognizerIntent.LANGUAGE_MODEL_FREE_FORM
                                            )
                                            putExtra(RecognizerIntent.EXTRA_LANGUAGE, "es-PY")
                                            putExtra(
                                                RecognizerIntent.EXTRA_PROMPT,
                                                "Formula tu consulta jurídica paraguaya"
                                            )
                                        }
                                        try {
                                            speechLauncher.launch(intent)
                                        } catch (_: ActivityNotFoundException) {
                                            showTemporaryHint("Dictado por voz no disponible en este dispositivo; escribe tu consulta.")
                                        }
                                    }
                                    .testTag("chat_mic_button"),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.Mic,
                                    contentDescription = stringResource(R.string.chat_mic_button),
                                    tint = OnMicCircleBlack,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                        }

                        if (isWide) {
                            Text(
                                text = "El índice responde primero. Si no alcanza, LexIAPY verifica fuentes oficiales BACN/PJ/CSJ.",
                                style = MaterialTheme.typography.bodySmall,
                                color = extra.muted
                            )
                        }
                    }
                }
            }
        }
    }

    if (citationVerificationState != null) {
        CitationVerificationDialog(
            state = citationVerificationState,
            onDismiss = onDismissCitationVerification,
            onReportIssue = onReportCitationIssue,
            onOpenUrl = { url ->
                runCatching {
                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
                }
            }
        )
    }

    if (taskDialogSeed != null) {
        QuickChatTaskDialog(
            initialTitle = taskDialogSeed.orEmpty(),
            fuero = selectedFuero,
            onDismiss = { taskDialogSeed = null },
            onConfirm = { title, days ->
                onCreateTaskFromChat(title, days, selectedFuero, "Plazo originado en Consulta ($selectedFuero)")
                taskDialogSeed = null
            }
        )
    }
}

@Composable
private fun ChatEmptyState(
    selectedAnalysisOption: AnalysisOption,
    selectedFuero: String,
    isTemporaryChat: Boolean,
    onPickStarter: (String) -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    val starters = listOf(
        "Explica el orden de prelación normativa según el Art. 137 de la Constitución Nacional del Paraguay.",
        "¿Cuáles son los requisitos del Art. 215 del Código Procesal Civil para interponer una demanda?",
        "Diferencia entre usucapión larga (Art. 1989) y corta (Art. 1990) en el Código Civil Paraguayo.",
        "¿Qué establece el Art. 81 del Código del Trabajo sobre el despido justificado en Paraguay?"
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Surface(
                    color = extra.successBg,
                    shape = CircleShape
                ) {
                    Text(
                        text = if (isTemporaryChat) {
                            "Chat temporal · ${selectedAnalysisOption.label}"
                        } else {
                            "${selectedAnalysisOption.label} · Fuero $selectedFuero"
                        },
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        ),
                        color = extra.successText,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }

                Text(
                    text = if (isTemporaryChat) "Conversación temporal" else "Consultas con respaldo normativo",
                    style = TextStyle(
                        fontFamily = LibreBaskervilleFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    ),
                    color = extra.text,
                    modifier = Modifier.padding(top = 4.dp)
                )

                Text(
                    text = if (isTemporaryChat) {
                        "Conversación efímera: los mensajes no se almacenan en Firestore y se descartan al salir."
                    } else {
                        "Preguntá sobre la Constitución Nacional de 1992, códigos vigentes o jurisprudencia de la CSJ."
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = extra.muted
                )
            }
        }

        items(starters.size) { index ->
            val prompt = starters[index]
            Surface(
                color = extra.ivory,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, extra.line),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onPickStarter(prompt) }
                    .testTag("starter_prompt_$index")
            ) {
                Text(
                    text = prompt,
                    style = MaterialTheme.typography.bodyMedium,
                    color = extra.text,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                )
            }
        }
    }
}

@Composable
private fun UserMessageBubble(
    text: String,
    timestampLabel: String
) {
    val extra = MaterialTheme.lexiaColors
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Surface(
            color = extra.userBubbleBg,
            shape = RoundedCornerShape(20.dp, 20.dp, 6.dp, 20.dp),
            modifier = Modifier.widthIn(min = 100.dp, max = 520.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp)) {
                Text(
                    text = "VOS",
                    style = TextStyle(
                        fontFamily = SourceSans3FontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        letterSpacing = 1.4.sp
                    ),
                    color = extra.userBubbleText.copy(alpha = 0.72f)
                )
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = extra.userBubbleText,
                    modifier = Modifier.padding(top = 4.dp)
                )
                HorizontalDivider(
                    color = extra.userBubbleText.copy(alpha = 0.20f),
                    modifier = Modifier.padding(top = 10.dp, bottom = 6.dp)
                )
                Text(
                    text = timestampLabel,
                    style = TextStyle(
                        fontFamily = SourceSans3FontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    ),
                    color = extra.userBubbleText.copy(alpha = 0.80f),
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}

@Composable
private fun AssistantMessageCard(
    message: ChatMessageRecord,
    timestampLabel: String,
    ttsState: TtsPlaybackState,
    onToggleTts: () -> Unit,
    onCopy: () -> Unit,
    onSaveCitation: () -> Unit,
    onVerifyCitations: () -> Unit,
    onSaveAsDraft: () -> Unit,
    onCreateTask: () -> Unit,
    onShareText: () -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    var showThinking by remember { mutableStateOf(false) }
    val isThisAudioActive = ttsState.activeMessageId == message.id && (ttsState.isPlaying || ttsState.isLoading)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start
    ) {
        Surface(
            color = extra.assistantBubbleBg,
            shape = RoundedCornerShape(20.dp, 20.dp, 20.dp, 6.dp),
            border = BorderStroke(1.dp, extra.line),
            modifier = Modifier.widthIn(max = 640.dp)
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "LEXIAPY · ${message.modelUsed}".uppercase(),
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            letterSpacing = 1.4.sp
                        ),
                        color = extra.muted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        if (!message.thinkingSummary.isNullOrBlank()) {
                            IconButton(
                                onClick = { showThinking = !showThinking },
                                modifier = Modifier.size(32.dp)
                            ) {
                                Icon(
                                    imageVector = if (showThinking) Icons.Outlined.ExpandLess else Icons.Outlined.ExpandMore,
                                    contentDescription = "Ver razonamiento",
                                    modifier = Modifier.size(18.dp),
                                    tint = extra.bronze
                                )
                            }
                        }
                        Text(
                            text = timestampLabel,
                            style = TextStyle(
                                fontFamily = SourceSans3FontFamily,
                                fontSize = 12.sp
                            ),
                            color = extra.muted
                        )
                    }
                }

                AnimatedVisibility(visible = showThinking && !message.thinkingSummary.isNullOrBlank()) {
                    Surface(
                        color = extra.paper,
                        shape = RoundedCornerShape(12.dp),
                        border = BorderStroke(1.dp, extra.line),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = message.thinkingSummary.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = extra.muted,
                            modifier = Modifier.padding(10.dp)
                        )
                    }
                }

                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = extra.text
                )

                if (message.citations.isNotEmpty()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        message.citations.forEach { source ->
                            Surface(
                                color = extra.paper,
                                shape = CircleShape,
                                border = BorderStroke(1.dp, extra.line)
                            ) {
                                Text(
                                    text = source,
                                    style = TextStyle(
                                        fontFamily = SourceSans3FontFamily,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 11.sp
                                    ),
                                    color = extra.bronze,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier
                                        .widthIn(max = 220.dp)
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }

                HorizontalDivider(color = extra.line, thickness = 1.dp)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (message.citations.isNotEmpty()) {
                            "Fuente: ${message.citations.first()}"
                        } else {
                            "Orientación jurídica · Paraguay"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = extra.muted,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        modifier = Modifier.weight(1f)
                    )

                    Row(
                        modifier = Modifier.horizontalScroll(rememberScrollState()),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        IconButton(
                            onClick = onVerifyCitations,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("verify_citations_button_${message.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.FactCheck,
                                contentDescription = "Verificar citas",
                                tint = extra.bronze
                            )
                        }

                        IconButton(
                            onClick = onSaveAsDraft,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("save_draft_from_chat_${message.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.PostAdd,
                                contentDescription = "Guardar como borrador",
                                tint = extra.muted
                            )
                        }

                        IconButton(
                            onClick = onCreateTask,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("create_task_from_chat_${message.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.EventAvailable,
                                contentDescription = "Crear plazo o tarea",
                                tint = extra.muted
                            )
                        }

                        IconButton(
                            onClick = onToggleTts,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("tts_button_${message.id}")
                        ) {
                            if (ttsState.activeMessageId == message.id && ttsState.isLoading) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = extra.bronze
                                )
                            } else {
                                Icon(
                                    imageVector = if (isThisAudioActive) Icons.Outlined.StopCircle else Icons.Outlined.VolumeUp,
                                    contentDescription = if (isThisAudioActive) {
                                        stringResource(R.string.chat_stop_tts)
                                    } else {
                                        stringResource(R.string.chat_listen_tts)
                                    },
                                    tint = if (isThisAudioActive) extra.bronze else extra.muted
                                )
                            }
                        }

                        IconButton(
                            onClick = onSaveCitation,
                            modifier = Modifier
                                .size(48.dp)
                                .testTag("save_citation_button_${message.id}")
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.BookmarkAdd,
                                contentDescription = stringResource(R.string.chat_save_citation),
                                tint = extra.muted
                            )
                        }

                        IconButton(
                            onClick = onCopy,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = stringResource(R.string.lexiapy_copy_response),
                                tint = extra.muted
                            )
                        }

                        IconButton(
                            onClick = onShareText,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.Share,
                                contentDescription = "Exportar / Compartir",
                                tint = extra.muted
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CitationVerificationDialog(
    state: CitationVerificationDialogState,
    onDismiss: () -> Unit,
    onReportIssue: (VerifiedCitationItem, String) -> Unit,
    onOpenUrl: (String) -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = extra.paper,
        titleContentColor = extra.text,
        textContentColor = extra.text,
        title = {
            Text(
                text = "Auditoría y Verificación de Citas",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 420.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(state.items) { item ->
                    val (badgeBg, badgeText) = when (item.status) {
                        CitationVerificationStatus.VERIFICADA_CORPUS,
                        CitationVerificationStatus.RESPALDO_WEB_OFICIAL -> extra.successBg to extra.successText
                        CitationVerificationStatus.NORMA_CON_REFORMA -> extra.warningBg to extra.warningText
                        CitationVerificationStatus.REQUIERE_VERIFICACION -> extra.errorBg to extra.errorText
                    }
                    Surface(
                        color = extra.ivory,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, extra.line),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(12.dp),
                            verticalArrangement = Arrangement.spacedBy(5.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = item.detectedReference,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = extra.text,
                                    modifier = Modifier.weight(1f)
                                )
                                Surface(color = badgeBg, shape = CircleShape) {
                                    Text(
                                        text = item.status.label,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = badgeText,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Text(
                                text = "${item.matchedDocumentTitle} · Vigencia: ${item.vigenciaStatus}",
                                style = MaterialTheme.typography.labelMedium,
                                color = extra.bronze
                            )
                            Text(
                                text = item.excerpt,
                                style = MaterialTheme.typography.bodySmall,
                                color = extra.muted,
                                maxLines = 4,
                                overflow = TextOverflow.Ellipsis
                            )
                            Text(
                                text = item.diagnosticNote,
                                style = MaterialTheme.typography.labelSmall,
                                color = extra.text
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(onClick = { onReportIssue(item, "Cita incompleta o dudosa") }) {
                                    Icon(Icons.Outlined.Flag, contentDescription = null, modifier = Modifier.size(15.dp), tint = extra.errorText)
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Reportar", color = extra.errorText)
                                }
                                if (item.officialUrl.startsWith("http")) {
                                    TextButton(onClick = { onOpenUrl(item.officialUrl) }) {
                                        Icon(Icons.Outlined.OpenInBrowser, contentDescription = null, modifier = Modifier.size(15.dp), tint = extra.bronze)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Fuente oficial", color = extra.bronze)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onDismiss,
                colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze)
            ) {
                Text("Cerrar")
            }
        }
    )
}

@Composable
private fun QuickChatTaskDialog(
    initialTitle: String,
    fuero: String,
    onDismiss: () -> Unit,
    onConfirm: (title: String, days: Int) -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    var title by remember { mutableStateOf(initialTitle) }
    var daysText by remember { mutableStateOf("5") }
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = extra.paper,
        titleContentColor = extra.text,
        textContentColor = extra.text,
        title = { Text("Crear plazo o tarea ($fuero)") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Descripción del plazo / tarea") },
                    modifier = Modifier.fillMaxWidth()
                )
                OutlinedTextField(
                    value = daysText,
                    onValueChange = { daysText = it.filter(Char::isDigit).take(4) },
                    label = { Text("Días hábiles judiciales en Paraguay") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    onConfirm(title, daysText.toIntOrNull()?.coerceIn(1, 3650) ?: 5)
                },
                enabled = title.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze)
            ) {
                Text("Guardar plazo")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar", color = extra.muted) }
        }
    )
}

@Composable
private fun StreamingStatusCard(
    label: String,
    text: String,
    sources: List<String>
) {
    val extra = MaterialTheme.lexiaColors
    Surface(
        color = extra.assistantBubbleBg,
        shape = RoundedCornerShape(20.dp, 20.dp, 20.dp, 6.dp),
        border = BorderStroke(1.dp, extra.bronze.copy(alpha = 0.55f)),
        modifier = Modifier.widthIn(max = 620.dp)
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    strokeWidth = 2.dp,
                    color = extra.bronze
                )
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = extra.bronze
                )
            }
            if (text.isNotBlank()) {
                Text(
                    text = text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = extra.text
                )
            }
            if (sources.isNotEmpty()) {
                Text(
                    text = "Fuentes detectadas: ${sources.joinToString(" · ")}",
                    style = MaterialTheme.typography.bodySmall,
                    color = extra.muted
                )
            }
        }
    }
}

private fun formatMessageTime(timestamp: Timestamp?): String {
    val date = timestamp?.toDate() ?: Date()
    return SimpleDateFormat("HH:mm", Locale.getDefault()).format(date)
}

private fun resolveFileName(context: android.content.Context, uri: Uri): String? {
    return runCatching {
        context.contentResolver.query(uri, arrayOf(OpenableColumns.DISPLAY_NAME), null, null, null)
            ?.use { cursor ->
                if (cursor.moveToFirst()) {
                    val idx = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME)
                    if (idx >= 0) cursor.getString(idx) else null
                } else {
                    null
                }
            }
    }.getOrNull() ?: uri.lastPathSegment?.substringAfterLast('/')
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/DespachoAuditoriaYCaptacionTab.kt`

```kotlin
package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.FolderShared
import androidx.compose.material.icons.outlined.PersonAdd
import androidx.compose.material.icons.outlined.Security
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.catalog.ParaguayLegalCatalog
import com.example.data.remote.AuditLogRecord
import com.example.data.remote.ClientLeadRecord
import com.example.ui.DespachoViewModel
import com.example.ui.UiState
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.lexiaColors
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun DespachoAuditoriaYCaptacionTab(
    auditLogsState: UiState<List<AuditLogRecord>>,
    leadsState: UiState<List<ClientLeadRecord>>,
    despachoViewModel: DespachoViewModel,
    isBusyAi: Boolean
) {
    val extra = MaterialTheme.lexiaColors
    var sectionIndex by rememberSaveable { mutableIntStateOf(0) } // 0=Captación CRM, 1=Auditoría y Seguridad
    var showPurgeConfirm by remember { mutableStateOf(false) }

    var clientName by rememberSaveable { mutableStateOf("") }
    var contactInfo by rememberSaveable { mutableStateOf("") }
    var legalArea by rememberSaveable { mutableStateOf("Civil y Comercial") }
    var description by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Captación de Clientes", "Auditoría y Confidencialidad").forEachIndexed { idx, label ->
                val active = sectionIndex == idx
                Surface(
                    color = if (active) extra.chipActiveBg else extra.paper,
                    shape = CircleShape,
                    border = if (active) null else BorderStroke(1.dp, extra.line),
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { sectionIndex = idx }
                        .testTag("audit_crm_section_$idx")
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (active) extra.chipActiveText else extra.text,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (sectionIndex == 0) {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = extra.paper),
                        border = BorderStroke(1.dp, extra.line),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text(
                                text = "Admisión Preliminar de Consultantes",
                                style = MaterialTheme.typography.titleMedium.copy(fontFamily = LibreBaskervilleFontFamily),
                                color = extra.text
                            )
                            Text(
                                text = "Clasifica urgencia y genera un resumen estructurado para evaluación del estudio sin emitir dictamen definitivo ni prometer resultados.",
                                style = MaterialTheme.typography.bodySmall,
                                color = extra.muted
                            )
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .horizontalScroll(rememberScrollState()),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                ParaguayLegalCatalog.fueros.filter { it != "Todos" }.forEach { area ->
                                    val selected = legalArea == area
                                    Surface(
                                        color = if (selected) extra.bronze else extra.ivory,
                                        shape = CircleShape,
                                        border = BorderStroke(1.dp, if (selected) extra.bronze else extra.line),
                                        modifier = Modifier.clip(CircleShape).clickable { legalArea = area }
                                    ) {
                                        Text(
                                            text = area,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (selected) extra.onBronze else extra.text,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                        )
                                    }
                                }
                            }
                            OutlinedTextField(
                                value = clientName,
                                onValueChange = { clientName = it },
                                label = { Text("Nombre del consultante*") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = contactInfo,
                                onValueChange = { contactInfo = it },
                                label = { Text("Teléfono o correo") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            OutlinedTextField(
                                value = description,
                                onValueChange = { description = it },
                                label = { Text("Relato breve de la situación jurídica*") },
                                minLines = 3,
                                maxLines = 5,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Button(
                                onClick = {
                                    despachoViewModel.submitClientLead(clientName, contactInfo, legalArea, description)
                                    clientName = ""
                                    contactInfo = ""
                                    description = ""
                                },
                                enabled = !isBusyAi && clientName.isNotBlank() && description.isNotBlank(),
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(min = 48.dp)
                                    .testTag("submit_client_lead_button")
                            ) {
                                Icon(Icons.Outlined.PersonAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Evaluar Triaje y Registrar Prospecto")
                            }
                        }
                    }
                }

                val leads = (leadsState as? UiState.Success)?.data.orEmpty()
                items(leads, key = { it.id }) { lead ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = extra.paper),
                        border = BorderStroke(1.dp, extra.line),
                        shape = RoundedCornerShape(18.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("${lead.legalArea} · ${lead.urgency}", style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = extra.bronze)
                                Surface(color = extra.successBg, shape = CircleShape) {
                                    Text(lead.status, style = MaterialTheme.typography.labelSmall, color = extra.successText, modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp))
                                }
                            }
                            Text("${lead.clientName} (${lead.contactInfo.ifBlank { "Sin contacto" }})", style = MaterialTheme.typography.titleMedium, color = extra.text)
                            if (lead.aiSummary.isNotBlank()) {
                                Text("Resumen estudio: ${lead.aiSummary}", style = MaterialTheme.typography.bodySmall, color = extra.text)
                            }
                            if (lead.aiGuidance.isNotBlank()) {
                                Text("Orientación preliminar: ${lead.aiGuidance}", style = MaterialTheme.typography.bodySmall, color = extra.muted)
                            }
                            HorizontalDivider(color = extra.line)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                if (lead.status != "CONVERTIDO") {
                                    OutlinedButton(
                                        onClick = { despachoViewModel.convertLeadToCase(lead) },
                                        shape = CircleShape,
                                        modifier = Modifier.weight(1f)
                                    ) {
                                        Icon(Icons.Outlined.FolderShared, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Convertir a Expediente")
                                    }
                                    TextButton(onClick = { despachoViewModel.updateLeadStatus(lead.id, "AGENDADO") }) {
                                        Text("Agendar")
                                    }
                                }
                                TextButton(onClick = { despachoViewModel.deleteLead(lead.id) }) {
                                    Text("Descartar", color = extra.errorText)
                                }
                            }
                        }
                    }
                }
            } else {
                item {
                    Card(
                        colors = CardDefaults.cardColors(containerColor = extra.paper),
                        border = BorderStroke(1.dp, extra.line),
                        shape = RoundedCornerShape(20.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Outlined.Security, contentDescription = null, tint = extra.bronze)
                                Text(
                                    text = "Gobernanza, Confidencialidad y Retención",
                                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = LibreBaskervilleFontFamily),
                                    color = extra.text
                                )
                            }
                            Text(
                                text = "• Aislamiento estricto: cada documento privado y consulta vinculada queda encapsulada en tu UID y filtrada por expediente activo.\n• Trazabilidad inalterable: todas las verificaciones de citas, análisis de contratos, aprobaciones y exportaciones se registran en bitácora.\n• Control de retención: podés purgar en cualquier momento los documentos locales y el historial de auditoría.",
                                style = MaterialTheme.typography.bodySmall,
                                color = extra.muted
                            )
                            OutlinedButton(
                                onClick = { showPurgeConfirm = true },
                                shape = CircleShape,
                                border = BorderStroke(1.dp, extra.errorText.copy(alpha = 0.5f)),
                                modifier = Modifier.fillMaxWidth().testTag("purge_retention_button")
                            ) {
                                Icon(Icons.Outlined.DeleteSweep, contentDescription = null, tint = extra.errorText, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Purgar documentos locales y bitácora", color = extra.errorText)
                            }
                        }
                    }
                }

                val logs = (auditLogsState as? UiState.Success)?.data.orEmpty()
                items(logs, key = { it.id }) { log ->
                    val timeStr = SimpleDateFormat("dd/MM HH:mm", Locale.getDefault())
                        .format(log.createdAt?.toDate() ?: Date())
                    Surface(
                        color = extra.paper,
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, extra.line),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(log.actionType, style = MaterialTheme.typography.labelSmall, fontWeight = FontWeight.Bold, color = extra.bronze)
                                Text(timeStr, style = MaterialTheme.typography.labelSmall, color = extra.muted)
                            }
                            Text(log.summary, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = extra.text)
                            if (log.details.isNotBlank()) {
                                Text(log.details, style = MaterialTheme.typography.bodySmall, color = extra.muted)
                            }
                            if (log.sourceRefs.isNotBlank()) {
                                Text("Fuentes: ${log.sourceRefs}", style = MaterialTheme.typography.labelSmall, color = extra.bronze)
                            }
                        }
                    }
                }
            }
        }
    }

    if (showPurgeConfirm) {
        AlertDialog(
            onDismissRequest = { showPurgeConfirm = false },
            containerColor = extra.paper,
            title = { Text("Confirmar purga de retención") },
            text = { Text("Se eliminarán los fragmentos de documentos propios almacenados localmente en Room y los eventos previos de auditoría.") },
            confirmButton = {
                Button(
                    onClick = {
                        showPurgeConfirm = false
                        despachoViewModel.purgeLocalAndAuditRetention()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = extra.errorText, contentColor = extra.paper)
                ) { Text("Purgar ahora") }
            },
            dismissButton = {
                TextButton(onClick = { showPurgeConfirm = false }) { Text("Cancelar") }
            }
        )
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/DespachoExpedientesTab.kt`

```kotlin
package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material.icons.outlined.UploadFile
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.catalog.ParaguayLegalCatalog
import com.example.data.remote.CaseActionRecord
import com.example.data.remote.LegalCaseRecord
import com.example.ui.DespachoViewModel
import com.example.ui.UiState
import com.example.ui.components.SearchPillField
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.lexiaColors
import java.io.BufferedReader
import java.io.InputStreamReader

@Composable
fun DespachoExpedientesTab(
    casesState: UiState<List<LegalCaseRecord>>,
    caseActionsState: UiState<List<CaseActionRecord>>,
    activeCaseId: String?,
    despachoViewModel: DespachoViewModel,
    onActivateCaseInChat: (String?) -> Unit,
    onImportCaseDocument: (title: String, fuero: String, rawText: String, caseId: String, confidentiality: String) -> Unit,
    onAskInChat: (String) -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    val context = LocalContext.current
    var searchQuery by remember { mutableStateOf("") }
    var editingCase by remember { mutableStateOf<LegalCaseRecord?>(null) }
    var showCaseEditor by remember { mutableStateOf(false) }
    var actionTargetCaseId by remember { mutableStateOf<String?>(null) }
    var docImportTargetCase by remember { mutableStateOf<LegalCaseRecord?>(null) }

    val selectedTimelineId by despachoViewModel.selectedTimelineCaseId.collectAsStateWithLifecycle()
    val extractionReport by despachoViewModel.extractionReport.collectAsStateWithLifecycle()
    val analogousResult by despachoViewModel.analogousResult.collectAsStateWithLifecycle()

    val caseDocPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        val target = docImportTargetCase
        if (uri != null && target != null) {
            runCatching {
                val text = context.contentResolver.openInputStream(uri)?.use { s ->
                    BufferedReader(InputStreamReader(s)).readText()
                }.orEmpty()
                if (text.isNotBlank()) {
                    val fileName = uri.lastPathSegment?.substringAfterLast('/') ?: "Documento del expediente"
                    onImportCaseDocument(fileName, target.fuero, text, target.id, target.confidentiality)
                    despachoViewModel.runFactExtraction(fileName, text, target.fuero)
                }
            }
        }
        docImportTargetCase = null
    }

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            SearchPillField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                placeholder = "Buscar expediente, cliente o N°…",
                modifier = Modifier
                    .weight(1f)
                    .testTag("cases_search_input")
            )
            Button(
                onClick = {
                    editingCase = null
                    showCaseEditor = true
                },
                shape = CircleShape,
                colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze),
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .testTag("create_case_button")
            ) {
                Icon(Icons.Outlined.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text("Nuevo")
            }
        }

        when (casesState) {
            is UiState.Loading -> {
                LinearProgressIndicator(color = extra.bronze, trackColor = extra.line, modifier = Modifier.fillMaxWidth())
            }
            is UiState.Error -> {
                Surface(color = extra.errorBg, shape = RoundedCornerShape(16.dp), modifier = Modifier.fillMaxWidth()) {
                    Text(casesState.message, color = extra.errorText, modifier = Modifier.padding(16.dp))
                }
            }
            is UiState.Success -> {
                val filtered = casesState.data.filter { c ->
                    searchQuery.isBlank() ||
                        c.caratula.contains(searchQuery, ignoreCase = true) ||
                        c.clientName.contains(searchQuery, ignoreCase = true) ||
                        c.caseNumber.contains(searchQuery, ignoreCase = true)
                }

                if (filtered.isEmpty()) {
                    Surface(
                        color = extra.paper,
                        shape = RoundedCornerShape(20.dp),
                        border = BorderStroke(1.dp, extra.line),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(22.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Text(
                                text = "Sin expedientes registrados",
                                style = MaterialTheme.typography.titleLarge.copy(fontFamily = LibreBaskervilleFontFamily),
                                color = extra.text
                            )
                            Text(
                                text = "Creá tu primer expediente digital con cliente, contraparte, hechos, pruebas, control de conflictos y documentos aislados por caso.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = extra.muted
                            )
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        contentPadding = PaddingValues(bottom = 16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        if (extractionReport != null) {
                            item {
                                Surface(
                                    color = extra.warningBg,
                                    shape = RoundedCornerShape(18.dp),
                                    border = BorderStroke(1.dp, extra.line),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text("Extracción Estructurada de Entidades IA", fontWeight = FontWeight.Bold, color = extra.warningText)
                                        Text("Partes: ${extractionReport!!.parties.joinToString(", ")}", style = MaterialTheme.typography.bodySmall, color = extra.text)
                                        Text("Fechas/Plazos: ${extractionReport!!.keyDatesAndDeadlines.joinToString(" · ")}", style = MaterialTheme.typography.bodySmall, color = extra.text)
                                        Text("Obligaciones/Montos: ${extractionReport!!.monetaryAmountsAndObligations.joinToString(" · ")}", style = MaterialTheme.typography.bodySmall, color = extra.text)
                                        Text("Riesgos: ${extractionReport!!.proceduralRisks.joinToString(" · ")}", style = MaterialTheme.typography.bodySmall, color = extra.errorText)
                                    }
                                }
                            }
                        }

                        if (!analogousResult.isNullOrBlank()) {
                            item {
                                Surface(
                                    color = extra.paper,
                                    shape = RoundedCornerShape(18.dp),
                                    border = BorderStroke(1.dp, extra.bronze.copy(alpha = 0.5f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text("Jurisprudencia Análoga CSJ / Precedentes", fontWeight = FontWeight.Bold, color = extra.bronze)
                                        Text(analogousResult.orEmpty(), style = MaterialTheme.typography.bodySmall, color = extra.text)
                                    }
                                }
                            }
                        }

                        items(filtered, key = { it.id }) { legalCase ->
                            val isActiveInChat = legalCase.id == activeCaseId
                            val isTimelineOpen = legalCase.id == selectedTimelineId
                            Card(
                                colors = CardDefaults.cardColors(containerColor = extra.paper),
                                border = BorderStroke(1.dp, if (isActiveInChat) extra.bronze else extra.line),
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text(
                                            text = "${legalCase.fuero} · ${legalCase.status}".uppercase(),
                                            style = MaterialTheme.typography.labelSmall,
                                            fontWeight = FontWeight.Bold,
                                            color = extra.bronze,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Surface(color = extra.warningBg, shape = CircleShape) {
                                            Row(
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                                verticalAlignment = Alignment.CenterVertically,
                                                horizontalArrangement = Arrangement.spacedBy(4.dp)
                                            ) {
                                                Icon(Icons.Outlined.Lock, contentDescription = null, modifier = Modifier.size(12.dp), tint = extra.warningText)
                                                Text(legalCase.confidentiality, style = MaterialTheme.typography.labelSmall, color = extra.warningText)
                                            }
                                        }
                                    }

                                    Text(
                                        text = legalCase.caratula,
                                        style = MaterialTheme.typography.titleMedium.copy(fontFamily = LibreBaskervilleFontFamily),
                                        color = extra.text
                                    )
                                    Text(
                                        text = "Cliente: ${legalCase.clientName} | Contraparte: ${legalCase.counterparty.ifBlank { "No consignada" }}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = extra.muted
                                    )
                                    if (legalCase.court.isNotBlank() || legalCase.caseNumber.isNotBlank()) {
                                        Text(
                                            text = "Juzgado: ${legalCase.court.ifBlank { "-" }} · Exp. ${legalCase.caseNumber.ifBlank { "-" }}",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = extra.text
                                        )
                                    }
                                    if (legalCase.conflictCheckNote.contains("conflicto", ignoreCase = true) && !legalCase.conflictCheckNote.startsWith("Sin conflicto")) {
                                        Surface(color = extra.errorBg, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth()) {
                                            Text(
                                                text = legalCase.conflictCheckNote,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = extra.errorText,
                                                modifier = Modifier.padding(8.dp)
                                            )
                                        }
                                    }
                                    if (legalCase.factsSummary.isNotBlank()) {
                                        Text(
                                            text = legalCase.factsSummary,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = extra.muted,
                                            maxLines = 3,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    }

                                    HorizontalDivider(color = extra.line)

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        OutlinedButton(
                                            onClick = {
                                                onActivateCaseInChat(if (isActiveInChat) null else legalCase.id)
                                            },
                                            shape = CircleShape,
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Text(
                                                text = if (isActiveInChat) "Memoria Activa" else "Usar en Chat",
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                        OutlinedButton(
                                            onClick = {
                                                despachoViewModel.selectTimelineCase(if (isTimelineOpen) null else legalCase.id)
                                            },
                                            shape = CircleShape,
                                            modifier = Modifier.weight(1f)
                                        ) {
                                            Icon(Icons.Outlined.History, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Actuaciones", maxLines = 1)
                                        }
                                    }

                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        horizontalArrangement = Arrangement.SpaceBetween
                                    ) {
                                        TextButton(onClick = {
                                            docImportTargetCase = legalCase
                                            caseDocPicker.launch(arrayOf("text/plain", "text/markdown", "text/csv"))
                                        }) {
                                            Icon(Icons.Outlined.UploadFile, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Doc. privado")
                                        }
                                        TextButton(onClick = {
                                            despachoViewModel.runAnalogousCaseSearch(
                                                "${legalCase.caratula}\n${legalCase.factsSummary}\n${legalCase.claims}",
                                                legalCase.fuero,
                                                legalCase
                                            )
                                        }) {
                                            Icon(Icons.Outlined.Gavel, contentDescription = null, modifier = Modifier.size(16.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Análogos CSJ")
                                        }
                                        TextButton(onClick = {
                                            editingCase = legalCase
                                            showCaseEditor = true
                                        }) {
                                            Icon(Icons.Outlined.Edit, contentDescription = "Editar", modifier = Modifier.size(16.dp))
                                        }
                                        TextButton(onClick = {
                                            despachoViewModel.deleteLegalCase(legalCase.id, legalCase.caratula)
                                        }) {
                                            Icon(Icons.Outlined.DeleteOutline, contentDescription = "Eliminar", modifier = Modifier.size(16.dp), tint = extra.errorText)
                                        }
                                    }

                                    if (isTimelineOpen) {
                                        HorizontalDivider(color = extra.line)
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text("Línea de tiempo procesal", style = MaterialTheme.typography.titleSmall, color = extra.text)
                                            TextButton(onClick = { actionTargetCaseId = legalCase.id }) {
                                                Icon(Icons.Outlined.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                                Text("Agregar actuación")
                                            }
                                        }
                                        val actions = (caseActionsState as? UiState.Success)?.data.orEmpty()
                                        if (actions.isEmpty()) {
                                            Text("Sin actuaciones cargadas aún.", style = MaterialTheme.typography.bodySmall, color = extra.muted)
                                        } else {
                                            actions.forEach { act ->
                                                Surface(
                                                    color = extra.ivory,
                                                    shape = RoundedCornerShape(12.dp),
                                                    modifier = Modifier.fillMaxWidth()
                                                ) {
                                                    Column(modifier = Modifier.padding(10.dp)) {
                                                        Text("${act.actionDateLabel} · ${act.actionType}", style = MaterialTheme.typography.labelSmall, color = extra.bronze, fontWeight = FontWeight.Bold)
                                                        Text(act.title, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold, color = extra.text)
                                                        if (act.notes.isNotBlank()) {
                                                            Text(act.notes, style = MaterialTheme.typography.bodySmall, color = extra.muted)
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        TextButton(onClick = {
                                            onActivateCaseInChat(legalCase.id)
                                            onAskInChat("Analiza la estrategia procesal completa del expediente '${legalCase.caratula}' según las actuaciones recientes.")
                                        }) {
                                            Icon(Icons.Outlined.Forum, contentDescription = null, modifier = Modifier.size(16.dp), tint = extra.bronze)
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Consultar este caso en Chat", color = extra.bronze, fontWeight = FontWeight.Bold)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (showCaseEditor) {
        CaseEditorDialog(
            initial = editingCase,
            onDismiss = { showCaseEditor = false },
            onCheckConflict = { cli, contra -> despachoViewModel.checkConflict(cli, contra, editingCase?.id) },
            onSave = { caratula, client, contra, court, num, fuero, status, conf, facts, claims, defenses, evidence ->
                despachoViewModel.saveLegalCase(
                    existingCaseId = editingCase?.id,
                    caratula = caratula,
                    clientName = client,
                    counterparty = contra,
                    court = court,
                    caseNumber = num,
                    fuero = fuero,
                    status = status,
                    confidentiality = conf,
                    factsSummary = facts,
                    claims = claims,
                    defenses = defenses,
                    evidenceNotes = evidence
                )
                showCaseEditor = false
            }
        )
    }

    if (actionTargetCaseId != null) {
        CaseActionDialog(
            onDismiss = { actionTargetCaseId = null },
            onSave = { type, title, notes, dateLabel ->
                despachoViewModel.addCaseAction(actionTargetCaseId!!, type, title, notes, dateLabel)
                actionTargetCaseId = null
            }
        )
    }
}

@Composable
private fun CaseEditorDialog(
    initial: LegalCaseRecord?,
    onDismiss: () -> Unit,
    onCheckConflict: (client: String, counterparty: String) -> com.example.data.domain.ConflictCheckResult,
    onSave: (String, String, String, String, String, String, String, String, String, String, String, String) -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    var caratula by remember { mutableStateOf(initial?.caratula.orEmpty()) }
    var client by remember { mutableStateOf(initial?.clientName.orEmpty()) }
    var counterparty by remember { mutableStateOf(initial?.counterparty.orEmpty()) }
    var court by remember { mutableStateOf(initial?.court.orEmpty()) }
    var caseNumber by remember { mutableStateOf(initial?.caseNumber.orEmpty()) }
    var fuero by remember { mutableStateOf(initial?.fuero ?: "Civil y Comercial") }
    var status by remember { mutableStateOf(initial?.status ?: "ACTIVO") }
    var confidentiality by remember { mutableStateOf(initial?.confidentiality ?: "CONFIDENCIAL") }
    var facts by remember { mutableStateOf(initial?.factsSummary.orEmpty()) }
    var claims by remember { mutableStateOf(initial?.claims.orEmpty()) }
    var defenses by remember { mutableStateOf(initial?.defenses.orEmpty()) }
    var evidence by remember { mutableStateOf(initial?.evidenceNotes.orEmpty()) }
    var fueroMenu by remember { mutableStateOf(false) }

    val conflictPreview = remember(client, counterparty) { onCheckConflict(client, counterparty) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = extra.paper,
        title = { Text(if (initial == null) "Nuevo Expediente Digital" else "Editar Expediente") },
        text = {
            LazyColumn(
                modifier = Modifier.heightIn(max = 420.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    OutlinedTextField(value = caratula, onValueChange = { caratula = it }, label = { Text("Carátula*") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = client, onValueChange = { client = it }, label = { Text("Cliente*") }, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = counterparty, onValueChange = { counterparty = it }, label = { Text("Contraparte") }, modifier = Modifier.fillMaxWidth())
                    if (conflictPreview.hasConflict) {
                        Surface(color = extra.errorBg, shape = RoundedCornerShape(10.dp), modifier = Modifier.fillMaxWidth().padding(top = 4.dp)) {
                            Text(conflictPreview.warnings.joinToString("\n"), color = extra.errorText, style = MaterialTheme.typography.labelSmall, modifier = Modifier.padding(8.dp))
                        }
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedTextField(value = court, onValueChange = { court = it }, label = { Text("Juzgado") }, modifier = Modifier.weight(1f))
                        OutlinedTextField(value = caseNumber, onValueChange = { caseNumber = it }, label = { Text("N° Exp.") }, modifier = Modifier.weight(1f))
                    }
                    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { fueroMenu = true }) { Text("Fuero: $fuero") }
                        DropdownMenu(expanded = fueroMenu, onDismissRequest = { fueroMenu = false }) {
                            ParaguayLegalCatalog.fueros.filter { it != "Todos" }.forEach { f ->
                                DropdownMenuItem(text = { Text(f) }, onClick = { fuero = f; fueroMenu = false })
                            }
                        }
                        OutlinedButton(onClick = {
                            confidentiality = when (confidentiality) {
                                "ESTANDAR" -> "CONFIDENCIAL"
                                "CONFIDENCIAL" -> "RESERVADO"
                                else -> "ESTANDAR"
                            }
                        }) { Text(confidentiality) }
                    }
                    OutlinedTextField(value = facts, onValueChange = { facts = it }, label = { Text("Hechos clave") }, minLines = 2, maxLines = 4, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = claims, onValueChange = { claims = it }, label = { Text("Pretensiones") }, minLines = 2, maxLines = 3, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = defenses, onValueChange = { defenses = it }, label = { Text("Defensas / Excepciones") }, minLines = 2, maxLines = 3, modifier = Modifier.fillMaxWidth())
                    OutlinedTextField(value = evidence, onValueChange = { evidence = it }, label = { Text("Pruebas inventariadas") }, minLines = 2, maxLines = 3, modifier = Modifier.fillMaxWidth())
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(caratula, client, counterparty, court, caseNumber, fuero, status, confidentiality, facts, claims, defenses, evidence) },
                enabled = caratula.isNotBlank() && client.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze)
            ) { Text("Guardar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar", color = extra.muted) }
        }
    )
}

@Composable
private fun CaseActionDialog(
    onDismiss: () -> Unit,
    onSave: (type: String, title: String, notes: String, dateLabel: String) -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    var actionType by remember { mutableStateOf("ACTUACION") }
    var title by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var dateLabel by remember { mutableStateOf("Hoy") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = extra.paper,
        title = { Text("Nueva Actuación Procesal") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    listOf("ACTUACION", "ESCRITO", "AUDIENCIA", "NOTIFICACION", "RESOLUCION").take(3).forEach { t ->
                        OutlinedButton(onClick = { actionType = t }) { Text(t.take(6)) }
                    }
                }
                OutlinedTextField(value = title, onValueChange = { title = it }, label = { Text("Título de actuación*") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = dateLabel, onValueChange = { dateLabel = it }, label = { Text("Fecha (ej. 27/11/2026)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(value = notes, onValueChange = { notes = it }, label = { Text("Detalle / Providencia") }, minLines = 2, maxLines = 4, modifier = Modifier.fillMaxWidth())
            }
        },
        confirmButton = {
            Button(
                onClick = { onSave(actionType, title, notes, dateLabel) },
                enabled = title.isNotBlank(),
                colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze)
            ) { Text("Registrar") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancelar", color = extra.muted) }
        }
    )
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/DespachoPlazosYAudienciasTab.kt`

```kotlin
package com.example.ui.screens

import android.content.Intent
import android.provider.CalendarContract
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Calculate
import androidx.compose.material.icons.outlined.CalendarMonth
import androidx.compose.material.icons.outlined.CheckBox
import androidx.compose.material.icons.outlined.CheckBoxOutlineBlank
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.EventAvailable
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.catalog.DeadlineDayType
import com.example.data.catalog.ParaguayLegalCatalog
import com.example.data.domain.ParaguayDeadlineCalculator
import com.example.data.remote.LegalCaseRecord
import com.example.data.remote.LegalTaskRecord
import com.example.ui.DespachoViewModel
import com.example.ui.UiState
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.lexiaColors

@Composable
fun DespachoPlazosYAudienciasTab(
    tasksState: UiState<List<LegalTaskRecord>>,
    activeCase: LegalCaseRecord?,
    casesList: List<LegalCaseRecord>,
    despachoViewModel: DespachoViewModel
) {
    val extra = MaterialTheme.lexiaColors
    val context = LocalContext.current

    var selectedRule by remember { mutableStateOf(ParaguayLegalCatalog.deadlineRules.first()) }
    var useCustomRule by remember { mutableStateOf(false) }
    var customTitle by remember { mutableStateOf("Vencimiento procesal") }
    var customDaysText by remember { mutableStateOf("5") }
    var customDayType by remember { mutableStateOf(DeadlineDayType.HABILES) }
    var baseOffsetDays by remember { mutableIntStateOf(0) } // 0=hoy, -1=ayer, -2=hace 2 días
    var taskType by remember { mutableStateOf("PLAZO") }
    var taskNotes by remember { mutableStateOf("") }

    val baseEpochMs = remember(baseOffsetDays) {
        System.currentTimeMillis() + baseOffsetDays * 24L * 60L * 60L * 1000L
    }

    val preview by despachoViewModel.deadlinePreview.collectAsStateWithLifecycle()

    LaunchedEffect(selectedRule, useCustomRule, customDaysText, customDayType, baseOffsetDays, customTitle) {
        despachoViewModel.previewDeadline(
            rule = if (useCustomRule) null else selectedRule,
            customDays = customDaysText.toIntOrNull()?.coerceIn(1, 3650) ?: 5,
            dayType = customDayType,
            baseDateMs = baseEpochMs,
            customTitle = customTitle
        )
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Card(
                colors = CardDefaults.cardColors(containerColor = extra.paper),
                border = BorderStroke(1.dp, extra.line),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Calculadora de Plazos Procesales (Paraguay)",
                            style = MaterialTheme.typography.titleMedium.copy(fontFamily = LibreBaskervilleFontFamily),
                            color = extra.text,
                            modifier = Modifier.weight(1f)
                        )
                        OutlinedButton(onClick = { useCustomRule = !useCustomRule }, shape = CircleShape) {
                            Text(if (useCustomRule) "Usar Regla CPC/CPP" else "Plazo Manual")
                        }
                    }

                    if (!useCustomRule) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            ParaguayLegalCatalog.deadlineRules.forEach { rule ->
                                val active = rule.key == selectedRule.key
                                Surface(
                                    color = if (active) extra.bronze else extra.ivory,
                                    shape = CircleShape,
                                    border = BorderStroke(1.dp, if (active) extra.bronze else extra.line),
                                    modifier = Modifier
                                        .clip(CircleShape)
                                        .clickable { selectedRule = rule }
                                ) {
                                    Text(
                                        text = "${rule.title} (${rule.days}d)",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (active) extra.onBronze else extra.text,
                                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                    )
                                }
                            }
                        }
                        Text(
                            text = "${selectedRule.codeRef} · ${selectedRule.notes}",
                            style = MaterialTheme.typography.bodySmall,
                            color = extra.muted
                        )
                    } else {
                        OutlinedTextField(
                            value = customTitle,
                            onValueChange = { customTitle = it },
                            label = { Text("Concepto del plazo o audiencia") },
                            modifier = Modifier.fillMaxWidth()
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalAlignment = Alignment.CenterVertically) {
                            OutlinedTextField(
                                value = customDaysText,
                                onValueChange = { customDaysText = it.filter(Char::isDigit).take(4) },
                                label = { Text("Días") },
                                singleLine = true,
                                modifier = Modifier.weight(1f)
                            )
                            OutlinedButton(onClick = {
                                customDayType = if (customDayType == DeadlineDayType.HABILES) DeadlineDayType.CORRIDOS else DeadlineDayType.HABILES
                            }) {
                                Text(customDayType.label)
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("Notificación:", style = MaterialTheme.typography.labelMedium, color = extra.muted)
                        listOf(0 to "Hoy", -1 to "Ayer", -3 to "Hace 3 días", -7 to "Hace 7 días").forEach { (offset, label) ->
                            val active = baseOffsetDays == offset
                            Surface(
                                color = if (active) extra.chipActiveBg else extra.ivory,
                                shape = CircleShape,
                                border = BorderStroke(1.dp, extra.line),
                                modifier = Modifier.clip(CircleShape).clickable { baseOffsetDays = offset }
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (active) extra.chipActiveText else extra.text,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }

                    preview?.let { calc ->
                        Surface(
                            color = extra.successBg,
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, extra.successText.copy(alpha = 0.3f)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                    Icon(Icons.Outlined.Calculate, contentDescription = null, tint = extra.successText, modifier = Modifier.size(18.dp))
                                    Text(
                                        text = "Vence: ${calc.formattedDueDate}",
                                        style = MaterialTheme.typography.titleSmall,
                                        fontWeight = FontWeight.Bold,
                                        color = extra.successText
                                    )
                                }
                                Text(
                                    text = "Notificación base: ${calc.formattedBaseDate} · Faltan ${calc.remainingCalendarDays} días · Urgencia: ${calc.urgency}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extra.text
                                )
                                if (calc.skippedHolidaysAndWeekends.isNotEmpty()) {
                                    Text(
                                        text = "Excluidos (inhábiles/feriados PY): ${calc.skippedHolidaysAndWeekends.take(4).joinToString(", ")}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = extra.muted
                                    )
                                }
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf("PLAZO", "AUDIENCIA", "TAREA").forEach { t ->
                                OutlinedButton(
                                    onClick = { taskType = t },
                                    shape = CircleShape,
                                    colors = ButtonDefaults.outlinedButtonColors(
                                        containerColor = if (taskType == t) extra.chipActiveBg else extra.paper,
                                        contentColor = if (taskType == t) extra.chipActiveText else extra.text
                                    )
                                ) { Text(t) }
                            }
                        }

                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Button(
                                onClick = {
                                    despachoViewModel.saveCalculatedTask(
                                        caseId = activeCase?.id,
                                        title = if (useCustomRule) customTitle else selectedRule.title,
                                        taskType = taskType,
                                        calc = calc,
                                        notes = taskNotes
                                    )
                                },
                                shape = CircleShape,
                                colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("save_deadline_button")
                            ) {
                                Icon(Icons.Outlined.EventAvailable, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Guardar en Agenda")
                            }
                            OutlinedButton(
                                onClick = {
                                    val calIntent = Intent(Intent.ACTION_INSERT).apply {
                                        data = CalendarContract.Events.CONTENT_URI
                                        putExtra(CalendarContract.Events.TITLE, "LexIAPY · ${calc.ruleTitle}")
                                        putExtra(CalendarContract.Events.DESCRIPTION, "${calc.codeRef}\nCaso: ${activeCase?.caratula ?: "General"}")
                                        putExtra(CalendarContract.EXTRA_EVENT_BEGIN_TIME, calc.dueDateEpochMs)
                                        putExtra(CalendarContract.EXTRA_EVENT_ALL_DAY, true)
                                    }
                                    runCatching { context.startActivity(calIntent) }
                                },
                                shape = CircleShape,
                                modifier = Modifier.heightIn(min = 48.dp)
                            ) {
                                Icon(Icons.Outlined.CalendarMonth, contentDescription = "Exportar a Calendario", modifier = Modifier.size(18.dp))
                            }
                        }
                    }
                }
            }
        }

        when (tasksState) {
            is UiState.Success -> {
                if (tasksState.data.isEmpty()) {
                    item {
                        Surface(
                            color = extra.paper,
                            shape = RoundedCornerShape(18.dp),
                            border = BorderStroke(1.dp, extra.line),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = "No hay plazos ni audiencias agendadas todavía.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = extra.muted,
                                modifier = Modifier.padding(18.dp)
                            )
                        }
                    }
                } else {
                    items(tasksState.data, key = { it.id }) { task ->
                        val linkedCase = casesList.firstOrNull { it.id == task.caseId }
                        val (urgBg, urgText) = when (task.urgency) {
                            "CRITICA" -> extra.errorBg to extra.errorText
                            "ALTA" -> extra.warningBg to extra.warningText
                            else -> extra.successBg to extra.successText
                        }
                        Card(
                            colors = CardDefaults.cardColors(containerColor = extra.paper),
                            border = BorderStroke(1.dp, extra.line),
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                IconButton(
                                    onClick = { despachoViewModel.toggleTaskCompleted(task.id, !task.completed) },
                                    modifier = Modifier.size(48.dp)
                                ) {
                                    Icon(
                                        imageVector = if (task.completed) Icons.Outlined.CheckBox else Icons.Outlined.CheckBoxOutlineBlank,
                                        contentDescription = "Marcar completado",
                                        tint = if (task.completed) extra.successText else extra.bronze
                                    )
                                }
                                Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalAlignment = Alignment.CenterVertically) {
                                        Surface(color = urgBg, shape = CircleShape) {
                                            Text(
                                                text = "${task.taskType} · ${task.urgency}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = urgText,
                                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                            )
                                        }
                                        Text(
                                            text = ParaguayDeadlineCalculator.formatShortDate(task.dueDateEpochMs),
                                            style = MaterialTheme.typography.labelMedium,
                                            fontWeight = FontWeight.Bold,
                                            color = extra.bronze
                                        )
                                    }
                                    Text(
                                        text = task.title,
                                        style = MaterialTheme.typography.titleSmall,
                                        textDecoration = if (task.completed) TextDecoration.LineThrough else null,
                                        color = extra.text
                                    )
                                    if (linkedCase != null) {
                                        Text("Expediente: ${linkedCase.caratula}", style = MaterialTheme.typography.labelSmall, color = extra.bronze)
                                    }
                                    if (task.notes.isNotBlank()) {
                                        Text(task.notes, style = MaterialTheme.typography.bodySmall, color = extra.muted)
                                    }
                                }
                                TextButton(onClick = { despachoViewModel.deleteTask(task.id) }) {
                                    Icon(Icons.Outlined.DeleteOutline, contentDescription = "Eliminar plazo", modifier = Modifier.size(18.dp), tint = extra.errorText)
                                }
                            }
                        }
                    }
                }
            }
            else -> Unit
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/DespachoProductividadTab.kt`

```kotlin
package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.CheckCircle
import androidx.compose.material.icons.outlined.CompareArrows
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.EditNote
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.Policy
import androidx.compose.material.icons.outlined.RateReview
import androidx.compose.material.icons.outlined.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.catalog.LegalTemplateSpec
import com.example.data.catalog.ParaguayLegalCatalog
import com.example.data.remote.LegalCaseRecord
import com.example.data.remote.LegalDraftRecord
import com.example.ui.DespachoViewModel
import com.example.ui.UiState
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.lexiaColors

@Composable
fun DespachoProductividadTab(
    draftsState: UiState<List<LegalDraftRecord>>,
    activeCase: LegalCaseRecord?,
    casesList: List<LegalCaseRecord>,
    despachoViewModel: DespachoViewModel,
    isBusyAi: Boolean
) {
    val extra = MaterialTheme.lexiaColors
    val context = LocalContext.current
    var modeIndex by rememberSaveable { mutableIntStateOf(0) }

    val contractReport by despachoViewModel.contractReport.collectAsStateWithLifecycle()
    val comparisonReport by despachoViewModel.comparisonReport.collectAsStateWithLifecycle()
    val diffSegments by despachoViewModel.diffSegments.collectAsStateWithLifecycle()
    val hearingReport by despachoViewModel.hearingReport.collectAsStateWithLifecycle()

    var selectedTemplate by remember { mutableStateOf(ParaguayLegalCatalog.legalTemplates.first()) }
    var draftInstructions by rememberSaveable { mutableStateOf("") }
    var editingDraft by remember { mutableStateOf<LegalDraftRecord?>(null) }

    var contractText by rememberSaveable { mutableStateOf("") }
    var versionAText by rememberSaveable { mutableStateOf("") }
    var versionBText by rememberSaveable { mutableStateOf("") }
    var hearingTopic by rememberSaveable { mutableStateOf("") }

    val modes = listOf("Plantillas y Borradores", "Contratos", "Comparador", "Audiencias")

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            modes.forEachIndexed { idx, label ->
                val selected = modeIndex == idx
                Surface(
                    color = if (selected) extra.chipActiveBg else extra.paper,
                    shape = CircleShape,
                    border = if (selected) null else BorderStroke(1.dp, extra.line),
                    modifier = Modifier
                        .clip(CircleShape)
                        .clickable { modeIndex = idx }
                        .testTag("productivity_mode_$idx")
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (selected) extra.chipActiveText else extra.text,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(bottom = 16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            when (modeIndex) {
                0 -> {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = extra.paper),
                            border = BorderStroke(1.dp, extra.line),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text(
                                    text = "Redacción Jurídica Guiada (10 Plantillas Paraguay)",
                                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = LibreBaskervilleFontFamily),
                                    color = extra.text
                                )
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    ParaguayLegalCatalog.legalTemplates.forEach { tpl ->
                                        val active = tpl.key == selectedTemplate.key
                                        Surface(
                                            color = if (active) extra.bronze else extra.ivory,
                                            shape = CircleShape,
                                            border = BorderStroke(1.dp, if (active) extra.bronze else extra.line),
                                            modifier = Modifier
                                                .clip(CircleShape)
                                                .clickable { selectedTemplate = tpl }
                                        ) {
                                            Text(
                                                text = tpl.title.substringBefore("(").trim(),
                                                style = MaterialTheme.typography.labelMedium,
                                                color = if (active) extra.onBronze else extra.text,
                                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                            )
                                        }
                                    }
                                }

                                Surface(color = extra.ivory, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                        Text("${selectedTemplate.title} · ${selectedTemplate.fuero}", fontWeight = FontWeight.Bold, color = extra.bronze)
                                        Text("Datos sugeridos: ${selectedTemplate.requiredFactsHint}", style = MaterialTheme.typography.bodySmall, color = extra.muted)
                                        Text("Normativa: ${selectedTemplate.normativeRefs}", style = MaterialTheme.typography.labelSmall, color = extra.text)
                                    }
                                }

                                OutlinedTextField(
                                    value = draftInstructions,
                                    onValueChange = { draftInstructions = it },
                                    label = { Text("Hechos, partes, montos e instrucciones del escrito") },
                                    minLines = 3,
                                    maxLines = 6,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("draft_instructions_input")
                                )

                                Button(
                                    onClick = {
                                        despachoViewModel.generateDraftFromTemplate(
                                            selectedTemplate,
                                            draftInstructions.ifBlank { selectedTemplate.requiredFactsHint },
                                            activeCase
                                        )
                                    },
                                    enabled = !isBusyAi,
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze),
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .heightIn(min = 48.dp)
                                        .testTag("generate_draft_button")
                                ) {
                                    Icon(Icons.Outlined.AutoAwesome, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Generar Borrador con IA (Estado: BORRADOR)")
                                }
                            }
                        }
                    }

                    val drafts = (draftsState as? UiState.Success)?.data.orEmpty()
                    items(drafts, key = { it.id }) { draft ->
                        val (stBg, stText) = when (draft.status) {
                            "APROBADO" -> extra.successBg to extra.successText
                            "EN_REVISION" -> extra.warningBg to extra.warningText
                            else -> extra.ivory to extra.bronze
                        }
                        Card(
                            colors = CardDefaults.cardColors(containerColor = extra.paper),
                            border = BorderStroke(1.dp, extra.line),
                            shape = RoundedCornerShape(18.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${draft.fuero} · v${draft.version}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = extra.bronze,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Surface(color = stBg, shape = CircleShape) {
                                        Text(
                                            text = draft.status,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = stText,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                }
                                Text(draft.title, style = MaterialTheme.typography.titleMedium, color = extra.text)
                                Text(
                                    text = draft.content,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extra.muted,
                                    maxLines = 5,
                                    overflow = TextOverflow.Ellipsis
                                )
                                if (draft.sourcesSummary.isNotBlank()) {
                                    Text("Fuentes: ${draft.sourcesSummary}", style = MaterialTheme.typography.labelSmall, color = extra.bronze)
                                }
                                HorizontalDivider(color = extra.line)
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .horizontalScroll(rememberScrollState()),
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    TextButton(onClick = { editingDraft = draft }) {
                                        Icon(Icons.Outlined.EditNote, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Editar / Revisar")
                                    }
                                    if (draft.status != "APROBADO") {
                                        TextButton(onClick = {
                                            despachoViewModel.updateDraftRevision(
                                                draft = draft,
                                                newContent = draft.content,
                                                newStatus = "APROBADO",
                                                reviewNotes = "Aprobado por profesional matriculado.",
                                                incrementVersion = false
                                            )
                                        }) {
                                            Icon(Icons.Outlined.CheckCircle, contentDescription = null, modifier = Modifier.size(16.dp), tint = extra.successText)
                                            Spacer(modifier = Modifier.width(4.dp))
                                            Text("Aprobar", color = extra.successText)
                                        }
                                    }
                                    TextButton(onClick = {
                                        despachoViewModel.logExportAction(draft.title, draft.id)
                                        val send = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_SUBJECT, draft.title)
                                            putExtra(Intent.EXTRA_TEXT, "${draft.title}\n\n${draft.content}")
                                        }
                                        context.startActivity(Intent.createChooser(send, "Exportar borrador"))
                                    }) {
                                        Icon(Icons.Outlined.Share, contentDescription = null, modifier = Modifier.size(16.dp), tint = extra.bronze)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Exportar", color = extra.bronze)
                                    }
                                    TextButton(onClick = { despachoViewModel.deleteDraft(draft.id, draft.title) }) {
                                        Icon(Icons.Outlined.DeleteOutline, contentDescription = "Eliminar", modifier = Modifier.size(16.dp), tint = extra.errorText)
                                    }
                                }
                            }
                        }
                    }
                }

                1 -> {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = extra.paper),
                            border = BorderStroke(1.dp, extra.line),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Revisor de Contratos y Riesgos (Paraguay)", style = MaterialTheme.typography.titleMedium.copy(fontFamily = LibreBaskervilleFontFamily), color = extra.text)
                                OutlinedTextField(
                                    value = contractText,
                                    onValueChange = { contractText = it },
                                    label = { Text("Pega aquí las cláusulas del contrato a auditar") },
                                    minLines = 5,
                                    maxLines = 9,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Button(
                                    onClick = { despachoViewModel.runContractAnalysis(contractText, activeCase?.fuero ?: "Civil y Comercial", activeCase) },
                                    enabled = !isBusyAi && contractText.isNotBlank(),
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze),
                                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
                                ) {
                                    Icon(Icons.Outlined.Policy, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Detectar Cláusulas Riesgosas y Omisiones")
                                }
                            }
                        }
                    }

                    contractReport?.let { rep ->
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = extra.paper),
                                border = BorderStroke(1.dp, extra.bronze.copy(alpha = 0.5f)),
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("Dictamen Contractual · Riesgo Global: ${rep.overallRiskLevel}", fontWeight = FontWeight.Bold, color = extra.bronze)
                                    Text(rep.executiveSummary, style = MaterialTheme.typography.bodyMedium, color = extra.text)
                                    if (rep.missingClauses.isNotEmpty()) {
                                        Text("Cláusulas faltantes:", fontWeight = FontWeight.Bold, color = extra.text)
                                        rep.missingClauses.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall, color = extra.muted) }
                                    }
                                    rep.riskyClauses.forEach { cl ->
                                        val (bg, fg) = when (cl.severity) {
                                            "CRITICO", "ALTO" -> extra.errorBg to extra.errorText
                                            "MEDIO" -> extra.warningBg to extra.warningText
                                            else -> extra.successBg to extra.successText
                                        }
                                        Surface(color = bg, shape = RoundedCornerShape(12.dp), modifier = Modifier.fillMaxWidth()) {
                                            Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
                                                Text("${cl.clauseName} [${cl.severity}]", fontWeight = FontWeight.Bold, color = fg)
                                                Text(cl.legalFinding, style = MaterialTheme.typography.bodySmall, color = extra.text)
                                                if (cl.paraguayReference.isNotBlank()) {
                                                    Text("Base: ${cl.paraguayReference}", style = MaterialTheme.typography.labelSmall, color = extra.bronze)
                                                }
                                                if (cl.suggestedRedline.isNotBlank()) {
                                                    Text("Redacción sugerida: ${cl.suggestedRedline}", style = MaterialTheme.typography.bodySmall, color = extra.text)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                2 -> {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = extra.paper),
                            border = BorderStroke(1.dp, extra.line),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Comparador de Versiones e Impacto Legal", style = MaterialTheme.typography.titleMedium.copy(fontFamily = LibreBaskervilleFontFamily), color = extra.text)
                                OutlinedTextField(
                                    value = versionAText,
                                    onValueChange = { versionAText = it },
                                    label = { Text("Versión A (texto original)") },
                                    minLines = 4,
                                    maxLines = 7,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                OutlinedTextField(
                                    value = versionBText,
                                    onValueChange = { versionBText = it },
                                    label = { Text("Versión B (texto modificado / contrapropuesta)") },
                                    minLines = 4,
                                    maxLines = 7,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Button(
                                    onClick = {
                                        despachoViewModel.runDocumentComparison(
                                            "Versión A", versionAText, "Versión B", versionBText,
                                            activeCase?.fuero ?: "Civil y Comercial"
                                        )
                                    },
                                    enabled = !isBusyAi && versionAText.isNotBlank() && versionBText.isNotBlank(),
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze),
                                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
                                ) {
                                    Icon(Icons.Outlined.CompareArrows, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Comparar Diferencias e Impacto Jurídico")
                                }
                            }
                        }
                    }

                    comparisonReport?.let { comp ->
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = extra.paper),
                                border = BorderStroke(1.dp, extra.bronze.copy(alpha = 0.5f)),
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("Impacto Jurídico de los Cambios", fontWeight = FontWeight.Bold, color = extra.bronze)
                                    Text(comp.summary, style = MaterialTheme.typography.bodyMedium, color = extra.text)
                                    Text(comp.legalImpact, style = MaterialTheme.typography.bodySmall, color = extra.text)
                                    if (diffSegments.any { it.changeType != "UNCHANGED" }) {
                                        Text("Diferencias textuales detectadas:", fontWeight = FontWeight.Bold, color = extra.text)
                                        diffSegments.filter { it.changeType != "UNCHANGED" }.take(12).forEach { seg ->
                                            val prefix = if (seg.changeType == "ADDED") "+ " else "- "
                                            val color = if (seg.changeType == "ADDED") extra.successText else extra.errorText
                                            Text("$prefix${seg.lineText}", style = MaterialTheme.typography.bodySmall, color = color)
                                        }
                                    }
                                    if (comp.actionChecklist.isNotEmpty()) {
                                        Text("Lista de verificación:", fontWeight = FontWeight.Bold, color = extra.text)
                                        comp.actionChecklist.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall, color = extra.muted) }
                                    }
                                }
                            }
                        }
                    }
                }

                else -> {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = extra.paper),
                            border = BorderStroke(1.dp, extra.line),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Text("Preparación Estratégica de Audiencias", style = MaterialTheme.typography.titleMedium.copy(fontFamily = LibreBaskervilleFontFamily), color = extra.text)
                                OutlinedTextField(
                                    value = hearingTopic,
                                    onValueChange = { hearingTopic = it },
                                    label = { Text("Tipo de audiencia, objetivo y puntos controvertidos") },
                                    minLines = 3,
                                    maxLines = 6,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Button(
                                    onClick = { despachoViewModel.runHearingPrep(hearingTopic, activeCase?.fuero ?: "Civil y Comercial", activeCase) },
                                    enabled = !isBusyAi && hearingTopic.isNotBlank(),
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze),
                                    modifier = Modifier.fillMaxWidth().heightIn(min = 48.dp)
                                ) {
                                    Icon(Icons.Outlined.Gavel, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Generar Guion y Preguntas de Audiencia")
                                }
                            }
                        }
                    }

                    hearingReport?.let { rep ->
                        item {
                            Card(
                                colors = CardDefaults.cardColors(containerColor = extra.paper),
                                border = BorderStroke(1.dp, extra.bronze.copy(alpha = 0.5f)),
                                shape = RoundedCornerShape(20.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Text("Estrategia para Audiencia", fontWeight = FontWeight.Bold, color = extra.bronze)
                                    Text(rep.strategySummary, style = MaterialTheme.typography.bodyMedium, color = extra.text)
                                    Text("Argumentos clave:", fontWeight = FontWeight.Bold, color = extra.text)
                                    rep.keyArguments.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall, color = extra.muted) }
                                    Text("Preguntas estratégicas:", fontWeight = FontWeight.Bold, color = extra.text)
                                    rep.strategicQuestions.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall, color = extra.text) }
                                    Text("Objeciones anticipadas:", fontWeight = FontWeight.Bold, color = extra.errorText)
                                    rep.anticipatedObjections.forEach { Text("• $it", style = MaterialTheme.typography.bodySmall, color = extra.muted) }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    if (editingDraft != null) {
        val target = editingDraft!!
        var draftBody by remember(target.id) { mutableStateOf(target.content) }
        var notes by remember(target.id) { mutableStateOf(target.reviewNotes) }
        AlertDialog(
            onDismissRequest = { editingDraft = null },
            containerColor = extra.paper,
            title = { Text("Revisión Humana · v${target.version}") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = draftBody,
                        onValueChange = { draftBody = it },
                        label = { Text("Contenido del documento") },
                        minLines = 6,
                        maxLines = 10,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = { Text("Observaciones de revisión letrada") },
                        minLines = 2,
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        despachoViewModel.updateDraftRevision(target, draftBody, "EN_REVISION", notes, incrementVersion = true)
                        editingDraft = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = extra.bronze, contentColor = extra.onBronze)
                ) { Text("Guardar v${target.version + 1}") }
            },
            dismissButton = {
                TextButton(onClick = { editingDraft = null }) { Text("Cancelar", color = extra.muted) }
            }
        )
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/DespachoWorkspaceScreen.kt`

```kotlin
package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.EventNote
import androidx.compose.material.icons.outlined.FolderShared
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.data.remote.LegalCaseRecord
import com.example.ui.DespachoViewModel
import com.example.ui.UiState
import com.example.ui.components.SectionHeaderBlock
import com.example.ui.theme.SourceSans3FontFamily
import com.example.ui.theme.lexiaColors

@Composable
fun DespachoWorkspaceScreen(
    despachoViewModel: DespachoViewModel,
    activeCase: LegalCaseRecord?,
    onSelectActiveCaseForChat: (String?) -> Unit,
    onImportCaseDocument: (title: String, fuero: String, rawText: String, caseId: String, confidentiality: String) -> Unit,
    onAskInChat: (String) -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    var selectedSubTab by rememberSaveable { mutableIntStateOf(0) }

    val casesState by despachoViewModel.casesState.collectAsStateWithLifecycle()
    val caseActionsState by despachoViewModel.caseActionsState.collectAsStateWithLifecycle()
    val draftsState by despachoViewModel.draftsState.collectAsStateWithLifecycle()
    val tasksState by despachoViewModel.tasksState.collectAsStateWithLifecycle()
    val auditLogsState by despachoViewModel.auditLogsState.collectAsStateWithLifecycle()
    val leadsState by despachoViewModel.leadsState.collectAsStateWithLifecycle()
    val isBusyAi by despachoViewModel.isBusyAi.collectAsStateWithLifecycle()

    val subTabs = listOf(
        Triple("Expedientes", Icons.Outlined.FolderShared, "despacho_tab_cases"),
        Triple("Productividad", Icons.Outlined.AutoAwesome, "despacho_tab_productivity"),
        Triple("Plazos y Tareas", Icons.Outlined.EventNote, "despacho_tab_deadlines"),
        Triple("Auditoría y Captación", Icons.Outlined.VerifiedUser, "despacho_tab_audit_crm")
    )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 640.dp
        val horizontalPad = if (isWide) 28.dp else 12.dp
        val verticalPad = if (isWide) 20.dp else 10.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = horizontalPad, vertical = verticalPad),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SectionHeaderBlock(
                eyebrow = "Despacho Paraguay",
                title = subTabs[selectedSubTab].first,
                subtitle = if (isWide) {
                    "Expedientes digitales con memoria de caso, redacción guiada, revisión contractual, plazos procesales, auditoría y captación."
                } else {
                    ""
                },
                compactTitle = !isWide
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                subTabs.forEachIndexed { index, (label, icon, tag) ->
                    DespachoSubTabPill(
                        label = label,
                        icon = icon,
                        selected = selectedSubTab == index,
                        onClick = { selectedSubTab = index },
                        modifier = Modifier.testTag(tag)
                    )
                }
            }

            if (activeCase != null) {
                Surface(
                    color = extra.successBg,
                    shape = CircleShape,
                    border = BorderStroke(1.dp, extra.successText.copy(alpha = 0.35f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = "Caso activo en Chat/RAG: ${activeCase.caratula} (${activeCase.confidentiality})",
                            style = MaterialTheme.typography.labelMedium,
                            color = extra.successText,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.weight(1f)
                        )
                        Text(
                            text = "Desactivar",
                            style = MaterialTheme.typography.labelMedium,
                            fontWeight = FontWeight.Bold,
                            color = extra.bronze,
                            modifier = Modifier
                                .clickable { onSelectActiveCaseForChat(null) }
                                .padding(start = 10.dp)
                        )
                    }
                }
            }

            if (isBusyAi) {
                LinearProgressIndicator(
                    color = extra.bronze,
                    trackColor = extra.line,
                    modifier = Modifier.fillMaxWidth()
                )
            }

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                when (selectedSubTab) {
                    0 -> DespachoExpedientesTab(
                        casesState = casesState,
                        caseActionsState = caseActionsState,
                        activeCaseId = activeCase?.id,
                        despachoViewModel = despachoViewModel,
                        onActivateCaseInChat = onSelectActiveCaseForChat,
                        onImportCaseDocument = onImportCaseDocument,
                        onAskInChat = onAskInChat
                    )

                    1 -> DespachoProductividadTab(
                        draftsState = draftsState,
                        activeCase = activeCase,
                        casesList = (casesState as? UiState.Success)?.data.orEmpty(),
                        despachoViewModel = despachoViewModel,
                        isBusyAi = isBusyAi
                    )

                    2 -> DespachoPlazosYAudienciasTab(
                        tasksState = tasksState,
                        activeCase = activeCase,
                        casesList = (casesState as? UiState.Success)?.data.orEmpty(),
                        despachoViewModel = despachoViewModel
                    )

                    else -> DespachoAuditoriaYCaptacionTab(
                        auditLogsState = auditLogsState,
                        leadsState = leadsState,
                        despachoViewModel = despachoViewModel,
                        isBusyAi = isBusyAi
                    )
                }
            }
        }
    }
}

@Composable
private fun DespachoSubTabPill(
    label: String,
    icon: ImageVector,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val extra = MaterialTheme.lexiaColors
    Surface(
        color = if (selected) extra.chipActiveBg else extra.paper,
        shape = CircleShape,
        border = if (selected) null else BorderStroke(1.dp, extra.line),
        modifier = modifier
            .heightIn(min = 40.dp)
            .clip(CircleShape)
            .clickable(role = Role.Tab, onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (selected) extra.chipActiveText else extra.bronze,
                modifier = Modifier.size(16.dp)
            )
            Text(
                text = label,
                style = TextStyle(
                    fontFamily = SourceSans3FontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                ),
                color = if (selected) extra.chipActiveText else extra.text,
                maxLines = 1
            )
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/LexIapyChatScreen.kt`

```kotlin
package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.outlined.ContentCopy
import androidx.compose.material.icons.outlined.DeleteSweep
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.catalog.ParaguayLegalCatalog
import com.example.ui.LexIapyChatMessage
import com.example.ui.ParaguayanLawChatUiState
import com.example.ui.components.FueroPillRow
import com.example.ui.components.SectionHeaderBlock
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.SourceSans3FontFamily
import com.example.ui.theme.lexiaColors
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun LexIapyChatScreen(
    uiState: ParaguayanLawChatUiState,
    selectedFuero: String,
    onSelectFuero: (String) -> Unit,
    onSendMessage: (String) -> Unit,
    onRetry: () -> Unit,
    onClearConversation: () -> Unit,
    onFeedback: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val extra = MaterialTheme.lexiaColors
    var inputText by rememberSaveable { mutableStateOf("") }
    val listState = rememberLazyListState()
    val clipboard = LocalClipboardManager.current

    val messages = when (uiState) {
        is ParaguayanLawChatUiState.Idle -> emptyList()
        is ParaguayanLawChatUiState.Loading -> uiState.messages
        is ParaguayanLawChatUiState.Streaming -> uiState.messages
        is ParaguayanLawChatUiState.Success -> uiState.messages
        is ParaguayanLawChatUiState.Error -> uiState.messages
    }

    val isBusy = uiState is ParaguayanLawChatUiState.Loading ||
        uiState is ParaguayanLawChatUiState.Streaming

    LaunchedEffect(messages.size, uiState) {
        val extraItem = if (uiState is ParaguayanLawChatUiState.Loading ||
            uiState is ParaguayanLawChatUiState.Streaming ||
            uiState is ParaguayanLawChatUiState.Error
        ) {
            1
        } else {
            0
        }
        val total = messages.size + extraItem
        if (total > 0) {
            listState.animateScrollToItem(total - 1)
        }
    }

    val sendCurrentInput = {
        val prompt = inputText.trim()
        if (prompt.isNotEmpty() && !isBusy) {
            inputText = ""
            onSendMessage(prompt)
        }
    }

    val fueros = remember {
        listOf("General") + ParaguayLegalCatalog.fueros.filter { it != "Todos" }
    }

    BoxWithConstraints(
        modifier = modifier
            .fillMaxSize()
            .imePadding()
    ) {
        val isWide = maxWidth >= 640.dp
        val horizontalPad = if (isWide) 28.dp else 12.dp
        val verticalPad = if (isWide) 20.dp else 10.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = horizontalPad, vertical = verticalPad),
            verticalArrangement = Arrangement.spacedBy(if (isWide) 14.dp else 10.dp)
        ) {
            SectionHeaderBlock(
                eyebrow = "Consulta Directa",
                title = stringResource(R.string.lexiapy_chat_title),
                subtitle = if (isWide) stringResource(R.string.lexiapy_chat_subtitle) else "",
                compactTitle = !isWide,
                trailing = if (messages.isNotEmpty()) {
                    {
                        Surface(
                            color = extra.paper,
                            shape = CircleShape,
                            border = BorderStroke(1.dp, extra.line),
                            modifier = Modifier
                                .heightIn(min = 38.dp)
                                .clip(CircleShape)
                                .clickable(enabled = !isBusy, role = Role.Button, onClick = onClearConversation)
                                .testTag("lexiapy_clear_button")
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(5.dp)
                            ) {
                                Icon(
                                    imageVector = Icons.Outlined.DeleteSweep,
                                    contentDescription = null,
                                    tint = extra.text,
                                    modifier = Modifier.size(15.dp)
                                )
                                Text(
                                    text = stringResource(R.string.lexiapy_clear_chat),
                                    style = TextStyle(
                                        fontFamily = SourceSans3FontFamily,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 13.sp
                                    ),
                                    color = extra.text
                                )
                            }
                        }
                    }
                } else {
                    null
                }
            )

            FueroPillRow(
                fueros = fueros,
                selectedFuero = selectedFuero,
                onSelectFuero = onSelectFuero,
                showActiveIndexBadge = isWide,
                testTagPrefix = "lexiapy_fuero_chip"
            )

            // Tarjeta principal de conversación redondeada 22dp (idéntica al HTML)
            Card(
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = extra.paper),
                border = BorderStroke(1.dp, extra.line),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            ) {
                Column(modifier = Modifier.fillMaxSize()) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxWidth()
                    ) {
                        if (uiState is ParaguayanLawChatUiState.Idle && messages.isEmpty()) {
                            LexIapyEmptyState(
                                selectedFuero = selectedFuero,
                                onPickStarter = { starter ->
                                    inputText = starter
                                }
                            )
                        } else {
                            LazyColumn(
                                state = listState,
                                modifier = Modifier
                                    .fillMaxSize()
                                    .testTag("lexiapy_message_list"),
                                contentPadding = PaddingValues(
                                    horizontal = if (isWide) 24.dp else 14.dp,
                                    vertical = 16.dp
                                ),
                                verticalArrangement = Arrangement.spacedBy(14.dp)
                            ) {
                                items(messages, key = { it.id }) { msg ->
                                    if (msg.isFromUser) {
                                        LexIapyUserBubble(message = msg)
                                    } else {
                                        LexIapyAssistantCard(
                                            message = msg,
                                            onCopy = {
                                                clipboard.setText(AnnotatedString(msg.text))
                                                onFeedback("Respuesta copiada al portapapeles.")
                                            }
                                        )
                                    }
                                }

                                when (uiState) {
                                    is ParaguayanLawChatUiState.Loading -> {
                                        item(key = "lexiapy_loading_item") {
                                            LexIapyStreamingCard(
                                                partialText = "",
                                                sources = emptyList()
                                            )
                                        }
                                    }

                                    is ParaguayanLawChatUiState.Streaming -> {
                                        item(key = "lexiapy_streaming_item") {
                                            LexIapyStreamingCard(
                                                partialText = uiState.partialText,
                                                sources = uiState.sources
                                            )
                                        }
                                    }

                                    is ParaguayanLawChatUiState.Error -> {
                                        item(key = "lexiapy_error_item") {
                                            Surface(
                                                color = extra.errorBg,
                                                shape = RoundedCornerShape(16.dp),
                                                border = BorderStroke(1.dp, extra.errorText.copy(alpha = 0.35f)),
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .testTag("lexiapy_error_card")
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(14.dp),
                                                    verticalAlignment = Alignment.CenterVertically,
                                                    horizontalArrangement = Arrangement.SpaceBetween
                                                ) {
                                                    Text(
                                                        text = uiState.errorMessage,
                                                        color = extra.errorText,
                                                        style = MaterialTheme.typography.bodySmall,
                                                        modifier = Modifier.weight(1f)
                                                    )
                                                    TextButton(
                                                        onClick = onRetry,
                                                        modifier = Modifier.testTag("lexiapy_retry_button")
                                                    ) {
                                                        Icon(
                                                            imageVector = Icons.Outlined.Refresh,
                                                            contentDescription = null,
                                                            modifier = Modifier.size(16.dp),
                                                            tint = extra.errorText
                                                        )
                                                        Spacer(modifier = Modifier.width(4.dp))
                                                        Text(
                                                            text = stringResource(R.string.lexiapy_retry),
                                                            color = extra.errorText
                                                        )
                                                    }
                                                }
                                            }
                                        }
                                    }

                                    ParaguayanLawChatUiState.Idle,
                                    is ParaguayanLawChatUiState.Success -> Unit
                                }
                            }
                        }
                    }

                    HorizontalDivider(color = extra.line, thickness = 1.dp)

                    // Campo de entrada y botón circular bronce (idéntico al HTML)
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(extra.paper)
                            .padding(horizontal = 14.dp, vertical = 10.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = inputText,
                                onValueChange = { inputText = it },
                                placeholder = {
                                    Text(
                                        text = stringResource(R.string.lexiapy_input_hint),
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = extra.placeholder,
                                        maxLines = 2
                                    )
                                },
                                maxLines = 4,
                                shape = RoundedCornerShape(16.dp),
                                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Send),
                                keyboardActions = KeyboardActions(onSend = { sendCurrentInput() }),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor = extra.inputBg,
                                    unfocusedContainerColor = extra.inputBg,
                                    focusedBorderColor = extra.steel,
                                    unfocusedBorderColor = extra.line,
                                    focusedTextColor = extra.text,
                                    unfocusedTextColor = extra.text,
                                    cursorColor = extra.bronze
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .heightIn(min = 48.dp)
                                    .testTag("lexiapy_chat_input")
                            )

                            FilledIconButton(
                                onClick = sendCurrentInput,
                                enabled = inputText.isNotBlank() && !isBusy,
                                colors = IconButtonDefaults.filledIconButtonColors(
                                    containerColor = extra.bronze,
                                    contentColor = extra.onBronze,
                                    disabledContainerColor = extra.bronze.copy(alpha = 0.40f),
                                    disabledContentColor = extra.onBronze.copy(alpha = 0.70f)
                                ),
                                modifier = Modifier
                                    .size(48.dp)
                                    .clip(CircleShape)
                                    .testTag("lexiapy_chat_send_button")
                            ) {
                                if (isBusy) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(20.dp),
                                        color = extra.onBronze,
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.Send,
                                        contentDescription = stringResource(R.string.chat_send),
                                        modifier = Modifier.size(19.dp)
                                    )
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LexIapyEmptyState(
    selectedFuero: String,
    onPickStarter: (String) -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    val starters = listOf(
        "¿Qué establece el Art. 137 de la Constitución Nacional del Paraguay sobre la supremacía constitucional?",
        "¿Cuáles son los plazos y requisitos de la apelación en el Código Procesal Civil paraguayo?",
        "¿Cómo regula el Código del Trabajo (Ley 213/93) la indemnización por despido injustificado?",
        "Diferencias entre legítima defensa y estado de necesidad en el Código Penal Paraguayo (Ley 1160/97)."
    )

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(18.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Surface(
                    color = extra.successBg,
                    shape = CircleShape
                ) {
                    Text(
                        text = "Fuero: $selectedFuero · Gemini AI",
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp
                        ),
                        color = extra.successText,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp)
                    )
                }

                Text(
                    text = stringResource(R.string.lexiapy_empty_title),
                    style = TextStyle(
                        fontFamily = LibreBaskervilleFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 20.sp
                    ),
                    color = extra.text,
                    modifier = Modifier.padding(top = 4.dp)
                )
                Text(
                    text = "Conectado a Gemini (Firebase AI) con respaldo en normativa del Paraguay.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = extra.muted
                )
            }
        }

        items(starters.size) { index ->
            val prompt = starters[index]
            Surface(
                color = extra.ivory,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, extra.line),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onPickStarter(prompt) }
                    .testTag("lexiapy_starter_$index")
            ) {
                Text(
                    text = prompt,
                    style = MaterialTheme.typography.bodyMedium,
                    color = extra.text,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                )
            }
        }
    }
}

@Composable
private fun LexIapyUserBubble(message: LexIapyChatMessage) {
    val extra = MaterialTheme.lexiaColors
    val timeLabel = SimpleDateFormat("HH:mm", Locale.getDefault())
        .format(Date(message.timestampMillis))
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.End
    ) {
        Surface(
            color = extra.userBubbleBg,
            shape = RoundedCornerShape(20.dp, 20.dp, 6.dp, 20.dp),
            modifier = Modifier.widthIn(min = 100.dp, max = 520.dp)
        ) {
            Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp)) {
                Text(
                    text = "VOS · ${message.fuero.uppercase()}",
                    style = TextStyle(
                        fontFamily = SourceSans3FontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 10.sp,
                        letterSpacing = 1.4.sp
                    ),
                    color = extra.userBubbleText.copy(alpha = 0.72f)
                )
                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = extra.userBubbleText,
                    modifier = Modifier.padding(top = 4.dp)
                )
                HorizontalDivider(
                    color = extra.userBubbleText.copy(alpha = 0.20f),
                    modifier = Modifier.padding(top = 10.dp, bottom = 6.dp)
                )
                Text(
                    text = timeLabel,
                    style = TextStyle(
                        fontFamily = SourceSans3FontFamily,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    ),
                    color = extra.userBubbleText.copy(alpha = 0.80f),
                    modifier = Modifier.align(Alignment.End)
                )
            }
        }
    }
}

@Composable
private fun LexIapyAssistantCard(
    message: LexIapyChatMessage,
    onCopy: () -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    val timeLabel = SimpleDateFormat("HH:mm", Locale.getDefault())
        .format(Date(message.timestampMillis))
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.Start
    ) {
        Surface(
            color = extra.assistantBubbleBg,
            border = BorderStroke(1.dp, extra.line),
            shape = RoundedCornerShape(20.dp, 20.dp, 20.dp, 6.dp),
            modifier = Modifier
                .widthIn(max = 620.dp)
                .testTag("lexiapy_assistant_card_${message.id}")
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "LEXIAPY · ${message.fuero.uppercase()}",
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 10.sp,
                            letterSpacing = 1.4.sp
                        ),
                        color = extra.muted
                    )

                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = timeLabel,
                            style = MaterialTheme.typography.labelMedium,
                            color = extra.muted
                        )
                        IconButton(
                            onClick = onCopy,
                            modifier = Modifier.size(48.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Outlined.ContentCopy,
                                contentDescription = stringResource(R.string.lexiapy_copy_response),
                                modifier = Modifier.size(18.dp),
                                tint = extra.muted
                            )
                        }
                    }
                }

                Text(
                    text = message.text,
                    style = MaterialTheme.typography.bodyLarge,
                    color = extra.text
                )

                if (message.sources.isNotEmpty()) {
                    HorizontalDivider(color = extra.line, thickness = 1.dp)
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        message.sources.forEach { source ->
                            Surface(
                                color = extra.paper,
                                shape = CircleShape,
                                border = BorderStroke(1.dp, extra.line)
                            ) {
                                Text(
                                    text = source,
                                    style = TextStyle(
                                        fontFamily = SourceSans3FontFamily,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 11.sp
                                    ),
                                    color = extra.bronze,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier
                                        .widthIn(max = 220.dp)
                                        .padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LexIapyStreamingCard(
    partialText: String,
    sources: List<String>
) {
    val extra = MaterialTheme.lexiaColors
    Surface(
        color = extra.assistantBubbleBg,
        border = BorderStroke(1.dp, extra.bronze.copy(alpha = 0.55f)),
        shape = RoundedCornerShape(20.dp, 20.dp, 20.dp, 6.dp),
        modifier = Modifier
            .widthIn(max = 620.dp)
            .testTag("lexiapy_streaming_card")
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                CircularProgressIndicator(
                    modifier = Modifier.size(16.dp),
                    strokeWidth = 2.dp,
                    color = extra.bronze
                )
                Text(
                    text = stringResource(R.string.lexiapy_loading_label),
                    style = MaterialTheme.typography.labelMedium,
                    color = extra.bronze
                )
            }

            if (partialText.isNotBlank()) {
                Text(
                    text = partialText,
                    style = MaterialTheme.typography.bodyLarge,
                    color = extra.text
                )
            }

            if (sources.isNotEmpty()) {
                Text(
                    text = "Fuentes: ${sources.joinToString(" · ")}",
                    style = MaterialTheme.typography.bodySmall,
                    color = extra.muted
                )
            }
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/PortalsAndCourtsScreens.kt`

```kotlin
package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.outlined.OpenInNew
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.catalog.ParaguayLegalCatalog
import com.example.ui.components.SearchPillField
import com.example.ui.components.SectionHeaderBlock
import com.example.ui.theme.JetBrainsMonoFontFamily
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.SourceSans3FontFamily
import com.example.ui.theme.lexiaColors

@Composable
fun OfficialPortalsScreen(
    onConsultPortalInChat: (String) -> Unit
) {
    val context = LocalContext.current
    val extra = MaterialTheme.lexiaColors
    var search by rememberSaveable { mutableStateOf("") }
    var selectedCategory by rememberSaveable { mutableStateOf("Todos") }

    val categories = listOf("Todos", "Legislación", "Jurisprudencia", "Gestión", "Trámites", "Institucional")

    val filtered = remember(search, selectedCategory) {
        ParaguayLegalCatalog.officialPortals.filter { portal ->
            val catOk = selectedCategory == "Todos" || portal.category == selectedCategory
            val qOk = search.isBlank() ||
                portal.title.contains(search, ignoreCase = true) ||
                portal.institution.contains(search, ignoreCase = true) ||
                portal.description.contains(search, ignoreCase = true) ||
                portal.url.contains(search, ignoreCase = true)
            catOk && qOk
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 640.dp
        val horizontalPad = if (isWide) 28.dp else 12.dp
        val verticalPad = if (isWide) 20.dp else 10.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = horizontalPad, vertical = verticalPad),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SectionHeaderBlock(
                eyebrow = "Gobernanza y fuentes",
                title = stringResource(R.string.sources_header),
                subtitle = if (isWide) {
                    "Dominios oficiales verificados de la República del Paraguay para legislación, acordadas y trámites."
                } else {
                    ""
                },
                compactTitle = !isWide
            )

            // Tarjeta de dominios permitidos (idéntica al bloque "Dominios permitidos" del HTML Control)
            Surface(
                color = extra.paper,
                shape = RoundedCornerShape(18.dp),
                border = BorderStroke(1.dp, extra.line),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Public,
                            contentDescription = null,
                            tint = extra.bronze,
                            modifier = Modifier.size(18.dp)
                        )
                        Text(
                            text = "Dominios oficiales habilitados",
                            style = MaterialTheme.typography.titleSmall,
                            color = extra.text
                        )
                    }
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("bacn.gov.py", "pj.gov.py", "csj.gov.py", "apps.csj.gov.py").forEach { domain ->
                            Surface(
                                color = extra.ivory,
                                shape = CircleShape,
                                border = BorderStroke(1.dp, extra.line)
                            ) {
                                Text(
                                    text = domain,
                                    style = TextStyle(
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 12.sp
                                    ),
                                    color = extra.text,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }
                        }
                    }
                }
            }

            SearchPillField(
                value = search,
                onValueChange = { search = it },
                placeholder = "Buscar fuente oficial (BACN, CSJ, PJ)…",
                modifier = Modifier.testTag("portals_search_input")
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                categories.forEach { cat ->
                    val selected = selectedCategory == cat
                    PortalFilterPill(
                        label = cat,
                        selected = selected,
                        icon = null,
                        onClick = { selectedCategory = cat },
                        modifier = Modifier.testTag("portal_cat_$cat")
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.weight(1f),
                contentPadding = PaddingValues(bottom = 14.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filtered, key = { it.id }) { portal ->
                    Card(
                        colors = CardDefaults.cardColors(containerColor = extra.paper),
                        border = BorderStroke(1.dp, extra.line),
                        shape = RoundedCornerShape(22.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = extra.successBg,
                                    shape = CircleShape
                                ) {
                                    Text(
                                        text = portal.category,
                                        style = TextStyle(
                                            fontFamily = SourceSans3FontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp
                                        ),
                                        color = extra.successText,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                Text(
                                    text = portal.institution,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = extra.muted,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }

                            Text(
                                text = portal.title,
                                style = TextStyle(
                                    fontFamily = LibreBaskervilleFontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 18.sp,
                                    lineHeight = 23.sp
                                ),
                                color = extra.text
                            )

                            Surface(
                                color = extra.ivory,
                                shape = CircleShape,
                                border = BorderStroke(1.dp, extra.line)
                            ) {
                                Text(
                                    text = portal.url,
                                    style = TextStyle(
                                        fontFamily = JetBrainsMonoFontFamily,
                                        fontSize = 12.sp
                                    ),
                                    color = extra.bronze,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                                )
                            }

                            Text(
                                text = portal.description,
                                style = MaterialTheme.typography.bodyMedium,
                                color = extra.muted
                            )

                            HorizontalDivider(color = extra.line, modifier = Modifier.padding(top = 2.dp))

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                TextButton(onClick = {
                                    onConsultPortalInChat(
                                        "Busca e investiga normativa o información actualizada en ${portal.url} (${portal.title}) sobre: "
                                    )
                                }) {
                                    Icon(Icons.Outlined.Forum, contentDescription = null, modifier = Modifier.size(16.dp), tint = extra.text)
                                    Spacer(modifier = Modifier.width(5.dp))
                                    Text("Investigar en Chat", color = extra.text, fontWeight = FontWeight.SemiBold)
                                }
                                Spacer(modifier = Modifier.width(6.dp))
                                Button(
                                    onClick = {
                                        runCatching {
                                            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(portal.url))
                                            context.startActivity(intent)
                                        }
                                    },
                                    shape = CircleShape,
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = extra.bronze,
                                        contentColor = extra.onBronze
                                    ),
                                    modifier = Modifier.testTag("open_portal_${portal.id}")
                                ) {
                                    Icon(Icons.AutoMirrored.Outlined.OpenInNew, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text("Abrir portal", style = MaterialTheme.typography.labelLarge)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PortalFilterPill(
    label: String,
    selected: Boolean,
    icon: ImageVector?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val extra = MaterialTheme.lexiaColors
    Surface(
        color = if (selected) extra.chipActiveBg else extra.paper,
        shape = CircleShape,
        border = if (selected) null else BorderStroke(1.dp, extra.line),
        modifier = modifier
            .heightIn(min = 36.dp)
            .clip(CircleShape)
            .clickable(role = Role.RadioButton, onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (selected) extra.chipActiveText else extra.bronze,
                    modifier = Modifier.size(15.dp)
                )
            }
            Text(
                text = label,
                style = TextStyle(
                    fontFamily = SourceSans3FontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                ),
                color = if (selected) extra.chipActiveText else extra.text,
                maxLines = 1
            )
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/StructuredChatPanel.kt`

```kotlin
package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Article
import androidx.compose.material.icons.outlined.Balance
import androidx.compose.material.icons.outlined.BookmarkAdd
import androidx.compose.material.icons.outlined.Refresh
import androidx.compose.material.icons.outlined.StopCircle
import androidx.compose.material.icons.outlined.VolumeUp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.ui.ChatUiState
import com.example.ui.StructuredLegalAnswer
import com.example.ui.TtsPlaybackState
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.SourceSans3FontFamily
import com.example.ui.theme.lexiaColors

@Composable
fun StructuredChatPanel(
    uiState: ChatUiState,
    ttsState: TtsPlaybackState,
    onPickStarter: (String) -> Unit,
    onRetry: () -> Unit,
    onToggleTts: (String, String) -> Unit,
    onSaveCitation: (title: String, sourceName: String, excerpt: String) -> Unit,
    modifier: Modifier = Modifier
) {
    val extra = MaterialTheme.lexiaColors
    val listState = rememberLazyListState()
    val messages = when (uiState) {
        is ChatUiState.Idle -> emptyList()
        is ChatUiState.Loading -> uiState.pendingMessages
        is ChatUiState.Success -> uiState.messages
        is ChatUiState.Error -> uiState.previousMessages
    }

    LaunchedEffect(messages.size, uiState) {
        val total = messages.size + if (uiState is ChatUiState.Loading || uiState is ChatUiState.Error) 1 else 0
        if (total > 0) {
            listState.animateScrollToItem(total - 1)
        }
    }

    Box(modifier = modifier.fillMaxSize()) {
        if (uiState is ChatUiState.Idle && messages.isEmpty()) {
            StructuredEmptyState(onPickStarter = onPickStarter)
        } else {
            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(messages, key = { it.id }) { msg ->
                    if (msg.isFromUser) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.End
                        ) {
                            Surface(
                                color = extra.userBubbleBg,
                                shape = RoundedCornerShape(20.dp, 20.dp, 6.dp, 20.dp),
                                modifier = Modifier.widthIn(max = 520.dp)
                            ) {
                                Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp)) {
                                    Text(
                                        text = "VOS",
                                        style = TextStyle(
                                            fontFamily = SourceSans3FontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 10.sp,
                                            letterSpacing = 1.4.sp
                                        ),
                                        color = extra.userBubbleText.copy(alpha = 0.72f)
                                    )
                                    Text(
                                        text = msg.rawText,
                                        style = MaterialTheme.typography.bodyLarge,
                                        color = extra.userBubbleText,
                                        modifier = Modifier.padding(top = 4.dp)
                                    )
                                }
                            }
                        }
                    } else {
                        val answer = msg.structuredAnswer
                        if (answer != null) {
                            StructuredLegalResponseCard(
                                messageId = msg.id,
                                answer = answer,
                                rawText = msg.rawText,
                                ttsState = ttsState,
                                onToggleTts = { onToggleTts(msg.id, msg.rawText) },
                                onSaveCitation = {
                                    onSaveCitation(
                                        answer.titulo,
                                        answer.fuentesOficiales.firstOrNull() ?: "Dictamen LexIAPY",
                                        msg.rawText
                                    )
                                }
                            )
                        }
                    }
                }

                if (uiState is ChatUiState.Loading) {
                    item(key = "structured_loading") {
                        Surface(
                            color = extra.assistantBubbleBg,
                            border = BorderStroke(1.dp, extra.bronze.copy(alpha = 0.5f)),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("structured_loading_card")
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(12.dp)
                            ) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(20.dp),
                                    strokeWidth = 2.5.dp,
                                    color = extra.bronze
                                )
                                Column {
                                    Text(
                                        text = "Estructurando dictamen jurídico…",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = extra.text
                                    )
                                    Text(
                                        text = "Organizando normativa aplicable, análisis doctrinal y fuentes oficiales.",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = extra.muted
                                    )
                                }
                            }
                        }
                    }
                }

                if (uiState is ChatUiState.Error) {
                    item(key = "structured_error") {
                        Surface(
                            color = extra.errorBg,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, extra.errorText.copy(alpha = 0.35f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("structured_error_card")
                        ) {
                            Row(
                                modifier = Modifier.padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    text = uiState.message,
                                    color = extra.errorText,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.weight(1f)
                                )
                                TextButton(
                                    onClick = onRetry,
                                    modifier = Modifier.testTag("structured_retry_button")
                                ) {
                                    Icon(Icons.Outlined.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text("Reintentar")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun StructuredEmptyState(onPickStarter: (String) -> Unit) {
    val extra = MaterialTheme.lexiaColors
    val starters = listOf(
        "Estructura los requisitos y plazos de la acción de inconstitucionalidad en Paraguay (Art. 132 CN y Art. 550 CPC).",
        "Resume las causales de nulidad del acto jurídico en el Código Civil Paraguayo.",
        "Explica los pasos de la etapa preparatoria en el Código Procesal Penal (Ley 1286/98)."
    )
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(12.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        item {
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Article,
                        contentDescription = null,
                        tint = extra.bronze
                    )
                    Column {
                        Text(
                            text = "Dictamen Jurídico Estructurado",
                            style = TextStyle(
                                fontFamily = LibreBaskervilleFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 19.sp
                            ),
                            color = extra.text
                        )
                        Text(
                            text = "RESUMEN EJECUTIVO · NORMATIVA · ANÁLISIS · FUENTES",
                            style = TextStyle(
                                fontFamily = SourceSans3FontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 10.sp,
                                letterSpacing = 1.4.sp
                            ),
                            color = extra.bronze
                        )
                    }
                }
                Text(
                    text = "Cada respuesta se organiza automáticamente en secciones jurídicas verificables.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = extra.muted
                )
            }
        }

        items(starters.size) { idx ->
            val prompt = starters[idx]
            Surface(
                color = extra.ivory,
                shape = RoundedCornerShape(16.dp),
                border = BorderStroke(1.dp, extra.line),
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(16.dp))
                    .clickable { onPickStarter(prompt) }
                    .testTag("structured_starter_$idx")
            ) {
                Text(
                    text = prompt,
                    style = MaterialTheme.typography.bodyMedium,
                    color = extra.text,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                )
            }
        }
    }
}

@Composable
private fun StructuredLegalResponseCard(
    messageId: String,
    answer: StructuredLegalAnswer,
    rawText: String,
    ttsState: TtsPlaybackState,
    onToggleTts: () -> Unit,
    onSaveCitation: () -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    val isThisAudioActive = ttsState.activeMessageId == messageId && (ttsState.isPlaying || ttsState.isLoading)

    Surface(
        color = extra.assistantBubbleBg,
        border = BorderStroke(1.dp, extra.line),
        shape = RoundedCornerShape(20.dp),
        modifier = Modifier
            .fillMaxWidth()
            .testTag("structured_answer_card_$messageId")
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(extra.bronze)
            )
            Column(
                modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Icon(
                        imageVector = Icons.Outlined.Balance,
                        contentDescription = null,
                        tint = extra.bronze,
                        modifier = Modifier.size(18.dp)
                    )
                    Text(
                        text = answer.titulo,
                        style = TextStyle(
                            fontFamily = LibreBaskervilleFontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 18.sp
                        ),
                        color = extra.text
                    )
                }

                Surface(
                    color = extra.paper,
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, extra.line),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(
                            text = "RESUMEN EJECUTIVO",
                            style = TextStyle(
                                fontFamily = SourceSans3FontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                letterSpacing = 1.4.sp
                            ),
                            color = extra.bronze
                        )
                        Text(
                            text = answer.resumenEjecutivo,
                            style = MaterialTheme.typography.bodyMedium,
                            color = extra.text,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }
                }

                if (answer.normativaAplicable.isNotEmpty()) {
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        Text(
                            text = "NORMATIVA APLICABLE",
                            style = TextStyle(
                                fontFamily = SourceSans3FontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 11.sp,
                                letterSpacing = 1.4.sp
                            ),
                            color = extra.bronze
                        )
                        answer.normativaAplicable.forEach { norma ->
                            Surface(
                                color = extra.paper,
                                shape = RoundedCornerShape(12.dp),
                                border = BorderStroke(1.dp, extra.line),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = "• $norma",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = extra.text,
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                                )
                            }
                        }
                    }
                }

                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "ANÁLISIS JURÍDICO",
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            letterSpacing = 1.4.sp
                        ),
                        color = extra.bronze
                    )
                    Text(
                        text = answer.analisisJuridico,
                        style = MaterialTheme.typography.bodyLarge,
                        color = extra.text
                    )
                }

                if (answer.fuentesOficiales.isNotEmpty()) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        answer.fuentesOficiales.forEach { fuente ->
                            Surface(
                                color = extra.successBg,
                                shape = CircleShape
                            ) {
                                Text(
                                    text = fuente,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = extra.successText,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
                                )
                            }
                        }
                    }
                }

                if (answer.advertenciaAcademica.isNotBlank()) {
                    HorizontalDivider(color = extra.line)
                    Text(
                        text = answer.advertenciaAcademica,
                        style = MaterialTheme.typography.bodySmall,
                        color = extra.muted
                    )
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    TextButton(onClick = onToggleTts) {
                        if (ttsState.activeMessageId == messageId && ttsState.isLoading) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = extra.bronze)
                        } else {
                            Icon(
                                imageVector = if (isThisAudioActive) Icons.Outlined.StopCircle else Icons.Outlined.VolumeUp,
                                contentDescription = null,
                                modifier = Modifier.size(18.dp),
                                tint = extra.bronze
                            )
                        }
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (isThisAudioActive) {
                                stringResource(R.string.chat_stop_tts)
                            } else {
                                stringResource(R.string.chat_listen_tts)
                            },
                            color = extra.text
                        )
                    }

                    TextButton(onClick = onSaveCitation) {
                        Icon(
                            imageVector = Icons.Outlined.BookmarkAdd,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                            tint = extra.bronze
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(stringResource(R.string.chat_save_citation), color = extra.text)
                    }
                }
            }
        }
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/screens/VectorSearchScreen.kt`

```kotlin
package com.example.ui.screens

import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.BookmarkAdded
import androidx.compose.material.icons.outlined.BookmarkRemove
import androidx.compose.material.icons.outlined.DeleteOutline
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Forum
import androidx.compose.material.icons.outlined.NoteAdd
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material.icons.outlined.UploadFile
import androidx.compose.material.icons.outlined.VerifiedUser
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.catalog.ParaguayLegalCatalog
import com.example.data.local.VectorSearchMatch
import com.example.data.remote.CustomDocumentRecord
import com.example.data.remote.SavedCitationRecord
import com.example.ui.UiState
import com.example.ui.VectorSearchUiState
import com.example.ui.components.SearchPillField
import com.example.ui.components.SectionHeaderBlock
import com.example.ui.theme.LibreBaskervilleFontFamily
import com.example.ui.theme.SourceSans3FontFamily
import com.example.ui.theme.lexiaColors
import java.io.BufferedReader
import java.io.InputStreamReader
import kotlin.math.roundToInt

@Composable
fun VectorSearchScreen(
    searchState: VectorSearchUiState,
    savedCitationsState: UiState<List<SavedCitationRecord>>,
    customDocumentsState: UiState<List<CustomDocumentRecord>>,
    onSearch: (query: String, fuero: String, onlyCustom: Boolean, aiExpansion: Boolean) -> Unit,
    onImportDocument: (title: String, fuero: String, text: String, sourceType: String) -> Unit,
    onAskInChat: (String) -> Unit,
    onSaveCitation: (title: String, fuero: String, sourceName: String, sourceUrl: String, excerpt: String) -> Unit,
    onDeleteCitation: (String) -> Unit,
    onFeedback: (String) -> Unit,
    onSearchWithFilters: ((query: String, fuero: String, onlyCustom: Boolean, aiExpansion: Boolean, vigencia: String, sourceCategory: String) -> Unit)? = null,
    onDeleteCustomDocument: (documentId: String, title: String) -> Unit = { _, _ -> }
) {
    val extra = MaterialTheme.lexiaColors
    var selectedSubTab by rememberSaveable { mutableIntStateOf(0) }
    var searchInput by rememberSaveable { mutableStateOf(searchState.query) }
    var showPasteDialog by remember { mutableStateOf(false) }

    val context = LocalContext.current
    val documentPicker = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri: Uri? ->
        if (uri != null) {
            try {
                val text = context.contentResolver.openInputStream(uri)?.use { stream ->
                    BufferedReader(InputStreamReader(stream)).readText()
                }.orEmpty()
                if (text.isBlank()) {
                    onFeedback("El archivo seleccionado no contiene texto legible.")
                } else {
                    val fileName = uri.lastPathSegment?.substringAfterLast('/') ?: "Documento adjunto"
                    val fuero = if (searchState.fueroFilter == "Todos") "General" else searchState.fueroFilter
                    onImportDocument(fileName, fuero, text, "IMPORTADO")
                }
            } catch (e: Exception) {
                onFeedback("No se pudo leer el archivo: ${e.localizedMessage ?: "error de lectura"}")
            }
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isWide = maxWidth >= 640.dp
        val horizontalPad = if (isWide) 28.dp else 12.dp
        val verticalPad = if (isWide) 20.dp else 10.dp

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = horizontalPad, vertical = verticalPad),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            SectionHeaderBlock(
                eyebrow = "Índice de trabajo",
                title = if (selectedSubTab == 0) "Índice de trabajo" else "Citas guardadas",
                subtitle = if (isWide) {
                    "Corpus normativo paraguayo controlado y sincronizado con tus propios documentos."
                } else {
                    ""
                },
                compactTitle = !isWide
            )

            // Subtabs estilo pill del HTML
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IndexSubTabPill(
                    label = "Índice Vectorial",
                    selected = selectedSubTab == 0,
                    onClick = { selectedSubTab = 0 },
                    modifier = Modifier.testTag("subtab_vector_index")
                )
                IndexSubTabPill(
                    label = "Citas Guardadas",
                    selected = selectedSubTab == 1,
                    onClick = { selectedSubTab = 1 },
                    modifier = Modifier.testTag("subtab_saved_citations")
                )
            }

            if (selectedSubTab == 0) {
                val customDocsCount = (customDocumentsState as? UiState.Success)?.data?.size ?: 0

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    SearchPillField(
                        value = searchInput,
                        onValueChange = {
                            searchInput = it
                            onSearch(
                                it,
                                searchState.fueroFilter,
                                searchState.onlyCustom,
                                searchState.aiExpansionEnabled
                            )
                        },
                        placeholder = stringResource(R.string.vector_search_hint),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("vector_search_input")
                    )

                    if (isWide) {
                        Text(
                            text = "${searchState.matches.size} fragmentos · $customDocsCount propios",
                            style = MaterialTheme.typography.bodySmall,
                            color = extra.muted
                        )
                    }
                }

                // Tira horizontal de filtros estilo pill del HTML
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .horizontalScroll(rememberScrollState()),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IndexFilterPill(
                        label = "Expansión IA",
                        selected = searchState.aiExpansionEnabled,
                        icon = Icons.Outlined.AutoAwesome,
                        onClick = {
                            onSearch(
                                searchInput,
                                searchState.fueroFilter,
                                searchState.onlyCustom,
                                !searchState.aiExpansionEnabled
                            )
                        },
                        modifier = Modifier.testTag("vector_ai_expansion_chip")
                    )

                    IndexFilterPill(
                        label = "Mis documentos",
                        selected = searchState.onlyCustom,
                        icon = null,
                        onClick = {
                            onSearch(
                                searchInput,
                                searchState.fueroFilter,
                                !searchState.onlyCustom,
                                searchState.aiExpansionEnabled
                            )
                        },
                        modifier = Modifier.testTag("vector_only_custom_chip")
                    )

                    ParaguayLegalCatalog.fueros.forEach { fuero ->
                        IndexFilterPill(
                            label = fuero,
                            selected = searchState.fueroFilter == fuero,
                            icon = null,
                            onClick = {
                                onSearch(
                                    searchInput,
                                    fuero,
                                    searchState.onlyCustom,
                                    searchState.aiExpansionEnabled
                                )
                            }
                        )
                    }
                }

                // Tira adicional de Control de Vigencia y Fuentes Oficiales
                if (onSearchWithFilters != null) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .horizontalScroll(rememberScrollState()),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ParaguayLegalCatalog.sourceCategories.forEach { srcCat ->
                            IndexFilterPill(
                                label = if (srcCat == "Todas") "Fuente: Todas" else srcCat,
                                selected = searchState.sourceCategoryFilter == srcCat,
                                icon = null,
                                onClick = {
                                    onSearchWithFilters.invoke(
                                        searchInput,
                                        searchState.fueroFilter,
                                        searchState.onlyCustom,
                                        searchState.aiExpansionEnabled,
                                        searchState.vigenciaFilter,
                                        srcCat
                                    )
                                }
                            )
                        }
                        listOf("Todas", "VIGENTE", "MODIFICADA", "REGLAMENTADA").forEach { vig ->
                            IndexFilterPill(
                                label = if (vig == "Todas") "Vigencia: Todas" else vig,
                                selected = searchState.vigenciaFilter == vig,
                                icon = null,
                                onClick = {
                                    onSearchWithFilters.invoke(
                                        searchInput,
                                        searchState.fueroFilter,
                                        searchState.onlyCustom,
                                        searchState.aiExpansionEnabled,
                                        vig,
                                        searchState.sourceCategoryFilter
                                    )
                                },
                                modifier = Modifier.testTag("vector_vigencia_filter_$vig")
                            )
                        }
                    }
                }

                // Botones de carga documental fieles al estilo pill del HTML
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = {
                            documentPicker.launch(arrayOf("text/plain", "text/markdown", "text/csv", "application/json"))
                        },
                        shape = CircleShape,
                        border = BorderStroke(1.dp, extra.line),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = extra.paper,
                            contentColor = extra.text
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 44.dp)
                            .testTag("import_document_button")
                    ) {
                        Icon(Icons.Outlined.UploadFile, contentDescription = null, modifier = Modifier.size(18.dp), tint = extra.bronze)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.vector_import_doc),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }

                    Button(
                        onClick = { showPasteDialog = true },
                        shape = CircleShape,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = extra.bronze,
                            contentColor = extra.onBronze
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .heightIn(min = 44.dp)
                            .testTag("paste_document_button")
                    ) {
                        Icon(Icons.Outlined.NoteAdd, contentDescription = null, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.vector_paste_doc),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }

                if (searchState.isSearching) {
                    LinearProgressIndicator(
                        color = extra.bronze,
                        trackColor = extra.line,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                if (searchState.expandedTerms.isNotBlank()) {
                    Text(
                        text = "Sinónimos jurídicos: ${searchState.expandedTerms}",
                        style = MaterialTheme.typography.labelMedium,
                        color = extra.bronze
                    )
                }

                if (!isWide) {
                    Text(
                        text = "${searchState.matches.size} fragmentos · $customDocsCount documentos propios sincronizados",
                        style = MaterialTheme.typography.bodySmall,
                        color = extra.muted
                    )
                }

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    contentPadding = PaddingValues(bottom = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (searchState.matches.isEmpty()) {
                        item {
                            Surface(
                                color = extra.paper,
                                shape = RoundedCornerShape(20.dp),
                                border = BorderStroke(1.dp, extra.line),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(24.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally,
                                    verticalArrangement = Arrangement.spacedBy(8.dp)
                                ) {
                                    Icon(
                                        imageVector = Icons.Outlined.Description,
                                        contentDescription = null,
                                        tint = extra.bronze,
                                        modifier = Modifier.size(28.dp)
                                    )
                                    Text(
                                        text = "Sin coincidencias",
                                        style = TextStyle(
                                            fontFamily = LibreBaskervilleFontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 20.sp
                                        ),
                                        color = extra.text
                                    )
                                    Text(
                                        text = "Probá otro término jurídico, limpiá los filtros o importá tu propio documento.",
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = extra.muted
                                    )
                                }
                            }
                        }
                    } else {
                        itemsIndexed(searchState.matches, key = { _, m -> m.chunk.id }) { index, match ->
                            VectorMatchCard(
                                match = match,
                                isFeatured = index == 0,
                                onAskInChat = {
                                    onAskInChat(
                                        "Analiza jurídicamente el siguiente precepto (${match.chunk.documentTitle} - ${match.chunk.articleRef}): ${match.chunk.content}"
                                    )
                                },
                                onSaveCitation = {
                                    onSaveCitation(
                                        "${match.chunk.documentTitle} · ${match.chunk.articleRef}",
                                        match.chunk.fuero,
                                        match.chunk.sourceName,
                                        match.chunk.sourceUrl,
                                        match.chunk.content
                                    )
                                },
                                onDeleteCustom = if (match.chunk.customDoc) {
                                    { onDeleteCustomDocument(match.chunk.documentId, match.chunk.documentTitle) }
                                } else {
                                    null
                                }
                            )
                        }
                    }

                    // 3 tarjetas informativas idénticas al grid inferior de Índice en el HTML
                    item {
                        IndexFeatureTriad(isWide = isWide)
                    }
                }
            } else {
                SavedCitationsTab(
                    savedCitationsState = savedCitationsState,
                    onAskInChat = onAskInChat,
                    onDeleteCitation = onDeleteCitation,
                    modifier = Modifier
                        .weight(1f)
                        .fillMaxWidth()
                )
            }
        }
    }

    if (showPasteDialog) {
        PasteLegalDocumentDialog(
            onDismiss = { showPasteDialog = false },
            onConfirm = { title, fuero, text ->
                showPasteDialog = false
                onImportDocument(title, fuero, text, "ESTRUCTURA")
            }
        )
    }
}

@Composable
private fun IndexSubTabPill(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val extra = MaterialTheme.lexiaColors
    Surface(
        color = if (selected) extra.chipActiveBg else extra.paper,
        shape = CircleShape,
        border = if (selected) null else BorderStroke(1.dp, extra.line),
        modifier = modifier
            .heightIn(min = 38.dp)
            .clip(CircleShape)
            .clickable(role = Role.Tab, onClick = onClick)
    ) {
        Box(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = TextStyle(
                    fontFamily = SourceSans3FontFamily,
                    fontWeight = FontWeight.Bold,
                    fontSize = 13.sp
                ),
                color = if (selected) extra.chipActiveText else extra.text
            )
        }
    }
}

@Composable
private fun IndexFilterPill(
    label: String,
    selected: Boolean,
    icon: ImageVector?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val extra = MaterialTheme.lexiaColors
    Surface(
        color = if (selected) extra.chipActiveBg else extra.paper,
        shape = CircleShape,
        border = if (selected) null else BorderStroke(1.dp, extra.line),
        modifier = modifier
            .heightIn(min = 36.dp)
            .clip(CircleShape)
            .clickable(role = Role.Checkbox, onClick = onClick)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 7.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            if (icon != null) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = if (selected) extra.chipActiveText else extra.bronze,
                    modifier = Modifier.size(15.dp)
                )
            }
            Text(
                text = label,
                style = TextStyle(
                    fontFamily = SourceSans3FontFamily,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 13.sp
                ),
                color = if (selected) extra.chipActiveText else extra.text,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun VectorMatchCard(
    match: VectorSearchMatch,
    isFeatured: Boolean,
    onAskInChat: () -> Unit,
    onSaveCitation: () -> Unit,
    onDeleteCustom: (() -> Unit)? = null
) {
    val extra = MaterialTheme.lexiaColors
    val chunk = match.chunk
    val pct = (match.score * 100).roundToInt().coerceIn(1, 100)
    val (vigBg, vigText) = when (chunk.vigenciaStatus) {
        "VIGENTE" -> extra.successBg to extra.successText
        "MODIFICADA", "REGLAMENTADA" -> extra.warningBg to extra.warningText
        else -> extra.errorBg to extra.errorText
    }

    Card(
        colors = CardDefaults.cardColors(containerColor = extra.paper),
        border = BorderStroke(1.dp, extra.line),
        shape = RoundedCornerShape(22.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = if (isFeatured) 2.dp else 0.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column {
            if (isFeatured) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .background(extra.bronze)
                )
            }

            Column(
                modifier = Modifier.padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = buildString {
                            append(chunk.fuero.uppercase())
                            if (chunk.normNumber.isNotBlank()) append(" · ${chunk.normNumber}")
                        },
                        style = TextStyle(
                            fontFamily = SourceSans3FontFamily,
                            fontWeight = FontWeight.Bold,
                            fontSize = 11.sp,
                            letterSpacing = 1.2.sp
                        ),
                        color = extra.bronze,
                        modifier = Modifier.weight(1f)
                    )

                    Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                        Surface(color = vigBg, shape = CircleShape) {
                            Text(
                                text = chunk.vigenciaStatus,
                                style = TextStyle(
                                    fontFamily = SourceSans3FontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 10.sp
                                ),
                                color = vigText,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Surface(
                            color = extra.successBg,
                            shape = CircleShape
                        ) {
                            Text(
                                text = if (chunk.customDoc) "Propio · $pct%" else "Rel. $pct%",
                                style = TextStyle(
                                    fontFamily = SourceSans3FontFamily,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 11.sp
                                ),
                                color = extra.successText,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }
                }

                Text(
                    text = chunk.documentTitle,
                    style = TextStyle(
                        fontFamily = LibreBaskervilleFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = if (isFeatured) 21.sp else 18.sp,
                        lineHeight = 25.sp
                    ),
                    color = extra.text
                )
                Text(
                    text = "${chunk.articleRef} · ${chunk.sourceName}",
                    style = MaterialTheme.typography.titleSmall,
                    color = extra.muted
                )
                if (chunk.relatedNorms.isNotBlank()) {
                    Text(
                        text = "Concordancias / Reformas: ${chunk.relatedNorms}",
                        style = MaterialTheme.typography.labelMedium,
                        color = extra.bronze
                    )
                }
                Text(
                    text = chunk.content,
                    style = MaterialTheme.typography.bodyMedium,
                    color = extra.muted
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    if (onDeleteCustom != null) {
                        TextButton(onClick = onDeleteCustom) {
                            Icon(Icons.Outlined.DeleteOutline, contentDescription = "Eliminar documento", modifier = Modifier.size(16.dp), tint = extra.errorText)
                            Spacer(modifier = Modifier.width(4.dp))
                            Text("Eliminar", color = extra.errorText)
                        }
                    }
                    TextButton(onClick = onSaveCitation) {
                        Icon(Icons.Outlined.BookmarkAdded, contentDescription = null, modifier = Modifier.size(16.dp), tint = extra.bronze)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Guardar", color = extra.text)
                    }
                    TextButton(onClick = onAskInChat) {
                        Icon(Icons.Outlined.Forum, contentDescription = null, modifier = Modifier.size(16.dp), tint = extra.bronze)
                        Spacer(modifier = Modifier.width(4.dp))
                        Text("Consultar en Chat", color = extra.bronze, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

@Composable
private fun IndexFeatureTriad(isWide: Boolean) {
    val items = listOf(
        Triple(Icons.Outlined.Description, "Cita verificable", "Cada respuesta indica de qué fragmento proviene."),
        Triple(Icons.Outlined.VerifiedUser, "Corpus controlado", "Semilla oficial complementada con tus documentos."),
        Triple(Icons.Outlined.Public, "Fuentes oficiales", "Vinculado con BACN, PJ y CSJ del Paraguay.")
    )

    if (isWide) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items.forEach { (icon, title, desc) ->
                IndexTriadCard(
                    icon = icon,
                    title = title,
                    description = desc,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    } else {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 4.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items.forEach { (icon, title, desc) ->
                IndexTriadCard(
                    icon = icon,
                    title = title,
                    description = desc,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
private fun IndexTriadCard(
    icon: ImageVector,
    title: String,
    description: String,
    modifier: Modifier = Modifier
) {
    val extra = MaterialTheme.lexiaColors
    Surface(
        color = extra.paper,
        shape = RoundedCornerShape(18.dp),
        border = BorderStroke(1.dp, extra.line),
        modifier = modifier
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = extra.bronze,
                modifier = Modifier.size(20.dp)
            )
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = extra.text
            )
            Text(
                text = description,
                style = MaterialTheme.typography.bodySmall,
                color = extra.muted
            )
        }
    }
}

@Composable
private fun SavedCitationsTab(
    savedCitationsState: UiState<List<SavedCitationRecord>>,
    onAskInChat: (String) -> Unit,
    onDeleteCitation: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val extra = MaterialTheme.lexiaColors
    Box(modifier = modifier) {
    when (savedCitationsState) {
        is UiState.Loading -> {
            LinearProgressIndicator(
                color = extra.bronze,
                trackColor = extra.line,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            )
        }
        is UiState.Error -> {
            Surface(
                color = extra.errorBg,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    text = savedCitationsState.message,
                    color = extra.errorText,
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
        is UiState.Success -> {
            val items = savedCitationsState.data
            if (items.isEmpty()) {
                Surface(
                    color = extra.paper,
                    shape = RoundedCornerShape(20.dp),
                    border = BorderStroke(1.dp, extra.line),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(24.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.BookmarkAdded,
                            contentDescription = null,
                            tint = extra.bronze,
                            modifier = Modifier.size(28.dp)
                        )
                        Text(
                            text = "Aún no guardaste citas normativas.",
                            style = TextStyle(
                                fontFamily = LibreBaskervilleFontFamily,
                                fontWeight = FontWeight.Bold,
                                fontSize = 18.sp
                            ),
                            color = extra.text
                        )
                        Text(
                            text = "Guarda artículos desde el buscador vectorial o respuestas del chat para sincronizarlos en tu cuenta.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = extra.muted
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(items, key = { it.id }) { cit ->
                        Card(
                            colors = CardDefaults.cardColors(containerColor = extra.paper),
                            border = BorderStroke(1.dp, extra.line),
                            shape = RoundedCornerShape(20.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(16.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = "${cit.fuero} · ${cit.sourceName}".uppercase(),
                                        style = TextStyle(
                                            fontFamily = SourceSans3FontFamily,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 11.sp,
                                            letterSpacing = 1.2.sp
                                        ),
                                        color = extra.bronze,
                                        modifier = Modifier.weight(1f)
                                    )
                                    TextButton(onClick = { onDeleteCitation(cit.id) }) {
                                        Icon(
                                            Icons.Outlined.BookmarkRemove,
                                            contentDescription = "Eliminar cita",
                                            modifier = Modifier.size(18.dp),
                                            tint = extra.errorText
                                        )
                                    }
                                }
                                Text(
                                    text = cit.title,
                                    style = TextStyle(
                                        fontFamily = LibreBaskervilleFontFamily,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 17.sp
                                    ),
                                    color = extra.text
                                )
                                Text(
                                    text = cit.excerpt,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = extra.muted,
                                    maxLines = 5,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    TextButton(onClick = {
                                        onAskInChat("Profundiza el alcance académico de: ${cit.title}\n\n${cit.excerpt.take(600)}")
                                    }) {
                                        Icon(Icons.Outlined.Forum, contentDescription = null, modifier = Modifier.size(16.dp), tint = extra.bronze)
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text("Analizar en Chat", color = extra.bronze, fontWeight = FontWeight.Bold)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
    }
}

@Composable
private fun PasteLegalDocumentDialog(
    onDismiss: () -> Unit,
    onConfirm: (title: String, fuero: String, text: String) -> Unit
) {
    val extra = MaterialTheme.lexiaColors
    var title by remember { mutableStateOf("") }
    var fuero by remember { mutableStateOf("Constitucional") }
    var bodyText by remember { mutableStateOf("") }
    var fueroExpanded by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = extra.paper,
        titleContentColor = extra.text,
        textContentColor = extra.text,
        title = {
            Text(
                text = "Indexar documento o estructura",
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = title,
                    onValueChange = { title = it },
                    label = { Text("Título del cuerpo legal o estructura") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text("Fuero:", style = MaterialTheme.typography.labelLarge)
                    OutlinedButton(onClick = { fueroExpanded = true }) {
                        Text(fuero)
                    }
                    DropdownMenu(
                        expanded = fueroExpanded,
                        onDismissRequest = { fueroExpanded = false }
                    ) {
                        ParaguayLegalCatalog.fueros.filter { it != "Todos" }.forEach { f ->
                            DropdownMenuItem(
                                text = { Text(f) },
                                onClick = {
                                    fuero = f
                                    fueroExpanded = false
                                }
                            )
                        }
                    }
                }
                OutlinedTextField(
                    value = bodyText,
                    onValueChange = { bodyText = it },
                    label = { Text("Contenido (se fragmentará por artículos/secciones)") },
                    minLines = 5,
                    maxLines = 8,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(title, fuero, bodyText) },
                enabled = bodyText.isNotBlank(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = extra.bronze,
                    contentColor = extra.onBronze
                )
            ) {
                Text("Indexar ahora")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancelar", color = extra.muted)
            }
        }
    )
}
```

## Archivo: `app/src/main/java/com/example/ui/theme/Color.kt`

```kotlin
package com.example.ui.theme

import androidx.compose.ui.graphics.Color

// Paleta Editorial Jurídica LexIAPY (Fiel al modelo visual HTML en Modo Claro y Modo Oscuro)

// ---------------------------------------------------------------------------
// MODO CLARO (:root)
// ---------------------------------------------------------------------------
val NavyLight = Color(0xFF081A38)
val Navy2Light = Color(0xFF0D254E)
val IvoryLight = Color(0xFFF7F4EE)
val PaperLight = Color(0xFFFFFDF8)
val BronzeLight = Color(0xFF8C6429)
val Bronze2Light = Color(0xFFA67C3A)
val BronzeHoverLight = Color(0xFF6D4E1E)
val BronzeSoft = Color(0xFFE5C98F)
val OnBronzeLight = Color(0xFFFFFFFF)
val SteelLight = Color(0xFF6E9BCF)
val LineLight = Color(0xFFD6CEC0)
val TextLight = Color(0xFF12243F)
val MutedLight = Color(0xFF5C6B80)
val PlaceholderLight = Color(0xFF8195AD)

val SidebarBgLight = Color(0xFF081A38)
val SidebarTextLight = Color(0xFFCBD8EA)
val SidebarMutedLight = Color(0xFFA9C0DD)
val SidebarDimLight = Color(0xFFC8D5E7)
val SidebarSubtleLight = Color(0xFF8195AD)
val SidebarCardBgLight = Color(0x0FFFFFFF)       // rgba(255,255,255,0.06)
val SidebarCardBorderLight = Color(0x26FFFFFF)   // rgba(255,255,255,0.15)
val SidebarToggleBorderLight = Color(0x38FFFFFF) // rgba(255,255,255,0.22)
val SidebarToggleBgLight = Color(0x12FFFFFF)     // rgba(255,255,255,0.07)
val SidebarToggleTextLight = Color(0xFFEEF2F7)

val ChipActiveBgLight = Color(0xFF081A38)
val ChipActiveTextLight = Color(0xFFFFFFFF)
val UserBubbleBgLight = Color(0xFF081A38)
val UserBubbleTextLight = Color(0xFFFFFFFF)
val AssistantBubbleBgLight = Color(0xFFF7F4EE)
val InputBgLight = Color(0xFFF7F4EE)

val SuccessBgLight = Color(0xFFEEF3EA)
val SuccessTextLight = Color(0xFF41653A)
val SuccessStrongLight = Color(0xFF2F5B2B)
val ErrorBgLight = Color(0xFFFDF0EC)
val ErrorTextLight = Color(0xFF8A3324)
val WarningBgLight = Color(0xFFFFF4D6)
val WarningTextLight = Color(0xFF7A5710)

val MethodBgLight = Color(0xFF081A38)
val MethodTextLight = Color(0xFFFFFFFF)
val MethodMutedLight = Color(0xFFC8D5E7)
val MethodBorderLight = Color(0x26FFFFFF)

val BackdropOverlayLight = Color(0xD1F7F4EE) // rgba(247,244,238,0.82)

// ---------------------------------------------------------------------------
// MODO OSCURO ([data-theme="dark"])
// ---------------------------------------------------------------------------
val NavyDark = Color(0xFF071428)
val Navy2Dark = Color(0xFF0D1F3D)
val IvoryDark = Color(0xFF050F24)
val PaperDark = Color(0xFF0D1F3D)
val CardDark = Color(0xFF12294A)
val BronzeDark = Color(0xFFC9A45C)
val Bronze2Dark = Color(0xFFD9BC7F)
val OnBronzeDark = Color(0xFF071428)
val SteelDark = Color(0xFF7AA7D6)
val LineDark = Color(0xFF24395C)
val TextDark = Color(0xFFE8EEF7)
val MutedDark = Color(0xFFA8B8CF)
val PlaceholderDark = Color(0xFF8FA1BA)

val SidebarBgDark = Color(0xFF071428)
val SidebarTextDark = Color(0xFFCBD8EA)
val SidebarMutedDark = Color(0xFFA8B8CF)
val SidebarDimDark = Color(0xFFD6E2F0)
val SidebarSubtleDark = Color(0xFF8FA1BA)
val SidebarCardBgDark = Color(0x0FFFFFFF)        // rgba(255,255,255,0.06)
val SidebarCardBorderDark = Color(0x24FFFFFF)    // rgba(255,255,255,0.14)
val SidebarToggleBorderDark = Color(0xFF24395C)
val SidebarToggleBgDark = Color(0xFF12294A)
val SidebarToggleTextDark = Color(0xFFE8EEF7)

val ChipActiveBgDark = Color(0xFFC9A45C)
val ChipActiveTextDark = Color(0xFF071428)
val UserBubbleBgDark = Color(0xFFC9A45C)
val UserBubbleTextDark = Color(0xFF071428)
val AssistantBubbleBgDark = Color(0xFF12294A)
val InputBgDark = Color(0xFF071428)

val SuccessBgDark = Color(0xFF143325)
val SuccessTextDark = Color(0xFFB7E0B8)
val SuccessStrongDark = Color(0xFFD2F0D2)
val ErrorBgDark = Color(0xFF3A1A16)
val ErrorTextDark = Color(0xFFFFB4A3)
val WarningBgDark = Color(0xFF3A2D10)
val WarningTextDark = Color(0xFFF0D48A)

val MethodBgDark = Color(0xFF071428)
val MethodTextDark = Color(0xFFE8EEF7)
val MethodMutedDark = Color(0xFFA8B8CF)
val MethodBorderDark = Color(0xFF24395C)

val BackdropOverlayDark = Color(0xD1050F24) // rgba(5,15,36,0.82)

// Indicadores auxiliares
val EmeraldActiveDot = Color(0xFF059669)
val MicCircleBlack = Color(0xFF111318)
val OnMicCircleBlack = Color(0xFFFFFFFF)
```

## Archivo: `app/src/main/java/com/example/ui/theme/Theme.kt`

```kotlin
package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class LexiaExtraColors(
    val navy: Color,
    val navy2: Color,
    val ivory: Color,
    val paper: Color,
    val card: Color,
    val bronze: Color,
    val bronze2: Color,
    val bronzeSoft: Color,
    val onBronze: Color,
    val steel: Color,
    val line: Color,
    val text: Color,
    val muted: Color,
    val placeholder: Color,
    val sidebarBg: Color,
    val sidebarText: Color,
    val sidebarMuted: Color,
    val sidebarDim: Color,
    val sidebarSubtle: Color,
    val sidebarCardBg: Color,
    val sidebarCardBorder: Color,
    val sidebarToggleBorder: Color,
    val sidebarToggleBg: Color,
    val sidebarToggleText: Color,
    val chipActiveBg: Color,
    val chipActiveText: Color,
    val userBubbleBg: Color,
    val userBubbleText: Color,
    val assistantBubbleBg: Color,
    val inputBg: Color,
    val successBg: Color,
    val successText: Color,
    val successStrong: Color,
    val errorBg: Color,
    val errorText: Color,
    val warningBg: Color,
    val warningText: Color,
    val methodBg: Color,
    val methodText: Color,
    val methodMuted: Color,
    val methodBorder: Color,
    val backdropOverlay: Color,
    val emeraldActiveDot: Color
)

private val LightExtraColors = LexiaExtraColors(
    navy = NavyLight,
    navy2 = Navy2Light,
    ivory = IvoryLight,
    paper = PaperLight,
    card = PaperLight,
    bronze = BronzeLight,
    bronze2 = Bronze2Light,
    bronzeSoft = BronzeSoft,
    onBronze = OnBronzeLight,
    steel = SteelLight,
    line = LineLight,
    text = TextLight,
    muted = MutedLight,
    placeholder = PlaceholderLight,
    sidebarBg = SidebarBgLight,
    sidebarText = SidebarTextLight,
    sidebarMuted = SidebarMutedLight,
    sidebarDim = SidebarDimLight,
    sidebarSubtle = SidebarSubtleLight,
    sidebarCardBg = SidebarCardBgLight,
    sidebarCardBorder = SidebarCardBorderLight,
    sidebarToggleBorder = SidebarToggleBorderLight,
    sidebarToggleBg = SidebarToggleBgLight,
    sidebarToggleText = SidebarToggleTextLight,
    chipActiveBg = ChipActiveBgLight,
    chipActiveText = ChipActiveTextLight,
    userBubbleBg = UserBubbleBgLight,
    userBubbleText = UserBubbleTextLight,
    assistantBubbleBg = AssistantBubbleBgLight,
    inputBg = InputBgLight,
    successBg = SuccessBgLight,
    successText = SuccessTextLight,
    successStrong = SuccessStrongLight,
    errorBg = ErrorBgLight,
    errorText = ErrorTextLight,
    warningBg = WarningBgLight,
    warningText = WarningTextLight,
    methodBg = MethodBgLight,
    methodText = MethodTextLight,
    methodMuted = MethodMutedLight,
    methodBorder = MethodBorderLight,
    backdropOverlay = BackdropOverlayLight,
    emeraldActiveDot = EmeraldActiveDot
)

private val DarkExtraColors = LexiaExtraColors(
    navy = NavyDark,
    navy2 = Navy2Dark,
    ivory = IvoryDark,
    paper = PaperDark,
    card = CardDark,
    bronze = BronzeDark,
    bronze2 = Bronze2Dark,
    bronzeSoft = BronzeSoft,
    onBronze = OnBronzeDark,
    steel = SteelDark,
    line = LineDark,
    text = TextDark,
    muted = MutedDark,
    placeholder = PlaceholderDark,
    sidebarBg = SidebarBgDark,
    sidebarText = SidebarTextDark,
    sidebarMuted = SidebarMutedDark,
    sidebarDim = SidebarDimDark,
    sidebarSubtle = SidebarSubtleDark,
    sidebarCardBg = SidebarCardBgDark,
    sidebarCardBorder = SidebarCardBorderDark,
    sidebarToggleBorder = SidebarToggleBorderDark,
    sidebarToggleBg = SidebarToggleBgDark,
    sidebarToggleText = SidebarToggleTextDark,
    chipActiveBg = ChipActiveBgDark,
    chipActiveText = ChipActiveTextDark,
    userBubbleBg = UserBubbleBgDark,
    userBubbleText = UserBubbleTextDark,
    assistantBubbleBg = AssistantBubbleBgDark,
    inputBg = InputBgDark,
    successBg = SuccessBgDark,
    successText = SuccessTextDark,
    successStrong = SuccessStrongDark,
    errorBg = ErrorBgDark,
    errorText = ErrorTextDark,
    warningBg = WarningBgDark,
    warningText = WarningTextDark,
    methodBg = MethodBgDark,
    methodText = MethodTextDark,
    methodMuted = MethodMutedDark,
    methodBorder = MethodBorderDark,
    backdropOverlay = BackdropOverlayDark,
    emeraldActiveDot = EmeraldActiveDot
)

private val LightLegalColorScheme = lightColorScheme(
    primary = NavyLight,
    onPrimary = Color.White,
    primaryContainer = IvoryLight,
    onPrimaryContainer = TextLight,
    secondary = BronzeLight,
    onSecondary = OnBronzeLight,
    secondaryContainer = WarningBgLight,
    onSecondaryContainer = WarningTextLight,
    tertiary = SteelLight,
    onTertiary = Color.White,
    tertiaryContainer = SuccessBgLight,
    onTertiaryContainer = SuccessTextLight,
    background = IvoryLight,
    onBackground = TextLight,
    surface = PaperLight,
    onSurface = TextLight,
    surfaceVariant = IvoryLight,
    onSurfaceVariant = MutedLight,
    outline = LineLight,
    outlineVariant = LineLight,
    error = ErrorTextLight,
    errorContainer = ErrorBgLight,
    onErrorContainer = ErrorTextLight
)

private val DarkLegalColorScheme = darkColorScheme(
    primary = BronzeDark,
    onPrimary = OnBronzeDark,
    primaryContainer = CardDark,
    onPrimaryContainer = TextDark,
    secondary = BronzeDark,
    onSecondary = OnBronzeDark,
    secondaryContainer = WarningBgDark,
    onSecondaryContainer = WarningTextDark,
    tertiary = SteelDark,
    onTertiary = NavyDark,
    tertiaryContainer = SuccessBgDark,
    onTertiaryContainer = SuccessTextDark,
    background = IvoryDark,
    onBackground = TextDark,
    surface = PaperDark,
    onSurface = TextDark,
    surfaceVariant = CardDark,
    onSurfaceVariant = MutedDark,
    outline = LineDark,
    outlineVariant = LineDark,
    error = ErrorTextDark,
    errorContainer = ErrorBgDark,
    onErrorContainer = ErrorTextDark
)

val LocalLexiaColors = staticCompositionLocalOf { LightExtraColors }

val MaterialTheme.lexiaColors: LexiaExtraColors
    @Composable
    @ReadOnlyComposable
    get() = LocalLexiaColors.current

val LexiaShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun LexiaPyTheme(
    darkTheme: Boolean,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkLegalColorScheme else LightLegalColorScheme
    val extraColors = if (darkTheme) DarkExtraColors else LightExtraColors

    CompositionLocalProvider(LocalLexiaColors provides extraColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = LexiaTypography,
            shapes = LexiaShapes,
            content = content
        )
    }
}
```

## Archivo: `app/src/main/java/com/example/ui/theme/Type.kt`

```kotlin
package com.example.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.R

val LibreBaskervilleFontFamily = FontFamily(
    Font(R.font.libre_baskerville, FontWeight.Normal),
    Font(R.font.libre_baskerville, FontWeight.SemiBold),
    Font(R.font.libre_baskerville, FontWeight.Bold)
)

val SourceSans3FontFamily = FontFamily(
    Font(R.font.source_sans_3, FontWeight.Normal),
    Font(R.font.source_sans_3, FontWeight.Medium),
    Font(R.font.source_sans_3, FontWeight.SemiBold),
    Font(R.font.source_sans_3, FontWeight.Bold)
)

val JetBrainsMonoFontFamily = FontFamily(
    Font(R.font.jetbrains_mono, FontWeight.Normal),
    Font(R.font.jetbrains_mono, FontWeight.Medium),
    Font(R.font.jetbrains_mono, FontWeight.SemiBold)
)

val LexiaTypography = Typography(
    displaySmall = TextStyle(
        fontFamily = LibreBaskervilleFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 30.sp,
        lineHeight = 35.sp,
        letterSpacing = (-0.3).sp
    ),
    headlineMedium = TextStyle(
        fontFamily = LibreBaskervilleFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 26.sp,
        lineHeight = 31.sp
    ),
    headlineSmall = TextStyle(
        fontFamily = LibreBaskervilleFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 22.sp,
        lineHeight = 28.sp
    ),
    titleLarge = TextStyle(
        fontFamily = LibreBaskervilleFontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 19.sp,
        lineHeight = 25.sp
    ),
    titleMedium = TextStyle(
        fontFamily = SourceSans3FontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 15.sp,
        lineHeight = 21.sp
    ),
    titleSmall = TextStyle(
        fontFamily = SourceSans3FontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 19.sp
    ),
    bodyLarge = TextStyle(
        fontFamily = SourceSans3FontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 24.sp
    ),
    bodyMedium = TextStyle(
        fontFamily = SourceSans3FontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 15.sp,
        lineHeight = 23.sp
    ),
    bodySmall = TextStyle(
        fontFamily = SourceSans3FontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 13.sp,
        lineHeight = 19.sp
    ),
    labelLarge = TextStyle(
        fontFamily = SourceSans3FontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 14.sp,
        lineHeight = 18.sp
    ),
    labelMedium = TextStyle(
        fontFamily = SourceSans3FontFamily,
        fontWeight = FontWeight.SemiBold,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),
    labelSmall = TextStyle(
        fontFamily = SourceSans3FontFamily,
        fontWeight = FontWeight.Bold,
        fontSize = 11.sp,
        lineHeight = 14.sp,
        letterSpacing = 0.4.sp
    )
)
```

## Archivo: `app/src/main/res/drawable/ic_launcher_background.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<vector xmlns:android="http://schemas.android.com/apk/res/android"
    android:width="108dp"
    android:height="108dp"
    android:viewportWidth="108"
    android:viewportHeight="108">
    <path
        android:fillColor="#0F213E"
        android:pathData="M0,0h108v108h-108z" />
</vector>
```

## Archivo: `app/src/main/res/drawable/ic_launcher_foreground.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<layer-list xmlns:android="http://schemas.android.com/apk/res/android">
    <item
        android:width="66dp"
        android:height="66dp"
        android:drawable="@drawable/app_icon_artwork"
        android:gravity="center" />
</layer-list>
```

## Archivo: `app/src/main/res/mipmap-anydpi-v26/ic_launcher.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background" />
    <foreground android:drawable="@drawable/ic_launcher_foreground" />
    <monochrome android:drawable="@drawable/ic_launcher_foreground" />
</adaptive-icon>
```

## Archivo: `app/src/main/res/mipmap-anydpi-v26/ic_launcher_round.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<adaptive-icon xmlns:android="http://schemas.android.com/apk/res/android">
    <background android:drawable="@drawable/ic_launcher_background" />
    <foreground android:drawable="@drawable/ic_launcher_foreground" />
    <monochrome android:drawable="@drawable/ic_launcher_foreground" />
</adaptive-icon>
```

## Archivo: `app/src/main/res/values/colors.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="purple_200">#FFBB86FC</color>
    <color name="purple_500">#FF6200EE</color>
    <color name="purple_700">#FF3700B3</color>
    <color name="teal_200">#FF03DAC5</color>
    <color name="teal_700">#FF018786</color>
    <color name="black">#FF000000</color>
    <color name="white">#FFFFFFFF</color>
</resources>
```

## Archivo: `app/src/main/res/values/firebase_applet_config.xml`

```xml
<?xml version="1.0" encoding="utf-8" standalone="no"?>
<resources>
    <string name="firestore_database_id" translatable="false">ai-studio-android-lexiapyc-29b8f587-ff93-459d-aaf1-4715a17017bd</string>
    <string name="recaptcha_site_key" translatable="false">6Lf8hDEuAAAAAI3CO5GGwrcIlArHHida7Xvowjxo</string>
</resources>
```

## Archivo: `app/src/main/res/values/strings.xml`

```xml
<resources>
    <string name="app_name">LexIAPY Chat</string>
    <string name="app_subtitle">Asistencia Jurídica Académica · Paraguay</string>
    <string name="auth_headline">Derecho Paraguayo con rigor verificable</string>
    <string name="auth_description">Consulta códigos nacionales, jurisprudencia de la CSJ y tus propios documentos con búsqueda vectorial híbrida e inteligencia artificial.</string>
    <string name="auth_google_button">Ingresar con Google</string>
    <string name="auth_loading">Verificando sesión académica…</string>
    <string name="auth_error_cancelled">Inicio de sesión cancelado. Selecciona una cuenta de Google para continuar.</string>

    <string name="nav_chat">Chat IA</string>
    <string name="nav_lexiapy">LexIAPY</string>
    <string name="nav_vector">Buscador</string>
    <string name="nav_cases">Despacho</string>
    <string name="nav_sources">Portales</string>

    <string name="lexiapy_chat_title">LexIAPY · Consulta Directa</string>
    <string name="lexiapy_chat_subtitle">Asistente Gemini de Derecho Paraguayo</string>
    <string name="lexiapy_input_hint">Escribe tu consulta sobre leyes o códigos del Paraguay…</string>
    <string name="lexiapy_empty_title">Consultorio Jurídico LexIAPY</string>
    <string name="lexiapy_loading_label">Analizando legislación paraguaya con Gemini…</string>
    <string name="lexiapy_clear_chat">Limpiar</string>
    <string name="lexiapy_retry">Reintentar</string>
    <string name="lexiapy_copy_response">Copiar respuesta</string>

    <string name="toggle_theme_to_dark">Cambiar a modo oscuro</string>
    <string name="toggle_theme_to_light">Cambiar a modo claro</string>
    <string name="sign_out">Cerrar sesión</string>

    <string name="mode_search_grounding">Fuentes Web CSJ/BACN</string>
    <string name="mode_high_thinking">Pensamiento Profundo</string>
    <string name="mode_structured_legal">Dictamen Estructurado</string>
    <string name="chat_input_hint">Consulta un artículo, ley o criterio jurídico paraguayo…</string>
    <string name="chat_send">Enviar</string>
    <string name="chat_listen_tts">Escuchar respuesta</string>
    <string name="chat_stop_tts">Detener audio</string>
    <string name="chat_save_citation">Guardar cita</string>
    <string name="chat_new_thread">Nueva consulta</string>

    <string name="chat_menu_open">Abrir menú de navegación</string>
    <string name="chat_temp_toggle">Chat temporal</string>
    <string name="chat_attach_button">Adjuntar archivo o imagen</string>
    <string name="chat_attach_device">Desde el dispositivo</string>
    <string name="chat_attach_storage">Desde el almacenamiento</string>
    <string name="chat_analyze_button">Modo de análisis</string>
    <string name="chat_analyze_web">Búsqueda web</string>
    <string name="chat_analyze_explain">Explicar</string>
    <string name="chat_analyze_deep">Investigación profunda</string>
    <string name="chat_more_options">Más opciones</string>
    <string name="chat_mic_button">Dictar consulta por voz</string>

    <string name="vector_search_hint">Buscar por artículo, ley o concepto jurídico…</string>
    <string name="vector_import_doc">Importar documento</string>
    <string name="vector_paste_doc">Pegar texto o estructura</string>

    <string name="sources_header">Portales Jurídicos Oficiales del Paraguay</string>
</resources>
```

## Archivo: `app/src/main/res/values/themes.xml`

```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>

    <style name="Theme.MyApplication" parent="android:Theme.DeviceDefault.NoActionBar" />
</resources>
```

## Archivo: `app/src/main/res/xml/backup_rules.xml`

```xml
<?xml version="1.0" encoding="utf-8"?><!--
   Sample backup rules file; uncomment and customize as necessary.
   See https://developer.android.com/guide/topics/data/autobackup
   for details.
   Note: This file is ignored for devices older than API 31
   See https://developer.android.com/about/versions/12/backup-restore
-->
<full-backup-content>
    <!--
   <include domain="sharedpref" path="."/>
   <exclude domain="sharedpref" path="device.xml"/>
-->
</full-backup-content>
```

## Archivo: `app/src/main/res/xml/data_extraction_rules.xml`

```xml
<?xml version="1.0" encoding="utf-8"?><!--
   Sample data extraction rules file; uncomment and customize as necessary.
   See https://developer.android.com/about/versions/12/backup-restore#xml-changes
   for details.
-->
<data-extraction-rules>
    <cloud-backup>
        <!-- TODO: Use <include> and <exclude> to control what is backed up.
        <include .../>
        <exclude .../>
        -->
    </cloud-backup>
    <!--
    <device-transfer>
        <include .../>
        <exclude .../>
    </device-transfer>
    -->
</data-extraction-rules>
```

## Archivo: `app/src/test/java/com/example/AppRenderAndLaunchTest.kt`

```kotlin
package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import com.example.data.local.LegalChunkEntity
import com.example.data.local.VectorSearchMatch
import com.example.data.remote.ChatMessageRecord
import com.example.ui.AnalysisOption
import com.example.ui.ChatUiState
import com.example.ui.ParaguayanLawChatUiState
import com.example.ui.StreamingChatState
import com.example.ui.TtsPlaybackState
import com.example.ui.UiState
import com.example.ui.VectorSearchUiState
import com.example.ui.screens.ChatScreen
import com.example.ui.screens.LexIapyChatScreen
import com.example.ui.screens.OfficialPortalsScreen
import com.example.ui.screens.VectorSearchScreen
import com.example.ui.theme.LexiaPyTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w390dp-h844dp-xhdpi")
class MainActivityLaunchTest {

    @get:Rule
    val composeRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun mainActivityLaunchesAndDisplaysAuthScreen() {
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("auth_theme_toggle_button").assertIsDisplayed()
        composeRule.onNodeWithTag("google_sign_in_button").assertIsDisplayed()
        composeRule.onNodeWithTag("auth_theme_toggle_button").performClick()
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("google_sign_in_button").assertIsDisplayed()
    }
}

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36], qualifiers = "w390dp-h844dp-xhdpi")
class AllScreensRenderTest {

    @get:Rule
    val composeRule = androidx.compose.ui.test.junit4.createComposeRule()

    @Test
    fun chatScreenRendersInLightAndDarkTheme() {
        val sampleMessages = listOf(
            ChatMessageRecord(id = "u1", role = "USER", text = "¿Qué dice el Art. 137 de la CN?"),
            ChatMessageRecord(
                id = "a1",
                role = "ASSISTANT",
                text = "La Constitución Nacional es la ley suprema de la República.",
                modelUsed = "gemini-4-hydrogen",
                citations = listOf("Constitución Nacional · Art. 137")
            )
        )
        composeRule.setContent {
            LexiaPyTheme(darkTheme = false) {
                ChatScreen(
                    messagesState = UiState.Success(sampleMessages),
                    temporaryMessages = emptyList(),
                    isTemporaryChat = false,
                    streamingState = StreamingChatState.Idle,
                    selectedAnalysisOption = AnalysisOption.WEB_SEARCH,
                    selectedFuero = "Constitucional",
                    pendingAttachment = null,
                    ttsState = TtsPlaybackState(),
                    prefilledPrompt = null,
                    structuredUiState = ChatUiState.Idle,
                    isStructuredMode = false,
                    isDarkTheme = false,
                    onOpenDrawer = {},
                    onToggleTemporaryChat = { false },
                    onToggleTheme = {},
                    onToggleStructuredMode = {},
                    onSendStructuredPrompt = {},
                    onRetryStructured = {},
                    onClearStructuredConversation = {},
                    onClearPrefilledPrompt = {},
                    onSelectAnalysisOption = {},
                    onSelectFuero = {},
                    onNewConversation = {},
                    onAttachImage = { _, _ -> },
                    onAttachTextDocument = { _, _ -> },
                    onAttachBinaryDocument = { _, _, _ -> },
                    onClearAttachment = {},
                    onSendPrompt = {},
                    onToggleTts = { _, _ -> },
                    onSaveCitation = { _, _, _, _, _ -> }
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("chat_message_list").assertIsDisplayed()
        composeRule.onNodeWithTag("chat_prompt_input").assertIsDisplayed()
        composeRule.onNodeWithTag("chat_mic_button").assertIsDisplayed()
    }

    @Test
    fun lexiapyScreenRendersCleanly() {
        composeRule.setContent {
            LexiaPyTheme(darkTheme = true) {
                LexIapyChatScreen(
                    uiState = ParaguayanLawChatUiState.Idle,
                    selectedFuero = "General",
                    onSelectFuero = {},
                    onSendMessage = {},
                    onRetry = {},
                    onClearConversation = {},
                    onFeedback = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("lexiapy_chat_input").assertIsDisplayed()
        composeRule.onNodeWithTag("lexiapy_starter_0").assertIsDisplayed()
    }

    @Test
    fun vectorPortalsAndCourtsScreensRenderCleanly() {
        val sampleMatch = VectorSearchMatch(
            chunk = LegalChunkEntity(
                id = "cn_137",
                documentId = "cn_1992",
                documentTitle = "Constitución Nacional (1992)",
                fuero = "Constitucional",
                articleRef = "Art. 137",
                sourceName = "BACN",
                sourceUrl = "https://www.bacn.gov.py/leyes-paraguayas",
                content = "La ley suprema de la República es la Constitución.",
                customDoc = false,
                embeddingSerialized = "",
                createdAtEpochMs = 1000L
            ),
            score = 0.94f
        )
        composeRule.setContent {
            LexiaPyTheme(darkTheme = false) {
                VectorSearchScreen(
                    searchState = VectorSearchUiState(matches = listOf(sampleMatch)),
                    savedCitationsState = UiState.Success(emptyList()),
                    customDocumentsState = UiState.Success(emptyList()),
                    onSearch = { _, _, _, _ -> },
                    onImportDocument = { _, _, _, _ -> },
                    onAskInChat = {},
                    onSaveCitation = { _, _, _, _, _ -> },
                    onDeleteCitation = {},
                    onFeedback = {}
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("vector_search_input").assertIsDisplayed()
    }

    @Test
    fun portalsScreenRendersCleanly() {
        composeRule.setContent {
            LexiaPyTheme(darkTheme = false) {
                OfficialPortalsScreen(onConsultPortalInChat = {})
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("portals_search_input").assertIsDisplayed()
    }

    @Test
    fun chatScreenRendersActiveCaseChipAndCitationVerificationDialog() {
        val sampleCase = com.example.data.remote.LegalCaseRecord(
            id = "case_100",
            caratula = "González c/ Banco Central s/ Amparo",
            clientName = "Carlos González",
            fuero = "Constitucional",
            confidentiality = "CONFIDENCIAL"
        )
        val assistantMsg = ChatMessageRecord(
            id = "a1",
            role = "ASSISTANT",
            text = "Conforme al Art. 134 de la Constitución Nacional, procede el amparo.",
            modelUsed = "gemini-4-hydrogen",
            citations = listOf("Constitución Nacional · Art. 134")
        )
        val verificationState = com.example.ui.CitationVerificationDialogState(
            messageId = "a1",
            modelUsed = "gemini-4-hydrogen",
            items = listOf(
                com.example.data.domain.VerifiedCitationItem(
                    detectedReference = "Art. 134 CN",
                    status = com.example.data.domain.CitationVerificationStatus.VERIFICADA_CORPUS,
                    matchedDocumentTitle = "Constitución Nacional (1992)",
                    matchedArticle = "Art. 134 — Del Amparo",
                    vigenciaStatus = "VIGENTE",
                    officialUrl = "https://www.bacn.gov.py/leyes-paraguayas",
                    excerpt = "Toda persona que por un acto u omisión ilegítimo se considere lesionada...",
                    diagnosticNote = "Coincidencia verificada en BACN."
                )
            )
        )
        composeRule.setContent {
            LexiaPyTheme(darkTheme = true) {
                ChatScreen(
                    messagesState = UiState.Success(listOf(assistantMsg)),
                    temporaryMessages = emptyList(),
                    isTemporaryChat = false,
                    streamingState = StreamingChatState.Idle,
                    selectedAnalysisOption = AnalysisOption.CONTRACT_REVIEW,
                    selectedFuero = "Constitucional",
                    pendingAttachment = null,
                    ttsState = TtsPlaybackState(),
                    prefilledPrompt = null,
                    structuredUiState = ChatUiState.Idle,
                    isStructuredMode = false,
                    isDarkTheme = true,
                    onOpenDrawer = {},
                    onToggleTemporaryChat = { false },
                    onToggleTheme = {},
                    onToggleStructuredMode = {},
                    onSendStructuredPrompt = {},
                    onRetryStructured = {},
                    onClearStructuredConversation = {},
                    onClearPrefilledPrompt = {},
                    onSelectAnalysisOption = {},
                    onSelectFuero = {},
                    onNewConversation = {},
                    onAttachImage = { _, _ -> },
                    onAttachTextDocument = { _, _ -> },
                    onAttachBinaryDocument = { _, _, _ -> },
                    onClearAttachment = {},
                    onSendPrompt = {},
                    onToggleTts = { _, _ -> },
                    onSaveCitation = { _, _, _, _, _ -> },
                    availableCases = listOf(sampleCase),
                    activeCase = sampleCase,
                    onSelectActiveCase = {},
                    citationVerificationState = verificationState,
                    onVerifyCitations = {},
                    onDismissCitationVerification = {},
                    onReportCitationIssue = { _, _ -> },
                    onSaveAsDraft = {},
                    onCreateTaskFromChat = { _, _, _, _ -> }
                )
            }
        }
        composeRule.waitForIdle()
        composeRule.onNodeWithTag("chat_case_memory_button").assertIsDisplayed()
        composeRule.onNodeWithTag("verify_citations_button_a1").assertIsDisplayed()
        composeRule.onNodeWithTag("save_draft_from_chat_a1").assertIsDisplayed()
        composeRule.onNodeWithTag("create_task_from_chat_a1").assertIsDisplayed()
    }

    @Test
    fun despachoWorkspaceScreenRendersAllSubTabsInLightTheme() {
        val context = androidx.test.core.app.ApplicationProvider.getApplicationContext<android.content.Context>()
        if (com.google.firebase.FirebaseApp.getApps(context).isEmpty()) {
            com.google.firebase.FirebaseApp.initializeApp(context)
        }
        val db = com.google.firebase.firestore.FirebaseFirestore.getInstance(
            context.getString(R.string.firestore_database_id)
        )
        val inMemoryRoom = androidx.room.Room.inMemoryDatabaseBuilder(
            context,
            com.example.data.local.LegalVectorDatabase::class.java
        ).allowMainThreadQueries().build()
        val despachoVm = com.example.ui.DespachoViewModel(
            firestoreRepo = com.example.data.remote.LegalFirestoreRepository(db),
            vectorRepo = com.example.data.local.LegalVectorRepository(inMemoryRoom),
            aiService = com.example.data.ai.LegalAiService(),
            currentUserId = "test_user"
        )
        try {
            composeRule.setContent {
                LexiaPyTheme(darkTheme = false) {
                    com.example.ui.screens.DespachoWorkspaceScreen(
                        despachoViewModel = despachoVm,
                        activeCase = null,
                        onSelectActiveCaseForChat = {},
                        onImportCaseDocument = { _, _, _, _, _ -> },
                        onAskInChat = {}
                    )
                }
            }
            composeRule.waitForIdle()
            composeRule.onNodeWithTag("despacho_tab_cases").assertIsDisplayed()
            composeRule.onNodeWithTag("despacho_tab_productivity").assertIsDisplayed().performClick()
            composeRule.waitForIdle()
            composeRule.onNodeWithTag("productivity_mode_0").assertIsDisplayed()

            composeRule.onNodeWithTag("despacho_tab_deadlines").assertIsDisplayed().performClick()
            composeRule.waitForIdle()

            composeRule.onNodeWithTag("despacho_tab_audit_crm").assertIsDisplayed().performClick()
            composeRule.waitForIdle()
            composeRule.onNodeWithTag("audit_crm_section_0").assertIsDisplayed()
        } finally {
            inMemoryRoom.close()
        }
    }
}
```

## Archivo: `app/src/test/java/com/example/ExampleRobolectricTest.kt`

```kotlin
package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import org.junit.Assert.assertEquals
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("LexIAPY Chat", appName)
  }
}
```

## Archivo: `app/src/test/java/com/example/ExampleUnitTest.kt`

```kotlin
package com.example

import org.junit.Assert.*
import org.junit.Test

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * See [testing documentation](http://d.android.com/tools/testing).
 */
class ExampleUnitTest {
  @Test
  fun addition_isCorrect() {
    assertEquals(4, 2 + 2)
  }
}
```

## Archivo: `app/src/test/java/com/example/ParaguayLegalDomainTest.kt`

```kotlin
package com.example

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import com.example.data.catalog.DeadlineDayType
import com.example.data.catalog.ParaguayLegalCatalog
import com.example.data.domain.CitationVerificationService
import com.example.data.domain.CitationVerificationStatus
import com.example.data.domain.ParaguayDeadlineCalculator
import com.example.data.local.LegalVectorDatabase
import com.example.data.local.LegalVectorRepository
import com.example.data.remote.ClientLeadRecord
import com.example.data.remote.LegalCaseRecord
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import java.util.Calendar
import java.util.TimeZone

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ParaguayLegalDomainTest {

    private lateinit var db: LegalVectorDatabase
    private lateinit var vectorRepo: LegalVectorRepository
    private val pyTz: TimeZone = TimeZone.getTimeZone("America/Asuncion")

    @Before
    fun setUp() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        db = Room.inMemoryDatabaseBuilder(context, LegalVectorDatabase::class.java)
            .allowMainThreadQueries()
            .build()
        vectorRepo = LegalVectorRepository(db)
    }

    @After
    fun tearDown() {
        db.close()
    }

    private fun pyDateMs(year: Int, monthZeroBased: Int, day: Int): Long {
        return Calendar.getInstance(pyTz).apply {
            clear()
            set(year, monthZeroBased, day, 12, 0, 0)
        }.timeInMillis
    }

    @Test
    fun `deadline calculator skips weekends and Paraguayan independence holidays`() {
        // Base: Miércoles 13 de mayo de 2026
        // Días 14 y 15 de mayo son feriados nacionales; 16 y 17 son sábado y domingo.
        // 3 días hábiles desde el 13/05/2026:
        //   Día 1 = lunes 18/05, Día 2 = martes 19/05, Día 3 = miércoles 20/05.
        val baseMs = pyDateMs(2026, Calendar.MAY, 13)
        val result = ParaguayDeadlineCalculator.calculateCustomDeadline(
            title = "Contestación recurso",
            codeRef = "Art. 147 CPC",
            days = 3,
            dayType = DeadlineDayType.HABILES,
            baseDateEpochMs = baseMs,
            nowEpochMs = baseMs
        )

        val dueCal = Calendar.getInstance(pyTz).apply { timeInMillis = result.dueDateEpochMs }
        assertEquals(2026, dueCal.get(Calendar.YEAR))
        assertEquals(Calendar.MAY, dueCal.get(Calendar.MONTH))
        assertEquals(20, dueCal.get(Calendar.DAY_OF_MONTH))
        assertTrue(
            "Expected skipped May 14 and 15 holidays: ${result.skippedHolidaysAndWeekends}",
            result.skippedHolidaysAndWeekends.any { it.contains("Independencia Nacional") }
        )
        assertTrue(
            "Expected skipped weekend: ${result.skippedHolidaysAndWeekends}",
            result.skippedHolidaysAndWeekends.any { it.contains("Fin de semana") }
        )
    }

    @Test
    fun `deadline calculator skips Jueves y Viernes Santo`() {
        // En 2026 Pascua es domingo 5 de abril -> Jueves Santo 2 de abril, Viernes Santo 3 de abril.
        // Base: Miércoles 1 de abril de 2026, plazo 2 días hábiles -> Día 1 = Lunes 6/04, Día 2 = Martes 7/04.
        val baseMs = pyDateMs(2026, Calendar.APRIL, 1)
        val result = ParaguayDeadlineCalculator.calculateCustomDeadline(
            title = "Traslado incidente",
            codeRef = "CPC",
            days = 2,
            dayType = DeadlineDayType.HABILES,
            baseDateEpochMs = baseMs,
            nowEpochMs = baseMs
        )

        val dueCal = Calendar.getInstance(pyTz).apply { timeInMillis = result.dueDateEpochMs }
        assertEquals(Calendar.APRIL, dueCal.get(Calendar.MONTH))
        assertEquals(7, dueCal.get(Calendar.DAY_OF_MONTH))
        assertTrue(result.skippedHolidaysAndWeekends.any { it.contains("Jueves Santo") })
        assertTrue(result.skippedHolidaysAndWeekends.any { it.contains("Viernes Santo") })
    }

    @Test
    fun `calendar days deadline extends to next business day when falling on Dec 8 or weekend`() {
        // Base: 5 de diciembre de 2026 + 3 días corridos = martes 8 de diciembre (Virgen de Caacupé) -> prórroga al miércoles 9/12.
        val baseMs = pyDateMs(2026, Calendar.DECEMBER, 5)
        val result = ParaguayDeadlineCalculator.calculateCustomDeadline(
            title = "Plazo corrido de prueba",
            codeRef = "Art. 147 CPC",
            days = 3,
            dayType = DeadlineDayType.CORRIDOS,
            baseDateEpochMs = baseMs,
            nowEpochMs = baseMs
        )

        val dueCal = Calendar.getInstance(pyTz).apply { timeInMillis = result.dueDateEpochMs }
        assertEquals(Calendar.DECEMBER, dueCal.get(Calendar.MONTH))
        assertEquals(9, dueCal.get(Calendar.DAY_OF_MONTH))
        assertTrue(result.skippedHolidaysAndWeekends.any { it.contains("Virgen de Caacupé") })
    }

    @Test
    fun `citation verification classifies corpus match, modified norm, web official and unverified`() = runTest {
        val corpus = vectorRepo.getAllChunksOnce()
        assertTrue("Expected >= 20 official Paraguayan seed chunks", corpus.size >= 20)

        val responseText = """
            Conforme al Art. 137 de la Constitución Nacional y el Art. 245 del Código Procesal Penal (Ley 1286/98),
            también debe contrastarse la supuesta Ley 9999/25 para verificación.
        """.trimIndent()

        val items = CitationVerificationService.verifyCitations(
            responseText = responseText,
            groundingSources = listOf("Portal CSJ — https://www.csj.gov.py/jurisprudencia/"),
            corpusChunks = corpus
        )

        assertTrue(items.any { it.detectedReference.contains("137") && it.status == CitationVerificationStatus.VERIFICADA_CORPUS })
        assertTrue(items.any { it.detectedReference.contains("245") && it.status == CitationVerificationStatus.NORMA_CON_REFORMA })
        assertTrue(items.any { it.detectedReference.contains("9999/25") && it.status == CitationVerificationStatus.REQUIERE_VERIFICACION })
        assertTrue(items.any { it.officialUrl.contains("csj.gov.py") && it.status == CitationVerificationStatus.RESPALDO_WEB_OFICIAL })
    }

    @Test
    fun `vector repository enforces strict case isolation and vigencia filter`() = runTest {
        vectorRepo.indexCustomDocument(
            documentId = "doc_case_a",
            title = "Contrato Exclusivo Caso A",
            fuero = "Civil y Comercial",
            rawText = "Cláusula 1: Mutuo confidencial entre Alfa S.A. y Banco Regional por USD 120.000.",
            sourceLabel = "Expediente Caso A",
            caseId = "case_a",
            confidentialityLevel = "ESTRICTO"
        )
        vectorRepo.indexCustomDocument(
            documentId = "doc_case_b",
            title = "Contestación Privada Caso B",
            fuero = "Civil y Comercial",
            rawText = "Cláusula 1: Secreto comercial exclusivo de Beta S.R.L. sobre mutuo confidencial.",
            sourceLabel = "Expediente Caso B",
            caseId = "case_b",
            confidentialityLevel = "ESTRICTO"
        )

        val matchesForCaseA = vectorRepo.searchHybrid(
            query = "mutuo confidencial",
            onlyCustom = true,
            activeCaseId = "case_a"
        )
        assertTrue(matchesForCaseA.any { it.chunk.documentId == "doc_case_a" })
        assertFalse(matchesForCaseA.any { it.chunk.documentId == "doc_case_b" })

        val matchesWithNoActiveCase = vectorRepo.searchHybrid(
            query = "mutuo confidencial",
            onlyCustom = true,
            activeCaseId = null
        )
        assertTrue("Private case documents must not leak when no case is active", matchesWithNoActiveCase.isEmpty())

        val modifiedOnly = vectorRepo.searchHybrid(
            query = "",
            vigenciaFilter = "MODIFICADA",
            limit = 50
        )
        assertTrue(modifiedOnly.isNotEmpty())
        assertTrue(modifiedOnly.all { it.chunk.vigenciaStatus == "MODIFICADA" })

        vectorRepo.deleteCustomDocumentsByCase("case_a")
        val afterDeleteA = vectorRepo.searchHybrid(
            query = "mutuo",
            onlyCustom = true,
            activeCaseId = "case_a"
        )
        assertTrue(afterDeleteA.isEmpty())
    }

    @Test
    fun `conflict check and diff summary operate deterministically`() {
        val cases = listOf(
            LegalCaseRecord(
                id = "c1",
                caratula = "Juan Pérez c/ Constructora Sur S.A.",
                clientName = "Juan Pérez",
                counterparty = "Constructora Sur S.A.",
                status = "ACTIVO"
            ),
            LegalCaseRecord(
                id = "c_arch",
                caratula = "Archivado",
                clientName = "Empresa Vieja",
                counterparty = "Otro",
                status = "ARCHIVADO"
            )
        )
        val leads = listOf(
            ClientLeadRecord(id = "l1", clientName = "Constructora Sur S.A.", legalArea = "Civil", status = "NUEVO")
        )

        val conflict = CitationVerificationService.detectConflictOfInterest(
            proposedClient = "María Gómez",
            proposedCounterparty = "Juan Pérez",
            existingCases = cases,
            existingLeads = leads
        )
        assertTrue(conflict.hasConflict)
        assertTrue(conflict.warnings.any { it.contains("Juan Pérez") })

        val diff = CitationVerificationService.computeTextDiffSummary(
            versionA = "Cláusula Primera: Plazo 12 meses.\nCláusula Segunda: Mora automática.",
            versionB = "Cláusula Primera: Plazo 24 meses.\nCláusula Segunda: Mora automática.\nCláusula Tercera: Jurisdicción Asunción."
        )
        assertTrue(diff.any { it.changeType == "REMOVED" && it.lineText.contains("12 meses") })
        assertTrue(diff.any { it.changeType == "ADDED" && it.lineText.contains("24 meses") })
        assertTrue(diff.any { it.changeType == "ADDED" && it.lineText.contains("Jurisdicción Asunción") })
        assertTrue(diff.any { it.changeType == "UNCHANGED" && it.lineText.contains("Mora automática") })

        assertTrue("Catalog must contain at least 10 legal templates", ParaguayLegalCatalog.legalTemplates.size >= 10)
        assertTrue("Catalog must contain deadline rules", ParaguayLegalCatalog.deadlineRules.size >= 10)
    }
}
```

## Archivo: `app/src/test/java/com/example/VectorMathTest.kt`

```kotlin
package com.example

import com.example.data.local.VectorMath
import org.junit.Assert.assertTrue
import org.junit.Test

class VectorMathTest {

    @Test
    fun `semantic vector ranks matching Paraguayan legal norms higher`() {
        val queryVec = VectorMath.embed("prescripción adquisitiva inmueble usucapión")
        val matchingVec = VectorMath.embed("Código Civil Paraguayo Art. 1989 quien poseyere inmueble veinte años adquiere dominio usucapión")
        val unrelatedVec = VectorMath.embed("Código Laboral causas justificadas de despido por el empleador")

        val matchScore = VectorMath.cosineSimilarity(queryVec, matchingVec)
        val unrelatedScore = VectorMath.cosineSimilarity(queryVec, unrelatedVec)

        assertTrue("Expected matchScore ($matchScore) > unrelatedScore ($unrelatedScore)", matchScore > unrelatedScore)
    }
}
```

## Archivo: `build.gradle.kts`

```kotlin
// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
  alias(libs.plugins.android.application) apply false
  alias(libs.plugins.kotlin.compose) apply false
  alias(libs.plugins.google.devtools.ksp) apply false
  alias(libs.plugins.secrets) apply false
  alias(libs.plugins.google.services) apply false
}
```

## Archivo: `firebase.json`

```json
{
  "firestore": [
    {
      "database": "ai-studio-android-lexiapyc-29b8f587-ff93-459d-aaf1-4715a17017bd",
      "rules": "firestore.rules"
    }
  ],
  "emulators": {
    "firestore": {
      "host": "127.0.0.1",
      "port": 8085
    },
    "ui": {
      "enabled": false
    }
  }
}
```

## Archivo: `gradle.properties`

```properties
# Project-wide Gradle settings.
# IDE (e.g. Android Studio) users:
# Gradle settings configured through the IDE *will override*
# any settings specified in this file.
# For more details on how to configure your build environment visit
# http://www.gradle.org/docs/current/userguide/build_environment.html
# Specifies the JVM arguments used for the daemon process.
# The setting is particularly useful for tweaking memory settings.
org.gradle.jvmargs=-Xmx4g -Dfile.encoding=UTF-8
# When configured, Gradle will run in incubating parallel mode.
# This option should only be used with decoupled projects. For more details, visit
# https://developer.android.com/r/tools/gradle-multi-project-decoupled-projects
org.gradle.parallel=true
# Kotlin code style for this project: "official" or "obsolete":
kotlin.code.style=official
# Enables namespacing of each library's R class so that its R class includes only the
# resources declared in the library itself and none from the library's dependencies,
# thereby reducing the size of the R class for that library
android.nonTransitiveRClass=true
org.gradle.caching=true
org.gradle.configuration-cache=true
# Set the maximum number of workers to 4 to avoid overloading the machine.
org.gradle.workers.max=4
# Set the Kotlin compiler execution strategy to in-process to avoid "Could not
# connect to Kotlin compile daemon" error.
kotlin.compiler.execution.strategy=in-process
# Allow the google-services plugin to work even if the google-services.json is not present.
googleServices.missing.passthrough=true
```

## Archivo: `gradle/libs.versions.toml`

```toml
[versions]
agp = "9.1.1"
coreKtx = "1.18.0"
junit = "4.13.2"
junitVersion = "1.3.0"
espressoCore = "3.7.0"
lifecycleRuntimeKtx = "2.8.7"
lifecycleViewmodelCompose = "2.8.7"
lifecycleRuntimeCompose = "2.8.7"
activityCompose = "1.10.1"
kotlin = "2.4.21"
composeBom = "2024.09.00"
googleDevtoolsKsp = "2.3.5"
navigationCompose = "2.8.9"
roomRuntime = "2.7.0"
roomKtx = "2.7.0"
roomCompiler = "2.7.0"
kotlinxCoroutinesTest = "1.10.2"
core = "1.6.1"
runner = "1.6.2"
coilCompose = "2.7.0"
retrofit = "2.12.0"
converterMoshi = "2.12.0"
kotlinxCoroutinesAndroid = "1.10.2"
kotlinxCoroutinesCore = "1.10.2"
accompanistPermissions = "0.37.3"
playServicesLocation = "21.3.0"
cameraCamera2 = "1.5.0"
cameraLifecycle = "1.5.0"
cameraView = "1.5.0"
cameraCore = "1.5.0"
loggingInterceptor = "4.10.0"
okhttp = "4.10.0"
moshiKotlin = "1.15.2"
moshiKotlinCodegen = "1.15.2"
datastorePreferences = "1.1.7"
robolectric = "4.16.1"
firebaseBom = "35.1.0"
secretsGradlePlugin = "2.0.1"
googleServices = "4.5.0"
credentials = "1.5.0"
googleid = "1.1.1"
mapsCompose = "6.4.4"


[libraries]
androidx-core-ktx = { group = "androidx.core", name = "core-ktx", version.ref = "coreKtx" }
junit = { group = "junit", name = "junit", version.ref = "junit" }
androidx-junit = { group = "androidx.test.ext", name = "junit", version.ref = "junitVersion" }
androidx-espresso-core = { group = "androidx.test.espresso", name = "espresso-core", version.ref = "espressoCore" }
androidx-lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycleRuntimeKtx" }
androidx-lifecycle-viewmodel-compose = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-compose", version.ref = "lifecycleViewmodelCompose" }
androidx-lifecycle-runtime-compose = { group = "androidx.lifecycle", name = "lifecycle-runtime-compose", version.ref = "lifecycleRuntimeCompose" }
androidx-activity-compose = { group = "androidx.activity", name = "activity-compose", version.ref = "activityCompose" }
androidx-compose-bom = { group = "androidx.compose", name = "compose-bom", version.ref = "composeBom" }
androidx-compose-ui = { group = "androidx.compose.ui", name = "ui" }
androidx-compose-ui-graphics = { group = "androidx.compose.ui", name = "ui-graphics" }
androidx-compose-ui-tooling = { group = "androidx.compose.ui", name = "ui-tooling" }
androidx-compose-ui-tooling-preview = { group = "androidx.compose.ui", name = "ui-tooling-preview" }
androidx-compose-ui-test-manifest = { group = "androidx.compose.ui", name = "ui-test-manifest" }
androidx-compose-ui-test-junit4 = { group = "androidx.compose.ui", name = "ui-test-junit4" }
androidx-navigation-compose = { group = "androidx.navigation", name = "navigation-compose", version.ref = "navigationCompose" }
androidx-room-runtime = { group = "androidx.room", name = "room-runtime", version.ref = "roomRuntime" }
androidx-room-ktx = { group = "androidx.room", name = "room-ktx", version.ref = "roomKtx" }
androidx-room-compiler = { group = "androidx.room", name = "room-compiler", version.ref = "roomCompiler" }
kotlinx-coroutines-test = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-test", version.ref = "kotlinxCoroutinesTest" }
androidx-core = { group = "androidx.test", name = "core", version.ref = "core" }
androidx-runner = { group = "androidx.test", name = "runner", version.ref = "runner" }
androidx-compose-material3 = { group = "androidx.compose.material3", name = "material3" }
androidx-compose-material-icons-core = { group = "androidx.compose.material", name = "material-icons-core" }
androidx-compose-material-icons-extended = { group = "androidx.compose.material", name = "material-icons-extended" }
coil-compose = { group = "io.coil-kt", name = "coil-compose", version.ref = "coilCompose" }
retrofit = { group = "com.squareup.retrofit2", name = "retrofit", version.ref = "retrofit" }
converter-moshi = { group = "com.squareup.retrofit2", name = "converter-moshi", version.ref = "converterMoshi" }
kotlinx-coroutines-android = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-android", version.ref = "kotlinxCoroutinesAndroid" }
kotlinx-coroutines-core = { group = "org.jetbrains.kotlinx", name = "kotlinx-coroutines-core", version.ref = "kotlinxCoroutinesCore" }
accompanist-permissions = { group = "com.google.accompanist", name = "accompanist-permissions", version.ref = "accompanistPermissions" }
play-services-location = { group = "com.google.android.gms", name = "play-services-location", version.ref = "playServicesLocation" }
androidx-camera-camera2 = { group = "androidx.camera", name = "camera-camera2", version.ref = "cameraCamera2" }
androidx-camera-lifecycle = { group = "androidx.camera", name = "camera-lifecycle", version.ref = "cameraLifecycle" }
androidx-camera-view = { group = "androidx.camera", name = "camera-view", version.ref = "cameraView" }
androidx-camera-core = { group = "androidx.camera", name = "camera-core", version.ref = "cameraCore" }
logging-interceptor = { group = "com.squareup.okhttp3", name = "logging-interceptor", version.ref = "loggingInterceptor" }
okhttp = { group = "com.squareup.okhttp3", name = "okhttp", version.ref = "okhttp" }
moshi-kotlin = { group = "com.squareup.moshi", name = "moshi-kotlin", version.ref = "moshiKotlin" }
moshi-kotlin-codegen = { group = "com.squareup.moshi", name = "moshi-kotlin-codegen", version.ref = "moshiKotlinCodegen" }
androidx-datastore-preferences = { group = "androidx.datastore", name = "datastore-preferences", version.ref = "datastorePreferences" }
robolectric = { group = "org.robolectric", name = "robolectric", version.ref = "robolectric" }
firebase-bom = { group = "com.google.firebase", name = "firebase-bom", version.ref = "firebaseBom" }
firebase-ai = { group = "com.google.firebase", name = "firebase-ai" }
firebase-appcheck-recaptcha = { group = "com.google.firebase", name = "firebase-appcheck-recaptcha" }
firebase-appcheck-debug = { group = "com.google.firebase", name = "firebase-appcheck-debug" }
firebase-firestore = { group = "com.google.firebase", name = "firebase-firestore" }
firebase-auth = { group = "com.google.firebase", name = "firebase-auth" }
androidx-credentials = { group = "androidx.credentials", name = "credentials", version.ref = "credentials" }
androidx-credentials-play-services = { group = "androidx.credentials", name = "credentials-play-services-auth", version.ref = "credentials" }
googleid = { group = "com.google.android.libraries.identity.googleid", name = "googleid", version.ref = "googleid" }
maps-compose = { group = "com.google.maps.android", name = "maps-compose", version.ref = "mapsCompose" }


[plugins]
android-application = { id = "com.android.application", version.ref = "agp" }
kotlin-compose = { id = "org.jetbrains.kotlin.plugin.compose", version.ref = "kotlin" }
google-devtools-ksp = { id = "com.google.devtools.ksp", version.ref = "googleDevtoolsKsp" }
secrets = { id = "com.google.android.libraries.mapsplatform.secrets-gradle-plugin", version.ref = "secretsGradlePlugin" }
google-services = { id = "com.google.gms.google-services", version.ref = "googleServices" }
```

## Archivo: `public/assets/aistudio/lexiapy_x5f_modelo_x5f_visual__2__841b6a8e.html`

```html
�      ��=�rG��̯(C�p4q�Y�d����1eGlp�V�� �ԗ� 	����l�<�e#��'?Lľl��O�%��U�]}Q����#bwuYYyWV�^qt�O��׃�d4���+�O���?���^r�7R�������(�!c�;����l7�Ø})�wؚ%�x8�|��/Ŝ���<l���V��[;�횝�갧!������\v��"��B�|��P<���G���I <����c�_
�E�=�+FPhrG�g�<�ێj�	?N�}�$P��ݷC�0�=G������[��3��U$B��}�7_d�;�i[��Nb'^�=�3v�Z��E�����lϲMA�P��CϮ�}ˇ����D�>6�Dx"��}�&�c���"�ܖO_�����(���hݬ�mM���30RLY�G�T���
�#l��2eQ���E~��nZ�6����Y�kZ���ߒ��_� ����1�|��&�-�7<���A����ǟ>��ޣ)N��>�#�;թt�Z'��=�����_��(�=�g�!�_��$1K8��'Zxfq�g����9��~�2�~���g���Px���
^���0�����'�����l��8�`'6�F�|��{/y�9>î�Έ�$ܱ_r\a!�3�0H"X	�	��ܣI${���Пq�7`�r�`�W�^��_�¾Fg�b���䏿z�哓��<���:�뤤�I)��^���{_O�  >fB#
jM��0���> ��C�0�2�N����d'���"��8Z��l��1�t����)l坥Ҥ���o �Չ&���Q<�w��Տ�Du#EX��Ǐ~���I�1��։��@�Ч%"�qV��s��H�;wH���C��(	B�r�=�UK������l?dA"�a�[´Cf�ubB��q"���jAH��pn�R� ��Gb%"f 	�X�=�ւ��W0�E("+���&qʳ\����D;��uÉG	L�DL�,+���yW��[t㫟�xq��[�!����< ߐ7���0��R��D�рɟ3�%�0e@�O���{��=�48�4��X�
~��Bw��\߲�);��.,�`�Q�=�<���
<-��	 ��(��rpC��f��	 ��!������ܙM-"��a��É�L�[п~=���ϒЎ�0��\�i�y�F�0���W#rf��V]���� f��A$g�6��z��4p���TBMD��2���w�G+�$�ŀ7��nszL�#��$�V�l3��d��/�����e�%��*������''O�d)�'��0	-�Bxuf@�c���!ll�[�)����cC�a�W�5�cH��f�;�@¶L ���]��ڻ�蘵כ]jb�Y�=��`�}Gm�x6�e�2�/�'.�C,hk��3*eﯱ��6ϨSX�$��3��1?����K�"-1�+rT�����Ә�`�D:
UOj���q;W?ڌO��|jDڲЌJ�a�;�v�TS5U:+*�&縭,���yL��ު�*Bg;@�<z��.��AVP���s��� B��{��[~:iCx,�[�qM��...�7=c����EjR'O�Kix��,����T��G��EB����\�(kCo�����e�9n㿥.`y���x�ƅ�o<z��I,@�z, jΝHh�#� �Y�<��������! k���B� /�t�������\���:2Z��(��C��$�L A(���h)���҉V:kc�w�2=,�����($aB�Sh�����I��u'"4�7�����q`���hW>K�-/��k��Z���\��4$p�h��\� �=z�������d��
:G;�ߺ���H쐥�}T�`��-�/0����� L�G�D�:[�6V�0E��zmf�#�5d�SP���ZE����K�B3�D����/iei�\Ɓ`=�	,퉋�����z>��3�ܶ�:i���d���
�i���C����C�j�O(і+��Y55g\�[ָRS����Wr�@�1iӢ�C�(���R�m{F�c

���}�[sW3[�Y:M��]��)��K�44ųݬ*�T�orYa:����<���s��������A�&�Jz�Թ�L���0mᅁ�e�~n�`J٪�O��:?e(�H��{R+���U���Ȗ�<���Bi��'M6�W_>b���U71��47���E�E�޿�»;�����l���"0hǳ�dx h=�ӑ��ꐙh�a"vu�~!V��`���뜢7��9��F���1b��N{8�5" ,��kw��Aⓔ%n���"�;2�S�sG���O�j��{'�
aH�BWB�RRgu�FR]���0�l��_���3%�H��	ς*@R|�t� =X���|����4��������p��~��>��
�H�Go.��X�Yr�(轡s��#D�A�a<�h�0��VI'.� ��-S�siP���%��	`�<H,�@��\�V6�����$+�SVG��rI��/���Jc���B-��L|��-�V��G���s��D&�.�i�~��vt`��'�D����2���@d�-�$)(䉣���lٝ��b��m��*W.�c̺���Y��^��t��������q��"�-��g������~ά�=����36[tO�y��vg���glc4�=������`�-���w,Yz���[Ǐ� ���p�/ ����-dQu=УM��x��޲|�}�q��z���7�Y���i��O�{����w̞e��$ �_�����M и@��K�p/8V3��);N��8��q6��o�����1i��Ix��e�2�A�C�2���!K�ġ���3l�kn�.��Z���X��[ B޴�hd�~|�k2��"P)Β8`@2��l����^��U }�����`X?sg� D���T��ܥ�f��B�#�q��qF\�pmI��"�����1� K+8@���x�BR|���|�r�E7r[(��ŘY�������4m�����6�6�
�<��(��* Lo�dQ����Q��8]���� G���*����1�/�xw�Q�~�r�!���!�<�u�a/TRL�Y�����:Ue�6�� Ż�w��@�u��}^�G���(NR��d�:~�&R��������hhZf�����L
�_
+�vvǼ��u��5p�?��l�`_���M0#��P�9�����@L"PG^� k#d��ua[!���9�x_�	JH U��"o=�j٣T^*T��,t����.�F���!�t`��X�5P���`&R�E``�B�>E��%ɷ����`�m
���k�/5����p��JLYF��C��;�ǠD;hԢ~�K9Ʃ�����`�n3�0��/�(}z�u����q�1_�G�Z�'۲��	 �`�!Z��~���2��,�3�un��"� <�i�wD��DfH��{���6Qh(��[����
����/k�A�B	��H�{X"�U&=�WD�Tu>�m�Cۦw�m�,nb׀8�֦�(��VI5�<�;�B���	j�0�L��;%?4�q�XX��co�ʹI�U�-!�CT��� zq��2����[��d<� hMDE�V�>�$�j��.���9�C�X�N�eBW�i��{���
v6E���5@���B��hW�#}\��`�+^�<P�����	0�|՝��B���,�z�Y��u�w?�xKԯٽ)Դ���Vtuܠ= ��_tF`����1��1,�_���Տ�ن�LQ����:�S�JO�{9e��Q�%�ǀS���.��4��0D\����=��8�CWy��,��V΢i�W�ѲX0ƶ��ډܢ��#3�R�kB��l7�y����_I����Ү>��B� �H�0MT�fPX��:��.3Xȯ�W��y�;C���+SX�W`���e�Ȑ�rKr՝+��[r�UW^K�r� ᓻ2ם�f'D�&5)UaT�yך��׬h�S#\����^V���{���"ހG�a�f��4d��f�U�r��I�!��o�Ō�����3v���{V#�x������I��M�]�	��� ,���FNH�e�Y)'N鱱�cc2���ׂ�l+��?�� �`2�Щ���a��C�$c�5��,C��}��{&R���rA��@���� ͖�^?K���͙��znHVT��X/ERi7���Z��3	���C5_AD���#!$�ժ��5jz�j:�ġu�c0M������ O�G�2km�L��	*\�ӌ�P�O���X��uF#b3����2���Ĺc�rP��P1zYh�u[���K���4<	�B�w��`I�7����>��� �q��\;>Z�9V�yE����Z��K��tI�A#g^���<�,�j>>$�\�dî�9�[ƮV��\j������!.�i̶�zr��hM���c��[��l�P�v!b�U���E��^�U�G�_!�<D�D�{��<����>����փ����tf��!&:MY���&�����* p�DR'+	>"�]��`_��%��͡�&JH� ���Y��y��NK�#��)KS�`Չ�[���g������[�:_�;��E%�q�♵�n>e���[k$�0��i*G�����;c��T{�g
�eK����Z���"���)�����ܑȜ� p�!����ߩWBy�0�=x�	�4;�@�g�#��BKȰc�lCV��a�0��?�<m�ӳ���U�u��rg���_���W���c<쥎���w_��Yf����dk��!��H���8�V���c@������d��B��A����G�@���0Sǖ��j��L(eI�J ?(�KS�vyS��Zk����s������"��E�YC�m
�xB�g�x�H��g0;�Í(����X���Gk�^7[(Y�M}�^�/�/�P����)�浽 �I����ҕ��uZW&~V�nA%�b�k�]�7�W�2ڎ�[�5R^Ҳ+{��;^��,,�>�|3�)T�����yBi���@�+l�ni�`�ao��J��]x��[�s��Ƹa#��p��J�n�$g�6D9z�e5�S'�d��^Ji<�D_�WP�MƘĈ�Ն�2ן�Y=�f�qT�i]�/����E�X�$>-�X��k#�4@RH#9�Q�� ����}
T_��*(��J)}���<
��A�S �y�����{�C��M`��#��g���Y���� EgS��@������^�Y�Е��>m}�H��dF&�������<\>��-pd��$1�Ih�(PR����Լ��eͣ��8V�g�pO	�c�v�Q�f'���RX�;���Lo��o���Q�>����:Qm��^������C����T�_��s����� cS�ޣ�6�g0Yl�&i����[2�b�<(�(q���.i���b�z�t�YY#�ަ*�kC���㾍��2��M����q/ݢ���Ƀ���oq�(Ov���@�ky���$����s5�ڐ/��:b��.�<�e���%����3�oU+�r�E=��U�c]L���ڙ�ؙq���	~��	gG�o�e��k~�ߑ;�	�u�a�⭺���~G��4E��v�3;�/�ךg=gg�u��u4O�R��N���O=�{{��M�q\ѯ[���	y[00{�r��ڱ�R�j&4l6��#�`Gϵ3�ޤe��(�3�ZS���� )+����dU�*^�m~�ɓ�ly�ˡ�/���tFH��WNDim:V�;�Pi/";q�i4�^��,��Eokۄpp,PSU�|ظ���4H=�J�ŝ�S�\q�����/ &}��jb-X+���.u�uj�ji���f���7B�ұ|0ޟ�':��;X"CRC��%��9�6D�u�k2�8_��t��#Fu˔/~�딆�z2ĵ�j5x6�	���)�3��B�C_����q�W�9�7��,ܒ������k��,��q�W���X�^���%TG#>���Z�W[����x��UF0Ӓ�upK�}��z$�9��x6�aҽ~���c�j��{%�tMj��Yj�_� y�LGǋ�n���5�	sk���p0B��z�(���
	�fk��*��W��vI�՝Ty\l��R���6�c�T�[�
)P1j~���H���T�ES��g��l16l=�(��0t9�����I1�D�&��/�M``��ř��Ⱥث����H��
�Xڂ^gwQT�k��yc�UͲ�~w$@�ά�+@�/�#�E�$߶wS0o6T@����o�s3�~%�YX$/#�[z�8�n��.w�-񜇸o���-�Ǖ�Cu�L�$7T#��9�&�Vy'�K�p�(��^7s��ڸ+Q�u�Ma���A3Y����Hk2k�}9bdF�5���=����|>Y�-wFn���~�t):J8��p|�^;�i�4�^��i,I]�u(I�'�O����Q I��V�HuS~G1�4CG]]�g�R�q��f��YjL�����,0�����ȳ�'ߣ=��~�m�G��$޵�Pޔ�t��[S��U����K)��/�4�B��,=��H�E�q��4W��#�򁤆���d-7O%^�����������h��j}�R��>ֺ�'�]rْ0��0!�,�{��0�Z/����E��V���[���q�DoӴý�@/x�.�+��f1єuR "+��i���&fM=W��a�9��t���v'���x�%�c?��BuA`�AB�����ma_yia~�c:�ҫ�&�t0��6�(��{"�u���TZ5\L[JLL���[]��5j�(�/.⊭w��|60щm:��*��c���V����S��
�P��-�m\{yl���`ۻ��;�Uf���;�#�����=c
�#��v�������)ڦ�ܫ����{ R����R�c�ґ[Q����"�I}UK�pU�*O�)	��� �72�������JV��h2Pd���j���(��'�&0Y\OP.�I����f�ox���?ti�Q�Ǹ����`0�W�����"��~����pۿK/2Cƍ���/@�vd���42�;����ٳP|��^�d�#�v̝��b��z��^�6����ߪF't
���5&�f�&8�.x�;`�cn;@�lv����A�pj��&1��
w�xQ޿������R9�J�(�㑐ei��Cc��4��Tk�ZJ�1��oNF�;z��'��!��t�szk"��̹,BU3�eMLa�d	
���`0�:$�����d��*EI83���C�7QN�mv>t�&J;���Jt?�F�R�%q_�"�2Tih�����Ɂ*T��OC9�v!����LA��l��*�iG��x��es*$g����Y��z�_v#y�I~��f76:x-r���������:�C�aN���o6;XiM�IR�%I�!i�a��`��nbw"(�&����i��:�+��= DN��P6;Fն-�H�4ju>>@�;�
�$eӡ]�Nz��:����ě�8��feUԫl._�`��ͦk?�	�`_c��@�`�����s�
����Ձ������h��7�sT����	��eZG;e��t��J�5��7������7����y�u�g��S����������������x�!������GA�.۲E��_B�:�xn;x}zy%��Ah���z�^���^�%ԍbpu�%8��K��-����{''�����}�
Zf��p�o
����z�~��������M~�uw� p  
```

## Archivo: `settings.gradle.kts`

```kotlin
pluginManagement {
  repositories {
    google {
      content {
        includeGroupByRegex("com\\.android.*")
        includeGroupByRegex("com\\.google.*")
        includeGroupByRegex("androidx.*")
      }
    }
    mavenCentral()
    gradlePluginPortal()
  }
}

plugins { id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0" }

dependencyResolutionManagement {
  repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
  repositories {
    google()
    mavenCentral()
  }
}

rootProject.name = "LexIAPY Chat"

include(":app")
```


---

# Instrucción final de integración para Base44

Con base en el inventario y el código de referencia incluido, realiza primero una auditoría del proyecto actual. No supongas que una clase Android equivale a una función web ya operativa. Identifica sus entradas, salidas, reglas, dependencias, persistencia y errores. Luego implementa la equivalencia funcional en la arquitectura destino, reutilizando endpoints y tablas existentes cuando corresponda.

**No realices una sustitución masiva ni un rediseño.** Entrega un plan de cambios, espera la aprobación si una modificación afecta datos, autenticación o arquitectura, y ejecuta la integración de forma incremental. Al terminar, presenta una matriz de aceptación con pruebas reproducibles y evidencia de cada función.
