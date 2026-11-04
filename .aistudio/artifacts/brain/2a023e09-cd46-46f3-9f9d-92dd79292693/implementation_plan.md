# LexiaPy - Asistente Jurídico Paraguayo

Asistente legal inteligente y plataforma de gestión jurídica integral para Paraguay, diseñada con Jetpack Compose y Material 3 para abogados litigantes y ciudadanos. Ofrece consultas jurídicas fundamentadas con IA, buscador de leyes y jurisprudencia nacional, control de expedientes con seguridad criptográfica, agenda de plazos procesales, analítica en tiempo real y exportación en PDF/Excel.

---

## User Review & Critical Decisions

> [!IMPORTANT]
> **Decisiones confirmadas por el usuario en la Fase de Clarificación:**
> - **Perfiles intercambiables:** La interfaz contará con selector rápido entre **Perfil Abogado / Profesional** (herramientas procesales, gestión de expedientes, cálculo de plazos hábiles, jurisprudencia y redacción de escritos) y **Perfil Ciudadano** (consultas de derechos cotidianos como laboral/despido, niñez/asistencia alimenticia, inquilinato y trámites judiciales explicados en lenguaje accesible).
> - **Estilo de IA:** Respuestas técnicas, precisas y fundamentadas citando artículos explícitos del ordenamiento paraguayo (Constitución Nacional, Código Civil, Código Procesal Civil, Código Penal, Código Procesal Penal, Código Laboral, Código de la Niñez y la Adolescencia, etc.).
> - **Paleta visual:** Azul marino institucional profundo (`#0B192C` / `#1E3E62`), blanco puro (`#FFFFFF`) y acentos plata cromada (`#C4D7ED` / `#E0E6ED`), con soporte nativo de modo oscuro/claro.

---

## 1. Overview & Core Concept

- **Qué hace la aplicación:** Proporciona un ecosistema legal integral adaptado a la legislación de la República del Paraguay:
  1. **Chat Asistente Legal con IA:** Motor de análisis normativo paraguayo con streaming, sugerencias rápidas, fundamentación técnica y plantilla de borradores legales.
  2. **Buscador Inteligente de Leyes y Jurisprudencia:** Base de datos legal paraguaya estructurada con filtros por fuero (Civil, Penal, Laboral, Niñez, Constitucional) y búsqueda por texto/artículo.
  3. **Gestión Documental y Expedientes:** Registro completo de causas (carátula, juzgado, secretaría, estado procesal, cliente, contraparte, notas de secretaría y documentos protegidos).
  4. **Calendario Judicial y Plazos:** Monitoreo de plazos procesales en días hábiles judiciales con cálculo automático de perención/vencimientos y alertas push.
  5. **Analítica en Tiempo Real & Exportaciones:** Dashboard de rendimiento del despacho, estadísticas de casos y generador de reportes exportables a PDF y formato Excel/CSV.
  6. **Ciberseguridad y Privacidad:** Bóveda de seguridad con bloqueo por PIN/Biometría, simulación de cifrado E2EE (AES-256) para documentos confidenciales y autenticación multifactor (MFA).

- **Público Objetivo:**
  - *Abogados y Procuradores:* Monitoreo ágil de causas judiciales en Asunción y circunscripciones del interior, cómputo de términos procesales y redacción fundamentada.
  - *Ciudadanos:* Orientación legal confiable, cálculo de liquidaciones laborales y guía sobre trámites en el Poder Judicial.

---

## 2. User Experience & Visual Design

### Flujos Principales de Usuario

```
┌────────────────────────────────────────────────────────────────────────┐
│                        LexiaPy - Pantalla Principal                    │
├────────────────────────────────────────────────────────────────────────┤
│ [TopBar]: Logo LexiaPy + Selector Perfil (Abogado/Ciudadano) + Modo Oscuro│
├────────────────────────────────────────────────────────────────────────┤
│ [Dashboard Hero]: Resumen de Plazos Críticos + Búsqueda Rápida Leyes   │
├────────────────────────────────────────────────────────────────────────┤
│ [Barra de Navegación M3]:                                              │
│  [1. Asistente IA]  [2. Leyes/Juris]  [3. Expedientes]  [4. Calendario]│
│  [5. Analítica & Reportes]                                             │
└────────────────────────────────────────────────────────────────────────┘
```

1. **Flujo Asistente Legal IA:**
   - El usuario ingresa una consulta (o selecciona un prompt sugerido: *"¿Cómo se computa el plazo para apelar en el proceso ordinario civil paraguayo?"*, *"Cálculo de indemnización por despido injustificado Art. 91 Código Laboral"*).
   - Respuestas en streaming con citas legales exactas, opción de copiar, compartir y botón para *"Generar Borrador de Escrito"*.

