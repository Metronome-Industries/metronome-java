// File generated from our OpenAPI spec by Stainless.

package com.metronome.api.models.v2.contracts

import com.metronome.api.core.JsonValue
import com.metronome.api.models.CommitHierarchyConfiguration
import com.metronome.api.models.CommitSpecifierInput
import java.time.OffsetDateTime
import kotlin.jvm.optionals.getOrNull
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test

internal class ContractEditCommitParamsTest {

    @Test
    fun create() {
        ContractEditCommitParams.builder()
            .commitId("5e7e82cf-ccb7-428c-a96f-a8e4f67af822")
            .customerId("4c91c473-fc12-445a-9c38-40421d47023f")
            .accessSchedule(
                ContractEditCommitParams.AccessSchedule.builder()
                    .addAddScheduleItem(
                        ContractEditCommitParams.AccessSchedule.AddScheduleItem.builder()
                            .amount(0.0)
                            .endingBefore(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .startingAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .addRemoveScheduleItem(
                        ContractEditCommitParams.AccessSchedule.RemoveScheduleItem.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .build()
                    )
                    .addUpdateScheduleItem(
                        ContractEditCommitParams.AccessSchedule.UpdateScheduleItem.builder()
                            .id("d5edbd32-c744-48cb-9475-a9bca0e6fa39")
                            .amount(0.0)
                            .endingBefore(OffsetDateTime.parse("2025-03-12T00:00:00Z"))
                            .startingAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .build()
            )
            .addApplicableContractId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .addApplicableProductId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .addApplicableProductTag("string")
            .description("description")
            .hierarchyConfiguration(
                CommitHierarchyConfiguration.builder()
                    .childAccess(
                        CommitHierarchyConfiguration.ChildAccess.CommitHierarchyChildAccessAll
                            .builder()
                            .type(
                                CommitHierarchyConfiguration.ChildAccess
                                    .CommitHierarchyChildAccessAll
                                    .Type
                                    .ALL
                            )
                            .build()
                    )
                    .build()
            )
            .invoiceContractId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .invoiceSchedule(
                ContractEditCommitParams.InvoiceSchedule.builder()
                    .addAddScheduleItem(
                        ContractEditCommitParams.InvoiceSchedule.AddScheduleItem.builder()
                            .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .amount(0.0)
                            .quantity(0.0)
                            .unitPrice(0.0)
                            .build()
                    )
                    .quantityToFiatConversionRate(0.0)
                    .addRemoveScheduleItem(
                        ContractEditCommitParams.InvoiceSchedule.RemoveScheduleItem.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .build()
                    )
                    .addUpdateScheduleItem(
                        ContractEditCommitParams.InvoiceSchedule.UpdateScheduleItem.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .amount(0.0)
                            .quantity(0.0)
                            .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .unitPrice(0.0)
                            .build()
                    )
                    .build()
            )
            .name("name")
            .priority(0.0)
            .productId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
            .rateType(ContractEditCommitParams.RateType.LIST_RATE)
            .addSpecifier(
                CommitSpecifierInput.builder()
                    .presentationGroupValues(
                        CommitSpecifierInput.PresentationGroupValues.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .pricingGroupValues(
                        CommitSpecifierInput.PricingGroupValues.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .productId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addProductTag("string")
                    .build()
            )
            .build()
    }

    @Test
    fun body() {
        val params =
            ContractEditCommitParams.builder()
                .commitId("5e7e82cf-ccb7-428c-a96f-a8e4f67af822")
                .customerId("4c91c473-fc12-445a-9c38-40421d47023f")
                .accessSchedule(
                    ContractEditCommitParams.AccessSchedule.builder()
                        .addAddScheduleItem(
                            ContractEditCommitParams.AccessSchedule.AddScheduleItem.builder()
                                .amount(0.0)
                                .endingBefore(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .startingAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .build()
                        )
                        .addRemoveScheduleItem(
                            ContractEditCommitParams.AccessSchedule.RemoveScheduleItem.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .build()
                        )
                        .addUpdateScheduleItem(
                            ContractEditCommitParams.AccessSchedule.UpdateScheduleItem.builder()
                                .id("d5edbd32-c744-48cb-9475-a9bca0e6fa39")
                                .amount(0.0)
                                .endingBefore(OffsetDateTime.parse("2025-03-12T00:00:00Z"))
                                .startingAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .build()
                        )
                        .build()
                )
                .addApplicableContractId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addApplicableProductId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .addApplicableProductTag("string")
                .description("description")
                .hierarchyConfiguration(
                    CommitHierarchyConfiguration.builder()
                        .childAccess(
                            CommitHierarchyConfiguration.ChildAccess.CommitHierarchyChildAccessAll
                                .builder()
                                .type(
                                    CommitHierarchyConfiguration.ChildAccess
                                        .CommitHierarchyChildAccessAll
                                        .Type
                                        .ALL
                                )
                                .build()
                        )
                        .build()
                )
                .invoiceContractId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .invoiceSchedule(
                    ContractEditCommitParams.InvoiceSchedule.builder()
                        .addAddScheduleItem(
                            ContractEditCommitParams.InvoiceSchedule.AddScheduleItem.builder()
                                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .amount(0.0)
                                .quantity(0.0)
                                .unitPrice(0.0)
                                .build()
                        )
                        .quantityToFiatConversionRate(0.0)
                        .addRemoveScheduleItem(
                            ContractEditCommitParams.InvoiceSchedule.RemoveScheduleItem.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .build()
                        )
                        .addUpdateScheduleItem(
                            ContractEditCommitParams.InvoiceSchedule.UpdateScheduleItem.builder()
                                .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                                .amount(0.0)
                                .quantity(0.0)
                                .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                                .unitPrice(0.0)
                                .build()
                        )
                        .build()
                )
                .name("name")
                .priority(0.0)
                .productId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                .rateType(ContractEditCommitParams.RateType.LIST_RATE)
                .addSpecifier(
                    CommitSpecifierInput.builder()
                        .presentationGroupValues(
                            CommitSpecifierInput.PresentationGroupValues.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .pricingGroupValues(
                            CommitSpecifierInput.PricingGroupValues.builder()
                                .putAdditionalProperty("foo", JsonValue.from("string"))
                                .build()
                        )
                        .productId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                        .addProductTag("string")
                        .build()
                )
                .build()

        val body = params._body()

        assertThat(body.commitId()).isEqualTo("5e7e82cf-ccb7-428c-a96f-a8e4f67af822")
        assertThat(body.customerId()).isEqualTo("4c91c473-fc12-445a-9c38-40421d47023f")
        assertThat(body.accessSchedule())
            .contains(
                ContractEditCommitParams.AccessSchedule.builder()
                    .addAddScheduleItem(
                        ContractEditCommitParams.AccessSchedule.AddScheduleItem.builder()
                            .amount(0.0)
                            .endingBefore(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .startingAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .addRemoveScheduleItem(
                        ContractEditCommitParams.AccessSchedule.RemoveScheduleItem.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .build()
                    )
                    .addUpdateScheduleItem(
                        ContractEditCommitParams.AccessSchedule.UpdateScheduleItem.builder()
                            .id("d5edbd32-c744-48cb-9475-a9bca0e6fa39")
                            .amount(0.0)
                            .endingBefore(OffsetDateTime.parse("2025-03-12T00:00:00Z"))
                            .startingAt(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .build()
                    )
                    .build()
            )
        assertThat(body.applicableContractIds().getOrNull())
            .containsExactly("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.applicableProductIds().getOrNull())
            .containsExactly("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.applicableProductTags().getOrNull()).containsExactly("string")
        assertThat(body.description()).contains("description")
        assertThat(body.hierarchyConfiguration())
            .contains(
                CommitHierarchyConfiguration.builder()
                    .childAccess(
                        CommitHierarchyConfiguration.ChildAccess.CommitHierarchyChildAccessAll
                            .builder()
                            .type(
                                CommitHierarchyConfiguration.ChildAccess
                                    .CommitHierarchyChildAccessAll
                                    .Type
                                    .ALL
                            )
                            .build()
                    )
                    .build()
            )
        assertThat(body.invoiceContractId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.invoiceSchedule())
            .contains(
                ContractEditCommitParams.InvoiceSchedule.builder()
                    .addAddScheduleItem(
                        ContractEditCommitParams.InvoiceSchedule.AddScheduleItem.builder()
                            .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .amount(0.0)
                            .quantity(0.0)
                            .unitPrice(0.0)
                            .build()
                    )
                    .quantityToFiatConversionRate(0.0)
                    .addRemoveScheduleItem(
                        ContractEditCommitParams.InvoiceSchedule.RemoveScheduleItem.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .build()
                    )
                    .addUpdateScheduleItem(
                        ContractEditCommitParams.InvoiceSchedule.UpdateScheduleItem.builder()
                            .id("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                            .amount(0.0)
                            .quantity(0.0)
                            .timestamp(OffsetDateTime.parse("2019-12-27T18:11:19.117Z"))
                            .unitPrice(0.0)
                            .build()
                    )
                    .build()
            )
        assertThat(body.name()).contains("name")
        assertThat(body.priority()).contains(0.0)
        assertThat(body.productId()).contains("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
        assertThat(body.rateType()).contains(ContractEditCommitParams.RateType.LIST_RATE)
        assertThat(body.specifiers().getOrNull())
            .containsExactly(
                CommitSpecifierInput.builder()
                    .presentationGroupValues(
                        CommitSpecifierInput.PresentationGroupValues.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .pricingGroupValues(
                        CommitSpecifierInput.PricingGroupValues.builder()
                            .putAdditionalProperty("foo", JsonValue.from("string"))
                            .build()
                    )
                    .productId("182bd5e5-6e1a-4fe4-a799-aa6d9a6ab26e")
                    .addProductTag("string")
                    .build()
            )
    }

    @Test
    fun bodyWithoutOptionalFields() {
        val params =
            ContractEditCommitParams.builder()
                .commitId("5e7e82cf-ccb7-428c-a96f-a8e4f67af822")
                .customerId("4c91c473-fc12-445a-9c38-40421d47023f")
                .build()

        val body = params._body()

        assertThat(body.commitId()).isEqualTo("5e7e82cf-ccb7-428c-a96f-a8e4f67af822")
        assertThat(body.customerId()).isEqualTo("4c91c473-fc12-445a-9c38-40421d47023f")
    }
}
