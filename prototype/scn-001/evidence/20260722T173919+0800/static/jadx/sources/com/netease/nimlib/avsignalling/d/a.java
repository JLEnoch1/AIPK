package com.netease.nimlib.avsignalling.d;

import com.netease.nimlib.sdk.avsignalling.constant.ChannelStatus;
import com.netease.nimlib.sdk.avsignalling.constant.ChannelType;
import com.netease.nimlib.sdk.avsignalling.model.ChannelBaseInfo;

/* JADX INFO: loaded from: classes4.dex */
public class a extends ChannelBaseInfo {
    public void a(String str) {
        this.channelName = str;
    }

    public void b(String str) {
        this.channelId = str;
    }

    public void c(String str) {
        this.channelExt = str;
    }

    public void d(String str) {
        this.creatorAccountId = str;
    }

    public void e(String str) {
        this.nertcToken = str;
    }

    public void f(String str) {
        this.nertcJoinRoomResponse = str;
    }

    public void a(ChannelType channelType) {
        this.type = channelType;
    }

    public void b(long j) {
        this.expireTimestamp = j;
    }

    public void a(long j) {
        this.createTimestamp = j;
    }

    public void a(ChannelStatus channelStatus) {
        this.channelStatus = channelStatus;
    }

    public void a(Long l) {
        this.nertcTokenTtl = l;
    }
}
