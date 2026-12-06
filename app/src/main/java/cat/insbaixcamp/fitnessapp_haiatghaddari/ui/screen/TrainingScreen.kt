/*
 * ============================================================
 *  APUNTS AEA2 · PANTALLA DEL LLISTAT (LazyColumn)
 * ------------------------------------------------------------
 *  Aquí hi ha:
 *    - La LazyColumn que mostra els exercicis.
 *    - La detecció que l'usuari arriba al final (scroll infinit).
 *    - El spinner mentre es carrega una pàgina.
 *    - El missatge d'error amb botó de reintent.
 *
 *  Aquesta implementació segueix la dels apunts del professor:
 *    - derivedStateOf per calcular si estem a prop del final,
 *    - LaunchedEffect per demanar la pàgina següent,
 *    - marge de 6 targetes abans del final.
 * ============================================================
 */
package cat.insbaixcamp.fitnessapp_haiatghaddari.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import cat.insbaixcamp.fitnessapp_haiatghaddari.ui.component.ExerciseItem
import cat.insbaixcamp.fitnessapp_haiatghaddari.ui.vm.TrainingViewModel

@Composable
fun TrainingScreen(
    // viewModel() crea el ViewModel i el conserva mentre visqui la pantalla.
    viewModel: TrainingViewModel = viewModel()
) {
    /*
     * rememberLazyListState() guarda la posició del scroll.
     */
    val listState = rememberLazyListState()

    /*
     * ------------------------------------------------------------
     *  DETECCIÓ DEL FINAL DE LA LLISTA (scroll infinit)
     * ------------------------------------------------------------
     * derivedStateOf només recalcula quan canvien les dades que llegeix
     * (posició visible i nombre d'exercicis). Així no feim feina de més
     * a cada recomposició.
     *
     * nearEnd = true quan l'últim element visible arriba a 6 targetes
     * del final (el mateix marge que fa servir el professor).
     */
    val nearEnd by remember(listState, viewModel) {
        derivedStateOf {
            val lastVisible = listState.layoutInfo
                .visibleItemsInfo.lastOrNull()?.index ?: -1
            val total = viewModel.exercises.size
            total > 0 && lastVisible >= 0 && lastVisible >= total - 6
        }
    }

    /*
     * LaunchedEffect s'executa quan canvia algun dels seus paràmetres:
     *   - nearEnd: hem arribat a prop del final,
     *   - size: ha arribat una pàgina nova,
     *   - isLoading / error: ha canviat l'estat de la càrrega.
     *
     * Si estem a prop del final i no hi ha cap petició en curs ni error,
     * demanam la pàgina següent automàticament.
     */
    LaunchedEffect(
        nearEnd,
        viewModel.exercises.size,
        viewModel.isLoading,
        viewModel.error
    ) {
        if (nearEnd && !viewModel.isLoading && viewModel.error == null) {
            viewModel.loadMore()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text(
            text = "Entrenament & Exercicis",
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(bottom = 12.dp)
        )

        /*
         * LazyColumn: només crea les targetes que es veuen (o quasi).
         */
        LazyColumn(
            state = listState,
            verticalArrangement = Arrangement.spacedBy(12.dp),
            contentPadding = PaddingValues(bottom = 16.dp)
        ) {
            /*
             * items + key: Compose identifica cada targeta pel seu id,
             * així no barreja l'estat quan s'afegeixen elements.
             */
            items(
                items = viewModel.exercises,
                key = { it.exerciseId }
            ) { exercise ->
                ExerciseItem(exercise)
            }

            /*
             * Footer: spinner mentre arriba la pàgina següent.
             */
            if (viewModel.isLoading) {
                item {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }

            /*
             * Footer: error + botó per tornar a provar.
             */
            viewModel.error?.let { message ->
                item {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = message,
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(Modifier.height(8.dp))
                        Button(
                            onClick = { viewModel.loadMore() },
                            shape = RoundedCornerShape(12.dp),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = MaterialTheme.colorScheme.primary
                            )
                        ) {
                            Text("Tornar a provar")
                        }
                    }
                }
            }
        }
    }
}
