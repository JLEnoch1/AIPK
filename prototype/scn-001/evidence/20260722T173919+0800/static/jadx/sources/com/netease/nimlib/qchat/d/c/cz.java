package com.netease.nimlib.qchat.d.c;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {25}, b = {"5"})
public class cz extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<Long> f16438c;
    private List<Long> d;
    private long e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatServerMarkReadResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ QChatServerMarkReadResponse end ****************");
        }
        this.f16438c = new ArrayList();
        try {
            JSONArray jSONArray = new JSONArray(cVarA.c(1));
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f16438c.add(Long.valueOf(jSONArray.optLong(i)));
            }
        } catch (Exception e) {
            com.netease.nimlib.log.b.c("QChatServerMarkReadResponse get successServerIds error " + e, e);
        }
        this.d = new ArrayList();
        try {
            JSONArray jSONArray2 = new JSONArray(cVarA.c(2));
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                this.d.add(Long.valueOf(jSONArray2.optLong(i2)));
            }
        } catch (Exception e2) {
            com.netease.nimlib.log.b.c("QChatServerMarkReadResponse get failedServerIds error " + e2, e2);
        }
        this.e = cVarA.e(3);
        return null;
    }

    public List<Long> b() {
        return this.d;
    }

    public long c() {
        return this.e;
    }

    public List<Long> a() {
        return this.f16438c;
    }
}
