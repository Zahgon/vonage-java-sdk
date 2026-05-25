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
package com.vonage.client.messages.rcs;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import com.vonage.client.Jsonable;
import com.vonage.client.JsonableBaseObject;
import java.net.URI;
import java.util.Objects;

/**
 * Represents a suggested action to open a URL in a webview in an RCS message.
 *
 * @since 9.6.0
 */
public class RcsSuggestedActionOpenUrlWebview extends JsonableBaseObject implements RcsSuggestion {

    private String text, postbackData, description;

    private URI url;

    private ViewMode viewMode;

    /**
     * The mode for displaying the URL in the webview window.
     */
    public enum ViewMode {

        /**
         * Full screen view.
         */
        FULL,
        /**
         * Tall view (occupies most of the screen).
         */
        TALL,
        /**
         * Half screen view.
         */
        HALF;

        @JsonValue
        @Override
        public String toString() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Parse a view mode from a string.
         *
         * @param value The view mode as a string.
         * @return The ViewMode enum value.
         */
        public static ViewMode fromString(String value) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }

    protected RcsSuggestedActionOpenUrlWebview() {
    }

    private RcsSuggestedActionOpenUrlWebview(Builder builder) {
        this.text = Objects.requireNonNull(builder.text, "Text is required.");
        if (text.length() > 25) {
            throw new IllegalArgumentException("Text must be 25 characters or less.");
        }
        this.postbackData = Objects.requireNonNull(builder.postbackData, "Postback data is required.");
        this.url = Objects.requireNonNull(builder.url, "URL is required.");
        this.description = builder.description;
        this.viewMode = builder.viewMode;
    }

    @Override
    @JsonProperty("type")
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @JsonProperty("text")
    public String getText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    @JsonProperty("postback_data")
    public String getPostbackData() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The URL to open when the suggestion is tapped.
     *
     * @return The URL.
     */
    @JsonProperty("url")
    public URI getUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * A short description of the URL for accessibility purposes.
     *
     * @return The description, or {@code null} if not set.
     */
    @JsonProperty("description")
    public String getDescription() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The mode for displaying the URL in the webview window.
     *
     * @return The view mode, or {@code null} if not set.
     */
    @JsonProperty("view_mode")
    public ViewMode getViewMode() {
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

    public static class Builder {

        private String text, postbackData, description;

        private URI url;

        private ViewMode viewMode;

        /**
         * (REQUIRED)
         * The text to display on the suggestion chip.
         *
         * @param text The suggestion text (max 25 characters).
         * @return This builder.
         */
        public Builder text(String text) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (REQUIRED)
         * The data that will be sent back in the {@code button.payload} property of a {@code button} message
         * via the inbound message webhook when the user taps the suggestion chip.
         *
         * @param postbackData The postback data string.
         * @return This builder.
         */
        public Builder postbackData(String postbackData) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (REQUIRED)
         * The URL to open when the suggestion is tapped.
         *
         * @param url The URL as a string.
         * @return This builder.
         */
        public Builder url(String url) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (REQUIRED)
         * The URL to open when the suggestion is tapped.
         *
         * @param url The URL.
         * @return This builder.
         */
        public Builder url(URI url) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL)
         * A short description of the URL for accessibility purposes.
         *
         * @param description The description.
         * @return This builder.
         */
        public Builder description(String description) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL)
         * The mode for displaying the URL in the webview window.
         *
         * @param viewMode The view mode.
         * @return This builder.
         */
        public Builder viewMode(ViewMode viewMode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builds the RcsSuggestedActionOpenUrlWebview object.
         *
         * @return A new {@linkplain RcsSuggestedActionOpenUrlWebview}.
         */
        public RcsSuggestedActionOpenUrlWebview build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
