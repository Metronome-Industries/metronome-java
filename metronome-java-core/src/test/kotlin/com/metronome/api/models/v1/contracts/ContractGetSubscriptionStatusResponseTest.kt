// File generated from our OpenAPI spec by Stainless.

package com.metronome.api.models.v1.contracts

import com.fasterxml.jackson.module.kotlin.jacksonTypeRef
import com.metronome.api.core.jsonMapper
import java.time.OffsetDateTime
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ContractGetSubscriptionStatusResponseTest {

    @Test
    fun create() {
        val contractGetSubscriptionStatusResponse =
            ContractGetSubscriptionStatusResponse.builder()
                .data(
                    ContractGetSubscriptionStatusResponse.Data.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .latestCycleInvoice(
                            ContractGetSubscriptionStatusResponse.Data.LatestCycleInvoice.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .endTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .externalInvoice(
                                    ContractGetSubscriptionStatusResponse.Data.LatestCycleInvoice
                                        .ExternalInvoice
                                        .builder()
                                        .externalStatus(
                                            ContractGetSubscriptionStatusResponse.Data
                                                .LatestCycleInvoice
                                                .ExternalInvoice
                                                .ExternalStatus
                                                .DRAFT
                                        )
                                        .billingProviderError("billing_provider_error")
                                        .invoiceId("invoice_id")
                                        .build()
                                )
                                .quantity(0.0)
                                .startTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .build()
                        )
                        .addOpenInvoice(
                            ContractGetSubscriptionStatusResponse.Data.OpenInvoice.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .endTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .externalInvoice(
                                    ContractGetSubscriptionStatusResponse.Data.OpenInvoice
                                        .ExternalInvoice
                                        .builder()
                                        .externalStatus(
                                            ContractGetSubscriptionStatusResponse.Data.OpenInvoice
                                                .ExternalInvoice
                                                .ExternalStatus
                                                .DRAFT
                                        )
                                        .billingProviderError("billing_provider_error")
                                        .invoiceId("invoice_id")
                                        .build()
                                )
                                .quantity(0.0)
                                .reason(
                                    ContractGetSubscriptionStatusResponse.Data.OpenInvoice.Reason
                                        .SUBSCRIPTION_CYCLE
                                )
                                .startTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .build()
                        )
                        .paidQuantity(0.0)
                        .status(ContractGetSubscriptionStatusResponse.Data.Status.NOT_STARTED)
                        .build()
                )
                .build()

        assertThat(contractGetSubscriptionStatusResponse.data())
            .isEqualTo(
                ContractGetSubscriptionStatusResponse.Data.builder()
                    .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .latestCycleInvoice(
                        ContractGetSubscriptionStatusResponse.Data.LatestCycleInvoice.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .endTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .externalInvoice(
                                ContractGetSubscriptionStatusResponse.Data.LatestCycleInvoice
                                    .ExternalInvoice
                                    .builder()
                                    .externalStatus(
                                        ContractGetSubscriptionStatusResponse.Data
                                            .LatestCycleInvoice
                                            .ExternalInvoice
                                            .ExternalStatus
                                            .DRAFT
                                    )
                                    .billingProviderError("billing_provider_error")
                                    .invoiceId("invoice_id")
                                    .build()
                            )
                            .quantity(0.0)
                            .startTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .addOpenInvoice(
                        ContractGetSubscriptionStatusResponse.Data.OpenInvoice.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .endTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .externalInvoice(
                                ContractGetSubscriptionStatusResponse.Data.OpenInvoice
                                    .ExternalInvoice
                                    .builder()
                                    .externalStatus(
                                        ContractGetSubscriptionStatusResponse.Data.OpenInvoice
                                            .ExternalInvoice
                                            .ExternalStatus
                                            .DRAFT
                                    )
                                    .billingProviderError("billing_provider_error")
                                    .invoiceId("invoice_id")
                                    .build()
                            )
                            .quantity(0.0)
                            .reason(
                                ContractGetSubscriptionStatusResponse.Data.OpenInvoice.Reason
                                    .SUBSCRIPTION_CYCLE
                            )
                            .startTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .paidQuantity(0.0)
                    .status(ContractGetSubscriptionStatusResponse.Data.Status.NOT_STARTED)
                    .build()
            )
    }

    @Test
    fun roundtrip() {
        val jsonMapper = jsonMapper()
        val contractGetSubscriptionStatusResponse =
            ContractGetSubscriptionStatusResponse.builder()
                .data(
                    ContractGetSubscriptionStatusResponse.Data.builder()
                        .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .latestCycleInvoice(
                            ContractGetSubscriptionStatusResponse.Data.LatestCycleInvoice.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .endTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .externalInvoice(
                                    ContractGetSubscriptionStatusResponse.Data.LatestCycleInvoice
                                        .ExternalInvoice
                                        .builder()
                                        .externalStatus(
                                            ContractGetSubscriptionStatusResponse.Data
                                                .LatestCycleInvoice
                                                .ExternalInvoice
                                                .ExternalStatus
                                                .DRAFT
                                        )
                                        .billingProviderError("billing_provider_error")
                                        .invoiceId("invoice_id")
                                        .build()
                                )
                                .quantity(0.0)
                                .startTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .build()
                        )
                        .addOpenInvoice(
                            ContractGetSubscriptionStatusResponse.Data.OpenInvoice.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .endTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .externalInvoice(
                                    ContractGetSubscriptionStatusResponse.Data.OpenInvoice
                                        .ExternalInvoice
                                        .builder()
                                        .externalStatus(
                                            ContractGetSubscriptionStatusResponse.Data.OpenInvoice
                                                .ExternalInvoice
                                                .ExternalStatus
                                                .DRAFT
                                        )
                                        .billingProviderError("billing_provider_error")
                                        .invoiceId("invoice_id")
                                        .build()
                                )
                                .quantity(0.0)
                                .reason(
                                    ContractGetSubscriptionStatusResponse.Data.OpenInvoice.Reason
                                        .SUBSCRIPTION_CYCLE
                                )
                                .startTimestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .build()
                        )
                        .paidQuantity(0.0)
                        .status(ContractGetSubscriptionStatusResponse.Data.Status.NOT_STARTED)
                        .build()
                )
                .build()

        val roundtrippedContractGetSubscriptionStatusResponse =
            jsonMapper.readValue(
                jsonMapper.writeValueAsString(contractGetSubscriptionStatusResponse),
                jacksonTypeRef<ContractGetSubscriptionStatusResponse>(),
            )

        assertThat(roundtrippedContractGetSubscriptionStatusResponse)
            .isEqualTo(contractGetSubscriptionStatusResponse)
    }
}
