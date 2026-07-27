package com.netease.nimlib.v2.l.c;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversationGroup;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {28}, b = {AgooConstants.ACK_FLAG_NULL})
public class n extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<V2NIMConversationGroup> f17424c;
    private com.netease.nimlib.push.packet.b.c d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f17424c = new ArrayList(iG);
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            this.f17424c.add(com.netease.nimlib.v2.conversation.b.a.a(cVarA));
        }
        this.d = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ V2GetConversationGroupListByIdsResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "conversationList", arrayList);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failInfoProperty", this.d);
        com.netease.nimlib.log.b.J("************ V2GetConversationGroupListByIdsResponse end ****************");
        return null;
    }

    public List<V2NIMConversationGroup> a() {
        return this.f17424c;
    }
}
