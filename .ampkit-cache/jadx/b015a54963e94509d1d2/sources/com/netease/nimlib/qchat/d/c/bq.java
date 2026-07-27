package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.qchat.model.QChatMessageImpl;
import com.netease.nimlib.sdk.qchat.model.QChatMessage;
import com.netease.nimlib.sdk.qchat.model.QChatMessageThreadInfo;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"101"})
public class bq extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private QChatMessage f16417c;
    private QChatMessageThreadInfo d;
    private List<QChatMessage> e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f16417c = QChatMessageImpl.fromProperty(cVarA);
        com.netease.nimlib.push.packet.b.c cVarA2 = com.netease.nimlib.push.packet.c.d.a(fVar);
        int iD = cVarA2.d(1);
        long jE = cVarA2.e(2);
        int iG = fVar.g();
        this.e = new ArrayList(iG);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA3 = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA3);
            this.e.add(QChatMessageImpl.fromProperty(cVarA3));
        }
        this.d = new com.netease.nimlib.qchat.model.s(iD, jE, this.f16417c.getMsgIdServer(), this.f16417c.getTime());
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetThreadMessagesResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "thread", cVarA);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "QChatThreadTalkMetaTag", cVarA2);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "messages", arrayList);
        com.netease.nimlib.log.b.J("************ QChatGetThreadMessagesResponse end ****************");
        return null;
    }

    public QChatMessageThreadInfo b() {
        return this.d;
    }

    public List<QChatMessage> c() {
        return this.e;
    }

    public QChatMessage a() {
        return this.f16417c;
    }
}
