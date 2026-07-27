package com.bytedance.sdk.openadsdk.core.tj;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    private JSONArray ae;
    private boolean cw;
    private xt g;
    private String j;
    private String m;
    private j oq;
    private String r;
    private int tl;
    private String up;
    private boolean xt;

    public static c j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        c cVar = new c();
        cVar.j = jSONObject.optString("promotion_id");
        cVar.xt = jSONObject.optBoolean("is_silent_auth", false);
        cVar.cw = jSONObject.optBoolean("enable_playable_auth", false);
        cVar.r = jSONObject.optString("aweme_agreements");
        cVar.up = jSONObject.optString("aweme_privacy");
        cVar.m = jSONObject.optString("live_csj_libra_param");
        cVar.ae = jSONObject.optJSONArray("tasks");
        cVar.tl = jSONObject.optInt("live_playable");
        cVar.oq = j.j(jSONObject.optJSONObject("product"));
        cVar.g = xt.j(jSONObject.optJSONObject("coupon"));
        return cVar;
    }

    public String ae() {
        return this.m;
    }

    public boolean cw() {
        return this.xt;
    }

    public boolean g() {
        return this.tl == 2 && this.cw;
    }

    public String m() {
        return this.up;
    }

    public xt oq() {
        return this.g;
    }

    public j qv() {
        return this.oq;
    }

    public boolean r() {
        return this.cw;
    }

    public JSONArray tl() {
        return this.ae;
    }

    public String up() {
        return this.r;
    }

    public String xt() {
        return this.j;
    }

    public static class xt {
        int j;
        int xt;

        public static xt j(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            xt xtVar = new xt();
            xtVar.j = jSONObject.optInt("amount");
            xtVar.xt = jSONObject.optInt("threshold");
            return xtVar;
        }

        public JSONObject cw() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("amount", this.j);
                jSONObject.put("threshold", this.xt);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public int xt() {
            return this.xt;
        }

        public int j() {
            return this.j;
        }
    }

    public static class j {
        double cw;
        String j;
        double r;
        String xt;

        public static j j(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            j jVar = new j();
            jVar.j = jSONObject.optString("title");
            jVar.xt = jSONObject.optString("image");
            jVar.r = jSONObject.optDouble("price");
            jVar.cw = jSONObject.optDouble("origin_price");
            return jVar;
        }

        public double cw() {
            return this.cw;
        }

        public double r() {
            return this.r;
        }

        public JSONObject up() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("title", this.j);
                jSONObject.put("image", this.xt);
                jSONObject.put("price", this.r);
                jSONObject.put("origin_price", this.cw);
            } catch (JSONException unused) {
            }
            return jSONObject;
        }

        public String xt() {
            return this.xt;
        }

        public String j() {
            return this.j;
        }
    }

    public JSONObject j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("promotion_id", this.j);
            jSONObject.put("is_silent_auth", this.xt);
            jSONObject.put("enable_playable_auth", this.cw);
            jSONObject.put("aweme_agreements", this.r);
            jSONObject.put("aweme_privacy", this.up);
            jSONObject.put("live_csj_libra_param", this.m);
            jSONObject.put("tasks", this.ae);
            jSONObject.put("live_playable", this.tl);
            j jVar = this.oq;
            if (jVar != null) {
                jSONObject.put("product", jVar.up());
            }
            xt xtVar = this.g;
            if (xtVar != null) {
                jSONObject.put("coupon", xtVar.cw());
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        return jSONObject;
    }
}
