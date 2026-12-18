package com.letr.dimosiadiav.data.remote

import com.letr.dimosiadiav.data.remote.dto.DiavoulefsiPost
import com.letr.dimosiadiav.utilities.deleteOldDiavoulefsiCache
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.RedirectResponseException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.client.request.get
import io.ktor.client.request.url
import io.ktor.client.statement.request
import io.ktor.http.appendPathSegments
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withContext
import kotlinx.serialization.SerializationException
import java.io.File
import java.net.UnknownHostException

class OpenGovServiceImp(private val client: HttpClient, private val cacheDir: File) : OpenGovService {
    @Volatile private var cacheCleanedToday = false
    private val cleanCacheMutex = Mutex()

    private suspend fun ensureCacheFresh() {
        if (cacheCleanedToday) return
        cleanCacheMutex.withLock {
            if (!cacheCleanedToday) {
                withContext(Dispatchers.IO) {
                    deleteOldDiavoulefsiCache(cacheDir)
                }
                cacheCleanedToday = true
            }
        }
    }
    override suspend fun getDiavouleuseis(): Result<List<DiavoulefsiPost>, NetworkError> {
        ensureCacheFresh()
        return try {
            val response = client.get { url(OpenGovHttpRoutes.POSTS) }
            when(response.status.value) {
                in 200..299 -> {
                    val post = response.body<List<DiavoulefsiPost>>()
                    Result.Success(post)
                }
                404 -> Result.Error(NetworkError.NOT_FOUND)
                408 -> Result.Error(NetworkError.REQUEST_TIMEOUT)
                500 -> Result.Error(NetworkError.INTERNAL_SERVER_ERROR)
                503 -> Result.Error(NetworkError.SERVICE_UNAVAILABLE)
                504 -> Result.Error(NetworkError.GATEWAY_TIMEOUT)
                else -> Result.Error(NetworkError.UNKNOWN)
            }
        } catch (_: UnresolvedAddressException ) {
            Result.Error(NetworkError.NO_INTERNET)
        }
        catch(_: UnknownHostException){
            Result.Error(NetworkError.NO_INTERNET)
        }
        catch (_: SerializationException) {
            Result.Error(NetworkError.SERIALIZATION)
        } catch (e: Exception) {
            println("Error : ${e.localizedMessage}")
            Result.Error(NetworkError.UNKNOWN)
        }
    }

    override suspend fun getDiavoulefsiDetails(postId: Int, siteId: Int): DiavoulefsiPost? {
        ensureCacheFresh()
        return try {
            val response = client.get(OpenGovHttpRoutes.POST_DETAILS) {
                url{
                    appendPathSegments(postId.toString())
                    parameters.append("site_id",siteId.toString())
                }
            }
            println(response.request.url)
            response.body<DiavoulefsiPost>()
        } catch (e: RedirectResponseException) {
            //3xx errors
            println("Error: ${e.response.status.description}")
            null
        } catch (e: ClientRequestException) {
            //4xx errors
            println("Error: ${e.response.status.description}")
            null
        } catch (e: ServerResponseException) {
            //5xx errors
            println("Error: ${e.response.status.description}")
            null
        } catch (e: Exception) {
            //unknown errors
            println("Error: ${e.localizedMessage}")
            null
        }
    }
}