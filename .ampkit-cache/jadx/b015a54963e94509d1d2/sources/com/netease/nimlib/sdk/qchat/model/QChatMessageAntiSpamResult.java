package com.netease.nimlib.sdk.qchat.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public class QChatMessageAntiSpamResult implements Serializable {
    private final boolean isAntiSpam;
    private final String yidunAntiSpamRes;

    public QChatMessageAntiSpamResult(boolean z, String str) {
        this.isAntiSpam = z;
        this.yidunAntiSpamRes = str;
    }

    public String getYidunAntiSpamRes() {
        return this.yidunAntiSpamRes;
    }

    public boolean isAntiSpam() {
        return this.isAntiSpam;
    }

    public String toString() {
        return "QChatMessageAntiSpamResult{isAntiSpam=" + this.isAntiSpam + ", yidunAntiSpamRes='" + this.yidunAntiSpamRes + "'}";
    }
}
