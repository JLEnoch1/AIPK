package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class o extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14567b;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************LeaveTeamRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14567b);
        com.netease.nimlib.log.b.J("************ LeaveTeamRequest end ******************");
        return new com.netease.nimlib.push.packet.c.b().b(this.f14567b);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 8;
    }

    public String d() {
        return this.f14567b;
    }

    public void a(String str) {
        this.f14567b = str;
    }
}
