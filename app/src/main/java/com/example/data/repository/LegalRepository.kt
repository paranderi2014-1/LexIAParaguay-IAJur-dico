package com.example.data.repository

import com.example.data.local.CaseEntity
import com.example.data.local.DeadlineEntity
import com.example.data.local.LexiaDao
import com.example.data.model.LawArticle
import com.example.data.model.LegalField
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first

class LegalRepository(private val dao: LexiaDao) {

    val allCases: Flow<List<CaseEntity>> = dao.getAllCases()
    val allDeadlines: Flow<List<DeadlineEntity>> = dao.getAllDeadlines()

    suspend fun seedInitialDataIfNeeded() {
        val existingCases = dao.getAllCases().first()
        if (existingCases.isEmpty()) {
            dao.insertCases(ParaguayanLawData.sampleInitialCases)
        }
        val existingDeadlines = dao.getAllDeadlines().first()
        if (existingDeadlines.isEmpty()) {
            dao.insertDeadlines(ParaguayanLawData.sampleInitialDeadlines)
        }
    }

    suspend fun addCase(caseEntity: CaseEntity) {
        dao.insertCase(caseEntity)
    }

    suspend fun updateCase(caseEntity: CaseEntity) {
        dao.updateCase(caseEntity)
    }

    suspend fun deleteCase(caseEntity: CaseEntity) {
        dao.deleteCase(caseEntity)
    }

    suspend fun addDeadline(deadline: DeadlineEntity) {
        dao.insertDeadline(deadline)
    }

    suspend fun toggleDeadlineCompleted(deadline: DeadlineEntity) {
        dao.setDeadlineCompleted(deadline.id, !deadline.isCompleted)
    }

    suspend fun deleteDeadline(deadline: DeadlineEntity) {
        dao.deleteDeadline(deadline)
    }

    fun getAllLaws(): List<LawArticle> {
        return ParaguayanLawData.paraguayanLaws
    }

    fun searchLaws(query: String, fieldFilter: LegalField?): List<LawArticle> {
        val laws = ParaguayanLawData.paraguayanLaws
        return laws.filter { law ->
            val matchesField = fieldFilter == null || law.field == fieldFilter
            val matchesQuery = if (query.isBlank()) true else {
                law.title.contains(query, ignoreCase = true) ||
                law.articleNumber.contains(query, ignoreCase = true) ||
                law.codeName.contains(query, ignoreCase = true) ||
                law.content.contains(query, ignoreCase = true) ||
                (law.jurisprudenceQuote?.contains(query, ignoreCase = true) == true)
            }
            matchesField && matchesQuery
        }
    }

