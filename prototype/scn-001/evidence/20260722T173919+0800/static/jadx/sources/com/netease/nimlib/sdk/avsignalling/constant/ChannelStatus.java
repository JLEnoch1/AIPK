package com.netease.nimlib.sdk.avsignalling.constant;

/* JADX INFO: loaded from: classes4.dex */
public enum ChannelStatus {
    NORMAL(0),
    INVALID(1);

    private int value;

    ChannelStatus(int i) {
        this.value = i;
    }

    public static ChannelStatus retrieve(int i) {
        for (ChannelStatus channelStatus : values()) {
            if (channelStatus.value == i) {
                return channelStatus;
            }
        }
        return NORMAL;
    }

    public int getValue() {
        return this.value;
    }
}
