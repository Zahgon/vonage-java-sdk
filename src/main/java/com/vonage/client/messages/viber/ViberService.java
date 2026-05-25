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
import com.vonage.client.JsonableBaseObject;

public final class ViberService extends JsonableBaseObject {

    private final Category category;

    private final Integer ttl, duration, fileSize;

    private final String type;

    private final Action action;

    private ViberService(Category category, Integer ttl, String type, Action action, Integer duration, Integer fileSize) {
        this.category = category;
        this.ttl = ttl;
        this.type = type;
        this.action = action;
        this.duration = duration;
        this.fileSize = fileSize;
    }

    static ViberService construct(Category category, Integer ttl, String type, Action action, Integer duration, Integer fileSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("category")
    public Category getCategory() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("ttl")
    public Integer getTtl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("type")
    public String getType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("action")
    public Action getAction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("duration")
    public Integer getDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("file_size")
    public Integer getFileSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
