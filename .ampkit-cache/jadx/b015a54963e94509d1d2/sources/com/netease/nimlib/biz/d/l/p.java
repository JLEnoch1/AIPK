package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class p extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14569c;
    private boolean d;

    public p(String str, String str2, boolean z) {
        this.f14568b = str;
        this.f14569c = str2;
        this.d = z;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14568b);
        bVar.a(this.f14569c);
        bVar.a(this.d ? 1 : 0);
        com.netease.nimlib.log.b.J("************MuteMemberRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "teamId = " + this.f14568b);
        com.netease.nimlib.log.b.a(b(), c(), "account = " + this.f14569c);
        com.netease.nimlib.log.b.a(b(), c(), "mute = " + this.d);
        com.netease.nimlib.log.b.J("************ MuteMemberRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 25;
    }

    public String d() {
        return this.f14568b;
    }

    public String e() {
        return this.f14569c;
    }

    public boolean f() {
        return this.d;
    }
}
