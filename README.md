# Fitness App

Aplicación Android desarrollada en **Kotlin** con **Jetpack Compose** y
**Material 3** que muestra un catálogo de ejercicios obtenido de una API remota.

## Características principales

1. **Entrenamiento (Training)**
   - Catálogo de ejercicios dinámico obtenido desde una API remota mediante **Retrofit 3**.
   - Carga de imágenes con **Coil 3**.
   - Paginación infinita (`loadMore`) con estados de carga y reintento ante errores.
   - Imagen por defecto cuando una imagen no está disponible.

## Diseño

- Paleta personalizada en tonos verdes y naranjas.
- Tarjetas con bordes redondeados y tema claro/oscuro.

## Tecnologías

- **UI:** Jetpack Compose, Material 3.
- **Red:** Retrofit 3 + Gson.
- **Imágenes:** Coil 3 (`coil-compose` y `coil-network-okhttp`).
- **Estado:** MVVM con `TrainingViewModel`.
- **Permisos:** `INTERNET` y `ACCESS_NETWORK_STATE`.

## Estructura del proyecto

```text
cat.insbaixcamp.fitnessapp_haiatghaddari/
├── data/           # Modelos, interfaz Retrofit y cliente de la API
└── ui/
    ├── component/  # ExerciseItem
    ├── screen/     # TrainingScreen
    ├── theme/      # Colores, tipografía y tema
    └── vm/         # TrainingViewModel
```
