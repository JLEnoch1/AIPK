package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatChannelCategoryMemberRole;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"90"})
public class ai extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<QChatChannelCategoryMemberRole> f16389c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f16389c = new ArrayList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            this.f16389c.add(com.netease.nimlib.qchat.model.e.a(cVarA));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetChannelCategoryMemberRolesResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "roleList", arrayList);
        com.netease.nimlib.log.b.J("************ QChatGetChannelCategoryMemberRolesResponse end ****************");
        return null;
    }

    public List<QChatChannelCategoryMemberRole> a() {
        return this.f16389c;
    }
}
