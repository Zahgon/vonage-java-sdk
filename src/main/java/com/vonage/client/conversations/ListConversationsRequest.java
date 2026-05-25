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
package com.vonage.client.conversations;

import java.time.Instant;

/**
 * Filters results for {@link ConversationsClient#listConversations(ListConversationsRequest)}.
 */
public final class ListConversationsRequest extends AbstractConversationsFilterRequest {

    ListConversationsRequest(Builder builder) {
        super(builder);
    }

    @Override
    public Instant getStartDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Instant getEndDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Entry point for constructing an instance of this class.
     *
     * @return A new Builder.
     */
    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class Builder extends AbstractConversationsFilterRequest.Builder<ListConversationsRequest, Builder> {

        Builder() {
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
         * Builds the {@linkplain ListConversationsRequest}.
         *
         * @return An instance of ListConversationsRequest, populated with all fields from this builder.
         */
        public ListConversationsRequest build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
