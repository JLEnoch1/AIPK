package com.netease.nimlib.qchat.b;

import com.netease.nimlib.sdk.qchat.event.QChatSystemNotificationUpdateEvent;
import com.netease.nimlib.sdk.qchat.model.QChatMsgUpdateInfo;
import com.netease.nimlib.sdk.qchat.model.QChatSystemNotification;

/* JADX INFO: loaded from: classes4.dex */
public class i implements QChatSystemNotificationUpdateEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private QChatMsgUpdateInfo f16202a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QChatSystemNotification f16203b;

    public i(QChatMsgUpdateInfo qChatMsgUpdateInfo, QChatSystemNotification qChatSystemNotification) {
        this.f16202a = qChatMsgUpdateInfo;
        this.f16203b = qChatSystemNotification;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatSystemNotificationUpdateEvent
    public QChatMsgUpdateInfo getMsgUpdateInfo() {
        return this.f16202a;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatSystemNotificationUpdateEvent
    public QChatSystemNotification getSystemNotification() {
        return this.f16203b;
    }
}
