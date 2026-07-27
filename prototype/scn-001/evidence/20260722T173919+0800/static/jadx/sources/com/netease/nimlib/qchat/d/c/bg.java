package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.o.f;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.qchat.model.r;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"103"})
public class bg extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.qchat.model.r> f16409c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        ArrayList arrayList = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            arrayList.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        this.f16409c = com.netease.nimlib.o.f.b(arrayList, true, new f.b() { // from class: wu4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return r.a((c) obj);
            }
        });
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatGetQuoteMessagesResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "messageQuickCommentDetails", arrayList);
            com.netease.nimlib.log.b.J("************ QChatGetQuoteMessagesResponse end ****************");
        }
        com.netease.nimlib.qchat.cache.c.a().b(arrayList);
        return null;
    }

    public List<com.netease.nimlib.qchat.model.r> a() {
        return this.f16409c;
    }
}
