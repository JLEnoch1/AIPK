package com.netease.nimlib.qchat.d.c;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"39"})
public class h extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.qchat.model.a f16464c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA;
        if (fVar.a() > 0) {
            cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            this.f16464c = com.netease.nimlib.qchat.model.a.a(cVarA);
        } else {
            cVarA = null;
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatApplyServerJoinResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "applyServerMemberInfo", cVarA);
            com.netease.nimlib.log.b.J("************ QChatApplyServerJoinResponse end ****************");
        }
        return null;
    }

    public com.netease.nimlib.qchat.model.a a() {
        return this.f16464c;
    }
}
