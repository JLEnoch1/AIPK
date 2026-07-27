package com.netease.nimlib.qchat.d.b;

/* JADX INFO: loaded from: classes4.dex */
public class bv extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f16293b;

    public bv(long j) {
        this.f16293b = j;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f16293b);
        com.netease.nimlib.log.b.J("************ QChatLeaveServerRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "serverId = " + this.f16293b);
        com.netease.nimlib.log.b.J("************ QChatLeaveServerRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 24;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 43;
    }
}
