/*
 * ============================================================
 *  APUNTS AEA2 · TEMA DE L'APP
 * ------------------------------------------------------------
 *  MaterialTheme rep tres coses:
 *    - colorScheme: els colors (clar o fosc).
 *    - typography: els estils de text.
 *    - content: la resta de la UI.
 *
 *  Tots els components (@Composable) poden llegir aquests valors
 *  amb MaterialTheme.colorScheme.primary, MaterialTheme.typography...
 * ============================================================
 */
package cat.insbaixcamp.fitnessapp_haiatghaddari.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

// Esquema de colors quan el mòbil està en mode fosc.
private val DarkColorScheme = darkColorScheme(
    primary = GreenPrimaryDark,
    secondary = NeutralSecondaryDark,
    tertiary = OrangeAccentDark
)

// Esquema de colors quan el mòbil està en mode clar.
private val LightColorScheme = lightColorScheme(
    primary = GreenPrimary,
    secondary = NeutralSecondary,
    tertiary = OrangeAccent
)

@Composable
fun FitnessApp_HaiatGhaddariTheme(
    // isSystemInDarkTheme() mira si el mòbil té activat el mode fosc.
    darkTheme: Boolean = isSystemInDarkTheme(),
    /*
     * El color dinàmic (Material You) agafa els colors del fons de pantalla.
     * El desactivo perquè vull que l'app conservi sempre la seva identitat
     * verda, tant al mòbil com a l'emulador.
     */
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // Si algun dia activem dynamicColor i el mòbil és Android 12+.
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
