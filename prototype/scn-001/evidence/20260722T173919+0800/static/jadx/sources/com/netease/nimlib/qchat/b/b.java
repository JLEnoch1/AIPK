package com.netease.nimlib.qchat.b;

import com.netease.nimlib.sdk.qchat.event.QChatMessageDeleteEvent;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo;

/* JADX INFO: loaded from: classes4.dex */
public class b implements QChatMessageDeleteEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QChatMsgUpdateInfo f16190a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QChatMessage f16191b;

    public b(QChatMsgUpdateInfo qChatMsgUpdateInfo, QChatMessage qChatMessage) {
        this.f16190a = qChatMsgUpdateInfo;
        this.f16191b = qChatMessage;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatMessageDeleteEvent
    public QChatMessage getMessage() {
        return this.f16191b;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatMessageDeleteEvent
    public QChatMsgUpdateInfo getMsgUpdateInfo() {
        return this.f16190a;
    }
}
