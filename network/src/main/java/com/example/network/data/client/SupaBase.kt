package com.example.network.data.client

import io.github.jan.supabase.auth.Auth
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

/**
 * Объект для инициализации клиента супабейс
 *
 * Дата: 22.12.2026
 *
 * Автор: Участник 1
 */

object SupaBase {
    val supabase = createSupabaseClient(
        supabaseUrl = "https://acefwtwddvqxzrpqqpfu.supabase.co",
        supabaseKey = "sb_publishable_K62QXRU7-0hS4TBwbeLAqA_o8PR6fjo"
    ) {
        install(Auth)
        install(Postgrest)
    }
}