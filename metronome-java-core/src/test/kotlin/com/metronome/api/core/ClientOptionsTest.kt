// File generated from our OpenAPI spec by Stainless.

package com.metronome.api.core

import com.metronome.api.core.http.HttpClient
import org.assertj.core.api.Assertions.assertThat
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.extension.ExtendWith
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource
import org.mockito.junit.jupiter.MockitoExtension
import org.mockito.kotlin.mock
import org.mockito.kotlin.never
import org.mockito.kotlin.verify

@ExtendWith(MockitoExtension::class)
internal class ClientOptionsTest {

    private val httpClient = mock<HttpClient>()

    @Test
    fun putHeader_canOverwriteDefaultHeader() {
        val clientOptions =
            ClientOptions.builder()
                .httpClient(httpClient)
                .putHeader("User-Agent", "My User Agent")
                .bearerToken("My Bearer Token")
                .build()

        assertThat(clientOptions.headers.values("User-Agent")).containsExactly("My User Agent")
    }

    @Test
    fun toBuilder_bearerAuthCanBeUpdated() {
        var clientOptions =
            ClientOptions.builder().httpClient(httpClient).bearerToken("My Bearer Token").build()

        clientOptions = clientOptions.toBuilder().bearerToken("another My Bearer Token").build()

        assertThat(clientOptions.headers.values("Authorization"))
            .containsExactly("Bearer another My Bearer Token")
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun build_emptyBearerTokenRejected(customAuthorization: Boolean) {
        val builder = ClientOptions.builder().httpClient(httpClient).bearerToken("")
        if (customAuthorization) {
            builder.putHeader("Authorization", "Bearer custom-token")
        }

        assertThatThrownBy { builder.build() }
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("bearerToken")
    }

    @Test
    fun toBuilder_emptyBearerTokenRejectedWithoutChangingParent() {
        val parent =
            ClientOptions.builder().httpClient(httpClient).bearerToken("parent-token").build()

        assertThatThrownBy { parent.toBuilder().bearerToken("").build() }
            .isInstanceOf(IllegalStateException::class.java)
            .hasMessageContaining("bearerToken")
        assertThat(parent.headers.values("Authorization")).containsExactly("Bearer parent-token")
    }

    @Test
    fun toBuilder_whenOriginalClientOptionsGarbageCollected_doesNotCloseOriginalClient() {
        var clientOptions =
            ClientOptions.builder().httpClient(httpClient).bearerToken("My Bearer Token").build()
        verify(httpClient, never()).close()

        // Overwrite the `clientOptions` variable so that the original `ClientOptions` is GC'd.
        clientOptions = clientOptions.toBuilder().build()
        System.gc()
        Thread.sleep(100)

        verify(httpClient, never()).close()
        // This exists so that `clientOptions` is still reachable.
        assertThat(clientOptions).isEqualTo(clientOptions)
    }
}
