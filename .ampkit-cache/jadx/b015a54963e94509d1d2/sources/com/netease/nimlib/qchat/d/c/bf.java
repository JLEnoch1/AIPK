package com.netease.nimlib.qchat.d.c;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {25}, b = {"8"})
public class bf extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.qchat.model.aa> f16408c;
    private List<Long> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f16408c = new ArrayList();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            this.f16408c.add(com.netease.nimlib.qchat.model.aa.a(cVarA));
        }
        this.d = new ArrayList();
        String strE = fVar.e();
        JSONArray jSONArray = new JSONArray(strE);
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            try {
                this.d.add(Long.valueOf(jSONArray.getLong(i2)));
            } catch (Exception e) {
                e.printStackTrace();
                com.netease.nimlib.log.c.b.a.d("QChatGetMyServerIdentifyResponse", String.format("%s %s %s", Integer.valueOf(i2), this.d, jSONArray.opt(i2)), e);
            }
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetMyServerIdentifyResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "unreadInfoList", arrayList);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failedList" + strE);
        com.netease.nimlib.log.b.J("************ QChatGetMyServerIdentifyResponse end ****************");
        return null;
    }

    public List<Long> b() {
        return this.d;
    }

    public List<com.netease.nimlib.qchat.model.aa> a() {
        return this.f16408c;
    }
}
