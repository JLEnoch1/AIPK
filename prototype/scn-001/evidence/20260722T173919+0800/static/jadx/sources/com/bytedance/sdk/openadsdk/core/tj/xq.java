package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import java.util.Calendar;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xq {
    private int ae;
    private int cw;
    private boolean j;
    private boolean m;
    private String r;
    private String up;
    private int xt;

    public xq(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("splash_card")) == null) {
            return;
        }
        this.m = true;
        this.j = jSONObjectOptJSONObject.optBoolean("click_on_close", false);
        this.xt = jSONObjectOptJSONObject.optInt("card_stay_count_down", 5);
        this.cw = jSONObjectOptJSONObject.optInt("card_click_area", 2);
        this.up = jSONObjectOptJSONObject.optString("card_text", "详情页或第三方应用");
        int iOptInt = jSONObjectOptJSONObject.optInt("splash_card_style_id", 0);
        this.ae = iOptInt;
        if (iOptInt == 1) {
            this.r = jSONObjectOptJSONObject.optString("card_top_text", "摇一摇或点击了解更多");
        } else {
            this.r = jSONObjectOptJSONObject.optString("card_top_text", "点击跳转");
        }
    }

    public static boolean ae(n nVar) {
        xq xqVarOq = oq(nVar);
        return xqVarOq == null || xqVarOq.cw == 1;
    }

    public static String cw(n nVar) {
        xq xqVarOq = oq(nVar);
        return (xqVarOq == null || TextUtils.isEmpty(xqVarOq.up)) ? "详情页或第三方应用" : xqVarOq.up;
    }

    public static boolean g(n nVar) {
        if (nVar == null || nVar.ig() == null || !nVar.ig().up() || nVar.fp() == null || nVar.fp().isEmpty() || !nVar.fp().get(0).up() || TextUtils.isEmpty(nVar.hw())) {
            return false;
        }
        if (TextUtils.isEmpty(nVar.rs())) {
            return (nVar.by() == null || TextUtils.isEmpty(nVar.by().cw())) ? false : true;
        }
        return true;
    }

    public static int m(n nVar) {
        int i;
        xq xqVarOq = oq(nVar);
        if (xqVarOq != null && (i = xqVarOq.xt) > 0 && i <= 5) {
            return i;
        }
        return 5;
    }

    private static xq oq(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.xq();
    }

    public static String r(n nVar) {
        xq xqVarOq = oq(nVar);
        return xqVarOq == null ? "点击跳转" : up(nVar) == 1 ? TextUtils.isEmpty(xqVarOq.r) ? "摇一摇或点击了解更多" : xqVarOq.r : TextUtils.isEmpty(xqVarOq.r) ? "点击跳转" : xqVarOq.r;
    }

    public static boolean tl(n nVar) {
        xq xqVarOq = oq(nVar);
        if (xqVarOq == null) {
            return true;
        }
        return xqVarOq.j;
    }

    public static int up(n nVar) {
        xq xqVarOq = oq(nVar);
        if (xqVarOq == null) {
            return 0;
        }
        return xqVarOq.ae;
    }

    public static void xt(n nVar) {
        xq xqVarOq = oq(nVar);
        if (xqVarOq == null || nVar.vu() || nVar.zw() == 2 || !xqVarOq.m || xt() >= com.bytedance.sdk.openadsdk.core.v.xt().m124if()) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.cw(nVar, "splash_ad", "if_splash_card");
        if (g(nVar)) {
            return;
        }
        com.bytedance.sdk.openadsdk.core.jy.cw.cw(nVar, "splash_ad", "card_show_fail");
    }

    public void j(JSONObject jSONObject) {
        try {
            if (this.m) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("click_on_close", this.j);
                jSONObject2.put("card_stay_count_down", this.xt);
                jSONObject2.put("card_click_area", this.cw);
                jSONObject2.put("card_text", this.up);
                jSONObject2.put("card_top_text", this.r);
                jSONObject2.put("splash_card_style_id", this.ae);
                jSONObject.put("splash_card", jSONObject2);
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public static int xt() {
        int i = Calendar.getInstance().get(7);
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.rn.h.j(null);
        int iXt = xtVarJ.xt("splash_card_show_day", -1);
        int iXt2 = xtVarJ.xt("splash_card_show_count", 0);
        if (iXt == i) {
            return iXt2;
        }
        return 0;
    }

    public static boolean j(n nVar) {
        xq xqVarOq = oq(nVar);
        if (xqVarOq != null && !nVar.vu() && nVar.zw() != 2 && xqVarOq.m && xt() < com.bytedance.sdk.openadsdk.core.v.xt().m124if() && g(nVar)) {
            return xqVarOq.m;
        }
        return false;
    }

    public static void j() {
        int i = Calendar.getInstance().get(7);
        com.bytedance.sdk.component.r.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.rn.h.j(null);
        int iXt = xtVarJ.xt("splash_card_show_day", -1) == i ? xtVarJ.xt("splash_card_show_count", 0) : 0;
        xtVarJ.j("splash_card_show_day", i);
        xtVarJ.j("splash_card_show_count", iXt + 1);
    }
}
