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

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.vonage.client.common.MessageType;
import java.net.URI;
import java.util.Map;

/**
 * Represents a {@link EventType#MESSAGE} event. All possible fields are presented and accessible,
 * but only those applicable to the message type will be populated. Use {@linkplain #getMessageType()}
 * to determine the type of message, and query the other fields accordingly.
 */
public final class MessageEvent extends EventWithBody<MessageEventBody> {

    MessageEvent() {
    }

    MessageEvent(Builder builder) {
        super(builder);
        body = new MessageEventBody(builder);
    }

    /**
     * Describes the media type for this event.
     *
     * @return The message type as an enum.
     */
    @JsonIgnore
    public MessageType getMessageType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If {@linkplain #getMessageType()} is {@linkplain MessageType#TEXT}, returns the text.
     *
     * @return The message text, or {@code null} if not applicable.
     */
    @JsonIgnore
    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If {@linkplain #getMessageType()} is multimedia, returns the URL of the media.
     *
     * @return The absolute media URL, or {@code null} if not applicable.
     */
    @JsonIgnore
    public URI getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If {@linkplain #getMessageType()} is {@linkplain MessageType#LOCATION}, returns the location.
     *
     * @return The location details, or {@code null} if not applicable.
     */
    @JsonIgnore
    public Location getLocation() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If {@linkplain #getMessageType()} is {@linkplain MessageType#TEMPLATE}, returns the template.
     *
     * @return The WhatsApp template details, or {@code null} if not applicable.
     * @since 8.19.0
     */
    @JsonIgnore
    public WhatsappTemplate getTemplate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If {@linkplain #getMessageType()} is {@linkplain MessageType#CUSTOM}, returns the custom data.
     *
     * @return The custom message body as a serializable Map, or {@code null} if not applicable.
     * @since 8.19.0
     */
    @JsonIgnore
    public Map<String, ?> getCustom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Entry point for constructing an instance of this class.
     *
     * @param messageType The type of message for this event.
     *
     * @return A new Builder.
     */
    public static Builder builder(MessageType messageType) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder for configuring parameters of the event request.
     */
    public static final class Builder extends EventWithBody.Builder<MessageEvent, Builder> {

        final MessageType messageType;

        String text;

        URI url;

        Location location;

        WhatsappTemplate template;

        Map<String, ?> custom;

        Builder(MessageType messageType) {
            super(EventType.MESSAGE);
            this.messageType = messageType;
        }

        /**
         * Sets the message text, if the type is {@linkplain MessageType#TEXT}.
         *
         * @param text The message text.
         *
         * @return This builder.
         */
        public Builder text(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the URL, if appropriate for the type.
         *
         * @param url The absolute media URL as a string.
         *
         * @return This builder.
         */
        public Builder url(String url) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the message location, if the type is {@linkplain MessageType#LOCATION}.
         *
         * @param location The location details.
         *
         * @return This builder.
         */
        public Builder location(Location location) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the template, if the type is {@linkplain MessageType#TEMPLATE}.
         *
         * @param template The WhatsApp template details.
         *
         * @return This builder.
         * @since 8.19.0
         */
        public Builder template(WhatsappTemplate template) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the custom data, if the type is {@linkplain MessageType#CUSTOM}.
         *
         * @param custom The custom message body as a serializable Map.
         *
         * @return This builder.
         * @since 8.19.0
         */
        public Builder custom(Map<String, ?> custom) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public MessageEvent build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
