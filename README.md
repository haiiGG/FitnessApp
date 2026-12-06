# FitnessApp · AEA2 — Lazy Column

Aplicació Android feta amb **Kotlin i Jetpack Compose** que mostra un catàleg
d'exercicis obtingut de l'API pública [ExerciseDB](https://oss.exercisedb.dev/).

La implementació de la llista segueix la dels apunts del professor:

- `ViewModel` amb `mutableStateOf`, `loadMore()`, cursor i `distinctBy`.
- `limit = 25` exercicis per pàgina.
- Scroll infinit amb `derivedStateOf` + `LaunchedEffect` (marge de 6 targetes).
- `LazyColumn` amb `items` i `key = exerciseId`.
- Imatges amb **Coil 3** (`coil3.compose.AsyncImage`).
- **Imatge per defecte** (`res/drawable/img_placeholder.xml`) si la imatge
  no existeix o falla la càrrega.
- Missatge d'error i botó *Tornar a provar*.

## Estructura

```
data/
  Exercise.kt           Models de l'API (Exercise, ExerciseMeta, ExerciseResponse)
  ExerciseDbApi.kt      Interfície Retrofit (limit + after + search)
  ExerciseApiClient.kt  Client Retrofit (https://oss.exercisedb.dev/)
ui/component/
  ExerciseItem.kt       Targeta d'un exercici + imatge per defecte
ui/screen/
  TrainingScreen.kt     LazyColumn, scroll infinit, spinner i error
ui/vm/
  TrainingViewModel.kt  Estat, càrrega inicial i paginació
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

## Notes per al vídeo (màxim 1 minut)

1. Mostra el llistat amb les imatges carregades.
2. Desplaça't cap avall: apareixen nous exercicis automàticament (scroll
   infinit) i, mentrestant, el spinner de càrrega.
3. Alguns exercicis de l'API tenen el GIF trencat (retorna 404), així que es
   veu directament la **imatge per defecte** (la mancuerna) sense fer res.
   Exemples: *band underhand pulldown*, *prone twist on stability ball*,
   *band jack knife sit-up*.
