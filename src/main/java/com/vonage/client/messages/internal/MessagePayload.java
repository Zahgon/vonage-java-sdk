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
package com.vonage.client.messages.internal;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vonage.client.JsonableBaseObject;
import java.net.URI;
import java.util.Collection;
import java.util.Objects;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Container object for audio, video, image and file message payload contents.
 * This class also validates the fields.
 */
public class MessagePayload extends JsonableBaseObject {

    protected URI url;

    protected String caption, name;

    public MessagePayload(String url) {
        if (Objects.requireNonNull(url, "URL is required.").trim().isEmpty()) {
            throw new IllegalArgumentException("URL cannot be blank.");
        }
        this.url = URI.create(url);
    }

    public MessagePayload(String url, String caption) {
        this(url);
        if ((this.caption = caption) != null && caption.isEmpty()) {
            throw new IllegalArgumentException("Caption cannot be blank.");
        }
    }

    public MessagePayload(String url, String caption, String name) {
        this(url, caption);
        this.name = name;
    }

    @JsonProperty("url")
    public URI getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("caption")
    public String getCaption() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("name")
    public String getName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static void validateExtension(String path, String... allowed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateUrlExtension(String... allowed) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateCaptionLength(int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public void validateUrlLength(int min, int max) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
