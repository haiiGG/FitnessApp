/*
 * ============================================================
 *  APUNTS AEA2 · CONFIGURACIÓ DEL MÒDUL app
 * ------------------------------------------------------------
 *  Aquí es defineix com es compila l'app i quines llibreries
 *  necessita. Les versions estan al fitxer libs.versions.toml.
 * ============================================================
 */

plugins {
    // Plugin d'Android: genera l'APK, els recursos, etc.
    alias(libs.plugins.android.application)
    // Plugin de Compose: activa el compilador de Compose.
    alias(libs.plugins.kotlin.compose)
}

android {
    // Package base de l'app (el mateix que el nom de les carpetes Java/Kotlin).
    namespace = "cat.insbaixcamp.fitnessapp_haiatghaddari"

    // Versió de l'SDK amb què compila el projecte.
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        // Identificador únic de l'app al mòbil i a Google Play.
        applicationId = "cat.insbaixcamp.fitnessapp_haiatghaddari"
        // minSdk 24 = Android 7.0. L'app pot funcionar en mòbils més antics.
        minSdk = 24
        // targetSdk 37 = versió per a la qual està provada.
        targetSdk = 37
        versionCode = 1
        versionName = "1.0"

        // Runner per als tests instrumentats (no els fem servir en aquesta pràctica).
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            // Optimitzacions per a la versió de publicació.
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }
    compileOptions {
        // Versió de Java amb què es compila el codi.
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }
    buildFeatures {
        // Activa Compose al mòdul.
        compose = true
    }
}

configurations.all {
    /*
     * Retrofit 3.0.0 arrossega kotlin-stdlib 2.4.x, que el compilador
     * de Kotlin 2.2.10 no pot llegir (metadata massa nova).
     * Forcem la stdlib a la mateixa versió que el projecte.
     */
    resolutionStrategy.force("org.jetbrains.kotlin:kotlin-stdlib:2.2.10")
    resolutionStrategy.force("org.jetbrains.kotlin:kotlin-stdlib-jdk8:2.2.10")
    resolutionStrategy.force("org.jetbrains.kotlin:kotlin-stdlib-jdk7:2.2.10")
    resolutionStrategy.force("org.jetbrains.kotlin:kotlin-reflect:2.2.10")
}

dependencies {
    // BOM: fixa les versions de totes les llibreries de Compose.
    implementation(platform(libs.androidx.compose.bom))

    // AndroidX bàsic i Activity amb suport de Compose.
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)

    // Material 3: Scaffold, Card, Button...
    implementation(libs.androidx.compose.material3)

    // Compose UI, gràfics, eines de preview i tooling.
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.ui.graphics)
    implementation(libs.androidx.compose.ui.tooling.preview)

    // Lifecycle i ViewModel.
    implementation(libs.androidx.lifecycle.runtime.ktx)
    // viewModel() dins d'un @Composable.
    implementation(libs.androidx.lifecycle.viewmodel.compose)

    // Retrofit per parlar amb l'API d'exercicis.
    implementation(libs.retrofit)
    // Gson per convertir el JSON en data classes.
    implementation(libs.retrofit.converter.gson)

    // Coil 3 per carregar les imatges des d'Internet (AsyncImage).
    implementation(libs.coil.compose)
    // Fetcher de xarxa: sense això Coil no pot descarregar les URL http/https.
    implementation(libs.coil.network.okhttp)

    // Tests.
    testImplementation(libs.junit)
    androidTestImplementation(platform(libs.androidx.compose.bom))
    androidTestImplementation(libs.androidx.compose.ui.test.junit4)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(libs.androidx.junit)

    // Eines només per a debug (preview de Compose).
    debugImplementation(libs.androidx.compose.ui.test.manifest)
    debugImplementation(libs.androidx.compose.ui.tooling)
}
