package com.netease.nimlib.v2.l.c;

import com.netease.nimlib.sdk.v2.conversation.result.V2NIMConversationOperationResult;
import com.qq.e.comm.managers.setting.GlobalSetting;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {28}, b = {GlobalSetting.UNIFIED_BANNER_AD})
public class q extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f17427c;
    private List<V2NIMConversationOperationResult> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f17427c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f17427c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.d = new ArrayList();
        if (cVarA.g(1)) {
            try {
                JSONObject jSONObject = new JSONObject(cVarA.c(1));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    this.d.add(new com.netease.nimlib.v2.conversation.b.d(next, jSONObject.getInt(next)));
                }
            } catch (Exception e) {
                com.netease.nimlib.log.c.b.a.d("V2GetConversationListByIdsResponse", "unpackBody: ", e);
            }
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ V2GetConversationListByIdsResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "conversationList", this.f17427c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failInfoProperty", cVarA);
        com.netease.nimlib.log.b.J("************ V2GetConversationListByIdsResponse end ****************");
        return null;
    }

    public List<V2NIMConversationOperationResult> a() {
        return this.d;
    }
}
