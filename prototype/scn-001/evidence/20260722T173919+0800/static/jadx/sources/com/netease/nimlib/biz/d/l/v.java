package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class v extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f14580b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14581c;

    public v(boolean z) {
        this.f14580b = z;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14581c);
        com.netease.nimlib.log.b.J("************UpdateMemberInfoRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "memberInfo", this.f14581c);
        com.netease.nimlib.log.b.J("************ UpdateMemberInfoRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return this.f14580b ? (byte) 19 : (byte) 20;
    }

    public boolean d() {
        return this.f14580b;
    }

    public com.netease.nimlib.push.packet.b.c e() {
        return this.f14581c;
    }

    public void a(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14581c = cVar;
    }
}
