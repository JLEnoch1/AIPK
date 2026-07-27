package com.netease.nimlib.sdk.qchat.param;

/* JADX INFO: loaded from: classes4.dex */
abstract class QChatServerJoinParam {
    private Long ttl;

    QChatServerJoinParam() {
    }

    public Long getTtl() {
        return this.ttl;
    }

    public void setTtl(Long l) {
        this.ttl = l;
    }
}
