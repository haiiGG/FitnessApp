/*
 * ============================================================
 *  APUNTS AEA2 · TARGETA D'UN EXERCICI
 * ------------------------------------------------------------
 *  Card + Row: la imatge a l'esquerra i les dades a la dreta.
 *
 *  AsyncImage de Coil 3:
 *    - model = URL de la imatge (exercise.gifUrl).
 *    - placeholder = es veu MENTRE carrega.
 *    - error = es veu si la càrrega FALLA (imatge per defecte).
 *
 *  La imatge per defecte és img_placeholder.xml (una mancuerna).
 * ============================================================
 */
package cat.insbaixcamp.fitnessapp_haiatghaddari.ui.component

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import cat.insbaixcamp.fitnessapp_haiatghaddari.R
import cat.insbaixcamp.fitnessapp_haiatghaddari.data.Exercise

@Composable
fun ExerciseItem(exercise: Exercise) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            /*
             * Imatge de l'exercici.
             * Si la URL falla o no existeix, Coil pinta img_placeholder.
             */
            AsyncImage(
                model = exercise.gifUrl,
                placeholder = painterResource(R.drawable.img_placeholder),
                error = painterResource(R.drawable.img_placeholder),
                fallback = painterResource(R.drawable.img_placeholder),
                contentDescription = exercise.name,
                modifier = Modifier
                    .size(96.dp)
                    .padding(4.dp),
                contentScale = ContentScale.Fit
            )

            // Espai entre la imatge i el text.
            Spacer(Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = exercise.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = "Músculs: " + exercise.bodyParts.joinToString(", "),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )

                Text(
                    text = "Objectiu: " + exercise.targetMuscles.joinToString(", "),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
