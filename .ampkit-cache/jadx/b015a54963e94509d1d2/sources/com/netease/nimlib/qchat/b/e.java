package com.netease.nimlib.qchat.b;

import com.netease.nimlib.sdk.qchat.enums.QChatMultiSpotNotifyType;
import com.netease.nimlib.sdk.qchat.event.QChatMultiSpotLoginEvent;
import com.netease.nimlib.sdk.qchat.model.QChatClient;

/* JADX INFO: loaded from: classes4.dex */
public class e implements QChatMultiSpotLoginEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final QChatClient f16196a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final QChatMultiSpotNotifyType f16197b;

    public e(QChatMultiSpotNotifyType qChatMultiSpotNotifyType, QChatClient qChatClient) {
        this.f16197b = qChatMultiSpotNotifyType;
        this.f16196a = qChatClient;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatMultiSpotLoginEvent
    public QChatMultiSpotNotifyType getNotifyType() {
        return this.f16197b;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatMultiSpotLoginEvent
    public QChatClient getOtherClient() {
        return this.f16196a;
    }

    public String toString() {
        return super.toString();
    }
}
