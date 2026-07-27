package com.netease.nimlib.qchat.d.c;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"74"})
public class cq extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f16432c;
    private List<String> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatRemoveMembersFromServerRoleResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ QChatRemoveMembersFromServerRoleResponse end ****************");
        }
        String strC = cVarA.c(1);
        String strC2 = cVarA.c(2);
        this.f16432c = new ArrayList();
        if (!TextUtils.isEmpty(strC)) {
            JSONArray jSONArray = new JSONArray(strC);
            for (int i = 0; i < jSONArray.length(); i++) {
                this.f16432c.add(jSONArray.getString(i));
            }
        }
        this.d = new ArrayList();
        if (TextUtils.isEmpty(strC2)) {
            return null;
        }
        JSONArray jSONArray2 = new JSONArray(strC2);
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            this.d.add(jSONArray2.getString(i2));
        }
        return null;
    }

    public List<String> b() {
        return this.d;
    }

    public List<String> a() {
        return this.f16432c;
    }
}
