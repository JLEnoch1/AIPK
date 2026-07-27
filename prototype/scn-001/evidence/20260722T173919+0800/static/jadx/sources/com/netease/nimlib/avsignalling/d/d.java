package com.netease.nimlib.avsignalling.d;

import com.netease.nimlib.sdk.avsignalling.constant.SignallingEventType;
import com.netease.nimlib.sdk.avsignalling.event.SignallingEvent;
import com.netease.nimlib.sdk.avsignalling.model.ChannelBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public class d implements SignallingEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ChannelBaseInfo f14271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14273c;
    private SignallingEventType d;
    private long e;

    public d(ChannelBaseInfo channelBaseInfo, String str, String str2, SignallingEventType signallingEventType, long j) {
        this.f14271a = channelBaseInfo;
        this.f14272b = str;
        this.f14273c = str2;
        this.d = signallingEventType;
        this.e = j;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.event.SignallingEvent
    public ChannelBaseInfo getChannelBaseInfo() {
        return this.f14271a;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.event.SignallingEvent
    public String getCustomInfo() {
        return this.f14273c;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.event.SignallingEvent
    public SignallingEventType getEventType() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.event.SignallingEvent
    public String getFromAccountId() {
        return this.f14272b;
    }

    @Override // com.netease.nimlib.sdk.avsignalling.event.SignallingEvent
    public long getTime() {
        return this.e;
    }
}
