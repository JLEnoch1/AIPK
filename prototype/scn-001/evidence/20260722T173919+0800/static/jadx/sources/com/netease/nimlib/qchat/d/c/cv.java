package com.netease.nimlib.qchat.d.c;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"91"})
public class cv extends z {
    private List<com.netease.nimlib.push.packet.b.c> f;

    @Override // com.netease.nimlib.qchat.d.c.z, com.netease.nimlib.qchat.d.c.y, com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        super.a(fVar);
        int iG = fVar.g();
        this.f = new ArrayList();
        for (int i = 0; i < iG; i++) {
            this.f.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatSearchServerResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "serverList", this.f);
        com.netease.nimlib.log.b.J("************ QChatSearchServerResponse end ****************");
        return null;
    }

    public List<com.netease.nimlib.push.packet.b.c> d() {
        return this.f;
    }
}
