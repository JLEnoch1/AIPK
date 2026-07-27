package com.netease.nimlib.sdk.avsignalling.event;

import com.netease.nimlib.sdk.avsignalling.model.MemberInfo;

/* JADX INFO: loaded from: classes4.dex */
public class UserJoinEvent extends ChannelCommonEvent {
    private MemberInfo joinMember;

    public UserJoinEvent(SignallingEvent signallingEvent, MemberInfo memberInfo) {
        super(signallingEvent);
        this.joinMember = memberInfo;
    }

    public MemberInfo getMemberInfo() {
        return this.joinMember;
    }
}
