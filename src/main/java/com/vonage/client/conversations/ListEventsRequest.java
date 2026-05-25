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

import java.util.Map;

/**
 * Filters results for {@link ConversationsClient#listEvents(String, ListEventsRequest)}.
 */
public class ListEventsRequest extends AbstractConversationsFilterRequest {

    private final Boolean excludeDeletedEvents;

    private final Integer startId, endId;

    private final EventType eventType;

    ListEventsRequest(Builder builder) {
        super(builder);
        excludeDeletedEvents = builder.excludeDeletedEvents;
        startId = builder.startId;
        endId = builder.endId;
        eventType = builder.eventType;
    }

    @Override
    public Map<String, String> makeParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Whether to exclude deleted events from the results.
     *
     * @return {@code true} to exclude deleted events, or {@code null} if unspecified.
     */
    public Boolean getExcludeDeletedEvents() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The ID to start returning events at.
     *
     * @return The start ID as an Integer, or {@code null} if unspecified.
     */
    public Integer getStartId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The ID to stop returning events at.
     *
     * @return The end ID as an Integer, or {@code null} if unspecified.
     */
    public Integer getEndId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The type of event to search for. Does not currently support custom events.
     *
     * @return The event type to search for, or {@code null} if unspecified.
     */
    public EventType getEventType() {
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

    public static final class Builder extends AbstractConversationsFilterRequest.Builder<ListEventsRequest, Builder> {

        private Boolean excludeDeletedEvents;

        private Integer startId, endId;

        private EventType eventType;

        Builder() {
        }

        /**
         * Whether to exclude deleted events from the results.
         *
         * @param excludeDeletedEvents {@code true} to exclude deleted events, or {@code null} if unspecified.
         *
         * @return This builder.
         */
        public Builder excludeDeletedEvents(boolean excludeDeletedEvents) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The ID to start returning events at.
         *
         * @param startId The start ID as an int.
         *
         * @return This builder.
         */
        public Builder startId(int startId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The ID to stop returning events at.
         *
         * @param endId The end ID as an int.
         *
         * @return This builder.
         */
        public Builder endId(int endId) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The type of event to search for. Does not currently support custom events.
         *
         * @param eventType The event type to search for as an enum.
         *
         * @return This builder.
         */
        public Builder eventType(EventType eventType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builds the {@linkplain ListEventsRequest}.
         *
         * @return An instance of ListEventsRequest, populated with all fields from this builder.
         */
        public ListEventsRequest build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
