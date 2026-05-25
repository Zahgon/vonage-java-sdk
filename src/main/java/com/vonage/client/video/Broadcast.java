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
package com.vonage.client.video;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.vonage.client.JsonableBaseObject;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Objects;

/**
 * Represents properties of a live-streaming broadcast.
 */
public class Broadcast extends StreamComposition {

    private String multiBroadcastTag;

    @JsonProperty("updatedAt")
    private Long updatedAt;

    @JsonProperty("maxDuration")
    private Integer maxDuration;

    private BroadcastStatus status;

    private BroadcastUrls broadcastUrls;

    private Settings settings;

    private Outputs outputs;

    protected Broadcast() {
    }

    protected Broadcast(Builder builder) {
        super(builder);
        outputs = new Outputs();
        outputs.rtmp = builder.rtmps.isEmpty() ? null : builder.rtmps;
        if ((outputs.hls = builder.hls) == null && outputs.rtmp == null) {
            throw new IllegalStateException("At least one output stream (RTMP or HLS) must be specified.");
        }
        if ((maxDuration = builder.maxDuration) != null && (maxDuration < 60 || maxDuration > 36000)) {
            throw new IllegalArgumentException("maxDuration must be between 60 seconds and 10 hours.");
        }
        multiBroadcastTag = builder.multiBroadcastTag;
    }

    static class Settings extends JsonableBaseObject {

        @JsonProperty("hls")
        private Hls hls;
    }

    static class Outputs extends JsonableBaseObject {

        @JsonProperty("rtmp")
        private List<Rtmp> rtmp;

        @JsonProperty("hls")
        private Hls hls;
    }

