package com.netease.nimlib.v2.l.b;

/* JADX INFO: loaded from: classes4.dex */
public class u extends com.netease.nimlib.push.a.b.g {
    public u() {
        this.f14426a = true;
    }

    @Override // com.netease.nimlib.push.a.b.g, com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVarA = new com.netease.nimlib.push.packet.c.b().a(d());
        com.netease.nimlib.log.b.J("************ V2SyncRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "Sync tags = ", d());
        com.netease.nimlib.log.b.J("************ V2SyncRequest end ****************");
        return bVarA;
    }

    @Override // com.netease.nimlib.push.a.b.g, com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 27;
    }

    @Override // com.netease.nimlib.push.a.b.g, com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 1;
    }
}
