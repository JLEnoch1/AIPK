package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatClient;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"2"})
public class bz extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.qchat.model.j f16423c;
    private List<QChatClient> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG;
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.qchat.model.j jVarA = com.netease.nimlib.qchat.model.j.a(cVarA);
        this.f16423c = jVarA;
        jVarA.a(com.netease.nimlib.o.v.b());
        ArrayList arrayList = new ArrayList();
        if (fVar.a() > 0 && (iG = fVar.g()) > 0) {
            this.d = new ArrayList(iG);
            for (int i = 0; i < iG; i++) {
                com.netease.nimlib.push.packet.b.c cVarA2 = com.netease.nimlib.push.packet.c.d.a(fVar);
                arrayList.add(cVarA2);
                this.d.add(com.netease.nimlib.qchat.model.j.a(cVarA2));
            }
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatLoginResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "currentClient = " + cVarA);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "otherClients", arrayList);
        com.netease.nimlib.log.b.J("************ QChatLoginResponse end ****************");
        return null;
    }

    public List<QChatClient> b() {
        return this.d;
    }

    public com.netease.nimlib.qchat.model.j a() {
        return this.f16423c;
    }
}
