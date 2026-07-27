package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatChannelRole;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"68"})
public class al extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<QChatChannelRole> f16391c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f16391c = new ArrayList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            this.f16391c.add(com.netease.nimlib.qchat.model.i.a(cVarA));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetChannelRolesResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "roleList", arrayList);
        com.netease.nimlib.log.b.J("************ QChatGetChannelRolesResponse end ****************");
        return null;
    }

    public List<QChatChannelRole> a() {
        return this.f16391c;
    }
}
