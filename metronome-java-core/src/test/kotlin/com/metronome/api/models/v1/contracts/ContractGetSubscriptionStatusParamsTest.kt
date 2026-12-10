// File generated from our OpenAPI spec by Stainless.

package com.metronome.api.models.v1.contracts

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ContractGetSubscriptionStatusParamsTest {

    @Test
    fun create() {
        ContractGetSubscriptionStatusParams.builder()
            .contractId("da4fe8ae-3f52-4bca-aadb-1ac21fbaaa2a")
            .customerId("0353d10f-9f86-4efb-aeb2-8f207bdfdb4c")
            .subscriptionId("2c92a8fa-8c44-4f24-a583-43c447735f62")
            .build()
    }

    @Test
    fun body() {
        val params =
            ContractGetSubscriptionStatusParams.builder()
                .contractId("da4fe8ae-3f52-4bca-aadb-1ac21fbaaa2a")
                .customerId("0353d10f-9f86-4efb-aeb2-8f207bdfdb4c")
                .subscriptionId("2c92a8fa-8c44-4f24-a583-43c447735f62")
                .build()

        val body = params._body()

        assertThat(body.contractId()).isEqualTo("da4fe8ae-3f52-4bca-aadb-1ac21fbaaa2a")
        assertThat(body.customerId()).isEqualTo("0353d10f-9f86-4efb-aeb2-8f207bdfdb4c")
        assertThat(body.subscriptionId()).isEqualTo("2c92a8fa-8c44-4f24-a583-43c447735f62")
    }
}
