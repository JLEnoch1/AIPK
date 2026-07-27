package com.netease.nimlib.biz.d.h;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14475c;

    public b(String str, long j) {
        this.f14474b = str;
        this.f14475c = j;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************ AckSuperTeamRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "timestamp = " + this.f14475c);
        com.netease.nimlib.log.b.J("************ AckSuperTeamRequest end ****************");
        return new com.netease.nimlib.push.packet.c.b().b(this.f14474b).a(this.f14475c);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.c(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 25;
    }

    public String d() {
        return this.f14474b;
    }

    public long e() {
        return this.f14475c;
    }
}
