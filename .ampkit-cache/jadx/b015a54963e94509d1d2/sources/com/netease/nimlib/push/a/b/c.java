package com.netease.nimlib.push.a.b;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f15912b;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.log.b.J("************ LoginRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "property", this.f15912b);
        com.netease.nimlib.log.b.a(b(), c(), "LoginRequest authType = " + this.f15912b.c(115));
        com.netease.nimlib.log.b.J("************ LoginRequest end ****************");
        bVar.a(this.f15912b);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 2;
    }

    public void a(com.netease.nimlib.push.packet.b.c cVar) {
        this.f15912b = cVar;
    }
}
