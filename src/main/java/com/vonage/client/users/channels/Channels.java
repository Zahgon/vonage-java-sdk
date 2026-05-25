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
package com.vonage.client.users.channels;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.vonage.client.JsonableBaseObject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/**
 * Represents the "channels" field on {@link com.vonage.client.users.User}.
 */
public final class Channels extends JsonableBaseObject {

    @JsonProperty("pstn")
    private List<Pstn> pstn;

    @JsonProperty("sip")
    private List<Sip> sip;

    @JsonProperty("vbc")
    private List<Vbc> vbc;

    @JsonProperty("websocket")
    private List<Websocket> websocket;

    @JsonProperty("sms")
    private List<Sms> sms;

    @JsonProperty("mms")
    private List<Mms> mms;

    @JsonProperty("whatsapp")
    private List<Whatsapp> whatsapp;

    @JsonProperty("viber")
    private List<Viber> viber;

    @JsonProperty("messenger")
    private List<Messenger> messenger;

    Channels() {
    }

    private <C extends Channel> List<C> initChannelList(C firstElement) {
        List<C> channel = new ArrayList<>(2);
        channel.add(firstElement);
        return channel;
    }

    /**
     * Creates a new Channels object and assigns the specified channels to the
     * appropriate fields based on their type.
     *
     * @param channels The contact methods to associate with this user.
     */
    public Channels(Collection<? extends Channel> channels) {
        if (channels == null || channels.isEmpty())
            return;
        for (Channel channel : channels) {
            if (channel instanceof Pstn) {
                pstn = initChannelList((Pstn) channel);
            } else if (channel instanceof Sip) {
                sip = initChannelList((Sip) channel);
            } else if (channel instanceof Vbc) {
                vbc = initChannelList((Vbc) channel);
            } else if (channel instanceof Websocket) {
                websocket = initChannelList((Websocket) channel);
            } else if (channel instanceof Sms) {
                sms = initChannelList((Sms) channel);
            } else if (channel instanceof Mms) {
                mms = initChannelList((Mms) channel);
            } else if (channel instanceof Whatsapp) {
                whatsapp = initChannelList((Whatsapp) channel);
            } else if (channel instanceof Viber) {
                viber = initChannelList((Viber) channel);
            } else if (channel instanceof Messenger) {
                messenger = initChannelList((Messenger) channel);
            }
        }
    }

    /**
     * PSTN channels.
     *
     * @return The list of PSTN channels, or {@code null} if not set.
     */
    public List<Pstn> getPstn() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * SIP channels.
     *
     * @return The list of SIP channels, or {@code null} if not set.
     */
    public List<Sip> getSip() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * VBC channels.
     *
     * @return The list of VBC channels, or {@code null} if not set.
     */
    public List<Vbc> getVbc() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Websocket channels.
     *
     * @return The list of Websocket channels, or {@code null} if not set.
     */
    public List<Websocket> getWebsocket() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * SMS channels.
     *
     * @return The list of SMS channels, or {@code null} if not set.
     */
    public List<Sms> getSms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * MMS channels.
     *
     * @return The list of MMS channels, or {@code null} if not set.
     */
    public List<Mms> getMms() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * WhatsApp channels.
     *
     * @return The list of WhatsApp channels, or {@code null} if not set.
     */
    public List<Whatsapp> getWhatsapp() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Viber channels.
     *
     * @return The list of Viber channels, or {@code null} if not set.
     */
    public List<Viber> getViber() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }

    /**
     * Messenger channels.
     *
     * @return The list of Messenger channels, or {@code null} if not set.
     */
    public List<Messenger> getMessenger() {
        throw new UnsupportedOperationException("STUB: not implemented");
    }
}
