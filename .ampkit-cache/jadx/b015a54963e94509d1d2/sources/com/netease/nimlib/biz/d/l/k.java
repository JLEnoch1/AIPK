package com.netease.nimlib.biz.d.l;

/* JADX INFO: loaded from: classes4.dex */
public class k extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14560b;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.log.b.J("************GetTeamInfoRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14560b);
        com.netease.nimlib.log.b.J("************ GetTeamInfoRequest end ******************");
        return new com.netease.nimlib.push.packet.c.b().b(this.f14560b);
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 9;
    }

    public void a(String str) {
        this.f14560b = str;
    }
}
