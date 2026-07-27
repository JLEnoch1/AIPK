package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatServerRole;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"77"})
public class av extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<String, List<QChatServerRole>> f16399c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f16399c = new HashMap();
        String strE = fVar.e();
        JSONObject jSONObject = new JSONObject(strE);
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            JSONArray jSONArray = jSONObject.getJSONArray(next);
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i = 0; i < jSONArray.length(); i++) {
                com.netease.nimlib.qchat.model.z zVarA = com.netease.nimlib.qchat.model.z.a(jSONArray.getJSONObject(i));
                if (zVarA != null) {
                    arrayList.add(zVarA);
                }
            }
            this.f16399c.put(next, arrayList);
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetServerRolesByAccidResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), strE);
        com.netease.nimlib.log.b.J("************ QChatGetServerRolesByAccidResponse end ****************");
        return null;
    }

    public Map<String, List<QChatServerRole>> a() {
        return this.f16399c;
    }
}
