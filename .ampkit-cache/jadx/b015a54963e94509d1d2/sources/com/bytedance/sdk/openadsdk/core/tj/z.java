package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class z {
    private int ae;
    private int cw;
    private boolean j;
    private boolean m;
    private int r;
    private int tl;
    private int up;
    private int xt;

    public z(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reward_draw");
        if (jSONObjectOptJSONObject != null) {
            this.xt = jSONObjectOptJSONObject.optInt("max_draw_play_time", 10);
            this.cw = jSONObjectOptJSONObject.optInt("draw_rewarded_play_time", 10);
            this.r = jSONObjectOptJSONObject.optInt("skip_btn_left_style", 0);
            this.up = jSONObjectOptJSONObject.optInt("skip_btn_right_style", 0);
            this.m = jSONObjectOptJSONObject.optBoolean("auto_slide", false);
            this.ae = jSONObjectOptJSONObject.optInt("show_time_type", 0);
            this.tl = jSONObjectOptJSONObject.optInt("tip_time", 0);
        } else {
            this.xt = 10;
            this.cw = 10;
        }
        if (jSONObject.optJSONObject(com.umeng.analytics.pro.f.K) != null) {
            this.j = !TextUtils.isEmpty(r4.optString("group_id"));
        }
    }

    public static int ae(n nVar) {
        z zVarG = g(nVar);
        if (zVarG == null) {
            return 10;
        }
        return zVarG.ae == 1 ? Math.min((int) Math.max(ln.m(nVar), cw(nVar)), 60) : cw(nVar);
    }

    public static int cw(n nVar) {
        int i;
        z zVarG = g(nVar);
        if (zVarG != null && (i = zVarG.cw) > 0) {
            return i;
        }
        return 10;
    }

    private static z g(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.bl();
    }

    public static boolean m(n nVar) {
        z zVarG = g(nVar);
        if (zVarG == null) {
            return false;
        }
        return zVarG.m;
    }

    public static int r(n nVar) {
        z zVarG = g(nVar);
        if (zVarG == null) {
            return 0;
        }
        return zVarG.r;
    }

    public static int tl(n nVar) {
        z zVarG = g(nVar);
        if (zVarG == null) {
            return 25;
        }
        return zVarG.tl;
    }

    public static int up(n nVar) {
        z zVarG = g(nVar);
        if (zVarG == null) {
            return 0;
        }
        return zVarG.up;
    }

    public static int xt(n nVar) {
        int i;
        z zVarG = g(nVar);
        if (zVarG != null && (i = zVarG.xt) > 0) {
            return i;
        }
        return 10;
    }

    public void j(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("max_draw_play_time", this.xt);
            jSONObject2.put("draw_rewarded_play_time", this.cw);
            jSONObject2.put("skip_btn_left_style", this.r);
            jSONObject2.put("skip_btn_right_style", this.up);
            jSONObject2.put("auto_slide", this.m);
            jSONObject2.put("show_time_type", this.ae);
            jSONObject2.put("tip_time", this.tl);
            jSONObject.put("reward_draw", jSONObject2);
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
    }

    public static boolean j(n nVar) {
        z zVarG = g(nVar);
        if (zVarG == null) {
            return false;
        }
        return zVarG.j;
    }
}
