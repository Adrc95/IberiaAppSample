package com.adrc95.iberia.framework

import com.adrc95.iberia.domain.exception.AppError
import com.adrc95.iberia.domain.exception.Result
import java.io.IOException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.test.runTest
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test
import retrofit2.HttpException

class ExtensionTest {
    @Test
    fun `when the action succeeds then wraps the value`() = runTest {
        // When
        val result = tryCall { "value" }
        // Then
        assertEquals(Result.Success("value"), result)
    }

    @Test
    fun `when the action fails then maps the error`() = runTest {
        // When
        val result = tryCall { throw IOException("offline") }
        // Then
        assertEquals(Result.Error(AppError.Connectivity), result)
    }

    @Test
    fun `when the action is cancelled then rethrows the cancellation`() = runTest {
        try {
            // When
            tryCall { throw CancellationException("cancelled") }
            // Then
            fail("La cancelación no se propagó")
        } catch (expected: CancellationException) {
            assertTrue(true)
        }
    }

    @Test
    fun `when mapping an io error then returns connectivity`() {
        // Then
        assertEquals(AppError.Connectivity, IOException("offline").toError())
    }

    @Test
    fun `when mapping a rate limit then keeps the retry after`() {
        // Given
        val error = HttpException(response(code = 429, retryAfter = "30"))
        // When
        val result = error.toError()
        // Then
        assertEquals(AppError.RateLimited(retryAfterSeconds = 30), result)
    }

    @Test
    fun `when mapping a server error then keeps the code`() {
        // Given
        val error = HttpException(response(code = 500))
        // When
        val result = error.toError()
        // Then
        assertEquals(AppError.Server(500), result)
    }

    @Test
    fun `when mapping an unknown error then keeps the message`() {
        // Then
        assertEquals(AppError.Unknown("boom"), IllegalStateException("boom").toError())
    }

    private fun response(
        code: Int,
        retryAfter: String? = null,
    ): retrofit2.Response<Any> {
        val builder =
            Response
                .Builder()
                .request(Request.Builder().url("https://example.com").build())
                .protocol(Protocol.HTTP_1_1)
                .code(code)
                .message("error")
        retryAfter?.let { builder.header("Retry-After", it) }
        val body = "".toResponseBody("application/json".toMediaType())
        return retrofit2.Response.error(body, builder.build())
    }
}
