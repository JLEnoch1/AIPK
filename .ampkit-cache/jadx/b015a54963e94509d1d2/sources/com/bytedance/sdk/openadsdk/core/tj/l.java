package com.bytedance.sdk.openadsdk.core.tj;

import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class l {
    private int cw;
    private int j;
    private boolean r;
    private long xt;

    public static l j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        l lVar = new l();
        lVar.j = jSONObject.optInt("refresh_control", 0);
        lVar.xt = jSONObject.optLong("refresh_imp_max_time", 0L);
        lVar.cw = jSONObject.optInt("refresh_num", 0);
        lVar.r = jSONObject.optBoolean("is_force_show_skip", false);
        return lVar;
    }

    public int cw() {
        return this.cw;
    }

    public boolean r() {
        return this.r;
    }

    public void xt(JSONObject jSONObject) {
        try {
            jSONObject.put("refresh_control", this.j);
            jSONObject.put("refresh_imp_max_time", this.xt);
            jSONObject.put("refresh_num", this.cw);
            jSONObject.put("is_force_show_skip", this.r);
        } catch (JSONException unused) {
        }
    }

    public long xt() {
        return this.xt;
    }

    public static boolean j(n nVar) {
        l lVarNg;
        return (nVar == null || (lVarNg = nVar.ng()) == null || lVarNg.j() != 1) ? false : true;
    }

    public static boolean xt(n nVar) {
        return com.bytedance.sdk.openadsdk.core.v.xt().av(String.valueOf(com.bytedance.sdk.openadsdk.core.rn.uf.g(nVar))) && j(nVar) && !com.bytedance.sdk.openadsdk.core.ws.r.j(String.valueOf(com.bytedance.sdk.openadsdk.core.rn.uf.g(nVar)));
    }

    public int j() {
        return this.j;
    }

    public void j(boolean z) {
        this.r = z;
    }

    public static boolean j(List<n> list) {
        Iterator<n> it = list.iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            if (it.next().uo() == 100.0f) {
                z = true;
            } else {
                z2 = true;
            }
        }
        return (z && z2) ? false : true;
    }
}
