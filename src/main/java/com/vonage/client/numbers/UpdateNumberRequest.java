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
package com.vonage.client.numbers;

import java.net.URI;
import java.util.*;

/**
 * Defines properties for updating an existing owned number.
 */
public class UpdateNumberRequest extends BaseNumberRequest {

    private final UUID applicationId;

    private final CallbackType voiceCallbackType;

    private final URI moHttpUrl, voiceStatusCallback;

    private final String moSmppSysType, voiceCallbackValue;

    private UpdateNumberRequest(Builder builder) {
        super(builder.country, builder.msisdn);
        applicationId = builder.appId;
        moHttpUrl = builder.moHttpUrl;
        voiceStatusCallback = builder.voiceStatusCallback;
        moSmppSysType = builder.moSmppSysType;
        voiceCallbackType = builder.voiceCallbackType;
        voiceCallbackValue = builder.voiceCallbackValue;
    }

    /**
     * ID of the application that will handle inbound traffic to this number.
     *
     * @return The application ID, or {@code null} if unspecified.
     */
    public UUID getApplicationId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A URL-encoded URI to the webhook endpoint that handles inbound messages. Your webhook endpoint must
     * be active before you make this request. Vonage makes a GET request to the endpoint and checks that
     * it returns a 200 OK response. Set this parameter's value to an empty string to remove the webhook.
     *
     * @return The inbound message webhook URL as a string, or {@code null} if unspecified.
     */
    public String getMoHttpUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The associated system type for your SMPP client.
     *
     * @return The SMPP system type as a string, or {@code null} if unspecified.
     */
    public String getMoSmppSysType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Specifies whether inbound voice calls on your number are forwarded to a SIP or a telephone number.
     * If set, sip or tel are prioritized over the Voice capability in your Application.
     *
     * @return The voice callback type as an enum, or {@code null} if unspecified.
     */
    public CallbackType getVoiceCallbackType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The SIP URI or telephone number.
     *
     * @return The voice callback value as a string, or {@code null} if unspecified.
     */
    public String getVoiceCallbackValue() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The webhook URI for Vonage to send a request to when a call ends.
     *
     * @return The voice status callback URL as a string, or {@code null} if unspecified.
     */
    public String getVoiceStatusCallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> makeParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Entrypoint for constructing an instance of this class.
     *
     * @param country The two character country code in ISO 3166-1 alpha-2 format.
     * @param msisdn The inbound virtual number to update.
     *
     * @return A new Builder.
     *
     * @since 8.10.0
     */
    public static Builder builder(String msisdn, String country) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for specifying the properties of the number to update.
     *
     * @since 8.10.0
     */
    public static class Builder {

        private final String country, msisdn;

        private String moSmppSysType, voiceCallbackValue;

        private CallbackType voiceCallbackType;

        private UUID appId;

        private URI moHttpUrl, voiceStatusCallback;

        private Builder(String msisdn, String country) {
            this.country = country;
            this.msisdn = msisdn;
        }

        /**
         * Sets the associated system type for your SMPP client.
         *
         * @param moSmppSysType The system type as a string.
         * @return This builder.
         */
        public Builder moSmppSysType(String moSmppSysType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the voice callback type and value (either SIP or PSTN).
         *
         * @param type Specify whether inbound voice calls on your number are forwarded to a SIP or
         *             a telephone number. If set, {@code sip} or {@code tel} are prioritized over
         *             the Voice capability in your Application.
         *
         * @param voiceCallbackValue The SIP URI or telephone number.
         *
         * @return This builder.
         */
        public Builder voiceCallback(CallbackType type, String voiceCallbackValue) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the application that will handle inbound traffic to this number.
         *
         * @param appId The application ID as a string.
         * @return This builder.
         */
        public Builder applicationId(String appId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the application that will handle inbound traffic to this number.
         *
         * @param appId The application ID.
         * @return This builder.
         */
        public Builder applicationId(UUID appId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the URL-encoded URI to the webhook endpoint that handles inbound messages. Your webhook endpoint must
         * be active before you make this request. Vonage makes a GET request to the endpoint and checks that it
         * returns a 200 OK response. Set this parameter's value to an empty string to remove the webhook.
         *
         * @param moHttpUrl The inbound message webhook URL as a string.
         * @return This builder.
         */
        public Builder moHttpUrl(String moHttpUrl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the URL-encoded URI to the webhook endpoint that handles inbound messages. Your webhook endpoint must
         * be active before you make this request. Vonage makes a GET request to the endpoint and checks that it
         * returns a 200 OK response. Set this parameter's value to an empty string to remove the webhook.
         *
         * @param moHttpUrl The inbound message webhook URL.
         * @return This builder.
         */
        public Builder moHttpUrl(URI moHttpUrl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the webhook URI for Vonage to send a request to when a call ends.
         *
         * @param voiceStatusCallback The voice status webhook URL as a string.
         * @return This builder.
         */
        public Builder voiceStatusCallback(String voiceStatusCallback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the webhook URI for Vonage to send a request to when a call ends.
         *
         * @param voiceStatusCallback The voice status webhook URL.
         * @return This builder.
         */
        public Builder voiceStatusCallback(URI voiceStatusCallback) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builds the UpdateNumberRequest.
         *
         * @return A new UpdateNumberRequest with this builder's properties.
         */
        public UpdateNumberRequest build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
