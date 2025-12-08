package org.example.projecttest.utils

import io.ktor.client.plugins.ClientRequestException
import io.ktor.client.plugins.HttpRequestTimeoutException
import io.ktor.client.plugins.ServerResponseException
import io.ktor.util.network.UnresolvedAddressException
import kotlinx.serialization.SerializationException

 suspend fun <T> SafeApiCall(apiCall: suspend () -> T): Result<T, NetworkError> {
    return try {
        Result.Success(apiCall())
    } catch (e: UnresolvedAddressException) {
        Result.Error(NetworkError.NO_INTERNET)
    } catch (e: SerializationException) {
        Result.Error(NetworkError.SERIALIZATION)
    } catch (e: ClientRequestException) { // 4xx errors
        when (e.response.status.value) {
            401 -> Result.Error(NetworkError.UNAUTHORIZED)
            408 -> Result.Error(NetworkError.REQUEST_TIMEOUT)
            409 -> Result.Error(NetworkError.CONFLICT)
            413 -> Result.Error(NetworkError.PAYLOAD_TOO_LARGE)
            else -> Result.Error(NetworkError.UNKNOWN)
        }
    } catch (e: ServerResponseException) { // 5xx errors
        Result.Error(NetworkError.SERVER_ERROR)
    } catch (e: HttpRequestTimeoutException) {
        Result.Error(NetworkError.REQUEST_TIMEOUT)
    } catch (e: Exception) {
        Result.Error(NetworkError.UNKNOWN)
    }
}
