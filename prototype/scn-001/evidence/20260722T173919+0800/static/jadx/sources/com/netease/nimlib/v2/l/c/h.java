package com.netease.nimlib.v2.l.c;

import com.netease.nimlib.sdk.v2.conversation.enums.V2NIMConversationType;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.v2.conversation.a.c f17418c;
    private com.netease.nimlib.v2.conversation.a.a d = null;
    private List<V2NIMConversationType> e = null;
    private String f = null;
    private long g = 0;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f17418c = com.netease.nimlib.v2.conversation.a.c.a(cVarA.d(1));
        this.d = com.netease.nimlib.v2.conversation.a.a.a(cVarA.d(2));
        if (cVarA.g(3)) {
            this.e = new ArrayList();
            try {
                JSONArray jSONArray = new JSONArray(cVarA.c(3));
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.e.add(V2NIMConversationType.typeOfValue(jSONArray.getInt(i)));
                }
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d(a(), "unpackBody parse JSONArray error", th);
            }
        }
        this.f = cVarA.c(4);
        this.g = cVarA.e(5);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ " + a() + " begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.J("************ " + a() + " end ****************");
        return null;
    }

    public abstract String a();

    public com.netease.nimlib.v2.conversation.a.a b() {
        return this.d;
    }

    public List<V2NIMConversationType> c() {
        return this.e;
    }

    public long d() {
        return this.g;
    }
}
