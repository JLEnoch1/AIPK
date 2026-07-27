package com.netease.nimlib.v2.l.c;

import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import com.netease.nimlib.sdk.v2.conversation.model.V2NIMConversation;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {28}, b = {AgooConstants.REPORT_MESSAGE_NULL})
public class y extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.v2.conversation.a.c f17433c;
    private com.netease.nimlib.v2.conversation.a.a d = null;
    private List<V2NIMConversationType> e = null;
    private String f = null;
    private long g = 0;
    private List<com.netease.nimlib.push.packet.b.c> h;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f17433c = com.netease.nimlib.v2.conversation.a.c.a(cVarA.d(1));
        this.d = com.netease.nimlib.v2.conversation.a.a.a(cVarA.d(2));
        if (cVarA.g(3)) {
            this.e = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(cVarA.c(3));
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.e.add(V2NIMConversationType.typeOfValue(jSONArray.getInt(i)));
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("V2OnlineSyncConversationNotify", "unpackBody parse JSONArray error", th);
            }
        }
        this.f = cVarA.c(4);
        this.g = cVarA.e(5);
        int iG = fVar.g();
        this.h = new ArrayList(iG);
        for (int i2 = 0; i2 < iG; i2++) {
            this.h.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ V2OnlineSyncConversationNotify begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "onlineSyncNotifyProperty" + cVarA);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "conversationList", this.h);
        com.netease.nimlib.log.b.J("************ V2OnlineSyncConversationNotify end ****************");
        return null;
    }

    public com.netease.nimlib.v2.conversation.a.c b() {
        return this.f17433c;
    }

    public com.netease.nimlib.v2.conversation.a.a c() {
        return this.d;
    }

    public List<V2NIMConversationType> d() {
        return this.e;
    }

    public String e() {
        return this.f;
    }

    public long f() {
        return this.g;
    }

    public List<V2NIMConversation> a() {
        return com.netease.nimlib.v2.conversation.b.c.c(this.h);
    }
}
