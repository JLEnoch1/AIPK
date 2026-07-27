package com.netease.nimlib.biz.e.d;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6}, b = {"31"})
public class l extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.k.b.a f14627c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ IMDetectNotify begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ IMDetectNotify end ****************");
        }
        com.netease.nimlib.k.b.a aVarA = com.netease.nimlib.k.b.a.a(cVarA);
        this.f14627c = aVarA;
        aVarA.a(Long.valueOf(jCurrentTimeMillis));
        com.netease.nimlib.push.h.k().a(new com.netease.nimlib.ipc.a.d(new com.netease.nimlib.biz.d.d.p(this.f14627c)));
        return null;
    }
}