2. **Flujo Explorador de Leyes y Jurisprudencia:**
   - Pestañas organizadas por Códigos (Constitución, Civil, Procesal Civil, Penal, Procesal Penal, Laboral, Niñez) y Fallos de la Corte Suprema de Justicia (CSJ).
   - Filtros instantáneos por palabra clave, artículo y materia.

3. **Flujo Gestión de Expedientes & Bóveda Segura:**
   - Lista interactiva con filtros por estado: *En Trámite, Autos para Sentencia, Apelación, Concluido, Plazo Urgente*.
   - Detalle de expediente: Carátula completa, juzgado/secretaría, historial de actuaciones, documentos adjuntos con sello de cifrado AES-256 e indicador de integridad.
   - Creación y edición de causas con validación de campos obligatorios.

4. **Flujo Calendario Procesal & Plazos Judiciales:**
   - Vista semanal/mensual con marcas de plazos fatales (rojo), plazos ordinarios (azul marino) y audiencias (plata/ámbar).
   - Calculadora de plazos en días hábiles (excluyendo feriados y feria judicial de Paraguay).

5. **Flujo Analítica, Reportes & Exportación:**
   - Gráficos en tiempo real de carga laboral por fuero y estado de causas.
   - Botones directos para exportar el reporte consolidado a PDF (formato imprimible) y Excel (CSV estructurado).

6. **Flujo de Seguridad & MFA:**
   - Modal de autenticación multifactor con código de verificación y opción de bloqueo por PIN de seguridad judicial para proteger expedientes sensibles.

### Identidad Visual y Paleta de Colores

- **Tema Claro:**
  - `primary`: `#0B192C` (Azul Marino Institucional)
  - `onPrimary`: `#FFFFFF`
  - `secondary`: `#1E3E62` (Azul Noche Profesional)
  - `tertiary`: `#4F6F8C` (Plata Cromada Azulada)
  - `surface`: `#F8FAFC` (Blanco Humo Nítido)
  - `surfaceVariant`: `#E8EEF5` (Gris Plata Suave)
  - `outline`: `#CBD5E1` (Borde Metálico)
- **Tema Oscuro:**
  - `primary`: `#93B5D9` (Plata Azulada Luminosa)
  - `onPrimary`: `#0B192C`
  - `surface`: `#070F1A` (Azul Marino Profundo)
  - `surfaceVariant`: `#132238` (Contenedor de Tarjetas Elevado)
  - `outline`: `#334E68`

---

## 3. Key Product Decisions & Trade-Offs

- **Persistencia Local Robusta con Room + Base Normativa Precisa:**
  - *Decisión:* Arquitectura local offline-first con SQLite (Room) enriquecida con biblioteca curada de leyes paraguayas y jurisprudencia, garantizando disponibilidad total aún sin conexión en tribunales o juzgados con baja señal.
  - *Razón:* Los abogados en tribunales paraguayos frecuentemente experimentan caídas de señal; la disponibilidad instantánea de expedientes y leyes locales es prioritaria.
- **Motor Dual de Inteligencia Artificial:**
  - *Decisión:* Integración con Firebase AI Logic / Gemini cuando hay conectividad de red, complementada con motor de asistencia jurídica experta con indexación de artículos y normativa legal nacional para consultas inmediatas.
- **Exportación Limpia de Documentos:**
  - *Decisión:* Generación de archivos CSV compatibles directamente con Excel y vista de impresión/PDF formateada nativa de Android (`PrintManager` / HTML a PDF estilizado).

---

## 4. Technical Architecture & Data Strategy

### Diagrama de Arquitectura del Sistema

