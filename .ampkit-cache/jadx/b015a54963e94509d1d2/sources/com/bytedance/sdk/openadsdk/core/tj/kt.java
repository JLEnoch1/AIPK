package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class kt {
    private boolean ae;
    private int cw;
    private String g;
    private String j;
    private int m;
    private int oq;
    private int r;
    private String tl;
    private int up;
    private int xt;

    public kt(JSONObject jSONObject) {
        this.xt = 0;
        if (jSONObject == null) {
            return;
        }
        int iOptInt = jSONObject.optInt("reward_browse_type", 0);
        this.xt = iOptInt;
        if (iOptInt < 0 || iOptInt > 3) {
            this.xt = 0;
        }
        if (this.xt == 2) {
            this.xt = 3;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("direct_landing_page_info");
        if (jSONObjectOptJSONObject != null) {
            this.j = jSONObjectOptJSONObject.optString("direct_landing_url");
            this.cw = jSONObjectOptJSONObject.optInt("display_duration", 0);
            this.r = jSONObjectOptJSONObject.optInt("close_time", 0);
            this.up = jSONObjectOptJSONObject.optInt("page_type");
            this.m = jSONObjectOptJSONObject.optInt("show_type");
            this.ae = jSONObjectOptJSONObject.optBoolean("is_landing_with_sound", false);
            JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("reward_browse_banner");
            if (jSONObjectOptJSONObject2 != null) {
                this.tl = jSONObjectOptJSONObject2.optString("ugen_url");
                this.g = jSONObjectOptJSONObject2.optString("ugen_md5");
            }
            this.oq = jSONObjectOptJSONObject.optInt("close_btn_position");
        }
    }

    public static boolean ae(n nVar) {
        kt ktVarAv = av(nVar);
        if (ktVarAv == null) {
            return false;
        }
        return ktVarAv.ae;
    }

    private static kt av(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.sm();
    }

    public static int az(n nVar) {
        kt ktVarAv = av(nVar);
        if (ktVarAv == null) {
            return 0;
        }
        return ktVarAv.oq;
    }

    public static boolean cw(n nVar) {
        kt ktVarAv = av(nVar);
        return ktVarAv != null && ktVarAv.xt == 1 && ktVarAv.up == 1;
    }

    public static int g(n nVar) {
        int i;
        kt ktVarAv = av(nVar);
        if (ktVarAv != null && (i = ktVarAv.cw) >= 0) {
            return i;
        }
        return 0;
    }

    public static boolean jy(n nVar) {
        kt ktVarAv = av(nVar);
        return ktVarAv != null && ktVarAv.oq == 1;
    }

    public static String m(n nVar) {
        kt ktVarAv = av(nVar);
        return ktVarAv == null ? "" : ktVarAv.j;
    }

    public static int oq(n nVar) {
        int i;
        kt ktVarAv = av(nVar);
        if (ktVarAv != null && (i = ktVarAv.r) >= 0) {
            return i;
        }
        return 0;
    }

    public static boolean qv(n nVar) {
        return av(nVar) != null && tl(nVar) == 3 && j(nVar);
    }

    public static boolean r(n nVar) {
        kt ktVarAv = av(nVar);
        return ktVarAv != null && j(nVar) && ktVarAv.xt == 1 && ktVarAv.up == 2;
    }

    public static int tl(n nVar) {
        kt ktVarAv = av(nVar);
        if (ktVarAv == null) {
            return 0;
        }
        return ktVarAv.xt;
    }

    public static boolean up(n nVar) {
        kt ktVarAv = av(nVar);
        return ktVarAv != null && ktVarAv.m == 3;
    }

    public static com.bytedance.sdk.openadsdk.core.ugeno.m.j vl(n nVar) {
        kt ktVarAv = av(nVar);
        if (ktVarAv == null || TextUtils.isEmpty(ktVarAv.tl)) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.ugeno.m.j jVar = new com.bytedance.sdk.openadsdk.core.ugeno.m.j();
        jVar.cw(ktVarAv.tl);
        jVar.xt(ktVarAv.g);
        jVar.j(ktVarAv.tl);
        return jVar;
    }

    public static boolean ws(n nVar) {
        kt ktVarAv = av(nVar);
        return ktVarAv != null && ktVarAv.oq == 2;
    }

    public static boolean xt(n nVar) {
        if (j(nVar)) {
            return ae(nVar);
        }
        return false;
    }

    public void j(JSONObject jSONObject) {
        try {
            jSONObject.put("reward_browse_type", this.xt);
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("direct_landing_url", this.j);
            jSONObject2.put("display_duration", this.cw);
            jSONObject2.put("close_time", this.r);
            jSONObject2.put("page_type", this.up);
            jSONObject2.put("show_type", this.m);
            jSONObject2.put("close_btn_position", this.oq);
            jSONObject2.put("is_landing_with_sound", this.ae);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("ugen_url", this.tl);
            jSONObject3.put("ugen_md5", this.g);
            jSONObject2.put("reward_browse_banner", jSONObject3);
            jSONObject.put("direct_landing_page_info", jSONObject2);
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
        }
    }

    public static boolean j(n nVar) {
        kt ktVarAv = av(nVar);
        return (ktVarAv == null || tl(nVar) == 0 || TextUtils.isEmpty(ktVarAv.j)) ? false : true;
    }
}
