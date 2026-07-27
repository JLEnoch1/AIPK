package com.netease.nimlib.qchat.d.c;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"79"})
public class ar extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f16395c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f16395c = new ArrayList();
        for (int i = 0; i < iG; i++) {
            this.f16395c.add(com.netease.nimlib.qchat.model.o.a(com.netease.nimlib.push.packet.c.d.a(fVar)).getAccid());
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetExistingAccidsOfMemberRolesResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "accidList", this.f16395c);
        com.netease.nimlib.log.b.J("************ QChatGetExistingAccidsOfMemberRolesResponse end ****************");
        return null;
    }

    public List<String> a() {
        return this.f16395c;
    }
}
