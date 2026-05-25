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
package com.vonage.client.voice;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vonage.client.JsonableBaseObject;
import java.time.Instant;

/**
 * Holds the information related to a call. It is obtained using {@link VoiceClient#listCalls()}.
 */
public class CallInfo extends JsonableBaseObject {

    private CallEndpoint from, to;

    private String conversationUuid, uuid, network;

    private Double rate, price;

    private CallDirection direction;

    private Integer duration;

    private Instant startTime, endTime;

    private CallStatus status;

    /**
     * Constructor used reflectively by Jackson for instantiation.
     */
    CallInfo() {
    }

    /**
     * Call destination.
     *
     * @return The call recipient endpoint.
     */
    @JsonProperty("to")
    public CallEndpoint getTo() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Call source.
     *
     * @return The caller endpoint.
     */
    @JsonProperty("from")
    public CallEndpoint getFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ID of the call.
     *
     * @return The call ID as a string.
     */
    @JsonProperty("uuid")
    public String getUuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * ID of the conversation.
     *
     * @return The conversation ID as a string.
     */
    @JsonProperty("conversation_uuid")
    public String getConversationUuid() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Time elapsed for the call to take place in seconds.
     * This is only present if {@linkplain #getStatus()} is {@linkplain CallStatus#COMPLETED}.
     *
     * @return The call duration in seconds as an integer, or {@code null} if unknown.
     */
    @JsonProperty("duration")
    public Integer getDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Start time of the call.
     * This is only present if {@linkplain #getStatus()} is {@linkplain CallStatus#COMPLETED}.
     *
     * @return The start time of the call as an Instant, or {@code null} if unknown.
     */
    @JsonProperty("start_time")
    public Instant getStartTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * End time of the call.
     * This is only present if {@linkplain #getStatus()} is {@linkplain CallStatus#COMPLETED}.
     *
     * @return The end time of the call as an Instant, or {@code null} if unknown.
     */
    @JsonProperty("end_time")
    public Instant getEndTime() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Total price charged for this call.
     * This is only present if {@linkplain #getStatus()} is {@linkplain CallStatus#COMPLETED}.
     *
     * @return The call total cost as a Double, or {@code null} if unknown.
     */
    @JsonProperty("price")
    public Double getPrice() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Price per minute for this call.
     * This is only present if {@linkplain #getStatus()} is {@linkplain CallStatus#COMPLETED}.
     *
     * @return The per-minute call rate as a Double, or {@code null} if unknown.
     */
    @JsonProperty("rate")
    public Double getRate() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Status of the call.
     *
     * @return The call status as an enum.
     */
    @JsonProperty("status")
    public CallStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Direction of the call: either inbound or outbound.
     *
     * @return The call direction as an enum.
     */
    @JsonProperty("direction")
    public CallDirection getDirection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The Mobile Country Code Mobile Network Code (MCCMNC) for the carrier network used to make this call.
     * This is only present if {@linkplain #getStatus()} is {@linkplain CallStatus#COMPLETED}.
     *
     * @return The MCCMNC as a string, or {@code null} if unknown.
     */
    @JsonProperty("network")
    public String getNetwork() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @Override
    public String toString() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
