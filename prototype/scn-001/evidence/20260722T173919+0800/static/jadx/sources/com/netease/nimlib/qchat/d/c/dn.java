package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"89"})
public class dn extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QChatChannelCategoryMemberRole f16448c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatUpdateChannelCategoryMemberRoleResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ QChatUpdateChannelCategoryMemberRoleResponse end ****************");
        }
        this.f16448c = com.netease.nimlib.qchat.model.e.a(cVarA);
        return null;
    }

    public QChatChannelCategoryMemberRole a() {
        return this.f16448c;
    }
}
