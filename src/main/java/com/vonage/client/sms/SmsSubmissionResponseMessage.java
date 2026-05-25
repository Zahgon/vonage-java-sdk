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
package com.vonage.client.sms;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vonage.client.JsonableBaseObject;
import java.math.BigDecimal;

/**
 * Represents the API response for a single SMS submission.
 */
public class SmsSubmissionResponseMessage extends JsonableBaseObject {

    private MessageStatus status;

    private String to, id, network, errorText, clientRef, accountRef;

    private BigDecimal remainingBalance, messagePrice;

    /**
     * The number the message was sent to.
     *
     * @return The receiving number in E.164 format.
     */
    @JsonProperty("to")
    public String getTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ID of the message.
     *
     * @return The message ID as a string.
     */
    @JsonProperty("message-id")
    public String getId() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Status of the message. A non-zero code (i.e. anything that isn't {@link MessageStatus#OK}) indicates an
     * error. See <a href=https://developer.vonage.com/messaging/sms/guides/troubleshooting-sms>
     * Troubleshooting Failed SMS</a> for more details.
     *
     * @return The message status as an enum.
     */
    @JsonProperty("status")
    public MessageStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Error description, if present.
     *
     * @return The description of the error, or {@code null} if not applicable.
     */
    @JsonProperty("error-text")
    public String getErrorText() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Estimated account remaining balance.
     *
     * @return The remaining balance as a {@link BigDecimal}.
     */
    @JsonProperty("remaining-balance")
    public BigDecimal getRemainingBalance() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Estimated cost of the message.
     *
     * @return The message price as a {@link BigDecimal}.
     */
    @JsonProperty("message-price")
    public BigDecimal getMessagePrice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Estimated ID of the network of the recipient.
     *
     * @return The recipient's network ID as a string, or {@code null} if unknown.
     */
    @JsonProperty("network")
    public String getNetwork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * If a client-ref was included when sending the SMS, this field will be the value that was sent.
     *
     * @return The reference associated with the message as a string, or {@code null} if there wasn't one set.
     */
    @JsonProperty("client-ref")
    public String getClientRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Account reference. An optional string used to identify separate accounts using the SMS endpoint for billing
     * purposes. This is an advanced feature and requires activation via a support request before it can be used.
     *
     * @return The account reference, or {@code null} if not applicable.
     */
    @JsonProperty("account-ref")
    public String getAccountRef() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Convenience method for checking if the message status indicates a temporary error.
     *
     * @return {@code true} if the status is a temporary error, {@code false} otherwise.
     */
    public boolean isTemporaryError() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
