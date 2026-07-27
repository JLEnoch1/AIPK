package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"127"})
public class bb extends z {
    private List<QChatMessage> f;

    @Override // com.netease.nimlib.qchat.d.c.z, com.netease.nimlib.qchat.d.c.y, com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        super.a(fVar);
        int iG = fVar.g();
        ArrayList arrayList = new ArrayList();
        this.f = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            this.f.add(QChatMessageImpl.fromProperty(cVarA));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetMentionedMessagesResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "msgList", arrayList);
        com.netease.nimlib.log.b.J("************ QChatGetMentionedMessagesResponse end ****************");
        return null;
    }

    public List<QChatMessage> d() {
        return this.f;
    }
}
