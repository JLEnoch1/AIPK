package com.netease.nimlib.v2.l.c;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {28}, b = {"8"})
public class r extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f17428c;
    private boolean d;
    private String e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f17428c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f17428c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.d = cVarA.d(1) == 1;
        this.e = cVarA.c(2);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ V2GetConversationListResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "conversationList", this.f17428c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "pageQueryProperty", cVarA);
        com.netease.nimlib.log.b.J("************ V2GetConversationListResponse end ****************");
        return null;
    }
}