```
┌────────────────────────────────────────────────────────────────────────┐
│                              UI LAYER                                  │
│  MainActivity ── Navigation Bar / Navigation Rail                      │
│  ├─ LexiaChatScreen (Consultas IA, Streaming, Citas Legales)           │
│  ├─ LawSearchScreen (Buscador Leyes, Códigos, Fallos CSJ)              │
│  ├─ CasesScreen (Expedientes, Bóveda Cifrada, Filtros de Estado)       │
│  ├─ CalendarScreen (Plazos Procesales, Días Hábiles, Notificaciones)   │
│  ├─ AnalyticsScreen (Métricas en Tiempo Real, Exportar PDF / Excel)    │
│  └─ SecurityDialog (MFA, PIN Judicial, Ajustes Criptográficos)         │
└───────────────────────────────────┬────────────────────────────────────┘
                                    │ StateFlow / Actions
┌───────────────────────────────────▼────────────────────────────────────┐
│                           VIEWMODEL LAYER                              │
│  ├─ LegalAssistantViewModel (Gestión de Chat, Prompts, IA)             │
│  ├─ CasesViewModel (CRUD Expedientes, Cifrado, Filtros, Búsqueda)      │
│  ├─ LawDatabaseViewModel (Buscador Normativo y Jurisprudencia)         │
│  ├─ CalendarViewModel (Cálculo de Plazos, Notificaciones)              │
│  └─ SecurityAndExportViewModel (MFA, PIN, Exportar PDF/Excel, Métricas)│
└───────────────────────────────────┬────────────────────────────────────┘
                                    │ Flow / Coroutines
┌───────────────────────────────────▼────────────────────────────────────┐
│                          DATA & REPOSITORY                             │
│  ├─ AppDatabase (Room):                                                │
│  │    ├─ CaseEntity (Expedientes con estado, carátula, fuero, cifrado) │
│  │    ├─ DeadlineEntity (Plazos procesales y recordatorios)            │
│  │    └─ DocumentEntity (Metadatos de documentos y hash de seguridad)  │
│  ├─ ParaguayanLawRepository (Base de datos exhaustiva de leyes PY)     │
│  ├─ DocumentExporter (Generación de PDF profesional y Excel CSV)       │
│  └─ SecurityManager (Simulación AES-256, Hashing SHA-256, MFA Token)   │
└────────────────────────────────────────────────────────────────────────┘
```

### Entidades y Modelos de Datos

1. **`CaseEntity` (Expediente):**
   - `id: String`, `caseNumber: String` (ej. "N° 142/2026")
   - `title: String` (Carátula, ej. "Juan Pérez c/ Constructora Asunción S.A. s/ Indemnización")
   - `court: String` (Juzgado de 1ra Instancia en lo Civil y Comercial del 3er Turno)
   - `secretary: String` (Secretaría N° 5)
   - `clientName: String`, `counterpartyName: String`
   - `caseStatus: CaseStatus` (`EN_TRAMITE`, `AUTOS_PARA_SENTENCIA`, `APELACION`, `CONCLUIDO`, `PLAZO_URGENTE`)
   - `legalField: LegalField` (`CIVIL_COMERCIAL`, `PENAL`, `LABORAL`, `NINEZ_ADOLESCENCIA`, `CONTENCIOSO`)
   - `isEncrypted: Boolean`, `updatedAt: Long`

2. **`DeadlineEntity` (Plazo Judicial):**
   - `id: String`, `caseId: String`, `title: String` (ej. "Contestar Traslado de Excepciones")
   - `dueDate: Long`, `isFatal: Boolean`, `isCompleted: Boolean`
   - `businessDaysRemaining: Int`

3. **`ParaguayanLaw` (Normativa y Jurisprudencia):**
   - `id: String`, `codeOrLaw: String` (ej. "Código Procesal Civil - Ley 1337/88")
   - `articleNumber: String`, `title: String`, `content: String`, `jurisprudenceNotes: String`

---

## 5. Sequential Execution Plan

1. **Actualización de Metadatos y Dependencias:**
   - Asignar nombre oficial "LexiaPy - Asistente Jurídico" y descripción en `metadata.json` y `strings.xml`.
   - Verificar y configurar dependencias requeridas (Room, Material Icons Extended, etc.).
2. **Capa de Datos y Modelos:**
   - Implementar DAOs y Database de Room para expedientes, plazos y documentos.
   - Implementar repositorio estructurado de Legislación Paraguaya y Jurisprudencia CSJ.
   - Implementar módulo criptográfico (hashing, simulación AES-256, validador MFA) y exportador (PDF/Excel).
3. **Capa de Lógica de Negocio (ViewModels):**
   - Crear ViewModels con `MutableStateFlow` para Chat con IA paraguaya, gestión de causas, agenda procesal y reportes.
4. **Diseño de Interfaz M3 (Composables):**
   - Crear sistema de diseño temático en `Color.kt` y `Theme.kt` (Azul marino, blanco, plata cromada, modo oscuro/claro).
   - Implementar vistas de Chat, Explorador de Leyes, Expedientes, Calendario Judicial, Analítica y Diálogos de Seguridad.
5. **Verificación:**
   - Compilar el proyecto con `compile_applet` garantizando compilación sin errores.
