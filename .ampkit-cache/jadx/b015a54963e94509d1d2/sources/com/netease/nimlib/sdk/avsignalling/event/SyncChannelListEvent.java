package com.netease.nimlib.sdk.avsignalling.event;

import com.netease.nimlib.sdk.avsignalling.model.ChannelFullInfo;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class SyncChannelListEvent implements Serializable {
    private ChannelFullInfo channelFullInfo;

    public SyncChannelListEvent(ChannelFullInfo channelFullInfo) {
        this.channelFullInfo = channelFullInfo;
    }

    public ChannelFullInfo getChannelFullInfo() {
        return this.channelFullInfo;
    }
}
