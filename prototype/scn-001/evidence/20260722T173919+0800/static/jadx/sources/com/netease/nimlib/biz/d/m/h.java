package com.netease.nimlib.biz.d.m;

import com.taobao.accs.common.Constants;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14596b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14597c;

    public h(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14596b = cVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14596b);
        com.netease.nimlib.push.packet.b.c cVar = this.f14597c;
        if (cVar != null) {
            bVar.a(cVar);
        }
        com.netease.nimlib.log.b.J("************ update user info request begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), Constants.KEY_USER_ID, this.f14596b);
        com.netease.nimlib.log.b.a(b(), c(), "antispamTag", this.f14597c);
        com.netease.nimlib.log.b.J("************ update user info request end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.f(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 10;
    }

    public com.netease.nimlib.push.packet.b.c d() {
        return this.f14596b;
    }

    public h(com.netease.nimlib.push.packet.b.c cVar, com.netease.nimlib.push.packet.b.c cVar2) {
        this.f14596b = cVar;
        this.f14597c = cVar2;
    }
}
