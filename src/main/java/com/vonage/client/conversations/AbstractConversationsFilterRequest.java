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

import com.vonage.client.common.HalFilterRequest;
import com.vonage.client.common.SortOrder;
import java.time.Instant;
import java.util.Map;

abstract class AbstractConversationsFilterRequest extends HalFilterRequest {

    String conversationId;

    protected AbstractConversationsFilterRequest(Builder<? extends AbstractConversationsFilterRequest, ? extends Builder<?, ?>> builder) {
        super(builder);
    }

    protected String formatTimestamp(Instant time) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    protected Integer validatePageSize(Integer pageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String getCursor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Map<String, String> makeParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public Integer getPageSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public SortOrder getOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected abstract static class Builder<F extends AbstractConversationsFilterRequest, B extends Builder<? extends F, ? extends B>> extends HalFilterRequest.Builder<F, B> {

        Builder() {
        }

        @Override
        public B pageSize(int pageSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public B order(SortOrder order) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        @Override
        public B cursor(String cursor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
