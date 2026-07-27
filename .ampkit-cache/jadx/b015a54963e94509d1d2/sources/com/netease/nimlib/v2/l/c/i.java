package com.netease.nimlib.v2.l.c;

import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {28}, b = {"9"})
public class i extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f17419c;
    private com.netease.nimlib.v2.conversation.b.b d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        int iG = fVar.g();
        this.f17419c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f17419c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.b.c cVarA2 = com.netease.nimlib.push.packet.c.d.a(fVar);
        ArrayList arrayList = new ArrayList();
        if (cVarA2.g(1)) {
            try {
                JSONObject jSONObject = new JSONObject(cVarA2.c(1));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    arrayList.add(new com.netease.nimlib.v2.conversation.b.d(next, jSONObject.getInt(next)));
                }
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.d("V2CreateConversationGroupResponse", "unpackBody: ", e);
            }
        }
        this.d = new com.netease.nimlib.v2.conversation.b.b(com.netease.nimlib.v2.conversation.b.a.a(cVarA), arrayList);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ V2CreateConversationGroupResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "groupProperty", cVarA);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "conversationList", this.f17419c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failInfoProperty", cVarA2);
        com.netease.nimlib.log.b.J("************ V2CreateConversationGroupResponse end ****************");
        return null;
    }

    public com.netease.nimlib.v2.conversation.b.b b() {
        return this.d;
    }

    public List<V2NIMConversation> a() {
        return com.netease.nimlib.v2.conversation.b.c.c(this.f17419c);
    }
}
