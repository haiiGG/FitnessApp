/*
 * ============================================================
 *  APUNTS AEA2 · MODELS DE DADES
 * ------------------------------------------------------------
 *  Aquestes classes representen el JSON que retorna l'API.
 *  Gson les omple automàticament: el nom de cada propietat ha
 *  de coincidir amb el camp del JSON.
 *
 *  Exemple de resposta:
 *  {
 *    "success": true,
 *    "meta": { "total": 1500, "hasNextPage": true, "nextCursor": "..." },
 *    "data": [ { "exerciseId": "...", "name": "...", "gifUrl": "..." } ]
 *  }
 * ============================================================
 */
package cat.insbaixcamp.fitnessapp_haiatghaddari.data

/**
 * Un exercici del catàleg.
 *
 * Només declarem els camps que ens interessen; si l'API en retorna
 * més (per exemple secondaryMuscles), Gson els ignora.
 */
data class Exercise(
    val exerciseId: String,        // identificador únic (clau per a la LazyColumn)
    val name: String,              // nom de l'exercici
    val gifUrl: String,            // URL de la imatge/GIF de l'exercici
    val bodyParts: List<String>,   // zona del cos
    val equipments: List<String>,  // material necessari
    val targetMuscles: List<String>, // múscul principal
    val instructions: List<String> // passos (no els mostrem a la targeta)
)

/**
 * Metadades de paginació.
 *
 * L'API no retorna tots els exercicis de cop: en retorna una pàgina
 * i ens dona un cursor per demanar la següent.
 */
data class ExerciseMeta(
    val total: Int = 0,             // total d'exercicis existents
    val hasNextPage: Boolean = false, // hi ha pàgina següent?
    val nextCursor: String? = null  // cursor per a la pàgina següent
)

/**
 * Resposta completa de l'API: success + meta + data.
 */
data class ExerciseResponse(
    val success: Boolean = false,
    val meta: ExerciseMeta = ExerciseMeta(),
    val data: List<Exercise> = emptyList()
)
