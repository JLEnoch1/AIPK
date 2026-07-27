package com.netease.nimlib.biz.e.l;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {"33"})
public class d extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.e f14698c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.e eVar = new com.netease.nimlib.push.packet.b.e(true);
        this.f14698c = eVar;
        fVar.a(eVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ GetMemberInvitorResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "strStrMap = " + this.f14698c);
        com.netease.nimlib.log.b.J("************ GetMemberInvitorResponse end ****************");
        return null;
    }

    public com.netease.nimlib.push.packet.b.e a() {
        return this.f14698c;
    }
}
