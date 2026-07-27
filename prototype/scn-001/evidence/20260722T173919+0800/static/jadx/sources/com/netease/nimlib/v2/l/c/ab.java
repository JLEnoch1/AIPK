package com.netease.nimlib.v2.l.c;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {28}, b = {"20"})
public class ab extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f17411c;
    private long d;
    private int e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.d = cVarA.e(1);
        this.e = cVarA.d(2);
        int iG = fVar.g();
        this.f17411c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f17411c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ V2SyncConversationNotify begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "nextCursor = " + this.d);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "syncType = " + this.e);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "conversationList", this.f17411c);
        com.netease.nimlib.log.b.J("************ V2SyncConversationNotify end ****************");
        return null;
    }

    public long b() {
        return this.d;
    }

    public boolean c() {
        return this.e == 0;
    }

    public List<V2NIMConversation> a() {
        return com.netease.nimlib.v2.conversation.b.c.c(this.f17411c);
    }
}
