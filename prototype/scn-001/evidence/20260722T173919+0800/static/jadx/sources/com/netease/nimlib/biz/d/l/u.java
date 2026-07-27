package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class u extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14578b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14579c;
    private boolean d;

    public u(String str, String str2, boolean z) {
        this.f14578b = str;
        this.f14579c = str2;
        this.d = z;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14578b);
        bVar.a(this.f14579c);
        bVar.a(this.d);
        com.netease.nimlib.log.b.J("************TransferTeamRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14578b);
        com.netease.nimlib.log.b.a(b(), c(), "account = " + this.f14579c);
        com.netease.nimlib.log.b.a(b(), c(), "quit = " + this.d);
        com.netease.nimlib.log.b.J("************ TransferTeamRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 18;
    }

    public String d() {
        return this.f14578b;
    }

    public String e() {
        return this.f14579c;
    }

    public boolean f() {
        return this.d;
    }
}
