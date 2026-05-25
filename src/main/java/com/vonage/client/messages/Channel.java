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

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.vonage.client.common.MessageType;
import static com.vonage.client.common.MessageType.*;
import java.util.EnumSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Represents the services available for sending messages.
 */
public enum Channel {

    SMS(TEXT),
    MMS(TEXT, IMAGE, VCARD, AUDIO, VIDEO, FILE, CONTENT),
    RCS(TEXT, IMAGE, VIDEO, FILE, CUSTOM, AUDIO, LOCATION, VCARD, REPLY, BUTTON, CARD, CAROUSEL),
    WHATSAPP(TEXT, IMAGE, AUDIO, VIDEO, FILE, TEMPLATE, CUSTOM, LOCATION, STICKER, ORDER, REPLY, REACTION, CONTACT, BUTTON, UNSUPPORTED),
    MESSENGER(TEXT, IMAGE, AUDIO, VIDEO, FILE, UNSUPPORTED),
    VIBER(TEXT, IMAGE, VIDEO, FILE);

    private final Set<MessageType> supportedTypes;

    Channel(MessageType type1, MessageType... additionalTypes) {
        this.supportedTypes = EnumSet.of(type1, additionalTypes);
    }

    /**
     * This method is useful for determining which message types are applicable to this messaging service.
     *
     * @return The Set of message types that this service can handle.
     */
    public Set<MessageType> getSupportedMessageTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Similar to {@link #getSupportedMessageTypes()} but excludes message types used only for inbound / webhooks.
     *
     * @return The Set of message types that this service can send.
     * @since 7.5.0
     */
    public Set<MessageType> getSupportedOutboundMessageTypes() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Creates a Channel enum from its string representation.
     *
     * @param value The string value to convert.
     *
     * @return The Channel enum that corresponds to the given string, or {@code null} if the string is {@code null}.
     *
     * @throws IllegalArgumentException If the provided value does not correspond to a known Channel enum.
     */
    @JsonCreator
    public static Channel fromString(String value) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonValue
    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
