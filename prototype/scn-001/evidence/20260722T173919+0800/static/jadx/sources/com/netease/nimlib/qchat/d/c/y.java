package com.netease.nimlib.qchat.d.c;

/* JADX INFO: loaded from: classes4.dex */
public class y extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f16476c;
    protected long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        fVar.a(cVar);
        this.f16476c = cVar.d(1) == 1;
        this.d = cVar.e(2);
        return fVar;
    }

    public boolean b() {
        return this.f16476c;
    }

    public long c() {
        return this.d;
    }
}
