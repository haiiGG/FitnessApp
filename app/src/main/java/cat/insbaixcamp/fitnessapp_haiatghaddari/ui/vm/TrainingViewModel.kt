/*
 * ============================================================
 *  APUNTS AEA2 · VIEWMODEL DEL LLISTAT
 * ------------------------------------------------------------
 *  El ViewModel guarda l'estat de la pantalla i parla amb l'API.
 *  La UI (TrainingScreen) només llegeix aquest estat i crida les
 *  seves funcions.
 *
 *  Aquesta versió és la dels apunts del professor:
 *    - una sola funció loadMore(),
 *    - paginació per cursor,
 *    - distinctBy per no repetir exercicis,
 *    - guarda per ignorar respostes antigues.
 * ============================================================
 */
package cat.insbaixcamp.fitnessapp_haiatghaddari.ui.vm

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import cat.insbaixcamp.fitnessapp_haiatghaddari.data.Exercise
import cat.insbaixcamp.fitnessapp_haiatghaddari.data.ExerciseApiClient
import cat.insbaixcamp.fitnessapp_haiatghaddari.data.ExerciseResponse
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

class TrainingViewModel : ViewModel() {

    /*
     * ESTAT QUE LLEGEIX LA UI
     * -----------------------
     * mutableStateOf és l'estat observable de Compose: quan canvia,
     * les funcions @Composable que el llegeixen es tornen a executar.
     *
     * "private set" = des de fora només es pot llegir.
     */
    var exercises by mutableStateOf<List<Exercise>>(emptyList())
        private set
    var isLoading by mutableStateOf(false)
        private set
    var error by mutableStateOf<String?>(null)
        private set
    var hasNextPage by mutableStateOf(true)
        private set

    /*
     * VARIABLES INTERNES
     * ------------------
     * nextCursor: per on continuar la paginació (meta.nextCursor).
     * activeCall: la petició actual, per poder-la cancel·lar.
     */
    private var nextCursor: String? = null
    private var activeCall: Call<ExerciseResponse>? = null

    /*
     * init s'executa en crear el ViewModel: demanem la primera pàgina.
     */
    init {
        loadMore()
    }

    /**
     * Demana la pàgina següent (o la primera si encara no hi ha cursor).
     * La crida el scroll infinit quan l'usuari s'acosta al final.
     */
    fun loadMore() {
        // Guardes: no demanar si ja estem carregant o no hi ha més pàgines.
        if (isLoading || !hasNextPage) return
        isLoading = true
        error = null

        /*
         * getExercises(25, nextCursor):
         *   - 25 exercicis per pàgina (com als apunts),
         *   - nextCursor = null la primera vegada.
         */
        val call = ExerciseApiClient.service.getExercises(25, nextCursor)
        activeCall = call

        /*
         * enqueue() fa la petició en segon pla: no bloquegem la UI.
         * Els callbacks tornen al fil principal.
         */
        call.enqueue(object : Callback<ExerciseResponse> {
            override fun onResponse(
                call: Call<ExerciseResponse>,
                response: Response<ExerciseResponse>
            ) {
                // Si aquesta resposta no és de la petició actual, la ignoro.
                if (call !== activeCall) return

                val body = response.body()
                if (response.isSuccessful && body != null && body.success) {
                    /*
                     * Afegeixo la pàgina nova a la llista que ja tenia.
                     * distinctBy evita duplicats si l'API repeteix algun exercici.
                     */
                    exercises = (exercises + body.data)
                        .distinctBy { it.exerciseId }

                    val cursor = body.meta.nextCursor
                    /*
                     * Només hi ha pàgina següent si l'API ho diu, si el cursor
                     * no és null i si no és el mateix cursor que ja teníem
                     * (això evita un bucle infinit si l'API es queda encallada).
                     */
                    hasNextPage = body.meta.hasNextPage &&
                            cursor != null && cursor != nextCursor
                    nextCursor = cursor
                } else {
                    error = "Error HTTP:${response.code()}"
                }
                isLoading = false
            }

            override fun onFailure(call: Call<ExerciseResponse>, t: Throwable) {
                if (call !== activeCall) return
                // Si l'hem cancel·lada nosaltres, no és un error real.
                if (!call.isCanceled) error = t.message ?: "Error de connexió"
                isLoading = false
            }
        })
    }

    /*
     * onCleared es crida quan el ViewModel es destrueix.
     * Cancel·lo la petició pendent per no filtrar memòria ni callbacks.
     */
    override fun onCleared() {
        activeCall?.cancel()
        super.onCleared()
    }
}
