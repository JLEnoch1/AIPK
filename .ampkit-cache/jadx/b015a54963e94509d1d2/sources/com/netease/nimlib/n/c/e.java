package com.netease.nimlib.n.c;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class e extends d {
    public e(com.netease.nimlib.n.b.i iVar, String str, String str2) {
        a(Integer.valueOf(iVar.a()));
        b(str);
        b((Integer) 0);
        d(f(str));
        c(str2);
    }

    private String f(String str) {
        JSONObject jSONObject = new JSONObject();
        if (com.netease.nimlib.biz.a.d()) {
            JSONObject jSONObjectE = d.e(str);
            JSONObject jSONObjectJ = d.j();
            try {
                jSONObject.put("disk_info", jSONObjectE);
                jSONObject.put("permission_info", jSONObjectJ);
            } catch (JSONException e) {
                com.netease.nimlib.log.c.b.a.d("FileExceptionEventExtension", "generateContext failed when putting diskInfoObject or permissionInfoObject, e=" + e.getMessage(), e);
            }
        }
        return jSONObject.toString();
    }
}
