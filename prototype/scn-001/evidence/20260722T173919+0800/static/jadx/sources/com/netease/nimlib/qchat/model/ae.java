package com.netease.nimlib.qchat.model;

import com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo;

/* JADX INFO: loaded from: classes4.dex */
public class ae implements QChatUnreadInfo {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f16543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16545c;
    private int d;
    private int e;
    private int f;
    private long g;
    private long h;

    public void a(long j) {
        this.f16545c = j;
    }

    public void b(int i) {
        this.e = i;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo
    public long getAckTimeTag() {
        return this.f16545c;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo
    public long getChannelId() {
        return this.f16544b;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo
    public long getLastMsgTime() {
        return this.g;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo
    public int getMaxCount() {
        return this.f;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo
    public int getMentionedCount() {
        return this.e;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo
    public long getServerId() {
        return this.f16543a;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo
    public long getTime() {
        return this.h;
    }

    @Override // com.netease.nimlib.sdk.qchat.model.QChatUnreadInfo
    public int getUnreadCount() {
        return this.d;
    }

    public void a(int i) {
        this.d = i;
    }

    public void b(long j) {
        this.h = j;
    }

    public static ae a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        ae aeVar = new ae();
        aeVar.f16543a = cVar.e(1);
        aeVar.f16544b = cVar.e(2);
        aeVar.f16545c = cVar.e(3);
        aeVar.d = cVar.d(4);
        aeVar.e = cVar.d(5);
        aeVar.f = cVar.d(6);
        aeVar.g = cVar.e(7);
        aeVar.h = cVar.e(8);
        return aeVar;
    }

    public ae a() {
        ae aeVar = new ae();
        aeVar.f16543a = this.f16543a;
        aeVar.f16544b = this.f16544b;
        aeVar.f16545c = this.f16545c;
        aeVar.d = this.d;
        aeVar.e = this.e;
        aeVar.f = this.f;
        aeVar.g = this.g;
        aeVar.h = this.h;
        return aeVar;
    }
}
