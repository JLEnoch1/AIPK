package com.netease.nimlib.sdk.avsignalling.model;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class JoinAndAcceptResult {
    private final int callStatus;
    private final ChannelFullInfo channelFullInfo;

    public JoinAndAcceptResult(ChannelBaseInfo channelBaseInfo, ArrayList<MemberInfo> arrayList, int i) {
        this.channelFullInfo = new ChannelFullInfo(channelBaseInfo, arrayList);
        this.callStatus = i;
    }

    public int getCallStatus() {
        return this.callStatus;
    }

    public ChannelFullInfo getChannelFullInfo() {
        return this.channelFullInfo;
    }
}
