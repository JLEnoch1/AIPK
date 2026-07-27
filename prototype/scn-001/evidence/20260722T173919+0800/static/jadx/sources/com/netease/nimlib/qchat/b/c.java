package com.netease.nimlib.qchat.b;

import com.netease.nimlib.sdk.qchat.event.QChatMessageRevokeEvent;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo;

/* JADX INFO: loaded from: classes4.dex */
public class c implements QChatMessageRevokeEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QChatMsgUpdateInfo f16192a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QChatMessage f16193b;

    public c(QChatMsgUpdateInfo qChatMsgUpdateInfo, QChatMessage qChatMessage) {
        this.f16192a = qChatMsgUpdateInfo;
        this.f16193b = qChatMessage;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatMessageRevokeEvent
    public QChatMessage getMessage() {
        return this.f16193b;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatMessageRevokeEvent
    public QChatMsgUpdateInfo getMsgUpdateInfo() {
        return this.f16192a;
    }
}
