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
package com.vonage.client.voice.ncco;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vonage.client.JsonableBaseObject;
import com.vonage.client.voice.AdvancedMachineDetection;
import com.vonage.client.voice.MachineDetection;
import java.net.URI;
import java.util.Collection;
import java.util.Collections;
import java.util.Objects;

/**
 * An NCCO connect action that allows for the establishment of a connection to various {@link ConnectEndpoint}.
 */
public class ConnectAction extends JsonableBaseObject implements Action {

    private Collection<ConnectEndpoint> endpoint;

    private String from;

    private EventType eventType;

    private Integer limit, timeOut;

    private MachineDetection machineDetection;

    private AdvancedMachineDetection advancedMachineDetection;

    private Collection<URI> eventUrl;

    private EventMethod eventMethod;

    private Boolean randomFromNumber;

    private URI ringbackTone;

    /**
     * Constructor used reflectively by Jackson for instantiation.
     */
    ConnectAction() {
    }

    private ConnectAction(Builder builder) {
        endpoint = Collections.singleton(Objects.requireNonNull(builder.endpoint, "An endpoint must be specified."));
        if ((limit = builder.limit) != null && (limit < 1 || limit > 7200)) {
            throw new IllegalArgumentException("'limit' must be positive and less than 7200 seconds.");
        }
        if ((timeOut = builder.timeOut) != null && (timeOut < 3 || timeOut > 7200)) {
            throw new IllegalArgumentException("'timeOut' must be between 3 and 7200 seconds.");
        }
        from = builder.from;
        if ((randomFromNumber = builder.randomFromNumber) != null && from != null) {
            throw new IllegalStateException("'randomFromNumber' and 'from' cannot be used together.");
        }
        eventType = builder.eventType;
        machineDetection = builder.machineDetection;
        advancedMachineDetection = builder.advancedMachineDetection;
        eventUrl = builder.eventUrl != null ? Collections.singleton(URI.create(builder.eventUrl)) : null;
        eventMethod = builder.eventMethod;
        ringbackTone = builder.ringbackTone != null ? URI.create(builder.ringbackTone) : null;
    }

    @Override
    public String getAction() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Endpoint to connect the call to.
     *
     * @return The endpoint wrapped in a collection.
     */
    @JsonProperty("endpoint")
    public Collection<ConnectEndpoint> getEndpoint() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Caller ID number in E.164 format.
     *
     * @return The caller ID number as a string, or {@code null} if unspecified.
     */
    @JsonProperty("from")
    public String getFrom() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Event type for the action.
     *
     * @return The event type as an enum, or {@code null} if unspecified.
     */
    @JsonProperty("eventType")
    public EventType getEventType() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Number in seconds before Vonage stops ringing if the call is unanswered.
     *
     * @return The ringing timeout in seconds, or {@code null} if unspecified.
     */
    @JsonProperty("timeout")
    public Integer getTimeOut() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Maximum length of the call in seconds.
     *
     * @return The maximum call length in seconds as an integer, or {@code null} if unspecified.
     */
    @JsonProperty("limit")
    public Integer getLimit() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Behavior when Vonage detects an answerphone.
     *
     * @return The machine detection mode as an enum, or {@code null} if unspecified.
     */
    @JsonProperty("machineDetection")
    public MachineDetection getMachineDetection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Behavior of Vonage's advanced machine detection.
     *
     * @return The advanced machine detection settings, or {@code null} if unspecified.
     */
    @JsonProperty("advancedMachineDetection")
    public AdvancedMachineDetection getAdvancedMachineDetection() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Webhook endpoint that Vonage calls asynchronously on each of the possible call states.
     *
     * @return The event URL wrapped in a collection, or {@code null} if unspecified.
     */
    @JsonProperty("eventUrl")
    public Collection<URI> getEventUrl() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * HTTP method Vonage uses to make the request to eventUrl.
     *
     * @return The HTTP method as an enum, or {@code null} if unspecified.
     */
    @JsonProperty("eventMethod")
    public EventMethod getEventMethod() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Use a random phone number as {@code from}.
     *
     * @return Whether the caller ID number will be randomly selected, or {@code null} if unspecified.
     */
    @JsonProperty("randomFromNumber")
    public Boolean getRandomFromNumber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Ringback tone to be played back on repeat to the caller.
     *
     * @return The ringback tone URL, or {@code null} if unspecified.
     */
    @JsonProperty("ringbackTone")
    public URI getRingbackTone() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Entry point for constructing an instance of this class.
     *
     * @param endpoint Connect the call to a specific {@linkplain ConnectEndpoint}.
     *
     * @return A new Builder.
     */
    public static Builder builder(ConnectEndpoint endpoint) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Entry point for constructing an instance of this class. You must specify at least one endpoint.
     *
     * @return A new Builder.
     */
    public static Builder builder() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Builder to create a ConnectAction. The endpoint to connect to is mandatory.
     */
    public static class Builder {

