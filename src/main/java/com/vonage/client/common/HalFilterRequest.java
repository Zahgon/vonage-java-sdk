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
package com.vonage.client.common;

import com.vonage.client.AbstractQueryParamsRequest;
import java.time.Instant;
import java.util.Map;

/**
 * Provides basic filtering parameters for HAL resources.
 *
 * @since 8.4.0
 */
public abstract class HalFilterRequest extends AbstractQueryParamsRequest {

    protected final String cursor;

    protected final Integer page, pageSize;

    protected final SortOrder order;

    protected final Instant startDate, endDate;

    protected HalFilterRequest(Builder<?, ?> builder) {
        cursor = builder.cursor;
        page = validatePage(builder.page);
        pageSize = validatePageSize(builder.pageSize);
        order = builder.order;
        startDate = builder.startDate;
        endDate = builder.endDate;
    }

    protected Integer validatePage(Integer page) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected Integer validatePageSize(Integer pageSize) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    protected HalFilterRequest(Integer page, Integer pageSize, SortOrder order) {
        this.page = validatePage(page);
        this.pageSize = validatePageSize(pageSize);
        this.order = order;
        cursor = null;
        startDate = null;
        endDate = null;
    }

    @Override
    public Map<String, String> makeParams() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Page number to navigate to in the response.
     *
     * @return The page as an integer, or {@code null} if not specified.
     */
    protected Integer getPage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Number of results per page.
     *
     * @return The page size as an integer, or {@code null} if not specified.
     */
    protected Integer getPageSize() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Order to sort the results by.
     *
     * @return The result sort order as an enum, or {@code null} if not specified.
     */
    protected SortOrder getOrder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Filter records that occurred after this point in time.
     *
     * @return The start timestamp for results, or {@code null} if unspecified.
     */
    protected Instant getStartDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Filter records that occurred before this point in time.
     *
     * @return The end timestamp for results, or {@code null} if unspecified.
     */
    protected Instant getEndDate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The cursor to start returning results from. This can be obtained from
     * the URL in the relevant section from {@link HalPageResponse#getLinks()}.
     *
     * @return The page navigation cursor as a string, or {@code null} if unspecified.
     */
    protected String getCursor() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @SuppressWarnings("unchecked")
    protected abstract static class Builder<F extends HalFilterRequest, B extends Builder<? extends F, ? extends B>> {

        protected String cursor;

        protected Integer page, pageSize;

        protected SortOrder order;

        protected Instant startDate, endDate;

        /**
         * The cursor to start returning results from. This can be obtained from the URL in the
         * relevant section from {@link HalPageResponse#getLinks()}.
         *
         * @param cursor The page navigation cursor as a string.
         *
         * @return This builder.
         */
        protected B cursor(String cursor) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Page to navigate to in the response.
         *
         * @param page The page as an int.
         *
         * @return This builder.
         */
        protected B page(int page) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Number of results per page.
         *
         * @param pageSize The page size as an int.
         *
         * @return This builder.
         */
        protected B pageSize(int pageSize) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Order to sort the results by.
         *
         * @param order The results sort order as an enum.
         *
         * @return This builder.
         */
        protected B order(SortOrder order) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Filter records that occurred after this point in time.
         *
         * @param startDate The start timestamp for results.
         *
         * @return This builder.
         */
        protected B startDate(Instant startDate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Filter records that occurred before this point in time.
         *
         * @param endDate The end timestamp for results.
         *
         * @return This builder.
         */
        protected B endDate(Instant endDate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builds the filter request.
         *
         * @return A new FilterRequest with this builder's properties.
         */
        public abstract F build();
    }
}
