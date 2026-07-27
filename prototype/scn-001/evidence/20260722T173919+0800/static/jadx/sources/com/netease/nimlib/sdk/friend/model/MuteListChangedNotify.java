package com.netease.nimlib.sdk.friend.model;

/* JADX INFO: loaded from: classes4.dex */
public class MuteListChangedNotify {
    private String account;
    private boolean mute;

    public MuteListChangedNotify(String str, boolean z) {
        this.account = str;
        this.mute = z;
    }

    public String getAccount() {
        return this.account;
    }

    public boolean isMute() {
        return this.mute;
    }
}
