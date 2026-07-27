package com.netease.nimlib.superteam.b;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {21, 32}, b = {"125"})
public class b extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f16764c;
    private long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f16764c = String.valueOf(fVar.h());
        this.d = fVar.h();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ AckSuperTeamNotify begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "tid = " + this.f16764c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "time = " + this.d);
        com.netease.nimlib.log.b.J("************ AckSuperTeamNotify end ****************");
        return null;
    }

    public long b() {
        return this.d;
    }

    public String a() {
        return this.f16764c;
    }
}
