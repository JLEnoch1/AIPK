package com.netease.nimlib.chatroom.d;

import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {4}, b = {"1", "2", AgooConstants.ACK_REMOVE_PACKAGE, AgooConstants.ACK_BODY_NULL})
public class f extends g implements com.netease.nimlib.push.a.c.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14964c;
    private com.netease.nimlib.push.packet.a d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14964c = fVar.h();
        com.netease.nimlib.push.packet.a aVar = new com.netease.nimlib.push.packet.a();
        this.d = aVar;
        aVar.a(fVar);
        if (this.f14601a.k() == 2) {
            this.d.a((short) 0);
        } else {
            this.d.a((short) 1);
        }
        if (this.d.j() == 13) {
            com.netease.nimlib.log.b.j("embedded packet: " + this.d);
        } else {
            com.netease.nimlib.log.b.f("embedded packet: " + this.d);
        }
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.d);
        bVar.a(fVar.b());
        return new com.netease.nimlib.push.packet.c.f(bVar.b());
    }

    @Override // com.netease.nimlib.push.a.c.c
    public com.netease.nimlib.push.packet.a b() {
        return this.d;
    }

    @Override // com.netease.nimlib.push.a.c.c
    public long a() {
        return this.f14964c;
    }
}
