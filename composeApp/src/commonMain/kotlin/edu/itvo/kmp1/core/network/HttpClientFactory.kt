

package edu.itvo.kmp1.core.network

import io.ktor.client.HttpClient

// Propósito: Define la función que todas las plataformas deben implementar obligatoriamente.
expect fun createHttpClient(): HttpClient