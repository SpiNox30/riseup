package com.riseup.app

import android.app.Application
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.gotrue.Auth
import io.github.jan.supabase.postgrest.Postgrest
import io.ktor.client.engine.android.Android

/**
 * Singleton pour accéder au client Supabase partout dans l'app
 */
object SClient {
    lateinit var supabase: SupabaseClient
}

/**
 * Application principale - initialise Supabase au démarrage
 */
class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()

        // 🔧 Initialiser Supabase avec les plugins requis
        SClient.supabase = createSupabaseClient(
            supabaseUrl = getString(R.string.supabase_url),
            supabaseKey = getString(R.string.supabase_anon)
        ) {
            // Moteur HTTP Android (requis pour Kotlin Native)
            httpEngine = Android.create()
            
            // ✅ PLUGIN AUTH (GoTrue) - OBLIGATOIRE pour signUp/signIn
            install(Auth) {
                // Configuration par défaut
            }
            
            // ✅ PLUGIN POSTGREST - pour les requêtes SQL (profiles, etc.)
            install(Postgrest) {
                // Configuration par défaut
            }
        }
    }
}
