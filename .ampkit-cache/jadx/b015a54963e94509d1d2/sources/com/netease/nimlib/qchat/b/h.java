package com.netease.nimlib.qchat.b;

import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.qchat.event.QChatStatusChangeEvent;

/* JADX INFO: loaded from: classes4.dex */
public class h implements QChatStatusChangeEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final StatusCode f16201a;

    public h(StatusCode statusCode) {
        this.f16201a = statusCode;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatStatusChangeEvent
    public StatusCode getStatus() {
        return this.f16201a;
    }

    public String toString() {
        return "QChatStatusChangeEventImpl{status=" + this.f16201a + '}';
    }
}
