package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class hl {
    private String cw;
    private int j;
    private boolean m;
    private int r;
    private int up;
    private int xt;

    public hl(JSONObject jSONObject) {
        this.m = false;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("reward_live");
        if (jSONObjectOptJSONObject != null) {
            this.m = true;
            xt(jSONObjectOptJSONObject.optInt("reward_live_type", 1));
            cw(jSONObjectOptJSONObject.optInt("reward_live_style", 1));
            j(jSONObjectOptJSONObject.optString("reward_live_text"));
            j(jSONObjectOptJSONObject.optInt("reward_start_time", 5));
            r(jSONObjectOptJSONObject.optInt("reward_close_time", 10));
        }
    }

    public static int ae(n nVar) {
        hl hlVarG = g(nVar);
        if (hlVarG == null) {
            return 5;
        }
        return Math.max(hlVarG.r, 0);
    }

    public static boolean cw(n nVar) {
        hl hlVarG = g(nVar);
        return hlVarG == null || !hlVarG.m || hlVarG.j == 1;
    }

    private static hl g(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.zd();
    }

    public static String m(n nVar) {
        hl hlVarG = g(nVar);
        return hlVarG == null ? "去抖音观看直播\n可提前5s获得奖励哦" : hlVarG.cw;
    }

    public static boolean r(n nVar) {
        int i;
        hl hlVarG = g(nVar);
        return hlVarG != null && hlVarG.m && com.bytedance.sdk.openadsdk.core.live.xt.j().j(nVar) && ((i = hlVarG.j) == 3 || i == 4);
    }

    public static int tl(n nVar) {
        hl hlVarG = g(nVar);
        if (hlVarG == null) {
            return 10;
        }
        return Math.max(hlVarG.up, 3);
    }

    public static int up(n nVar) {
        hl hlVarG = g(nVar);
        if (hlVarG == null) {
            return 1;
        }
        return hlVarG.xt;
    }

    public static int xt(n nVar) {
        hl hlVarG = g(nVar);
        if (hlVarG == null) {
            return 1;
        }
        return hlVarG.j;
    }

    public void j(JSONObject jSONObject) {
        if (this.m) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("reward_live_type", this.j);
                jSONObject2.put("reward_live_style", this.xt);
                jSONObject2.put("reward_live_text", this.cw);
                jSONObject2.put("reward_start_time", this.r);
                jSONObject2.put("reward_close_time", this.up);
                jSONObject.put("reward_live", jSONObject2);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.vl.j(e);
            }
        }
    }

    private void xt(int i) {
        if (i != 2 && i != 3 && i != 4 && i != 1) {
            i = 1;
        }
        this.j = i;
    }

    private void cw(int i) {
        if (i != 1 && i != 2 && i != 3) {
            i = 1;
        }
        this.xt = i;
    }

    private void r(int i) {
        if (i <= 3) {
            i = 3;
        }
        this.up = i;
    }

    public static boolean j(n nVar) {
        hl hlVarG = g(nVar);
        if (hlVarG == null) {
            return false;
        }
        return hlVarG.m;
    }

    private void j(String str) {
        if (TextUtils.isEmpty(str)) {
            str = this.xt == 3 ? "5s后将为你自动打开抖音\n在抖音观看直播\n可提前5s获得奖励哦" : "去抖音观看直播\n可提前5s获得奖励哦";
        }
        this.cw = str;
    }

    public void j(int i) {
        this.r = i;
    }
}
