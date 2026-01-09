package com.riseup.app

import io.github.jan.supabase.postgrest.postgrest
import io.github.jan.supabase.postgrest.query.Columns
import kotlinx.serialization.builtins.ListSerializer
import kotlinx.serialization.json.Json

object ProfileRepo {

    suspend fun getProfileRole(userId: String): String {
        val res = SClient.supabase.postgrest
            .from("profiles")
            // si ta table a 'user_id', change la ligne ci-dessous en "user_id, role"
            .select(columns = Columns.list("id, role"))

        val json: String = res.data ?: return "free"
        val rows: List<Profile> = Json.decodeFromString(
            ListSerializer(Profile.serializer()),
            json
        )
        return rows.firstOrNull { it.id == userId }?.role ?: "free"
    }

    /**
     * Crée un nouveau profil dans la table 'profiles' pour un utilisateur inscrit
     */
    suspend fun createProfile(userId: String, email: String, role: String = "free") {
        SClient.supabase.postgrest
            .from("profiles")
            .insert(mapOf(
                "id" to userId,
                "email" to email,
                "role" to role
            ))
    }
}