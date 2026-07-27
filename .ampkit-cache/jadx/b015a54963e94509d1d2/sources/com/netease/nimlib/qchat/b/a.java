package com.netease.nimlib.qchat.b;

import com.netease.nimlib.qchat.d.c.k;
import com.netease.nimlib.sdk.qchat.enums.QChatKickOutReason;
import com.netease.nimlib.sdk.qchat.event.QChatKickedOutEvent;

/* JADX INFO: loaded from: classes4.dex */
public class a implements QChatKickedOutEvent {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16187a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private QChatKickOutReason f16188b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16189c;
    private int d;

    public void a(int i) {
        this.f16187a = i;
    }

    public void b(int i) {
        this.d = i;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatKickedOutEvent
    public int getClientType() {
        return this.f16187a;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatKickedOutEvent
    public int getCustomClientType() {
        return this.d;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatKickedOutEvent
    public String getExtension() {
        return this.f16189c;
    }

    @Override // com.netease.nimlib.sdk.qchat.event.QChatKickedOutEvent
    public QChatKickOutReason getKickReason() {
        return this.f16188b;
    }

    public String toString() {
        return "QChatKickedOutEventImpl{clientType=" + this.f16187a + ", kickReason=" + this.f16188b + ", extension='" + this.f16189c + "', customClientType=" + this.d + '}';
    }

    public void a(QChatKickOutReason qChatKickOutReason) {
        this.f16188b = qChatKickOutReason;
    }

    public void a(String str) {
        this.f16189c = str;
    }

    public static a a(k kVar) {
        a aVar = new a();
        aVar.a(QChatKickOutReason.typeOfValue(kVar.a()));
        aVar.a(kVar.b());
        aVar.a(kVar.c());
        aVar.b(kVar.d());
        return aVar;
    }
}
