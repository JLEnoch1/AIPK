package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14550b;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14550b);
        com.netease.nimlib.log.b.J("************ DismissTeamRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14550b);
        com.netease.nimlib.log.b.J("************ DismissTeamRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 12;
    }

    public String d() {
        return this.f14550b;
    }

    public void a(String str) {
        this.f14550b = str;
    }
}
