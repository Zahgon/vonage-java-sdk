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
package com.vonage.client.voice;

import com.vonage.client.common.HalFilterRequest;
import com.vonage.client.common.SortOrder;
import java.time.Instant;
import java.util.Map;

/**
 * Filter options for {@link VoiceClient#listCalls(CallsFilter)}.
 */
public class CallsFilter extends HalFilterRequest {

    private final CallStatus status;

    private final Integer recordIndex;

    private final String conversationUuid;

    private CallsFilter(Builder builder) {
        super(builder);
        this.status = builder.status;
        this.recordIndex = builder.recordIndex;
        this.conversationUuid = builder.conversationUuid;
    }

    @Override
    public Integer getPageSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getStartDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getEndDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SortOrder getOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Status of the calls to lookup.
     *
     * @return The call status as an enum, or {@code null} if unspecified.
     */
    public CallStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Start index for the results.
     *
     * @return The starting index as an integer, or {@code null} if unspecified.
     */
    public Integer getRecordIndex() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ID of the conversation to filter by.
     *
     * @return The conversation ID, or {@code null} if unspecified.
     */
    public String getConversationUuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> makeParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Entrypoint for constructing an instance of this class. All fields are optional.
     *
     * @return A new Builder instance.
     */
    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for specifying the call filter query parameters.
     */
    public static final class Builder extends HalFilterRequest.Builder<CallsFilter, Builder> {

        private CallStatus status;

        private Integer recordIndex;

        private String conversationUuid;

        Builder() {
        }

        /**
         * Status of the calls to lookup.
         *
         * @param status The call status as an enum.
         *
         * @return This builder.
         */
        public Builder status(CallStatus status) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Start index for the results.
         *
         * @param recordIndex The starting index as an integer.
         *
         * @return This builder.
         */
        public Builder recordIndex(int recordIndex) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Specific conversation to return calls for.
         *
         * @param conversationUuid The conversation ID to filter by.
         *
         * @return This builder.
         */
        public Builder conversationUuid(String conversationUuid) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder pageSize(int pageSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder order(SortOrder order) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder startDate(Instant startDate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder endDate(Instant endDate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Constructs an instance of {@linkplain CallsFilter}.
         *
         * @return A new {@link CallsFilter} object with the stored builder options.
         */
        public CallsFilter build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