    @JsonProperty("outputs")
    Outputs getOutputs() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    @JsonProperty("settings")
    Settings getSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The unique tag for simultaneous broadcasts (if one was set).
     *
     * @return The multi broadcast tag, or {@code null} if unset.
     */
    @JsonProperty("multiBroadcastTag")
    public String getMultiBroadcastTag() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For this start method, this timestamp matches the {@link #getCreatedAtMillis()} timestamp.
     *
     * @return The update time in milliseconds since the Unix epoch.
     */
    @JsonProperty("updatedAt")
    public Long getUpdatedAtMillis() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * For this start method, this timestamp matches the {@link #getCreatedAt()} timestamp.
     *
     * @return The updatedAt time as an Instant, or {@code null} if unset / not applicable.
     */
    @JsonIgnore
    public Instant getUpdatedAt() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The maximum duration for the broadcast (if one was set), in seconds.
     *
     * @return The maximum duration of this broadcast in seconds as an integer, or {@code null} if unset.
     */
    @JsonProperty("maxDuration")
    public Integer getMaxDurationSeconds() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The maximum duration for the broadcast (if one was set).
     *
     * @return The maximum duration (precision in seconds), or {@code null} if unset.
     */
    @JsonIgnore
    public Duration getMaxDuration() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * The status of the broadcast at the time this object was created.
     *
     * @return Current status of the broadcast as an enum.
     */
    @JsonProperty("status")
    public BroadcastStatus getStatus() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Details on the HLS and RTMP broadcast streams. For an HLS stream, the URL is provided.
     *
     * @return The URLs for this broadcast, or {@code null} if unknown.
     */
    @JsonProperty("broadcastUrls")
    public BroadcastUrls getBroadcastUrls() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * @return Further details on the HLS broadcast stream, or {@code null} if not applicable.
     */
    @JsonIgnore
    public Hls getHlsSettings() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Instantiates a Builder, used to construct this object.
     * Note that you must specify at least one RTMP stream or HLS properties.
     *
     * @param sessionId ID of the Vonage Video session to broadcast.
     *
     * @return A new {@linkplain Builder}.
     */
    public static Builder builder(String sessionId) {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Used to construct a Broadcast object.
     */
    public static class Builder extends StreamComposition.Builder {

        private final List<Rtmp> rtmps = new ArrayList<>();

        private Hls hls;

        private Integer maxDuration;

        private String multiBroadcastTag;

        Builder(String sessionId) {
            this.sessionId = sessionId;
        }

        /**
         * (OPTIONAL)
         * Whether streams included in the broadcast are selected automatically ("auto", the default) or manually
         * ("manual"). When streams are selected automatically ("auto"), all streams in the session can be included
         * in the broadcast. When streams are selected manually ("manual"), you specify which streams to include
         * based on calls to {@link VideoClient#addBroadcastStream(String, String, Boolean, Boolean)}.
         * For both automatic and manual modes, the broadcast composer includes streams based on
         * <a href=https://tokbox.com/developer/guides/archive-broadcast-layout/#stream-prioritization-rules>
         * stream prioritization rules</a>.
         *
         * @param streamMode The streaming mode as an enum.
         *
         * @return This builder.
         */
        public Builder streamMode(StreamMode streamMode) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL)
         * The resolution of the broadcast: either "640x480" (SD landscape, the default), "1280x720" (HD landscape),
         * "1920x1080" (FHD landscape), "480x640" (SD portrait), "720x1280" (HD portrait), or "1080x1920"
         * (FHD portrait). You may want to use a portrait aspect ratio for broadcasts that include video streams
         * from mobile devices (which often use the portrait aspect ratio).
         *
         * @param resolution The video resolution as an enum.
         *
         * @return This builder.
         */
        public Builder resolution(Resolution resolution) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL)
         * Specify this to assign the initial layout type for the broadcast.
         * If you do not specify an initial layout type, the broadcast stream uses the Best Fit layout type.
         *
         * @param layout The broadcast's initial layout properties.
         *
         * @return This builder.
         */
        public Builder layout(StreamCompositionLayout layout) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL, but REQUIRED if HLS is unspecified)
         * You can specify up to five target RTMP streams (or just one).
         * For each RTMP stream, specify serverUrl (the RTMP server URL), streamName
         * (the stream name, such as the YouTube Live stream name or the Facebook stream key), and
         * (optionally) id (a unique ID for the stream). If you specify an ID, it will be included in the REST call
         * response and the REST method for getting information about a live-streaming broadcast. Vonage streams
         * the session to each RTMP URL you specify. Note that Vonage live-streaming supports RTMP and RTMPS.
         *
         * @param rtmp The RTMP stream to include in the broadcast.
         *
         * @return This builder.
         */
        public Builder addRtmpStream(Rtmp rtmp) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL, but REQUIRED if HLS is unspecified)
         * You can specify up to five target RTMP streams (or just one).
         * For each RTMP stream, specify serverUrl (the RTMP server URL), streamName
         * (the stream name, such as the YouTube Live stream name or the Facebook stream key), and
         * (optionally) id (a unique ID for the stream). If you specify an ID, it will be included in the REST call
         * response and the REST method for getting information about a live-streaming broadcast. Vonage streams
         * the session to each RTMP URL you specify. Note that Vonage live-streaming supports RTMP and RTMPS.
         *
         * @param rtmps The RTMP streams to include in the broadcast.
         *
         * @return This builder.
         * @see #addRtmpStream(Rtmp)
         */
        public Builder rtmpStreams(Collection<Rtmp> rtmps) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL, but REQUIRED if no RTMP URLs are set)
         * Sets the HTTP Live Streaming (HLS) output of the broadcast.
         *
         * @param hls The HLS broadcast properties.
         *
         * @return This builder.
         */
        public Builder hls(Hls hls) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL) The maximum bitrate for the broadcast, in bits per second.
         *
         * @param maxBitrate The maximum bitrate as an integer.
         *
         * @return This builder.
         */
        public Builder maxBitrate(int maxBitrate) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL)
         * The maximum duration for the broadcast, in seconds. The broadcast will automatically stop when the
         * maximum duration is reached. You can set the maximum duration to a value from 60 (60 seconds) to 36000
         * (10 hours). The default maximum duration is 4 hours (14400 seconds).
         *
         * @param maxDuration The maximum duration as an integer.
         *
         * @return This builder.
         */
        public Builder maxDuration(int maxDuration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL)
         * The maximum duration for the broadcast. The broadcast will automatically stop when the
         * maximum duration is reached. You can set the maximum duration to a value from 60 seconds to 10 hours.
         * The default maximum duration is 4 hours.
         *
         * @param maxDuration The maximum duration.
         *
         * @return This builder.
         */
        public Builder maxDuration(Duration maxDuration) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * (OPTIONAL)
         * Set this to support multiple broadcasts for the same session simultaneously.
         * Set this to a unique string for each simultaneous broadcast of an ongoing session.
         *
         * @param multiBroadcastTag The tag for this broadcast.
         *
         * @return This builder.
         */
        public Builder multiBroadcastTag(String multiBroadcastTag) {
            throw new UnsupportedOperationException("STUB: not implemented");
        }

        /**
         * Builds the {@linkplain Broadcast} object with this builder's settings.
         *
         * @return A new {@link Broadcast} instance.
         */
        public Broadcast build() {
            throw new UnsupportedOperationException("STUB: not implemented");
        }
    }
}
