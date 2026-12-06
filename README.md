# Fitness App

Aplicació Android desenvolupada en **Kotlin** amb **Jetpack Compose** i
**Material 3** que mostra un catàleg d'exercicis obtingut d'una API remota.

## Característiques principals

1. **Entrenament (Training)**
   - Catàleg d'exercicis dinàmic obtingut des d'una API remota mitjançant **Retrofit 3**.
   - Càrrega d'imatges amb **Coil 3**.
   - Paginació infinita (`loadMore`) amb estats de càrrega i reintent davant d'errors.
   - Imatge per defecte quan una imatge no està disponible.

## Disseny

- Paleta personalitzada en tons verds i taronges.
- Targetes amb cantonades arrodonides i tema clar/fosc.

## Tecnologies

- **UI:** Jetpack Compose, Material 3.
- **Xarxa:** Retrofit 3 + Gson.
- **Imatges:** Coil 3 (`coil-compose` i `coil-network-okhttp`).
- **Estat:** MVVM amb `TrainingViewModel`.
- **Permisos:** `INTERNET` i `ACCESS_NETWORK_STATE`.

## Estructura del projecte

```text
cat.insbaixcamp.fitnessapp_haiatghaddari/
├── data/           # Models, interfície Retrofit i client de l'API
└── ui/
    ├── component/  # ExerciseItem
    ├── screen/     # TrainingScreen
    ├── theme/      # Colors, tipografia i tema
    └── vm/         # TrainingViewModel
```
