package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class q extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14570b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f14571c;

    public q(String str, int i) {
        this.f14570b = str;
        this.f14571c = i;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14570b);
        bVar.a(this.f14571c);
        com.netease.nimlib.log.b.J("************MuteTeamRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14570b);
        com.netease.nimlib.log.b.a(b(), c(), "muteType = " + this.f14571c);
        com.netease.nimlib.log.b.J("************ MuteTeamRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 32;
    }

    public String d() {
        return this.f14570b;
    }

    public int e() {
        return this.f14571c;
    }
}
