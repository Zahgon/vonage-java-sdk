/*
 *   Copyright 2025 Vonage
 *
 *   Licensed under the Apache License, Version 2.0 (the "License");
 *   you may not use this file except in compliance with the License.
 *   You may obtain a copy of the License at
 *
 *        http://www.apache.org/licenses/LICENSE-2.0
 *
 *   Unless required by applicable law or agreed to in writing, software
 *   distributed under the License is distributed on an "AS IS" BASIS,
 *   WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *   See the License for the specific language governing permissions and
 *   limitations under the License.
 */
package com.vonage.client.messages;

import com.fasterxml.jackson.annotation.*;
import com.vonage.client.Jsonable;
import com.vonage.client.JsonableBaseObject;
import com.vonage.client.messages.whatsapp.ConversationType;
import java.net.URI;
import java.time.Instant;
import java.util.Currency;
import java.util.Map;
import java.util.UUID;

/**
 * This class represents the data of a callback which is invoked after a message has been sent.
 * It provides metadata about the message, such as its status, how much it cost, when it was sent,
 * what service (channel) it was sent via, sender and recipient, message response ID, client reference etc.
 */
public class MessageStatus extends JsonableBaseObject {

    public enum Status {

        SUBMITTED, DELIVERED, REJECTED, UNDELIVERABLE, READ;

