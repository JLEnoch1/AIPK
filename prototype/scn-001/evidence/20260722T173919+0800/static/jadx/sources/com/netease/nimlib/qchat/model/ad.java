package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.model.QChatTypingEvent;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ad implements QChatTypingEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16540a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16541b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16542c;
    private String d;
    private long e;
    private String f;

    public static ad a(QChatSystemNotificationImpl qChatSystemNotificationImpl) {
        ad adVar = new ad();
        adVar.f16540a = qChatSystemNotificationImpl.getServerId();
        adVar.f16541b = qChatSystemNotificationImpl.getChannelId();
        adVar.f16542c = qChatSystemNotificationImpl.getFromAccount();
        adVar.d = qChatSystemNotificationImpl.getFromNick();
        adVar.e = qChatSystemNotificationImpl.getTime();
        adVar.f = qChatSystemNotificationImpl.getExtension();
        return adVar;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatTypingEvent
    public long getChannelId() {
        return this.f16541b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatTypingEvent
    public Map<String, Object> getExtension() {
        return com.netease.nimlib.session.j.b(this.f);
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatTypingEvent
    public String getFromAccount() {
        return this.f16542c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatTypingEvent
    public String getFromNick() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatTypingEvent
    public long getServerId() {
        return this.f16540a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatTypingEvent
    public long getTime() {
        return this.e;
    }
}
