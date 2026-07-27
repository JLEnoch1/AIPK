package com.netease.nimlib.qchat.b;

import com.netease.nimlib.sdk.qchat.event.QChatUnreadInfoChangedEvent;
import com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class f implements QChatUnreadInfoChangedEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<QChatUnreadInfo> f16198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<QChatUnreadInfo> f16199b;

    public f(List<QChatUnreadInfo> list) {
        this.f16198a = list;
    }

    public void a(List<QChatUnreadInfo> list) {
        this.f16199b = list;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatUnreadInfoChangedEvent
    public List<QChatUnreadInfo> getLastUnreadInfos() {
        return this.f16199b;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatUnreadInfoChangedEvent
    public List<QChatUnreadInfo> getUnreadInfos() {
        return this.f16198a;
    }
}
