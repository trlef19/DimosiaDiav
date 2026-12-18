package com.letr.dimosiadiav.data.remote

import com.letr.dimosiadiav.data.remote.dto.DiavoulefsiPost
import io.ktor.client.HttpClient
import io.ktor.client.engine.android.Android
import io.ktor.client.plugins.HttpRequestRetry
import io.ktor.client.plugins.HttpTimeout
import io.ktor.client.plugins.cache.HttpCache
import io.ktor.client.plugins.cache.storage.FileStorage
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.serialization.kotlinx.json.json
import kotlinx.io.files.Path
import kotlinx.serialization.json.Json
import java.io.File

interface OpenGovService {
    suspend fun getDiavouleuseis(): Result<List<DiavoulefsiPost>, NetworkError>

    suspend fun getDiavoulefsiDetails(postId: Int, siteId: Int): DiavoulefsiPost?

    companion object{
        fun create(cachePath: Path): OpenGovService{
            return OpenGovServiceImp(client = HttpClient(Android){
                //install(Logging){ level = LogLevel.HEADERS }
                install(ContentNegotiation){ json(json = Json { ignoreUnknownKeys = true })}
                install(HttpRequestRetry){
                    retryOnExceptionOrServerErrors(maxRetries = 2)
                }
                install(HttpTimeout){connectTimeoutMillis = 5000}
                install(HttpCache){
                    publicStorage(FileStorage(cachePath))
                }
            },
                cacheDir = File(cachePath.toString())
            )
        }
    }
}