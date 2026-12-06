/*
 * ============================================================
 *  APUNTS AEA2 · CLIENT RETROFIT
 * ------------------------------------------------------------
 *  Aquest objecte configura Retrofit una sola vegada i crea
 *  la implementació de ExerciseDbApi.
 *
 *  object = singleton: només existeix una instància.
 * ============================================================
 */
package cat.insbaixcamp.fitnessapp_haiatghaddari.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object ExerciseApiClient {

    private val retrofit = Retrofit.Builder()
        // URL base de l'API. Ha d'acabar amb "/".
        .baseUrl("https://oss.exercisedb.dev/")
        // GsonConverterFactory converteix el JSON en els nostres data class.
        .addConverterFactory(
            GsonConverterFactory.create()
        )
        .build()

    /*
     * Retrofit crea una classe que implementa ExerciseDbApi a partir
     * de les anotacions (@GET, @Query...). No escrivim nosaltres el
     * codi de la petició HTTP: el genera Retrofit.
     */
    val service: ExerciseDbApi =
        retrofit.create(ExerciseDbApi::class.java)
}