        /**
         * Convert a string value to a Status enum.
         *
         * @param value The string value to convert.
         *
         * @return The status as an enum, or {@code null} if invalid.
         */
        @JsonCreator
        public static Status fromString(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @JsonValue
        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Represents the {@code workflow} object in the status webhook for native failover.
     *
     * @since 9.3.0
     */
    public static final class Workflow extends JsonableBaseObject {

        @JsonProperty("id")
        String id;

        @JsonProperty("item_number")
        Integer itemNumber;

        @JsonProperty("items_total")
        @JsonAlias("total_items")
        Integer totalItems;

        /**
         * ID of the workflow.
         *
         * @return The workflow type as a string.
         */
        public String getId() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The message number (sequence) in the workflow.
         *
         * @return The index of this message in the workflow as integer.
         */
        public Integer getItemNumber() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Total number of messages in this workflow.
         *
         * @return The number of messages (including failover) in the workflow as integer.
         */
        public Integer getTotalItems() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Describes the error that was encountered when sending the message.
     */
    public static final class Error extends JsonableBaseObject {

        @JsonProperty("type")
        URI type;

        @JsonProperty("title")
        String title;

        @JsonProperty("detail")
        String detail;

        @JsonProperty("instance")
        String instance;

        /**
         * The type of error encountered. Follow this URL for more details.
         *
         * @return The error type as a URI.
         */
        public URI getType() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The error code encountered when sending the message. See
         * <a href="https://developer.nexmo.com/api-errors/messages-olympus#_ga=2.161830718.381409930.1654502864-1953235162.1648459099">
         * our error list</a> for possible values.
         *
         * @return The error code as a String.
         */
        public String getTitle() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Text describing the error. See
         * <a href="https://developer.nexmo.com/api-errors/messages-olympus#_ga=2.201342739.381409930.1654502864-1953235162.1648459099">
         * our error list</a> for possible values.
         *
         * @return The error message description.
         */
        public String getDetail() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The record id of this error's occurrence.
         *
         * @return The error instance ID.
         */
        public String getInstance() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    /**
     * Describes the charge incurred for sending the message.
     */
    public static final class Usage extends JsonableBaseObject {

        @JsonProperty("price")
        double price;

        @JsonProperty("currency")
        Currency currency;

        void setCurrency(String currency) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The charge currency in ISO 4217 format. Usually will be {@code EUR} (Euros).
         *
         * @return The Currency.
         */
        public Currency getCurrency() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        void setPrice(String price) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The amount charged for the message.
         *
         * @return The amount, as a double.
         */
        public double getPrice() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    static class Destination extends JsonableBaseObject {

        @JsonProperty("network_code")
        String networkCode;
    }

    static class Sms extends JsonableBaseObject {

        @JsonProperty("count_total")
        Integer countTotal;
    }

    static class Whatsapp extends JsonableBaseObject {

        static class Conversation extends JsonableBaseObject {

            static class Origin extends JsonableBaseObject {

                @JsonProperty("type")
                ConversationType type;
            }

            @JsonProperty("id")
            String id;

            @JsonProperty("origin")
            Origin origin;
        }

        /**
         * Represents WhatsApp pricing information in the status webhook.
         *
         * @since 9.5.0
         */
        public static class Pricing extends JsonableBaseObject {

            @JsonProperty("type")
            String type;

            @JsonProperty("pricing_model")
            String pricingModel;

            @JsonProperty("category")
            String category;

            /**
             * The pricing type.
             *
             * @return The pricing type as a string. Possible values: {@code regular}, {@code free_customer_service}, {@code free_entry_point}.
             */
            public String getType() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            /**
             * The pricing model.
             *
             * @return The pricing model as a string. Possible values: {@code PMP}, {@code CBP}.
             */
            public String getPricingModel() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }

            /**
             * The message category.
             *
             * @return The category as a string. Possible values: {@code authentication}, {@code authentication_international}, {@code marketing}, {@code utility}, {@code service}, {@code referral_conversion}, {@code marketing_lite}.
             */
            public String getCategory() {
                throw new UnsupportedOperationException("STUB: not implemented");
            }
        }

        @JsonProperty("conversation")
        Conversation conversation;

        @JsonProperty("pricing")
        Pricing pricing;
    }

    protected MessageStatus() {
    }

    @JsonAnySetter
    protected Map<String, Object> unknownProperties;

    @JsonProperty("timestamp")
    protected Instant timestamp;

    @JsonProperty("message_uuid")
    protected UUID messageUuid;

    @JsonProperty("to")
    protected String to;

    @JsonProperty("from")
    protected String from;

    @JsonProperty("status")
    protected Status status;

    @JsonProperty("channel")
    protected Channel channel;

    @JsonProperty("client_ref")
    protected String clientRef;

    @JsonProperty("error")
    protected Error error;

    @JsonProperty("workflow")
    protected Workflow workflow;

    @JsonProperty("usage")
    protected Usage usage;

    @JsonProperty("destination")
    private Destination destination;

    @JsonProperty("sms")
    private Sms sms;

    @JsonProperty("whatsapp")
    private Whatsapp whatsapp;

    /**
     * Unique identifier of the message that was sent, as returned in {@link MessageResponse#getMessageUuid()}.
     *
     * @return The UUID of the message.
     */
    public UUID getMessageUuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The 'to' number used in the outbound {@link MessageRequest}.
     *
     * @return The recipient number or ID.
     */
    public String getTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The 'from' number used in the outbound {@link MessageRequest}.
     *
     * @return The sender number or ID.
     */
    public String getFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The datetime of when the event occurred.
     *
     * @return The timestamp as an Instant.
     */
    public Instant getTimestamp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The status of the message.
     *
     * @return The message status as an enum.
     */
    public Status getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The service used to send the message.
     *
     * @return The channel, as an enum.
     */
    public Channel getChannel() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Client reference of up to 40 characters. The reference will be present if set
     * in the original outbound {@link MessageRequest}.
     *
     * @return The client reference, or {@code null} if unset.
     */
    public String getClientRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the message encountered a problem a descriptive error will be supplied in this object.
     *
     * @return The error object, or {@code null} if there was no problem to report.
     */
    public Error getError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the message was sent with a failover workflow, the details of this will be returned here.
     *
     * @return The workflow object, or {@code null} if absent / not applicable.
     *
     * @since 9.3.0
     */
    public Workflow getWorkflow() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Describes the cost of the message that was sent.
     *
     * @return The usage object, or {@code null} if absent.
     */
    public Usage getUsage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If {@linkplain #getChannel()} is {@linkplain Channel#SMS} or {@linkplain Channel#MMS},
     * returns the network code for the destination.
     *
     * @return The mobile network code as a string, or {@code null} if not applicable.
     *
     * @since 8.1.0
     */
    @JsonIgnore
    public String getDestinationNetworkCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * {@linkplain #getChannel()} is {@linkplain Channel#SMS}, returns the number of SMS messages concatenated together
     * to comprise the submitted message. SMS messages are 160 characters, if a submitted message exceeds that size it
     * is sent as multiple SMS messages. This number indicates how many SMS messages are required.
     *
     * @return The number of SMS messages used for this message, or {@code null} if not applicable.
     *
     * @since 8.1.0
     */
    @JsonIgnore
    public Integer getSmsTotalCount() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the {@linkplain #getChannel()} is {@linkplain Channel#WHATSAPP} and {@linkplain #getStatus()} is
     * {@linkplain Status#DELIVERED}, returns the conversation's origin type.
     *
     * @return The WhatsApp conversation category as an enum, {@code null} if absent or not applicable.
     *
     * @since 8.1.0
     */
    @JsonIgnore
    public ConversationType getWhatsappConversationType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the {@linkplain #getChannel()} is {@linkplain Channel#WHATSAPP} and {@linkplain #getStatus()} is
     * {@linkplain Status#DELIVERED}, returns the conversation ID of the message that triggered this callback.
     *
     * @return The WhatsApp conversation ID, {@code null} if absent or not applicable.
     *
     * @since 8.1.0
     */
    @JsonIgnore
    public String getWhatsappConversationId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If the {@linkplain #getChannel()} is {@linkplain Channel#WHATSAPP}, returns the pricing information
     * for the message.
     *
     * @return The WhatsApp pricing information, {@code null} if absent or not applicable.
     *
     * @since 9.5.0
     */
    @JsonIgnore
    public Whatsapp.Pricing getWhatsappPricing() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Catch-all for properties which are not mapped by this class during deserialization.
     *
     * @return Additional (unknown) properties as a Map, or {@code null} if absent.
     */
    @JsonAnyGetter
    public Map<String, ?> getAdditionalProperties() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates an instance of this class from a JSON payload.
     *
     * @param json The JSON string to parse.
     *
     * @return An instance of this class with the fields populated, if present.
     */
    @JsonCreator
    public static MessageStatus fromJson(String json) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
