plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
    // requis par Supabase Kotlin (kotlinx.serialization)
    id("org.jetbrains.kotlin.plugin.serialization")
}

android {
    namespace = "com.riseup.app"
    compileSdk = 34

    defaultConfig {
        applicationId = "com.riseup.app"
        minSdk = 24
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }

    buildFeatures {
        viewBinding = true
        // dataBinding reste désactivé (inutile ici)
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
        // Needed on minSdk < 26 when using java.time / newer Java APIs indirectly
        isCoreLibraryDesugaringEnabled = true
    }
    kotlinOptions { jvmTarget = "17" }
}

dependencies {
    // AndroidX
    implementation("androidx.core:core-ktx:1.13.1")
    implementation("androidx.appcompat:appcompat:1.7.0")
    implementation("com.google.android.material:material:1.12.0")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("androidx.recyclerview:recyclerview:1.3.2")
    implementation("androidx.fragment:fragment-ktx:1.8.3")
    implementation("androidx.activity:activity-ktx:1.9.2")

    // Lifecycle
    implementation("androidx.lifecycle:lifecycle-livedata-ktx:2.8.4")
    implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4")

    // Navigation
    implementation("androidx.navigation:navigation-fragment-ktx:2.8.0")
    implementation("androidx.navigation:navigation-ui-ktx:2.8.0")

    // Java 8+ API desugaring (required because minSdk=24)
    coreLibraryDesugaring("com.android.tools:desugar_jdk_libs:2.0.4")

    // ---------- Supabase Kotlin v2 (versions explicites) ----------
    val supabase = "2.4.1"
    // Core (contains createSupabaseClient + plugin install)
    implementation("io.github.jan-tennert.supabase:supabase-kt:$supabase")
    implementation("io.github.jan-tennert.supabase:gotrue-kt:$supabase")
    implementation("io.github.jan-tennert.supabase:postgrest-kt:$supabase")
    implementation("io.github.jan-tennert.supabase:realtime-kt:$supabase")
    implementation("io.github.jan-tennert.supabase:storage-kt:$supabase")

    // Ktor engine pour Android
    implementation("io.ktor:ktor-client-android:2.3.12")

    // Kotlinx Serialization (required by Supabase Kotlin)
    implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.6.3")

    // (optionnel) Logger simple pour enlever l’avertissement SLF4J
    // implementation("org.slf4j:slf4j-simple:2.0.13")
}
