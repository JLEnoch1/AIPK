package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14557b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14558c;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14557b);
        bVar.a(this.f14558c);
        com.netease.nimlib.log.b.J("************GetMemberListRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14557b);
        com.netease.nimlib.log.b.a(b(), c(), "timetag = " + this.f14558c);
        com.netease.nimlib.log.b.J("************ GetMemberListRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 11;
    }

    public String d() {
        return this.f14557b;
    }

    public void a(String str) {
        this.f14557b = str;
    }

    public void a(long j) {
        this.f14558c = j;
    }
}
