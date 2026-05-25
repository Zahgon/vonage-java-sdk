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
package com.vonage.client.insight;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vonage.client.JsonableBaseObject;

/**
 * Response object constructed from the JSON payload returned for Basic number insight requests.
 */
public class BasicInsightResponse extends JsonableBaseObject {

    private InsightStatus status;

    private String statusMessage, requestId, internationalFormatNumber, nationalFormatNumber, countryCode, countryCodeIso3, countryName, countryPrefix;

    BasicInsightResponse() {
    }

    /**
     * @return The status code of the message, as an enum.
     */
    @JsonProperty("status")
    public InsightStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The status description of your request.
     */
    @JsonProperty("status_message")
    public String getStatusMessage() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The unique identifier for your request.
     * This is an alphanumeric string of up to 40 characters.
     */
    @JsonProperty("request_id")
    public String getRequestId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The number in your request in international format.
     */
    @JsonProperty("international_format_number")
    public String getInternationalFormatNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The number in your request in the format used by the country the number belongs to.
     */
    @JsonProperty("national_format_number")
    public String getNationalFormatNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Two character country code for number. This is in ISO 3166-1 alpha-2 format.
     */
    @JsonProperty("country_code")
    public String getCountryCode() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Three character country code for number. This is in ISO 3166-1 alpha-3 format.
     */
    @JsonProperty("country_code_iso3")
    public String getCountryCodeIso3() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The full name of the country that number is registered in.
     */
    @JsonProperty("country_name")
    public String getCountryName() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return The numeric prefix for the country that number is registered in.
     */
    @JsonProperty("country_prefix")
    public String getCountryPrefix() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
