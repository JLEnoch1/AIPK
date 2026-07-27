package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatServerMember;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"116"})
public class ag extends y {
    private List<QChatServerMember> e;

    @Override // com.netease.nimlib.qchat.d.c.y, com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        super.a(fVar);
        int iG = fVar.g();
        this.e = new ArrayList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            this.e.add(com.netease.nimlib.qchat.model.y.b(cVarA));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetChannelCategoryBlackWhiteMembersByPageResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "memberList", arrayList);
        com.netease.nimlib.log.b.J("************ QChatGetChannelCategoryBlackWhiteMembersByPageResponse end ****************");
        return null;
    }

    public List<QChatServerMember> a() {
        return this.e;
    }
}
