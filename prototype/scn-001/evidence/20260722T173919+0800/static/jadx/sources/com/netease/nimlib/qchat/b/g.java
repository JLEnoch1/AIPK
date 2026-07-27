package com.netease.nimlib.qchat.b;

import com.netease.nimlib.sdk.qchat.event.QChatServerUnreadInfoChangedEvent;
import com.netease.nimlib.sdk.qchat.model.QChatServerUnreadInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class g implements QChatServerUnreadInfoChangedEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<QChatServerUnreadInfo> f16200a;

    public g(List<QChatServerUnreadInfo> list) {
        this.f16200a = list;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatServerUnreadInfoChangedEvent
    public List<QChatServerUnreadInfo> getServerUnreadInfos() {
        return this.f16200a;
    }
}
