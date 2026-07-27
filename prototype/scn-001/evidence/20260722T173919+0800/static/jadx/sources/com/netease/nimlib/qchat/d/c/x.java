package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatBannedServerMember;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"105"})
public class x extends y {
    private List<QChatBannedServerMember> e;

    @Override // com.netease.nimlib.qchat.d.c.y, com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        super.a(fVar);
        int iG = fVar.g();
        this.e = new ArrayList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            this.e.add(com.netease.nimlib.qchat.model.c.a(cVarA));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetBannedServerMembersByPageResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "bannedServerMemberList", arrayList);
        com.netease.nimlib.log.b.J("************ QChatGetBannedServerMembersByPageResponse end ****************");
        return null;
    }

    public List<QChatBannedServerMember> a() {
        return this.e;
    }
}