    fun generateLegalResponse(
        prompt: String,
        isProfessionalProfile: Boolean
    ): LegalAssistantResponse {
        val lowerPrompt = prompt.lowercase()

        // 1. Plazo procesal / contestación / apelación
        if (lowerPrompt.contains("plazo") || lowerPrompt.contains("apela") || lowerPrompt.contains("contesta") || lowerPrompt.contains("cómputo")) {
            val citations = listOf("Art. 145 C.P.C. (Cómputo en días hábiles)", "Art. 396 C.P.C. (Traslado 18 días)", "Art. 417 C.P.C. (Apelación ordinaria)")
            val text = if (isProfessionalProfile) {
                """
                FUNDAMENTACIÓN JURÍDICA SEGÚN DERECHO PROCESAL PARAGUAYO:
                
                1. CÓMPUTO DE TÉRMINOS (Art. 145 Ley 1337/88):
                En el ordenamiento procesal paraguayo, los plazos fijados en días se computan únicamente en DÍAS HÁBILES JUDICIALES. Comienzan a correr al día hábil siguiente a la notificación por cédula (física o electrónica).
                
                2. TRASLADO DE LA DEMANDA (Art. 396 C.P.C.):
                En el juicio de conocimiento ordinario, el plazo para contestar la demanda y oponer excepciones de previo y especial pronunciamiento es de 18 DÍAS HÁBILES improrrogables y perentorios.
                
                3. RECURSO DE APELACIÓN (Arts. 395 y 417 C.P.C.):
                El plazo para interponer recurso de apelación contra sentencia definitiva en juicio ordinario es de 5 DÍAS HÁBILES ante el juzgado de primera instancia, debiendo expresar agravios dentro de 9 DÍAS en alzada.
                
                ADVERTENCIA PROCESAL: La feria judicial y los asuetos declarados por la CSJ suspenden el curso de los plazos comunes e individuales.
                """.trimIndent()
            } else {
                """
                PLAZOS JUDICIALES EN PARAGUAY:
                
                • ¿Cómo se cuentan los días? En los juzgados de Paraguay solo se cuentan los días hábiles (de lunes a viernes en los que el tribunal atiende). No cuentan sábados, domingos ni feriados.
                • El reloj empieza a correr al día siguiente de recibir la notificación judicial.
                • Si recibiste una demanda civil ordinaria, tenés 18 días hábiles para responder con un abogado matriculado.
                • Si una sentencia te perjudicó, el plazo para apelar es de 5 días hábiles.
                """.trimIndent()
            }
            return LegalAssistantResponse(
                text = text,
                citations = citations,
                suggestedFollowUps = listOf("¿Qué pasa si vence el plazo sin contestar?", "¿Cuáles son las excepciones previas del Art. 403?")
            )
        }

        // 2. Despido / Laboral / Indemnización / Aguinaldo
        if (lowerPrompt.contains("despido") || lowerPrompt.contains("laboral") || lowerPrompt.contains("indemniz") || lowerPrompt.contains("aguinaldo") || lowerPrompt.contains("trabajador")) {
            val citations = listOf("Art. 91 Ley 213/93 (Indemnización por despido)", "Art. 87 Ley 213/93 (Preaviso legal)", "Art. 243 Ley 213/93 (Aguinaldo navideño)")
            val text = if (isProfessionalProfile) {
                """
                RÉGIMEN DE DESPIDO INJUSTIFICADO Y CRÉDITOS LABORALES (LEY 213/93):
                
                1. INDEMNIZACIÓN POR DESPIDO INJUSTIFICADO (Art. 91):
                El empleador que despida sin justa causa debe abonar 15 DÍAS DE SALARIO por cada año de antigüedad o fracción superior a 6 meses. Se calcula sobre el promedio de remuneraciones devengadas en los últimos 6 meses.
                
                2. PREAVISO OMITIDO (Art. 87 y 90):
                - Hasta 1 año de servicio: 30 días de salario.
                - De 1 a 5 años: 45 días de salario.
                - De 5 a 10 años: 60 días de salario.
                - Más de 10 años: 90 días de salario (aplica además régimen de estabilidad laboral absoluta Art. 94).
                
                3. AGUINALDO PROPORCIONAL (Art. 243):
                Doceava parte (1/12) del total de sueldos y beneficios salariales percibidos durante el año calendario hasta la fecha de egreso. Es inembargable y de crédito preferente.
                """.trimIndent()
            } else {
                """
                DERECHOS LABORALES ANTE DESPIDO EN PARAGUAY:
                
                • Indemnización por antigüedad: Si te despidieron sin causa justificada, te corresponden 15 días de salario por cada año trabajado (o si tenés más de 6 meses trabajados).
                • Preaviso: La empresa debía avisarte con anticipación (entre 30 y 90 días según tu antigüedad) o pagarte el sueldo de esos días si no te avisó.
                • Aguinaldo proporcional: Te corresponde cobrar la parte proporcional del aguinaldo devengado en el año hasta el último día trabajado.
                • Vacaciones proporcionales no gozadas: También deben ser abonadas en tu liquidación final.
                """.trimIndent()
            }
            return LegalAssistantResponse(
                text = text,
                citations = citations,
                suggestedFollowUps = listOf("Generar borrador de demanda laboral", "¿Cómo se prueba el despido indirecto?")
            )
        }

        // 3. Niñez / Asistencia alimenticia / Cuota
        if (lowerPrompt.contains("alimento") || lowerPrompt.contains("niñ") || lowerPrompt.contains("hijo") || lowerPrompt.contains("menor") || lowerPrompt.contains("cuota")) {
            val citations = listOf("Art. 93 Ley 1680/01 (Deber de asistencia alimenticia)", "Art. 97 CNA (Fijación provisoria y retención salarial)")
            val text = if (isProfessionalProfile) {
                """
                JUICIO DE ASISTENCIA ALIMENTICIA (CÓDIGO DE LA NIÑEZ Y ADOLESCENCIA - LEY 1680/01):
                
                1. OBLIGACIÓN LEGAL Y PROVISORIEDAD (Art. 93 y 97):
                El progenitor no conviviente debe contribuir a la manutención, salud, educación y vivienda del menor. Con la simple acreditación del vínculo filial (certificado de nacimiento), el juzgado dicta de oficio o a petición la FIJACIÓN PROVISORIA DE ALIMENTOS.
                
                2. MEDIDA CAUTELAR DE EMBARGO SALARIAL:
                El juez librará oficio directo a la patronal u organismo pagador para el descuento por planilla bancaria de hasta el 50% de los ingresos totales ordinarios y extraordinarios del alimentante (límite máximo legal protegido).
                
                3. INCUMPLIMIENTO Y REGISTRO DE DEUDORES:
                El atraso reiterado habilita la inscripción en el REDAM (Registro de Deudores Alimentarios Morosos) y la remisión de antecedentes al Ministerio Público por supuesto hecho de incumplimiento del deber legal alimentario (Art. 225 Código Penal).
                """.trimIndent()
            } else {
                """
                GUÍA DE CUOTA ALIMENTARIA EN PARAGUAY:
                
                • ¿Quién debe pagar? El padre o la madre que no vive con el menor debe aportar para su comida, vestimenta, educación y salud.
                • ¿Cómo se pide? Con el certificado de nacimiento de tu hijo/a se presenta una demanda ante el Juzgado de la Niñez y la Adolescencia (no se pagan tasas judiciales).
                • Descuento directo: El juez puede ordenar que se descuente directamente del sueldo del progenitor y se deposite en una cuenta judicial en el BNF a tu nombre.
                • ¿Cuánto se suele fijar? Depende de las necesidades del menor y los ingresos del demandado, habitualmente entre un 15% y 30% por hijo, con un tope máximo del 50% por todos los hijos.
                """.trimIndent()
            }
            return LegalAssistantResponse(
                text = text,
                citations = citations,
                suggestedFollowUps = listOf("¿Qué documentos necesito para iniciar la demanda?", "Generar solicitud de alimentos provisorios")
            )
        }

        // 4. Borrador / Redacción de escrito
        if (lowerPrompt.contains("borrador") || lowerPrompt.contains("redactar") || lowerPrompt.contains("escrito") || lowerPrompt.contains("modelo")) {
            val draft = """
            OBJETO: CONTESTAR TRASLADO DE DEMANDA ORDINARIA Y OPONER EXCEPCIÓN DE PRESCRIPCIÓN LIBERATORIA.

            SEÑOR JUEZ DE PRIMERA INSTANCIA EN LO CIVIL Y COMERCIAL:

            [NOMBRE DEL ABOGADO], con matrícula de la C.S.J. N° [XXXX], en nombre y representación de [NOMBRE DEL CLIENTE], conforme al testimonio de poder general que se adjunta, constituyendo domicilio procesal físico en [DIRECCIÓN, ASUNCIÓN] y domicilio electrónico en la casilla [CORREO/PORTAL CSJ], en los autos caratulados: "[CARÁTULA DEL JUICIO]", a V.S. respetuosamente digo:

            I. OBJETO:
            Que, en tiempo y forma oportuna, conforme a lo establecido en los Arts. 145 y 396 del Código Procesal Civil, vengo a contestar el traslado de la demanda ordinaria promovida en contra de mi mandante, solicitando desde ya su íntegro rechazo con expresa imposición de costas.

            II. DE LAS EXCEPCIONES PREVIAS (Art. 403 inc. g CPC):
            Que, con carácter de previo y especial pronunciamiento, vengo a oponer formal EXCEPCIÓN DE PRESCRIPCIÓN LIBERATORIA de la acción entablada, fundada en lo preceptuado en el Art. 659 del Código Civil Paraguayo, habiendo transcurrido con creces el término legal sin que la actora haya ejercido válidamente su derecho.

            III. PETITORIO:
            1. Tenerme por presentado y por constituido el domicilio procesal señalado.
            2. Tener por contestada la demanda en los términos del presente escrito.
            3. Dar traslado de la excepción de prescripción a la parte contraria.
            4. Oportunamente, hacer lugar a la excepción de prescripción con costas, declarando extinguida la presente acción.

            PROVEER DE CONFORMIDAD,
            SERÁ JUSTICIA.

            ____________________________
            Firma y Sello del Profesional
            """.trimIndent()
            return LegalAssistantResponse(
                text = draft,
                citations = listOf("Art. 396 CPC (Traslado demanda)", "Art. 403 inc. g CPC (Excepción de prescripción)", "Art. 659 Código Civil"),
                isDraftTemplate = true,
                suggestedFollowUps = listOf("Copiar escrito al portapapeles", "¿Cómo fundar el hecho de la prescripción?")
            )
        }

        // 5. Default General Response grounded in Paraguayan Law
        val citations = listOf("Art. 137 Constitución Nacional de 1992", "Art. 16 Defensa en Juicio", "Leyes Vigentes de la República del Paraguay")
        val generalText = if (isProfessionalProfile) {
            """
            RESPUESTA LEGAL ASISTIDA - LEGISLACIÓN DE LA REPÚBLICA DEL PARAGUAY:
            
            Ha consultado sobre: "${prompt.trim()}".
            
            Para abordar esta cuestión bajo el marco jurídico paraguayo vigente:
            1. FUNDAMENTO NORMATIVO: En virtud del principio de jerarquía constitucional (Art. 137 C.N.), toda interpretación debe armonizarse con las garantías del debido proceso y la legislación codificada pertinente (Código Civil, Procesal Civil, Penal, Laboral o de la Niñez).
            2. VÍA PROCESAL RECOMENDADA: Debe verificarse la competencia del juzgado por materia y territorio (Capital o circunscripciones judiciales del interior).
            3. PRESERVACIÓN DE PLAZOS: Verifique la fecha de notificación fehaciente para evitar la perención de instancia (Art. 172 C.P.C.) o la caducidad del derecho de acción.
            
            Puede solicitar la redacción de un borrador procesal, liquidación de haberes laborales o la jurisprudencia específica del caso.
            """.trimIndent()
        } else {
            """
            CONSULTA JURÍDICA ORIENTATIVA (PARAGUAY):
            
            Sobre tu pregunta: "${prompt.trim()}"
            
            En Paraguay, las leyes garantizan que cualquier ciudadano tiene derecho a ser escuchado en juicio y a defender sus derechos e intereses.
            
            • Pasos sugeridos:
              1. Reunir todas las pruebas documentales (contratos, recibos, pagarés, capturas de mensajes, actas notariales).
              2. Conocer los plazos: Muchas acciones legales prescriben con el paso de los meses o años.
              3. Consultar con un profesional habilitado por la Corte Suprema de Justicia para iniciar la gestión o mediación prejudicial.
            """.trimIndent()
        }

        return LegalAssistantResponse(
            text = generalText,
            citations = citations,
            suggestedFollowUps = listOf("¿Cuál es el plazo para demandar?", "¿Cómo redactar un escrito formal?")
        )
    }
}

data class LegalAssistantResponse(
    val text: String,
    val citations: List<String>,
    val isDraftTemplate: Boolean = false,
    val suggestedFollowUps: List<String> = emptyList()
)
