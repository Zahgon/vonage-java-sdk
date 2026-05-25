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
package com.vonage.client.insight;

import java.net.URI;
import java.util.Map;

/**
 * Represents an asynchronous advanced insight request. The main response body will be returned to the callback URL.
 *
 * @since 9.0.0
 */
public final class AdvancedInsightAsyncRequest extends BaseInsightRequest {

    private final URI callback;

    AdvancedInsightAsyncRequest(Builder builder) {
        super(builder.number, builder.country);
        cnam = builder.cnam;
        if (builder.callback == null || builder.callback.trim().isEmpty()) {
            throw new IllegalArgumentException("Callback URL is required.");
        }
        callback = URI.create(builder.callback);
    }

    /**
     * This method is the starting point for constructing an Advanced Insight
     * Note that the number and callback fields must be set.
     *
     * @return A new {@link Builder} instance.
     */
    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public URI getCallback() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public Boolean getCnam() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> makeParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class Builder {

        private Boolean cnam;

        private String number, country, callback;

        private Builder() {
        }

        /**
         * @param number A single phone number that you need insight about in national or international format.
         *              This field is REQUIRED.
         * @return This builder.
         */
        public Builder number(String number) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @param country If a number does not have a country code, or it is uncertain, set the two-character country
         *                code.
         *
         * @return This builder.
         */
        public Builder country(String country) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @param cnam Indicates if the name of the person who owns the phone number should also be looked up and
         *             returned. Set to true to receive phone number owner name in the response. This is only available
         *             for US numbers and incurs an additional charge.
         *
         * @return This builder.
         */
        public Builder cnam(boolean cnam) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @param url The URL that Vonage will send a request to when the insight lookup is finished.
         *
         * @return This builder.
         */
        public Builder callback(String url) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * @return A new {@link AdvancedInsightAsyncRequest} object from the stored builder options.
         */
        public AdvancedInsightAsyncRequest build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
