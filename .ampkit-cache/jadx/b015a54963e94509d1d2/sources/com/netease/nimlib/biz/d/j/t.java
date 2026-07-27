package com.netease.nimlib.biz.d.j;

/* JADX INFO: loaded from: classes4.dex */
public class t extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14517b;

    public t() {
        a(true);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************TalkRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "msg", this.f14517b);
        com.netease.nimlib.log.b.J("************ TalkRequest end ******************");
        return new com.netease.nimlib.push.packet.c.b().a(this.f14517b);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.a(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 1;
    }

    public com.netease.nimlib.push.packet.b.c d() {
        return this.f14517b;
    }

    public void a(com.netease.nimlib.push.packet.b.c cVar) {
        this.f14517b = cVar;
    }
}
