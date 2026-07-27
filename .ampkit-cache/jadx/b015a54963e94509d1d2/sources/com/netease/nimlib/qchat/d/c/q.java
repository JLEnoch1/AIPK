package com.netease.nimlib.qchat.d.c;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"61"})
public class q extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.qchat.model.z f16473c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatCreateServerRoleResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ QChatCreateServerRoleResponse end ****************");
        }
        this.f16473c = com.netease.nimlib.qchat.model.z.a(cVarA);
        return null;
    }

    public com.netease.nimlib.qchat.model.z a() {
        return this.f16473c;
    }
}
