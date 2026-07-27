package com.netease.nimlib.n.c;

import android.content.Context;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c extends d {
    public c(com.netease.nimlib.n.b.c cVar, String str, String str2, String str3) {
        a(Integer.valueOf(cVar.a()));
        b(str);
        b((Integer) 0);
        d(a(str2, str));
        c(str3);
    }

    private String a(String str, String str2) {
        Context contextB = com.netease.nimlib.c.b();
        JSONObject jSONObjectE = com.netease.nimlib.biz.a.d() ? d.e(contextB == null ? "" : com.netease.nimlib.database.a.a.a(contextB, str2)) : null;
        JSONObject jSONObject = new JSONObject();
        if (str != null) {
            try {
                jSONObject.put("description", str);
            } catch (Throwable th) {
                com.netease.nimlib.log.c.b.a.d("DatabaseExceptionEventExtension", "generateContext failed when putting description, e=" + th.getMessage(), th);
            }
        }
        if (jSONObjectE != null) {
            jSONObject.put("disk_info", jSONObjectE);
        }
        return jSONObject.toString();
    }
}
