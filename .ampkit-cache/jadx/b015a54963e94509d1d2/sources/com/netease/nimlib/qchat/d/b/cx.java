package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class cx extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f16330b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.netease.nimlib.push.packet.b.c f16331c;

    public cx(com.netease.nimlib.push.packet.b.c cVar, boolean z) {
        this.f16331c = cVar;
        this.f16330b = z;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ QChatSyncRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f16331c);
        com.netease.nimlib.log.b.J("************ QChatSyncRequest end ****************");
        return new com.netease.nimlib.push.packet.c.b().a(this.f16331c);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return this.f16330b ? (byte) 27 : (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return this.f16330b ? (byte) 10 : (byte) 19;
    }
}
