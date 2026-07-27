package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import defpackage.mr4;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"121"})
public class ay extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<Long, QChatMessage> f16402c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        ArrayList arrayList = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            arrayList.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        ArrayList<QChatMessage> arrayListC = com.netease.nimlib.o.f.c(arrayList, new mr4());
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatGetLastMessageOfChannelsResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "messageList", arrayList);
            com.netease.nimlib.log.b.J("************ QChatGetLastMessageOfChannelsResponse end ****************");
        }
        this.f16402c = new HashMap();
        for (QChatMessage qChatMessage : arrayListC) {
            this.f16402c.put(Long.valueOf(qChatMessage.getQChatChannelId()), qChatMessage);
        }
        return null;
    }

    public Map<Long, QChatMessage> a() {
        return this.f16402c;
    }
}