        private ConnectEndpoint endpoint;

        private String from, eventUrl, ringbackTone;

        private EventType eventType;

        private Integer timeOut, limit;

        private MachineDetection machineDetection;

        private AdvancedMachineDetection advancedMachineDetection;

        private EventMethod eventMethod;

        private Boolean randomFromNumber;

        Builder() {
        }

        /**
         * Connect the call to a specific {@linkplain ConnectEndpoint}.
         *
         * @param endpoint The endpoint to connect to.
         *
         * @return This builder.
         */
        public Builder endpoint(ConnectEndpoint endpoint) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Sets the caller ID number. This must be one of your Vonage virtual numbers.
         * Any other value will result in the caller ID being unknown.
         *
         * @param from The caller number in <a href="https://en.wikipedia.org/wiki/E.164">E.164 format</a>.
         *
         * @return This builder.
         */
        public Builder from(String from) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Set to {@link EventType#SYNCHRONOUS} to:
         * <ul>
         * <li>Make the connect action synchronous.
         * <li>Enable eventUrl to return an NCCO that overrides the current NCCO when a call moves to
         * specific states.
         * </ul>
         * <p>
         * See the <a href="https://developer.vonage.com/voice/voice-api/ncco-reference#connect-with-fallback-ncco">
         * Connect with fallback NCCO example.</a>
         *
         * @param eventType The event type as an enum.
         *
         * @return This builder.
         */
        public Builder eventType(EventType eventType) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * If the call is unanswered, set the number in seconds before Vonage stops ringing endpoint.
         * The default value is 60, minimum is 3 and maximum is 7200 (2 hours).
         *
         * @param timeOut The call timeout in seconds.
         *
         * @return This builder.
         */
        public Builder timeOut(int timeOut) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Maximum length of the call in seconds. The default and maximum value is 7200 seconds (2 hours).
         *
         * @param limit The maximum call length as an int.
         *
         * @return This builder.
         */
        public Builder limit(int limit) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Configure the behavior when Vonage detects that a destination is an answerphone.
         *
         * @param machineDetection The machine detection mode as an enum.
         *
         * @return This builder.
         */
        public Builder machineDetection(MachineDetection machineDetection) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Configure the behavior of Vonage's advanced machine detection. This overrides the
         * {@link #machineDetection(MachineDetection)}, so you cannot set both.
         *
         * @param advancedMachineDetection The advanced machine detection settings.
         *
         * @return This builder.
         *
         * @since 7.4.0
         */
        public Builder advancedMachineDetection(AdvancedMachineDetection advancedMachineDetection) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Set the webhook endpoint that Vonage calls asynchronously on each of the possible
         * <a href="https://developer.nexmo.com/voice/voice-api/guides/call-flow#call-states">Call States</a>.
         * If eventType is set to synchronous the eventUrl can return an NCCO that overrides the current
         * NCCO when a timeout occurs.
         *
         * @param eventUrl The event URL as a string.
         *
         * @return This builder.
         */
        public Builder eventUrl(String eventUrl) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * The HTTP method Vonage uses to make the request to eventUrl.
         * The default value is {@linkplain EventMethod#POST}.
         *
         * @param eventMethod The HTTP method as an enum.
         *
         * @return This builder.
         */
        public Builder eventMethod(EventMethod eventMethod) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Use a random phone number as {@code from}. The number will be selected from the list of the
         * numbers assigned to the current application. The application will try to use number(s) from the
         * same country as the destination (if available). If set to {@code true}, cannot be used together
         * with {@linkplain #from(String)}. The default value is {@code false}.
         *
         * @param randomFromNumber {@code true} to use a random number instead of {@linkplain #from(String)}.
         *
         * @return This builder.
         * @since 8.2.0
         */
        public Builder randomFromNumber(boolean randomFromNumber) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * A URL value that points to a ringback tone to be played back on repeat to the caller, so they don't
         * hear silence. The tone will automatically stop playing when the call is fully connected. It's not
         * recommended to use this parameter when connecting to a phone endpoint, as the carrier will supply
         * their own ringback tone.
         *
         * @param ringbackTone The ringback tone URL as a string.
         *
         * @return This builder.
         * @since 8.2.0
         */
        public Builder ringbackTone(String ringbackTone) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builds the ConnectAction.
         *
         * @return A new {@link ConnectAction} object from the stored builder options.
         */
        public ConnectAction build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
