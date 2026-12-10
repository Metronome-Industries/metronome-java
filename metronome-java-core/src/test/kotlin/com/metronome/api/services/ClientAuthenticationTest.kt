package com.metronome.api.services

import com.github.tomakehurst.wiremock.client.WireMock.equalTo
import com.github.tomakehurst.wiremock.client.WireMock.get
import com.github.tomakehurst.wiremock.client.WireMock.getRequestedFor
import com.github.tomakehurst.wiremock.client.WireMock.okJson
import com.github.tomakehurst.wiremock.client.WireMock.stubFor
import com.github.tomakehurst.wiremock.client.WireMock.urlPathEqualTo
import com.github.tomakehurst.wiremock.client.WireMock.verify
import com.github.tomakehurst.wiremock.junit5.WireMockRuntimeInfo
import com.github.tomakehurst.wiremock.junit5.WireMockTest
import com.metronome.api.client.MetronomeClient
import com.metronome.api.client.okhttp.MetronomeOkHttpClient
import org.assertj.core.api.Assertions.assertThatThrownBy
import org.junit.jupiter.api.AfterEach
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.parallel.ResourceLock
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.ValueSource

@WireMockTest
@ResourceLock("https://github.com/wiremock/wiremock/issues/169")
internal class ClientAuthenticationTest {

    private lateinit var client: MetronomeClient

    @BeforeEach
    fun beforeEach(wmRuntimeInfo: WireMockRuntimeInfo) {
        client =
            MetronomeOkHttpClient.builder()
                .baseUrl(wmRuntimeInfo.httpBaseUrl)
                .bearerToken("parent-token")
                .build()
        stubFor(get(urlPathEqualTo("/v1/customers")).willReturn(okJson("""{"data": []}""")))
    }

    @AfterEach
    fun afterEach() {
        client.close()
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun withOptions_emptyBearerTokenDoesNotSendRequest(async: Boolean) {
        assertThatThrownBy {
                if (async) {
                    client.async().withOptions { it.bearerToken("") }.v1().customers().list().join()
                } else {
                    client.withOptions { it.bearerToken("") }.v1().customers().list()
                }
            }
            .isInstanceOf(IllegalStateException::class.java)
        verify(0, getRequestedFor(urlPathEqualTo("/v1/customers")))

        client.v1().customers().list()

        verify(
            1,
            getRequestedFor(urlPathEqualTo("/v1/customers"))
                .withHeader("Authorization", equalTo("Bearer parent-token")),
        )
    }

    @ParameterizedTest
    @ValueSource(booleans = [false, true])
    fun withOptions_validBearerTokenDoesNotChangeParent(async: Boolean) {
        if (async) {
            client
                .async()
                .withOptions { it.bearerToken("child-token") }
                .v1()
                .customers()
                .list()
                .join()
        } else {
            client.withOptions { it.bearerToken("child-token") }.v1().customers().list()
        }
        client.v1().customers().list()

        verify(
            1,
            getRequestedFor(urlPathEqualTo("/v1/customers"))
                .withHeader("Authorization", equalTo("Bearer child-token")),
        )
        verify(
            1,
            getRequestedFor(urlPathEqualTo("/v1/customers"))
                .withHeader("Authorization", equalTo("Bearer parent-token")),
        )
    }
}
