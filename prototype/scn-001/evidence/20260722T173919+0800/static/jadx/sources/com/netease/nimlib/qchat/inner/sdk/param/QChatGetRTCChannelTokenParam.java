package com.netease.nimlib.qchat.inner.sdk.param;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
public class QChatGetRTCChannelTokenParam {

    @NonNull
    private final String deviceId;

    public QChatGetRTCChannelTokenParam(@NonNull String str) {
        this.deviceId = str;
    }

    @NonNull
    public String getDeviceId() {
        return this.deviceId;
    }
}
