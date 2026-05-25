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
package com.vonage.client.messages.viber;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vonage.client.messages.MediaMessageRequest;
import com.vonage.client.messages.internal.MessagePayload;
import com.vonage.client.common.MessageType;

public final class ViberImageRequest extends ViberRequest implements MediaMessageRequest {

    ViberImageRequest(Builder builder) {
        super(builder, MessageType.IMAGE);
        media.validateUrlExtension("jpg", "jpeg", "png");
    }

    @JsonProperty("image")
    public MessagePayload getImage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    public static final class Builder extends ViberRequest.Builder<ViberImageRequest, Builder> implements MediaMessageRequest.Builder<Builder> {

        Builder() {
        }

        /**
         * (REQUIRED)
         * Sets the URL of the image attachment. Supports only {@code .jpg}, {@code .jpeg} and {@code .png}
         * file extensions.
         *
         * @param url The URL as a string.
         * @return This builder.
         */
        @Override
        public Builder url(String url) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder actionUrl(String actionUrl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public Builder actionText(String actionText) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public ViberImageRequest build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
