# FitnessApp

Aplicació Android feta amb **Kotlin i Jetpack Compose** que mostra un catàleg
d'exercicis obtingut de l'API pública [ExerciseDB](https://oss.exercisedb.dev/).

## Funcionalitats

- Llistat d'exercicis amb **LazyColumn**.
- **Scroll infinit**: en acostar-se al final es carrega automàticament la pàgina
  següent (25 exercicis per pàgina).
- **Imatges** dels exercicis amb Coil 3.
- **Imatge per defecte** si la imatge no existeix o falla la càrrega.
- Spinner mentre es carrega i missatge d'error amb botó *Tornar a provar*.

## Tecnologies

- Kotlin + Jetpack Compose (Material 3)
- Retrofit 3 + Gson per a l'API
- Coil 3 per a les imatges
- ViewModel per a l'estat i la paginació

## Estructura

```
data/          Models, interfície Retrofit i client de l'API
ui/component/  Targeta d'un exercici
ui/screen/     Pantalla amb la llista i el scroll infinit
ui/vm/         ViewModel amb l'estat i la càrrega de pàgines
```

## Execució

1. Obre el projecte amb Android Studio.
2. Sincronitza Gradle.
3. Executa `app` en un emulador o dispositiu amb connexió a Internet.

Des de terminal:

```bash
./gradlew :app:assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```
