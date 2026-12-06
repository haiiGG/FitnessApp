/*
 *  APUNTS AEA2 · MAIN ACTIVITY (punt d'entrada)
 * ------------------------------------------------------------
 *  MainActivity és la primera pantalla que obre Android.
 *  Aquí només preparem Compose i li diem que dibuixi TrainingScreen.
 */
package cat.insbaixcamp.fitnessapp_haiatghaddari

// Imports
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import cat.insbaixcamp.fitnessapp_haiatghaddari.ui.theme.FitnessApp_HaiatGhaddariTheme
import cat.insbaixcamp.fitnessapp_haiatghaddari.ui.screen.TrainingScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        /*
         * enableEdgeToEdge: la app ocupa tota la pantalla, també darrere
         * de la barra d'estat i la barra de navegació.
         */
        enableEdgeToEdge()

        /*
         * setContent és el "setContentView" de Compose.
         * Dins hi ha les funcions @Composable que es dibuixen.
         */
        setContent {
            // El tema defineix colors i tipografia de tota l'app, és com el css.
            FitnessApp_HaiatGhaddariTheme {
                // La pantalla real de la pràctica.
                TrainingScreen()
            }
        }
    }
}
