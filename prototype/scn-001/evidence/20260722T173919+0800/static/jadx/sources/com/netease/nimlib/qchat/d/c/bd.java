package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import defpackage.mr4;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"16"})
public class bd extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<QChatMessage> f16406c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        ArrayList arrayList = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            arrayList.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        this.f16406c = com.netease.nimlib.o.f.c(arrayList, new mr4());
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatGetMessageHistoryResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "messageList", arrayList);
            com.netease.nimlib.log.b.J("************ QChatGetMessageHistoryResponse end ****************");
        }
        com.netease.nimlib.qchat.cache.c.a().a((List<com.netease.nimlib.push.packet.b.c>) arrayList);
        return null;
    }

    public List<QChatMessage> a() {
        return this.f16406c;
    }
}
