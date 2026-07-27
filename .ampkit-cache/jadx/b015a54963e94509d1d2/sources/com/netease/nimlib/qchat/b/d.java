package com.netease.nimlib.qchat.b;

import com.netease.nimlib.sdk.qchat.event.QChatMessageUpdateEvent;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo;

/* JADX INFO: loaded from: classes4.dex */
public class d implements QChatMessageUpdateEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QChatMsgUpdateInfo f16194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QChatMessage f16195b;

    public d(QChatMsgUpdateInfo qChatMsgUpdateInfo, QChatMessage qChatMessage) {
        this.f16194a = qChatMsgUpdateInfo;
        this.f16195b = qChatMessage;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatMessageUpdateEvent
    public QChatMessage getMessage() {
        return this.f16195b;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatMessageUpdateEvent
    public QChatMsgUpdateInfo getMsgUpdateInfo() {
        return this.f16194a;
    }
}
