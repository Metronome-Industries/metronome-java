// File generated from our OpenAPI spec by Stainless.

package com.metronome.api.models.v1.contracts

import com.fasterxml.jackson.annotation.JsonAnyGetter
import com.fasterxml.jackson.annotation.JsonAnySetter
import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.annotation.JsonProperty
import com.metronome.api.core.Enum
import com.metronome.api.core.ExcludeMissing
import com.metronome.api.core.JsonField
import com.metronome.api.core.JsonMissing
import com.metronome.api.core.JsonValue
import com.metronome.api.core.checkKnown
import com.metronome.api.core.checkRequired
import com.metronome.api.core.toImmutable
import com.metronome.api.errors.MetronomeInvalidDataException
import java.time.OffsetDateTime
import java.util.Collections
import java.util.Objects
import java.util.Optional
import kotlin.jvm.optionals.getOrNull

class ContractGetSubscriptionStatusResponse
@JsonCreator(mode = JsonCreator.Mode.DISABLED)
private constructor(
    private val data: JsonField<Data>,
    private val additionalProperties: MutableMap<String, JsonValue>,
) {

    @JsonCreator
    private constructor(
        @JsonProperty("data") @ExcludeMissing data: JsonField<Data> = JsonMissing.of()
    ) : this(data, mutableMapOf())

    /**
     * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
     *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
     */
    fun data(): Data = data.getRequired("data")

    /**
     * Returns the raw JSON value of [data].
     *
     * Unlike [data], this method doesn't throw if the JSON field has an unexpected type.
     */
    @JsonProperty("data") @ExcludeMissing fun _data(): JsonField<Data> = data

    @JsonAnySetter
    private fun putAdditionalProperty(key: String, value: JsonValue) {
        additionalProperties.put(key, value)
    }

    @JsonAnyGetter
    @ExcludeMissing
    fun _additionalProperties(): Map<String, JsonValue> =
        Collections.unmodifiableMap(additionalProperties)

    fun toBuilder() = Builder().from(this)

    companion object {

        /**
         * Returns a mutable builder for constructing an instance of
         * [ContractGetSubscriptionStatusResponse].
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         */
        @JvmStatic fun builder() = Builder()
    }

    /** A builder for [ContractGetSubscriptionStatusResponse]. */
    class Builder internal constructor() {

        private var data: JsonField<Data>? = null
        private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

        @JvmSynthetic
        internal fun from(
            contractGetSubscriptionStatusResponse: ContractGetSubscriptionStatusResponse
        ) = apply {
            data = contractGetSubscriptionStatusResponse.data
            additionalProperties =
                contractGetSubscriptionStatusResponse.additionalProperties.toMutableMap()
        }

        fun data(data: Data) = data(JsonField.of(data))

        /**
         * Sets [Builder.data] to an arbitrary JSON value.
         *
         * You should usually call [Builder.data] with a well-typed [Data] value instead. This
         * method is primarily for setting the field to an undocumented or not yet supported value.
         */
        fun data(data: JsonField<Data>) = apply { this.data = data }

        fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.clear()
            putAllAdditionalProperties(additionalProperties)
        }

        fun putAdditionalProperty(key: String, value: JsonValue) = apply {
            additionalProperties.put(key, value)
        }

        fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
            this.additionalProperties.putAll(additionalProperties)
        }

        fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

        fun removeAllAdditionalProperties(keys: Set<String>) = apply {
            keys.forEach(::removeAdditionalProperty)
        }

        /**
         * Returns an immutable instance of [ContractGetSubscriptionStatusResponse].
         *
         * Further updates to this [Builder] will not mutate the returned instance.
         *
         * The following fields are required:
         * ```java
         * .data()
         * ```
         *
         * @throws IllegalStateException if any required field is unset.
         */
        fun build(): ContractGetSubscriptionStatusResponse =
            ContractGetSubscriptionStatusResponse(
                checkRequired("data", data),
                additionalProperties.toMutableMap(),
            )
    }

    private var validated: Boolean = false

    /**
     * Validates that the types of all values in this object match their expected types recursively.
     *
     * This method is _not_ forwards compatible with new types from the API for existing fields.
     *
     * @throws MetronomeInvalidDataException if any value type in this object doesn't match its
     *   expected type.
     */
    fun validate(): ContractGetSubscriptionStatusResponse = apply {
        if (validated) {
            return@apply
        }

        data().validate()
        validated = true
    }

    fun isValid(): Boolean =
        try {
            validate()
            true
        } catch (e: MetronomeInvalidDataException) {
            false
        }

    /**
     * Returns a score indicating how many valid values are contained in this object recursively.
     *
     * Used for best match union deserialization.
     */
    @JvmSynthetic internal fun validity(): Int = (data.asKnown().getOrNull()?.validity() ?: 0)

    class Data
    @JsonCreator(mode = JsonCreator.Mode.DISABLED)
    private constructor(
        private val id: JsonField<String>,
        private val latestCycleInvoice: JsonField<LatestCycleInvoice>,
        private val openInvoices: JsonField<List<OpenInvoice>>,
        private val paidQuantity: JsonField<Double>,
        private val status: JsonField<Status>,
        private val additionalProperties: MutableMap<String, JsonValue>,
    ) {

        @JsonCreator
        private constructor(
            @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
            @JsonProperty("latest_cycle_invoice")
            @ExcludeMissing
            latestCycleInvoice: JsonField<LatestCycleInvoice> = JsonMissing.of(),
            @JsonProperty("open_invoices")
            @ExcludeMissing
            openInvoices: JsonField<List<OpenInvoice>> = JsonMissing.of(),
            @JsonProperty("paid_quantity")
            @ExcludeMissing
            paidQuantity: JsonField<Double> = JsonMissing.of(),
            @JsonProperty("status") @ExcludeMissing status: JsonField<Status> = JsonMissing.of(),
        ) : this(id, latestCycleInvoice, openInvoices, paidQuantity, status, mutableMapOf())

        /**
         * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun id(): String = id.getRequired("id")

        /**
         * @throws MetronomeInvalidDataException if the JSON field has an unexpected type (e.g. if
         *   the server responded with an unexpected value).
         */
        fun latestCycleInvoice(): Optional<LatestCycleInvoice> =
            latestCycleInvoice.getOptional("latest_cycle_invoice")

        /**
         * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun openInvoices(): List<OpenInvoice> = openInvoices.getRequired("open_invoices")

        /**
         * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun paidQuantity(): Double = paidQuantity.getRequired("paid_quantity")

        /**
         * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
         *   unexpectedly missing or null (e.g. if the server responded with an unexpected value).
         */
        fun status(): Status = status.getRequired("status")

        /**
         * Returns the raw JSON value of [id].
         *
         * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

        /**
         * Returns the raw JSON value of [latestCycleInvoice].
         *
         * Unlike [latestCycleInvoice], this method doesn't throw if the JSON field has an
         * unexpected type.
         */
        @JsonProperty("latest_cycle_invoice")
        @ExcludeMissing
        fun _latestCycleInvoice(): JsonField<LatestCycleInvoice> = latestCycleInvoice

        /**
         * Returns the raw JSON value of [openInvoices].
         *
         * Unlike [openInvoices], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("open_invoices")
        @ExcludeMissing
        fun _openInvoices(): JsonField<List<OpenInvoice>> = openInvoices

        /**
         * Returns the raw JSON value of [paidQuantity].
         *
         * Unlike [paidQuantity], this method doesn't throw if the JSON field has an unexpected
         * type.
         */
        @JsonProperty("paid_quantity")
        @ExcludeMissing
        fun _paidQuantity(): JsonField<Double> = paidQuantity

        /**
         * Returns the raw JSON value of [status].
         *
         * Unlike [status], this method doesn't throw if the JSON field has an unexpected type.
         */
        @JsonProperty("status") @ExcludeMissing fun _status(): JsonField<Status> = status

        @JsonAnySetter
        private fun putAdditionalProperty(key: String, value: JsonValue) {
            additionalProperties.put(key, value)
        }

        @JsonAnyGetter
        @ExcludeMissing
        fun _additionalProperties(): Map<String, JsonValue> =
            Collections.unmodifiableMap(additionalProperties)

        fun toBuilder() = Builder().from(this)

        companion object {

            /**
             * Returns a mutable builder for constructing an instance of [Data].
             *
             * The following fields are required:
             * ```java
             * .id()
             * .latestCycleInvoice()
             * .openInvoices()
             * .paidQuantity()
             * .status()
             * ```
             */
            @JvmStatic fun builder() = Builder()
        }

        /** A builder for [Data]. */
        class Builder internal constructor() {

            private var id: JsonField<String>? = null
            private var latestCycleInvoice: JsonField<LatestCycleInvoice>? = null
            private var openInvoices: JsonField<MutableList<OpenInvoice>>? = null
            private var paidQuantity: JsonField<Double>? = null
            private var status: JsonField<Status>? = null
            private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

            @JvmSynthetic
            internal fun from(data: Data) = apply {
                id = data.id
                latestCycleInvoice = data.latestCycleInvoice
                openInvoices = data.openInvoices.map { it.toMutableList() }
                paidQuantity = data.paidQuantity
                status = data.status
                additionalProperties = data.additionalProperties.toMutableMap()
            }

            fun id(id: String) = id(JsonField.of(id))

            /**
             * Sets [Builder.id] to an arbitrary JSON value.
             *
             * You should usually call [Builder.id] with a well-typed [String] value instead. This
             * method is primarily for setting the field to an undocumented or not yet supported
             * value.
             */
            fun id(id: JsonField<String>) = apply { this.id = id }

            fun latestCycleInvoice(latestCycleInvoice: LatestCycleInvoice?) =
                latestCycleInvoice(JsonField.ofNullable(latestCycleInvoice))

            /**
             * Alias for calling [Builder.latestCycleInvoice] with
             * `latestCycleInvoice.orElse(null)`.
             */
            fun latestCycleInvoice(latestCycleInvoice: Optional<LatestCycleInvoice>) =
                latestCycleInvoice(latestCycleInvoice.getOrNull())

            /**
             * Sets [Builder.latestCycleInvoice] to an arbitrary JSON value.
             *
             * You should usually call [Builder.latestCycleInvoice] with a well-typed
             * [LatestCycleInvoice] value instead. This method is primarily for setting the field to
             * an undocumented or not yet supported value.
             */
            fun latestCycleInvoice(latestCycleInvoice: JsonField<LatestCycleInvoice>) = apply {
                this.latestCycleInvoice = latestCycleInvoice
            }

            fun openInvoices(openInvoices: List<OpenInvoice>) =
                openInvoices(JsonField.of(openInvoices))

            /**
             * Sets [Builder.openInvoices] to an arbitrary JSON value.
             *
             * You should usually call [Builder.openInvoices] with a well-typed `List<OpenInvoice>`
             * value instead. This method is primarily for setting the field to an undocumented or
             * not yet supported value.
             */
            fun openInvoices(openInvoices: JsonField<List<OpenInvoice>>) = apply {
                this.openInvoices = openInvoices.map { it.toMutableList() }
            }

            /**
             * Adds a single [OpenInvoice] to [openInvoices].
             *
             * @throws IllegalStateException if the field was previously set to a non-list.
             */
            fun addOpenInvoice(openInvoice: OpenInvoice) = apply {
                openInvoices =
                    (openInvoices ?: JsonField.of(mutableListOf())).also {
                        checkKnown("openInvoices", it).add(openInvoice)
                    }
            }

            fun paidQuantity(paidQuantity: Double) = paidQuantity(JsonField.of(paidQuantity))

            /**
             * Sets [Builder.paidQuantity] to an arbitrary JSON value.
             *
             * You should usually call [Builder.paidQuantity] with a well-typed [Double] value
             * instead. This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun paidQuantity(paidQuantity: JsonField<Double>) = apply {
                this.paidQuantity = paidQuantity
            }

            fun status(status: Status) = status(JsonField.of(status))

            /**
             * Sets [Builder.status] to an arbitrary JSON value.
             *
             * You should usually call [Builder.status] with a well-typed [Status] value instead.
             * This method is primarily for setting the field to an undocumented or not yet
             * supported value.
             */
            fun status(status: JsonField<Status>) = apply { this.status = status }

            fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.clear()
                putAllAdditionalProperties(additionalProperties)
            }

            fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                additionalProperties.put(key, value)
            }

            fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                this.additionalProperties.putAll(additionalProperties)
            }

            fun removeAdditionalProperty(key: String) = apply { additionalProperties.remove(key) }

            fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                keys.forEach(::removeAdditionalProperty)
            }

            /**
             * Returns an immutable instance of [Data].
             *
             * Further updates to this [Builder] will not mutate the returned instance.
             *
             * The following fields are required:
             * ```java
             * .id()
             * .latestCycleInvoice()
             * .openInvoices()
             * .paidQuantity()
             * .status()
             * ```
             *
             * @throws IllegalStateException if any required field is unset.
             */
            fun build(): Data =
                Data(
                    checkRequired("id", id),
                    checkRequired("latestCycleInvoice", latestCycleInvoice),
                    checkRequired("openInvoices", openInvoices).map { it.toImmutable() },
                    checkRequired("paidQuantity", paidQuantity),
                    checkRequired("status", status),
                    additionalProperties.toMutableMap(),
                )
        }

        private var validated: Boolean = false

        /**
         * Validates that the types of all values in this object match their expected types
         * recursively.
         *
         * This method is _not_ forwards compatible with new types from the API for existing fields.
         *
         * @throws MetronomeInvalidDataException if any value type in this object doesn't match its
         *   expected type.
         */
        fun validate(): Data = apply {
            if (validated) {
                return@apply
            }

            id()
            latestCycleInvoice().ifPresent { it.validate() }
            openInvoices().forEach { it.validate() }
            paidQuantity()
            status().validate()
            validated = true
        }

        fun isValid(): Boolean =
            try {
                validate()
                true
            } catch (e: MetronomeInvalidDataException) {
                false
            }

        /**
         * Returns a score indicating how many valid values are contained in this object
         * recursively.
         *
         * Used for best match union deserialization.
         */
        @JvmSynthetic
        internal fun validity(): Int =
            (if (id.asKnown().isPresent) 1 else 0) +
                (latestCycleInvoice.asKnown().getOrNull()?.validity() ?: 0) +
                (openInvoices.asKnown().getOrNull()?.sumOf { it.validity().toInt() } ?: 0) +
                (if (paidQuantity.asKnown().isPresent) 1 else 0) +
                (status.asKnown().getOrNull()?.validity() ?: 0)

        class LatestCycleInvoice
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val endTimestamp: JsonField<OffsetDateTime>,
            private val externalInvoice: JsonField<ExternalInvoice>,
            private val quantity: JsonField<Double>,
            private val startTimestamp: JsonField<OffsetDateTime>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("end_timestamp")
                @ExcludeMissing
                endTimestamp: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("external_invoice")
                @ExcludeMissing
                externalInvoice: JsonField<ExternalInvoice> = JsonMissing.of(),
                @JsonProperty("quantity")
                @ExcludeMissing
                quantity: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("start_timestamp")
                @ExcludeMissing
                startTimestamp: JsonField<OffsetDateTime> = JsonMissing.of(),
            ) : this(id, endTimestamp, externalInvoice, quantity, startTimestamp, mutableMapOf())

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun endTimestamp(): OffsetDateTime = endTimestamp.getRequired("end_timestamp")

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun externalInvoice(): Optional<ExternalInvoice> =
                externalInvoice.getOptional("external_invoice")

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun quantity(): Double = quantity.getRequired("quantity")

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun startTimestamp(): OffsetDateTime = startTimestamp.getRequired("start_timestamp")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [endTimestamp].
             *
             * Unlike [endTimestamp], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("end_timestamp")
            @ExcludeMissing
            fun _endTimestamp(): JsonField<OffsetDateTime> = endTimestamp

            /**
             * Returns the raw JSON value of [externalInvoice].
             *
             * Unlike [externalInvoice], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("external_invoice")
            @ExcludeMissing
            fun _externalInvoice(): JsonField<ExternalInvoice> = externalInvoice

            /**
             * Returns the raw JSON value of [quantity].
             *
             * Unlike [quantity], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("quantity") @ExcludeMissing fun _quantity(): JsonField<Double> = quantity

            /**
             * Returns the raw JSON value of [startTimestamp].
             *
             * Unlike [startTimestamp], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("start_timestamp")
            @ExcludeMissing
            fun _startTimestamp(): JsonField<OffsetDateTime> = startTimestamp

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [LatestCycleInvoice].
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .endTimestamp()
                 * .externalInvoice()
                 * .quantity()
                 * .startTimestamp()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [LatestCycleInvoice]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var endTimestamp: JsonField<OffsetDateTime>? = null
                private var externalInvoice: JsonField<ExternalInvoice>? = null
                private var quantity: JsonField<Double>? = null
                private var startTimestamp: JsonField<OffsetDateTime>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(latestCycleInvoice: LatestCycleInvoice) = apply {
                    id = latestCycleInvoice.id
                    endTimestamp = latestCycleInvoice.endTimestamp
                    externalInvoice = latestCycleInvoice.externalInvoice
                    quantity = latestCycleInvoice.quantity
                    startTimestamp = latestCycleInvoice.startTimestamp
                    additionalProperties = latestCycleInvoice.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun endTimestamp(endTimestamp: OffsetDateTime) =
                    endTimestamp(JsonField.of(endTimestamp))

                /**
                 * Sets [Builder.endTimestamp] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.endTimestamp] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun endTimestamp(endTimestamp: JsonField<OffsetDateTime>) = apply {
                    this.endTimestamp = endTimestamp
                }

                fun externalInvoice(externalInvoice: ExternalInvoice?) =
                    externalInvoice(JsonField.ofNullable(externalInvoice))

                /**
                 * Alias for calling [Builder.externalInvoice] with `externalInvoice.orElse(null)`.
                 */
                fun externalInvoice(externalInvoice: Optional<ExternalInvoice>) =
                    externalInvoice(externalInvoice.getOrNull())

                /**
                 * Sets [Builder.externalInvoice] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.externalInvoice] with a well-typed
                 * [ExternalInvoice] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun externalInvoice(externalInvoice: JsonField<ExternalInvoice>) = apply {
                    this.externalInvoice = externalInvoice
                }

                fun quantity(quantity: Double) = quantity(JsonField.of(quantity))

                /**
                 * Sets [Builder.quantity] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.quantity] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun quantity(quantity: JsonField<Double>) = apply { this.quantity = quantity }

                fun startTimestamp(startTimestamp: OffsetDateTime) =
                    startTimestamp(JsonField.of(startTimestamp))

                /**
                 * Sets [Builder.startTimestamp] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.startTimestamp] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun startTimestamp(startTimestamp: JsonField<OffsetDateTime>) = apply {
                    this.startTimestamp = startTimestamp
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [LatestCycleInvoice].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .endTimestamp()
                 * .externalInvoice()
                 * .quantity()
                 * .startTimestamp()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): LatestCycleInvoice =
                    LatestCycleInvoice(
                        checkRequired("id", id),
                        checkRequired("endTimestamp", endTimestamp),
                        checkRequired("externalInvoice", externalInvoice),
                        checkRequired("quantity", quantity),
                        checkRequired("startTimestamp", startTimestamp),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws MetronomeInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): LatestCycleInvoice = apply {
                if (validated) {
                    return@apply
                }

                id()
                endTimestamp()
                externalInvoice().ifPresent { it.validate() }
                quantity()
                startTimestamp()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: MetronomeInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (endTimestamp.asKnown().isPresent) 1 else 0) +
                    (externalInvoice.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (quantity.asKnown().isPresent) 1 else 0) +
                    (if (startTimestamp.asKnown().isPresent) 1 else 0)

            class ExternalInvoice
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val externalStatus: JsonField<ExternalStatus>,
                private val billingProviderError: JsonField<String>,
                private val invoiceId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("external_status")
                    @ExcludeMissing
                    externalStatus: JsonField<ExternalStatus> = JsonMissing.of(),
                    @JsonProperty("billing_provider_error")
                    @ExcludeMissing
                    billingProviderError: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("invoice_id")
                    @ExcludeMissing
                    invoiceId: JsonField<String> = JsonMissing.of(),
                ) : this(externalStatus, billingProviderError, invoiceId, mutableMapOf())

                /**
                 * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun externalStatus(): ExternalStatus = externalStatus.getRequired("external_status")

                /**
                 * @throws MetronomeInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun billingProviderError(): Optional<String> =
                    billingProviderError.getOptional("billing_provider_error")

                /**
                 * @throws MetronomeInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun invoiceId(): Optional<String> = invoiceId.getOptional("invoice_id")

                /**
                 * Returns the raw JSON value of [externalStatus].
                 *
                 * Unlike [externalStatus], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("external_status")
                @ExcludeMissing
                fun _externalStatus(): JsonField<ExternalStatus> = externalStatus

                /**
                 * Returns the raw JSON value of [billingProviderError].
                 *
                 * Unlike [billingProviderError], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("billing_provider_error")
                @ExcludeMissing
                fun _billingProviderError(): JsonField<String> = billingProviderError

                /**
                 * Returns the raw JSON value of [invoiceId].
                 *
                 * Unlike [invoiceId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("invoice_id")
                @ExcludeMissing
                fun _invoiceId(): JsonField<String> = invoiceId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [ExternalInvoice].
                     *
                     * The following fields are required:
                     * ```java
                     * .externalStatus()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [ExternalInvoice]. */
                class Builder internal constructor() {

                    private var externalStatus: JsonField<ExternalStatus>? = null
                    private var billingProviderError: JsonField<String> = JsonMissing.of()
                    private var invoiceId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(externalInvoice: ExternalInvoice) = apply {
                        externalStatus = externalInvoice.externalStatus
                        billingProviderError = externalInvoice.billingProviderError
                        invoiceId = externalInvoice.invoiceId
                        additionalProperties = externalInvoice.additionalProperties.toMutableMap()
                    }

                    fun externalStatus(externalStatus: ExternalStatus) =
                        externalStatus(JsonField.of(externalStatus))

                    /**
                     * Sets [Builder.externalStatus] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.externalStatus] with a well-typed
                     * [ExternalStatus] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun externalStatus(externalStatus: JsonField<ExternalStatus>) = apply {
                        this.externalStatus = externalStatus
                    }

                    fun billingProviderError(billingProviderError: String) =
                        billingProviderError(JsonField.of(billingProviderError))

                    /**
                     * Sets [Builder.billingProviderError] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.billingProviderError] with a well-typed
                     * [String] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun billingProviderError(billingProviderError: JsonField<String>) = apply {
                        this.billingProviderError = billingProviderError
                    }

                    fun invoiceId(invoiceId: String) = invoiceId(JsonField.of(invoiceId))

                    /**
                     * Sets [Builder.invoiceId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.invoiceId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun invoiceId(invoiceId: JsonField<String>) = apply {
                        this.invoiceId = invoiceId
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [ExternalInvoice].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .externalStatus()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): ExternalInvoice =
                        ExternalInvoice(
                            checkRequired("externalStatus", externalStatus),
                            billingProviderError,
                            invoiceId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws MetronomeInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): ExternalInvoice = apply {
                    if (validated) {
                        return@apply
                    }

                    externalStatus().validate()
                    billingProviderError()
                    invoiceId()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: MetronomeInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (externalStatus.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (billingProviderError.asKnown().isPresent) 1 else 0) +
                        (if (invoiceId.asKnown().isPresent) 1 else 0)

                class ExternalStatus
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val DRAFT = of("DRAFT")

                        @JvmField val FINALIZED = of("FINALIZED")

                        @JvmField val PAID = of("PAID")

                        @JvmField val PARTIALLY_PAID = of("PARTIALLY_PAID")

                        @JvmField val UNCOLLECTIBLE = of("UNCOLLECTIBLE")

                        @JvmField val VOID = of("VOID")

                        @JvmField val DELETED = of("DELETED")

                        @JvmField val PAYMENT_FAILED = of("PAYMENT_FAILED")

                        @JvmField val INVALID_REQUEST_ERROR = of("INVALID_REQUEST_ERROR")

                        @JvmField val SKIPPED = of("SKIPPED")

                        @JvmField val SENT = of("SENT")

                        @JvmField val QUEUED = of("QUEUED")

                        @JvmStatic fun of(value: String) = ExternalStatus(JsonField.of(value))
                    }

                    /** An enum containing [ExternalStatus]'s known values. */
                    enum class Known {
                        DRAFT,
                        FINALIZED,
                        PAID,
                        PARTIALLY_PAID,
                        UNCOLLECTIBLE,
                        VOID,
                        DELETED,
                        PAYMENT_FAILED,
                        INVALID_REQUEST_ERROR,
                        SKIPPED,
                        SENT,
                        QUEUED,
                    }

                    /**
                     * An enum containing [ExternalStatus]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [ExternalStatus] can contain an unknown value in a couple of
                     * cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        DRAFT,
                        FINALIZED,
                        PAID,
                        PARTIALLY_PAID,
                        UNCOLLECTIBLE,
                        VOID,
                        DELETED,
                        PAYMENT_FAILED,
                        INVALID_REQUEST_ERROR,
                        SKIPPED,
                        SENT,
                        QUEUED,
                        /**
                         * An enum member indicating that [ExternalStatus] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            DRAFT -> Value.DRAFT
                            FINALIZED -> Value.FINALIZED
                            PAID -> Value.PAID
                            PARTIALLY_PAID -> Value.PARTIALLY_PAID
                            UNCOLLECTIBLE -> Value.UNCOLLECTIBLE
                            VOID -> Value.VOID
                            DELETED -> Value.DELETED
                            PAYMENT_FAILED -> Value.PAYMENT_FAILED
                            INVALID_REQUEST_ERROR -> Value.INVALID_REQUEST_ERROR
                            SKIPPED -> Value.SKIPPED
                            SENT -> Value.SENT
                            QUEUED -> Value.QUEUED
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws MetronomeInvalidDataException if this class instance's value is a not
                     *   a known member.
                     */
                    fun known(): Known =
                        when (this) {
                            DRAFT -> Known.DRAFT
                            FINALIZED -> Known.FINALIZED
                            PAID -> Known.PAID
                            PARTIALLY_PAID -> Known.PARTIALLY_PAID
                            UNCOLLECTIBLE -> Known.UNCOLLECTIBLE
                            VOID -> Known.VOID
                            DELETED -> Known.DELETED
                            PAYMENT_FAILED -> Known.PAYMENT_FAILED
                            INVALID_REQUEST_ERROR -> Known.INVALID_REQUEST_ERROR
                            SKIPPED -> Known.SKIPPED
                            SENT -> Known.SENT
                            QUEUED -> Known.QUEUED
                            else ->
                                throw MetronomeInvalidDataException(
                                    "Unknown ExternalStatus: $value"
                                )
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws MetronomeInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            MetronomeInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws MetronomeInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): ExternalStatus = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: MetronomeInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is ExternalStatus && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is ExternalInvoice &&
                        externalStatus == other.externalStatus &&
                        billingProviderError == other.billingProviderError &&
                        invoiceId == other.invoiceId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        externalStatus,
                        billingProviderError,
                        invoiceId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "ExternalInvoice{externalStatus=$externalStatus, billingProviderError=$billingProviderError, invoiceId=$invoiceId, additionalProperties=$additionalProperties}"
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is LatestCycleInvoice &&
                    id == other.id &&
                    endTimestamp == other.endTimestamp &&
                    externalInvoice == other.externalInvoice &&
                    quantity == other.quantity &&
                    startTimestamp == other.startTimestamp &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    endTimestamp,
                    externalInvoice,
                    quantity,
                    startTimestamp,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "LatestCycleInvoice{id=$id, endTimestamp=$endTimestamp, externalInvoice=$externalInvoice, quantity=$quantity, startTimestamp=$startTimestamp, additionalProperties=$additionalProperties}"
        }

        class OpenInvoice
        @JsonCreator(mode = JsonCreator.Mode.DISABLED)
        private constructor(
            private val id: JsonField<String>,
            private val endTimestamp: JsonField<OffsetDateTime>,
            private val externalInvoice: JsonField<ExternalInvoice>,
            private val quantity: JsonField<Double>,
            private val reason: JsonField<Reason>,
            private val startTimestamp: JsonField<OffsetDateTime>,
            private val additionalProperties: MutableMap<String, JsonValue>,
        ) {

            @JsonCreator
            private constructor(
                @JsonProperty("id") @ExcludeMissing id: JsonField<String> = JsonMissing.of(),
                @JsonProperty("end_timestamp")
                @ExcludeMissing
                endTimestamp: JsonField<OffsetDateTime> = JsonMissing.of(),
                @JsonProperty("external_invoice")
                @ExcludeMissing
                externalInvoice: JsonField<ExternalInvoice> = JsonMissing.of(),
                @JsonProperty("quantity")
                @ExcludeMissing
                quantity: JsonField<Double> = JsonMissing.of(),
                @JsonProperty("reason")
                @ExcludeMissing
                reason: JsonField<Reason> = JsonMissing.of(),
                @JsonProperty("start_timestamp")
                @ExcludeMissing
                startTimestamp: JsonField<OffsetDateTime> = JsonMissing.of(),
            ) : this(
                id,
                endTimestamp,
                externalInvoice,
                quantity,
                reason,
                startTimestamp,
                mutableMapOf(),
            )

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun id(): String = id.getRequired("id")

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun endTimestamp(): OffsetDateTime = endTimestamp.getRequired("end_timestamp")

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type (e.g.
             *   if the server responded with an unexpected value).
             */
            fun externalInvoice(): Optional<ExternalInvoice> =
                externalInvoice.getOptional("external_invoice")

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun quantity(): Double = quantity.getRequired("quantity")

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun reason(): Reason = reason.getRequired("reason")

            /**
             * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or is
             *   unexpectedly missing or null (e.g. if the server responded with an unexpected
             *   value).
             */
            fun startTimestamp(): OffsetDateTime = startTimestamp.getRequired("start_timestamp")

            /**
             * Returns the raw JSON value of [id].
             *
             * Unlike [id], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("id") @ExcludeMissing fun _id(): JsonField<String> = id

            /**
             * Returns the raw JSON value of [endTimestamp].
             *
             * Unlike [endTimestamp], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("end_timestamp")
            @ExcludeMissing
            fun _endTimestamp(): JsonField<OffsetDateTime> = endTimestamp

            /**
             * Returns the raw JSON value of [externalInvoice].
             *
             * Unlike [externalInvoice], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("external_invoice")
            @ExcludeMissing
            fun _externalInvoice(): JsonField<ExternalInvoice> = externalInvoice

            /**
             * Returns the raw JSON value of [quantity].
             *
             * Unlike [quantity], this method doesn't throw if the JSON field has an unexpected
             * type.
             */
            @JsonProperty("quantity") @ExcludeMissing fun _quantity(): JsonField<Double> = quantity

            /**
             * Returns the raw JSON value of [reason].
             *
             * Unlike [reason], this method doesn't throw if the JSON field has an unexpected type.
             */
            @JsonProperty("reason") @ExcludeMissing fun _reason(): JsonField<Reason> = reason

            /**
             * Returns the raw JSON value of [startTimestamp].
             *
             * Unlike [startTimestamp], this method doesn't throw if the JSON field has an
             * unexpected type.
             */
            @JsonProperty("start_timestamp")
            @ExcludeMissing
            fun _startTimestamp(): JsonField<OffsetDateTime> = startTimestamp

            @JsonAnySetter
            private fun putAdditionalProperty(key: String, value: JsonValue) {
                additionalProperties.put(key, value)
            }

            @JsonAnyGetter
            @ExcludeMissing
            fun _additionalProperties(): Map<String, JsonValue> =
                Collections.unmodifiableMap(additionalProperties)

            fun toBuilder() = Builder().from(this)

            companion object {

                /**
                 * Returns a mutable builder for constructing an instance of [OpenInvoice].
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .endTimestamp()
                 * .externalInvoice()
                 * .quantity()
                 * .reason()
                 * .startTimestamp()
                 * ```
                 */
                @JvmStatic fun builder() = Builder()
            }

            /** A builder for [OpenInvoice]. */
            class Builder internal constructor() {

                private var id: JsonField<String>? = null
                private var endTimestamp: JsonField<OffsetDateTime>? = null
                private var externalInvoice: JsonField<ExternalInvoice>? = null
                private var quantity: JsonField<Double>? = null
                private var reason: JsonField<Reason>? = null
                private var startTimestamp: JsonField<OffsetDateTime>? = null
                private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                @JvmSynthetic
                internal fun from(openInvoice: OpenInvoice) = apply {
                    id = openInvoice.id
                    endTimestamp = openInvoice.endTimestamp
                    externalInvoice = openInvoice.externalInvoice
                    quantity = openInvoice.quantity
                    reason = openInvoice.reason
                    startTimestamp = openInvoice.startTimestamp
                    additionalProperties = openInvoice.additionalProperties.toMutableMap()
                }

                fun id(id: String) = id(JsonField.of(id))

                /**
                 * Sets [Builder.id] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.id] with a well-typed [String] value instead.
                 * This method is primarily for setting the field to an undocumented or not yet
                 * supported value.
                 */
                fun id(id: JsonField<String>) = apply { this.id = id }

                fun endTimestamp(endTimestamp: OffsetDateTime) =
                    endTimestamp(JsonField.of(endTimestamp))

                /**
                 * Sets [Builder.endTimestamp] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.endTimestamp] with a well-typed [OffsetDateTime]
                 * value instead. This method is primarily for setting the field to an undocumented
                 * or not yet supported value.
                 */
                fun endTimestamp(endTimestamp: JsonField<OffsetDateTime>) = apply {
                    this.endTimestamp = endTimestamp
                }

                fun externalInvoice(externalInvoice: ExternalInvoice?) =
                    externalInvoice(JsonField.ofNullable(externalInvoice))

                /**
                 * Alias for calling [Builder.externalInvoice] with `externalInvoice.orElse(null)`.
                 */
                fun externalInvoice(externalInvoice: Optional<ExternalInvoice>) =
                    externalInvoice(externalInvoice.getOrNull())

                /**
                 * Sets [Builder.externalInvoice] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.externalInvoice] with a well-typed
                 * [ExternalInvoice] value instead. This method is primarily for setting the field
                 * to an undocumented or not yet supported value.
                 */
                fun externalInvoice(externalInvoice: JsonField<ExternalInvoice>) = apply {
                    this.externalInvoice = externalInvoice
                }

                fun quantity(quantity: Double) = quantity(JsonField.of(quantity))

                /**
                 * Sets [Builder.quantity] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.quantity] with a well-typed [Double] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun quantity(quantity: JsonField<Double>) = apply { this.quantity = quantity }

                fun reason(reason: Reason) = reason(JsonField.of(reason))

                /**
                 * Sets [Builder.reason] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.reason] with a well-typed [Reason] value
                 * instead. This method is primarily for setting the field to an undocumented or not
                 * yet supported value.
                 */
                fun reason(reason: JsonField<Reason>) = apply { this.reason = reason }

                fun startTimestamp(startTimestamp: OffsetDateTime) =
                    startTimestamp(JsonField.of(startTimestamp))

                /**
                 * Sets [Builder.startTimestamp] to an arbitrary JSON value.
                 *
                 * You should usually call [Builder.startTimestamp] with a well-typed
                 * [OffsetDateTime] value instead. This method is primarily for setting the field to
                 * an undocumented or not yet supported value.
                 */
                fun startTimestamp(startTimestamp: JsonField<OffsetDateTime>) = apply {
                    this.startTimestamp = startTimestamp
                }

                fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                    this.additionalProperties.clear()
                    putAllAdditionalProperties(additionalProperties)
                }

                fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                    additionalProperties.put(key, value)
                }

                fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                    apply {
                        this.additionalProperties.putAll(additionalProperties)
                    }

                fun removeAdditionalProperty(key: String) = apply {
                    additionalProperties.remove(key)
                }

                fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                    keys.forEach(::removeAdditionalProperty)
                }

                /**
                 * Returns an immutable instance of [OpenInvoice].
                 *
                 * Further updates to this [Builder] will not mutate the returned instance.
                 *
                 * The following fields are required:
                 * ```java
                 * .id()
                 * .endTimestamp()
                 * .externalInvoice()
                 * .quantity()
                 * .reason()
                 * .startTimestamp()
                 * ```
                 *
                 * @throws IllegalStateException if any required field is unset.
                 */
                fun build(): OpenInvoice =
                    OpenInvoice(
                        checkRequired("id", id),
                        checkRequired("endTimestamp", endTimestamp),
                        checkRequired("externalInvoice", externalInvoice),
                        checkRequired("quantity", quantity),
                        checkRequired("reason", reason),
                        checkRequired("startTimestamp", startTimestamp),
                        additionalProperties.toMutableMap(),
                    )
            }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws MetronomeInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): OpenInvoice = apply {
                if (validated) {
                    return@apply
                }

                id()
                endTimestamp()
                externalInvoice().ifPresent { it.validate() }
                quantity()
                reason().validate()
                startTimestamp()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: MetronomeInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic
            internal fun validity(): Int =
                (if (id.asKnown().isPresent) 1 else 0) +
                    (if (endTimestamp.asKnown().isPresent) 1 else 0) +
                    (externalInvoice.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (quantity.asKnown().isPresent) 1 else 0) +
                    (reason.asKnown().getOrNull()?.validity() ?: 0) +
                    (if (startTimestamp.asKnown().isPresent) 1 else 0)

            class ExternalInvoice
            @JsonCreator(mode = JsonCreator.Mode.DISABLED)
            private constructor(
                private val externalStatus: JsonField<ExternalStatus>,
                private val billingProviderError: JsonField<String>,
                private val invoiceId: JsonField<String>,
                private val additionalProperties: MutableMap<String, JsonValue>,
            ) {

                @JsonCreator
                private constructor(
                    @JsonProperty("external_status")
                    @ExcludeMissing
                    externalStatus: JsonField<ExternalStatus> = JsonMissing.of(),
                    @JsonProperty("billing_provider_error")
                    @ExcludeMissing
                    billingProviderError: JsonField<String> = JsonMissing.of(),
                    @JsonProperty("invoice_id")
                    @ExcludeMissing
                    invoiceId: JsonField<String> = JsonMissing.of(),
                ) : this(externalStatus, billingProviderError, invoiceId, mutableMapOf())

                /**
                 * @throws MetronomeInvalidDataException if the JSON field has an unexpected type or
                 *   is unexpectedly missing or null (e.g. if the server responded with an
                 *   unexpected value).
                 */
                fun externalStatus(): ExternalStatus = externalStatus.getRequired("external_status")

                /**
                 * @throws MetronomeInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun billingProviderError(): Optional<String> =
                    billingProviderError.getOptional("billing_provider_error")

                /**
                 * @throws MetronomeInvalidDataException if the JSON field has an unexpected type
                 *   (e.g. if the server responded with an unexpected value).
                 */
                fun invoiceId(): Optional<String> = invoiceId.getOptional("invoice_id")

                /**
                 * Returns the raw JSON value of [externalStatus].
                 *
                 * Unlike [externalStatus], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("external_status")
                @ExcludeMissing
                fun _externalStatus(): JsonField<ExternalStatus> = externalStatus

                /**
                 * Returns the raw JSON value of [billingProviderError].
                 *
                 * Unlike [billingProviderError], this method doesn't throw if the JSON field has an
                 * unexpected type.
                 */
                @JsonProperty("billing_provider_error")
                @ExcludeMissing
                fun _billingProviderError(): JsonField<String> = billingProviderError

                /**
                 * Returns the raw JSON value of [invoiceId].
                 *
                 * Unlike [invoiceId], this method doesn't throw if the JSON field has an unexpected
                 * type.
                 */
                @JsonProperty("invoice_id")
                @ExcludeMissing
                fun _invoiceId(): JsonField<String> = invoiceId

                @JsonAnySetter
                private fun putAdditionalProperty(key: String, value: JsonValue) {
                    additionalProperties.put(key, value)
                }

                @JsonAnyGetter
                @ExcludeMissing
                fun _additionalProperties(): Map<String, JsonValue> =
                    Collections.unmodifiableMap(additionalProperties)

                fun toBuilder() = Builder().from(this)

                companion object {

                    /**
                     * Returns a mutable builder for constructing an instance of [ExternalInvoice].
                     *
                     * The following fields are required:
                     * ```java
                     * .externalStatus()
                     * ```
                     */
                    @JvmStatic fun builder() = Builder()
                }

                /** A builder for [ExternalInvoice]. */
                class Builder internal constructor() {

                    private var externalStatus: JsonField<ExternalStatus>? = null
                    private var billingProviderError: JsonField<String> = JsonMissing.of()
                    private var invoiceId: JsonField<String> = JsonMissing.of()
                    private var additionalProperties: MutableMap<String, JsonValue> = mutableMapOf()

                    @JvmSynthetic
                    internal fun from(externalInvoice: ExternalInvoice) = apply {
                        externalStatus = externalInvoice.externalStatus
                        billingProviderError = externalInvoice.billingProviderError
                        invoiceId = externalInvoice.invoiceId
                        additionalProperties = externalInvoice.additionalProperties.toMutableMap()
                    }

                    fun externalStatus(externalStatus: ExternalStatus) =
                        externalStatus(JsonField.of(externalStatus))

                    /**
                     * Sets [Builder.externalStatus] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.externalStatus] with a well-typed
                     * [ExternalStatus] value instead. This method is primarily for setting the
                     * field to an undocumented or not yet supported value.
                     */
                    fun externalStatus(externalStatus: JsonField<ExternalStatus>) = apply {
                        this.externalStatus = externalStatus
                    }

                    fun billingProviderError(billingProviderError: String) =
                        billingProviderError(JsonField.of(billingProviderError))

                    /**
                     * Sets [Builder.billingProviderError] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.billingProviderError] with a well-typed
                     * [String] value instead. This method is primarily for setting the field to an
                     * undocumented or not yet supported value.
                     */
                    fun billingProviderError(billingProviderError: JsonField<String>) = apply {
                        this.billingProviderError = billingProviderError
                    }

                    fun invoiceId(invoiceId: String) = invoiceId(JsonField.of(invoiceId))

                    /**
                     * Sets [Builder.invoiceId] to an arbitrary JSON value.
                     *
                     * You should usually call [Builder.invoiceId] with a well-typed [String] value
                     * instead. This method is primarily for setting the field to an undocumented or
                     * not yet supported value.
                     */
                    fun invoiceId(invoiceId: JsonField<String>) = apply {
                        this.invoiceId = invoiceId
                    }

                    fun additionalProperties(additionalProperties: Map<String, JsonValue>) = apply {
                        this.additionalProperties.clear()
                        putAllAdditionalProperties(additionalProperties)
                    }

                    fun putAdditionalProperty(key: String, value: JsonValue) = apply {
                        additionalProperties.put(key, value)
                    }

                    fun putAllAdditionalProperties(additionalProperties: Map<String, JsonValue>) =
                        apply {
                            this.additionalProperties.putAll(additionalProperties)
                        }

                    fun removeAdditionalProperty(key: String) = apply {
                        additionalProperties.remove(key)
                    }

                    fun removeAllAdditionalProperties(keys: Set<String>) = apply {
                        keys.forEach(::removeAdditionalProperty)
                    }

                    /**
                     * Returns an immutable instance of [ExternalInvoice].
                     *
                     * Further updates to this [Builder] will not mutate the returned instance.
                     *
                     * The following fields are required:
                     * ```java
                     * .externalStatus()
                     * ```
                     *
                     * @throws IllegalStateException if any required field is unset.
                     */
                    fun build(): ExternalInvoice =
                        ExternalInvoice(
                            checkRequired("externalStatus", externalStatus),
                            billingProviderError,
                            invoiceId,
                            additionalProperties.toMutableMap(),
                        )
                }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws MetronomeInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): ExternalInvoice = apply {
                    if (validated) {
                        return@apply
                    }

                    externalStatus().validate()
                    billingProviderError()
                    invoiceId()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: MetronomeInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic
                internal fun validity(): Int =
                    (externalStatus.asKnown().getOrNull()?.validity() ?: 0) +
                        (if (billingProviderError.asKnown().isPresent) 1 else 0) +
                        (if (invoiceId.asKnown().isPresent) 1 else 0)

                class ExternalStatus
                @JsonCreator
                private constructor(private val value: JsonField<String>) : Enum {

                    /**
                     * Returns this class instance's raw value.
                     *
                     * This is usually only useful if this instance was deserialized from data that
                     * doesn't match any known member, and you want to know that value. For example,
                     * if the SDK is on an older version than the API, then the API may respond with
                     * new members that the SDK is unaware of.
                     */
                    @com.fasterxml.jackson.annotation.JsonValue
                    fun _value(): JsonField<String> = value

                    companion object {

                        @JvmField val DRAFT = of("DRAFT")

                        @JvmField val FINALIZED = of("FINALIZED")

                        @JvmField val PAID = of("PAID")

                        @JvmField val PARTIALLY_PAID = of("PARTIALLY_PAID")

                        @JvmField val UNCOLLECTIBLE = of("UNCOLLECTIBLE")

                        @JvmField val VOID = of("VOID")

                        @JvmField val DELETED = of("DELETED")

                        @JvmField val PAYMENT_FAILED = of("PAYMENT_FAILED")

                        @JvmField val INVALID_REQUEST_ERROR = of("INVALID_REQUEST_ERROR")

                        @JvmField val SKIPPED = of("SKIPPED")

                        @JvmField val SENT = of("SENT")

                        @JvmField val QUEUED = of("QUEUED")

                        @JvmStatic fun of(value: String) = ExternalStatus(JsonField.of(value))
                    }

                    /** An enum containing [ExternalStatus]'s known values. */
                    enum class Known {
                        DRAFT,
                        FINALIZED,
                        PAID,
                        PARTIALLY_PAID,
                        UNCOLLECTIBLE,
                        VOID,
                        DELETED,
                        PAYMENT_FAILED,
                        INVALID_REQUEST_ERROR,
                        SKIPPED,
                        SENT,
                        QUEUED,
                    }

                    /**
                     * An enum containing [ExternalStatus]'s known values, as well as an [_UNKNOWN]
                     * member.
                     *
                     * An instance of [ExternalStatus] can contain an unknown value in a couple of
                     * cases:
                     * - It was deserialized from data that doesn't match any known member. For
                     *   example, if the SDK is on an older version than the API, then the API may
                     *   respond with new members that the SDK is unaware of.
                     * - It was constructed with an arbitrary value using the [of] method.
                     */
                    enum class Value {
                        DRAFT,
                        FINALIZED,
                        PAID,
                        PARTIALLY_PAID,
                        UNCOLLECTIBLE,
                        VOID,
                        DELETED,
                        PAYMENT_FAILED,
                        INVALID_REQUEST_ERROR,
                        SKIPPED,
                        SENT,
                        QUEUED,
                        /**
                         * An enum member indicating that [ExternalStatus] was instantiated with an
                         * unknown value.
                         */
                        _UNKNOWN,
                    }

                    /**
                     * Returns an enum member corresponding to this class instance's value, or
                     * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                     *
                     * Use the [known] method instead if you're certain the value is always known or
                     * if you want to throw for the unknown case.
                     */
                    fun value(): Value =
                        when (this) {
                            DRAFT -> Value.DRAFT
                            FINALIZED -> Value.FINALIZED
                            PAID -> Value.PAID
                            PARTIALLY_PAID -> Value.PARTIALLY_PAID
                            UNCOLLECTIBLE -> Value.UNCOLLECTIBLE
                            VOID -> Value.VOID
                            DELETED -> Value.DELETED
                            PAYMENT_FAILED -> Value.PAYMENT_FAILED
                            INVALID_REQUEST_ERROR -> Value.INVALID_REQUEST_ERROR
                            SKIPPED -> Value.SKIPPED
                            SENT -> Value.SENT
                            QUEUED -> Value.QUEUED
                            else -> Value._UNKNOWN
                        }

                    /**
                     * Returns an enum member corresponding to this class instance's value.
                     *
                     * Use the [value] method instead if you're uncertain the value is always known
                     * and don't want to throw for the unknown case.
                     *
                     * @throws MetronomeInvalidDataException if this class instance's value is a not
                     *   a known member.
                     */
                    fun known(): Known =
                        when (this) {
                            DRAFT -> Known.DRAFT
                            FINALIZED -> Known.FINALIZED
                            PAID -> Known.PAID
                            PARTIALLY_PAID -> Known.PARTIALLY_PAID
                            UNCOLLECTIBLE -> Known.UNCOLLECTIBLE
                            VOID -> Known.VOID
                            DELETED -> Known.DELETED
                            PAYMENT_FAILED -> Known.PAYMENT_FAILED
                            INVALID_REQUEST_ERROR -> Known.INVALID_REQUEST_ERROR
                            SKIPPED -> Known.SKIPPED
                            SENT -> Known.SENT
                            QUEUED -> Known.QUEUED
                            else ->
                                throw MetronomeInvalidDataException(
                                    "Unknown ExternalStatus: $value"
                                )
                        }

                    /**
                     * Returns this class instance's primitive wire representation.
                     *
                     * This differs from the [toString] method because that method is primarily for
                     * debugging and generally doesn't throw.
                     *
                     * @throws MetronomeInvalidDataException if this class instance's value does not
                     *   have the expected primitive type.
                     */
                    fun asString(): String =
                        _value().asString().orElseThrow {
                            MetronomeInvalidDataException("Value is not a String")
                        }

                    private var validated: Boolean = false

                    /**
                     * Validates that the types of all values in this object match their expected
                     * types recursively.
                     *
                     * This method is _not_ forwards compatible with new types from the API for
                     * existing fields.
                     *
                     * @throws MetronomeInvalidDataException if any value type in this object
                     *   doesn't match its expected type.
                     */
                    fun validate(): ExternalStatus = apply {
                        if (validated) {
                            return@apply
                        }

                        known()
                        validated = true
                    }

                    fun isValid(): Boolean =
                        try {
                            validate()
                            true
                        } catch (e: MetronomeInvalidDataException) {
                            false
                        }

                    /**
                     * Returns a score indicating how many valid values are contained in this object
                     * recursively.
                     *
                     * Used for best match union deserialization.
                     */
                    @JvmSynthetic
                    internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                    override fun equals(other: Any?): Boolean {
                        if (this === other) {
                            return true
                        }

                        return other is ExternalStatus && value == other.value
                    }

                    override fun hashCode() = value.hashCode()

                    override fun toString() = value.toString()
                }

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is ExternalInvoice &&
                        externalStatus == other.externalStatus &&
                        billingProviderError == other.billingProviderError &&
                        invoiceId == other.invoiceId &&
                        additionalProperties == other.additionalProperties
                }

                private val hashCode: Int by lazy {
                    Objects.hash(
                        externalStatus,
                        billingProviderError,
                        invoiceId,
                        additionalProperties,
                    )
                }

                override fun hashCode(): Int = hashCode

                override fun toString() =
                    "ExternalInvoice{externalStatus=$externalStatus, billingProviderError=$billingProviderError, invoiceId=$invoiceId, additionalProperties=$additionalProperties}"
            }

            class Reason @JsonCreator private constructor(private val value: JsonField<String>) :
                Enum {

                /**
                 * Returns this class instance's raw value.
                 *
                 * This is usually only useful if this instance was deserialized from data that
                 * doesn't match any known member, and you want to know that value. For example, if
                 * the SDK is on an older version than the API, then the API may respond with new
                 * members that the SDK is unaware of.
                 */
                @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

                companion object {

                    @JvmField val SUBSCRIPTION_CYCLE = of("subscription_cycle")

                    @JvmField val SUBSCRIPTION_QUANTITY_UPDATE = of("subscription_quantity_update")

                    @JvmStatic fun of(value: String) = Reason(JsonField.of(value))
                }

                /** An enum containing [Reason]'s known values. */
                enum class Known {
                    SUBSCRIPTION_CYCLE,
                    SUBSCRIPTION_QUANTITY_UPDATE,
                }

                /**
                 * An enum containing [Reason]'s known values, as well as an [_UNKNOWN] member.
                 *
                 * An instance of [Reason] can contain an unknown value in a couple of cases:
                 * - It was deserialized from data that doesn't match any known member. For example,
                 *   if the SDK is on an older version than the API, then the API may respond with
                 *   new members that the SDK is unaware of.
                 * - It was constructed with an arbitrary value using the [of] method.
                 */
                enum class Value {
                    SUBSCRIPTION_CYCLE,
                    SUBSCRIPTION_QUANTITY_UPDATE,
                    /**
                     * An enum member indicating that [Reason] was instantiated with an unknown
                     * value.
                     */
                    _UNKNOWN,
                }

                /**
                 * Returns an enum member corresponding to this class instance's value, or
                 * [Value._UNKNOWN] if the class was instantiated with an unknown value.
                 *
                 * Use the [known] method instead if you're certain the value is always known or if
                 * you want to throw for the unknown case.
                 */
                fun value(): Value =
                    when (this) {
                        SUBSCRIPTION_CYCLE -> Value.SUBSCRIPTION_CYCLE
                        SUBSCRIPTION_QUANTITY_UPDATE -> Value.SUBSCRIPTION_QUANTITY_UPDATE
                        else -> Value._UNKNOWN
                    }

                /**
                 * Returns an enum member corresponding to this class instance's value.
                 *
                 * Use the [value] method instead if you're uncertain the value is always known and
                 * don't want to throw for the unknown case.
                 *
                 * @throws MetronomeInvalidDataException if this class instance's value is a not a
                 *   known member.
                 */
                fun known(): Known =
                    when (this) {
                        SUBSCRIPTION_CYCLE -> Known.SUBSCRIPTION_CYCLE
                        SUBSCRIPTION_QUANTITY_UPDATE -> Known.SUBSCRIPTION_QUANTITY_UPDATE
                        else -> throw MetronomeInvalidDataException("Unknown Reason: $value")
                    }

                /**
                 * Returns this class instance's primitive wire representation.
                 *
                 * This differs from the [toString] method because that method is primarily for
                 * debugging and generally doesn't throw.
                 *
                 * @throws MetronomeInvalidDataException if this class instance's value does not
                 *   have the expected primitive type.
                 */
                fun asString(): String =
                    _value().asString().orElseThrow {
                        MetronomeInvalidDataException("Value is not a String")
                    }

                private var validated: Boolean = false

                /**
                 * Validates that the types of all values in this object match their expected types
                 * recursively.
                 *
                 * This method is _not_ forwards compatible with new types from the API for existing
                 * fields.
                 *
                 * @throws MetronomeInvalidDataException if any value type in this object doesn't
                 *   match its expected type.
                 */
                fun validate(): Reason = apply {
                    if (validated) {
                        return@apply
                    }

                    known()
                    validated = true
                }

                fun isValid(): Boolean =
                    try {
                        validate()
                        true
                    } catch (e: MetronomeInvalidDataException) {
                        false
                    }

                /**
                 * Returns a score indicating how many valid values are contained in this object
                 * recursively.
                 *
                 * Used for best match union deserialization.
                 */
                @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

                override fun equals(other: Any?): Boolean {
                    if (this === other) {
                        return true
                    }

                    return other is Reason && value == other.value
                }

                override fun hashCode() = value.hashCode()

                override fun toString() = value.toString()
            }

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is OpenInvoice &&
                    id == other.id &&
                    endTimestamp == other.endTimestamp &&
                    externalInvoice == other.externalInvoice &&
                    quantity == other.quantity &&
                    reason == other.reason &&
                    startTimestamp == other.startTimestamp &&
                    additionalProperties == other.additionalProperties
            }

            private val hashCode: Int by lazy {
                Objects.hash(
                    id,
                    endTimestamp,
                    externalInvoice,
                    quantity,
                    reason,
                    startTimestamp,
                    additionalProperties,
                )
            }

            override fun hashCode(): Int = hashCode

            override fun toString() =
                "OpenInvoice{id=$id, endTimestamp=$endTimestamp, externalInvoice=$externalInvoice, quantity=$quantity, reason=$reason, startTimestamp=$startTimestamp, additionalProperties=$additionalProperties}"
        }

        class Status @JsonCreator private constructor(private val value: JsonField<String>) : Enum {

            /**
             * Returns this class instance's raw value.
             *
             * This is usually only useful if this instance was deserialized from data that doesn't
             * match any known member, and you want to know that value. For example, if the SDK is
             * on an older version than the API, then the API may respond with new members that the
             * SDK is unaware of.
             */
            @com.fasterxml.jackson.annotation.JsonValue fun _value(): JsonField<String> = value

            companion object {

                @JvmField val NOT_STARTED = of("NOT_STARTED")

                @JvmField val INCOMPLETE = of("INCOMPLETE")

                @JvmField val ACTIVE = of("ACTIVE")

                @JvmField val UNPAID = of("UNPAID")

                @JvmField val ENDED = of("ENDED")

                @JvmStatic fun of(value: String) = Status(JsonField.of(value))
            }

            /** An enum containing [Status]'s known values. */
            enum class Known {
                NOT_STARTED,
                INCOMPLETE,
                ACTIVE,
                UNPAID,
                ENDED,
            }

            /**
             * An enum containing [Status]'s known values, as well as an [_UNKNOWN] member.
             *
             * An instance of [Status] can contain an unknown value in a couple of cases:
             * - It was deserialized from data that doesn't match any known member. For example, if
             *   the SDK is on an older version than the API, then the API may respond with new
             *   members that the SDK is unaware of.
             * - It was constructed with an arbitrary value using the [of] method.
             */
            enum class Value {
                NOT_STARTED,
                INCOMPLETE,
                ACTIVE,
                UNPAID,
                ENDED,
                /**
                 * An enum member indicating that [Status] was instantiated with an unknown value.
                 */
                _UNKNOWN,
            }

            /**
             * Returns an enum member corresponding to this class instance's value, or
             * [Value._UNKNOWN] if the class was instantiated with an unknown value.
             *
             * Use the [known] method instead if you're certain the value is always known or if you
             * want to throw for the unknown case.
             */
            fun value(): Value =
                when (this) {
                    NOT_STARTED -> Value.NOT_STARTED
                    INCOMPLETE -> Value.INCOMPLETE
                    ACTIVE -> Value.ACTIVE
                    UNPAID -> Value.UNPAID
                    ENDED -> Value.ENDED
                    else -> Value._UNKNOWN
                }

            /**
             * Returns an enum member corresponding to this class instance's value.
             *
             * Use the [value] method instead if you're uncertain the value is always known and
             * don't want to throw for the unknown case.
             *
             * @throws MetronomeInvalidDataException if this class instance's value is a not a known
             *   member.
             */
            fun known(): Known =
                when (this) {
                    NOT_STARTED -> Known.NOT_STARTED
                    INCOMPLETE -> Known.INCOMPLETE
                    ACTIVE -> Known.ACTIVE
                    UNPAID -> Known.UNPAID
                    ENDED -> Known.ENDED
                    else -> throw MetronomeInvalidDataException("Unknown Status: $value")
                }

            /**
             * Returns this class instance's primitive wire representation.
             *
             * This differs from the [toString] method because that method is primarily for
             * debugging and generally doesn't throw.
             *
             * @throws MetronomeInvalidDataException if this class instance's value does not have
             *   the expected primitive type.
             */
            fun asString(): String =
                _value().asString().orElseThrow {
                    MetronomeInvalidDataException("Value is not a String")
                }

            private var validated: Boolean = false

            /**
             * Validates that the types of all values in this object match their expected types
             * recursively.
             *
             * This method is _not_ forwards compatible with new types from the API for existing
             * fields.
             *
             * @throws MetronomeInvalidDataException if any value type in this object doesn't match
             *   its expected type.
             */
            fun validate(): Status = apply {
                if (validated) {
                    return@apply
                }

                known()
                validated = true
            }

            fun isValid(): Boolean =
                try {
                    validate()
                    true
                } catch (e: MetronomeInvalidDataException) {
                    false
                }

            /**
             * Returns a score indicating how many valid values are contained in this object
             * recursively.
             *
             * Used for best match union deserialization.
             */
            @JvmSynthetic internal fun validity(): Int = if (value() == Value._UNKNOWN) 0 else 1

            override fun equals(other: Any?): Boolean {
                if (this === other) {
                    return true
                }

                return other is Status && value == other.value
            }

            override fun hashCode() = value.hashCode()

            override fun toString() = value.toString()
        }

        override fun equals(other: Any?): Boolean {
            if (this === other) {
                return true
            }

            return other is Data &&
                id == other.id &&
                latestCycleInvoice == other.latestCycleInvoice &&
                openInvoices == other.openInvoices &&
                paidQuantity == other.paidQuantity &&
                status == other.status &&
                additionalProperties == other.additionalProperties
        }

        private val hashCode: Int by lazy {
            Objects.hash(
                id,
                latestCycleInvoice,
                openInvoices,
                paidQuantity,
                status,
                additionalProperties,
            )
        }

        override fun hashCode(): Int = hashCode

        override fun toString() =
            "Data{id=$id, latestCycleInvoice=$latestCycleInvoice, openInvoices=$openInvoices, paidQuantity=$paidQuantity, status=$status, additionalProperties=$additionalProperties}"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) {
            return true
        }

        return other is ContractGetSubscriptionStatusResponse &&
            data == other.data &&
            additionalProperties == other.additionalProperties
    }

    private val hashCode: Int by lazy { Objects.hash(data, additionalProperties) }

    override fun hashCode(): Int = hashCode

    override fun toString() =
        "ContractGetSubscriptionStatusResponse{data=$data, additionalProperties=$additionalProperties}"
}
