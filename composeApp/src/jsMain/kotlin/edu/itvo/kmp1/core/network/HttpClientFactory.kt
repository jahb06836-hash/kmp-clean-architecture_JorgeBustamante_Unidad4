package edu.itvo.kmp1.core.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.js.Js
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.serialization.json.Json

// Propósito: Implementación real del cliente HTTP para la plataforma Web que configura el soporte para leer e interpretar respuestas JSON del servidor Bun.
actual fun createHttpClient(): HttpClient {
    return HttpClient(Js) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true // Evita errores si el servidor de Bun manda datos extra que no usas

            })
        }
    }
}