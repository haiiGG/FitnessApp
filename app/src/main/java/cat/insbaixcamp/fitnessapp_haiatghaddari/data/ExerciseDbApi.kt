/*
 * ============================================================
 *  APUNTS AEA2 · INTERFÍCIE DE L'API (Retrofit)
 * ------------------------------------------------------------
 *  Retrofit converteix aquesta interfície en una implementació
 *  real que fa peticions HTTP. Nosaltres només declarem els
 *  mètodes amb anotacions.
 *
 *  Endpoint real:
 *    GET https://oss.exercisedb.dev/api/v1/exercises?limit=25&after=CURSOR
 * ============================================================
 */
package cat.insbaixcamp.fitnessapp_haiatghaddari.data

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

interface ExerciseDbApi {

    /**
     * Demana una pàgina d'exercicis.
     *
     * @GET indica el camí relatiu (s'afegeix a la baseUrl del client).
     * @Query("limit") fixa quants exercicis volem per pàgina.
     * @Query("after") afegeix el cursor de paginació.
     *
     * Si after és null, Retrofit no afegeix el paràmetre i l'API
     * retorna la primera pàgina.
     *
     * Retornem Call<ExerciseResponse> per poder executar la petició
     * de manera asíncrona amb enqueue().
     */
    @GET("api/v1/exercises")
    fun getExercises(
        @Query("limit") limit: Int = 25,
        @Query("after") after: String? = null
    ): Call<ExerciseResponse>

    /**
     * Cerca exercicis pel nom (no la fem servir en aquesta pantalla,
     * però la deixem preparada com als apunts).
     */
    @GET("api/v1/exercises/search")
    fun searchExercises(
        @Query("Search") query: String
    ): Call<ExerciseResponse>
}
