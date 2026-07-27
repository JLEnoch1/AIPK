package com.bytedance.sdk.openadsdk.core.tj;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ed {
    private String ae;
    private int cw;
    private int g;
    private int j;
    private boolean jy;
    private String m;
    private int oq;
    private int qv;
    private int r;
    private String tl;
    private String up;
    private int vl;
    private String xt;

    public ed(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        if (jSONObject == null || (jSONObjectOptJSONObject = jSONObject.optJSONObject("live_ad")) == null) {
            return;
        }
        this.jy = true;
        j(jSONObjectOptJSONObject.optInt("live_show_time", 60));
        this.xt = jSONObjectOptJSONObject.optString("live_author_nickname");
        this.cw = jSONObjectOptJSONObject.optInt("live_author_follower_count", -1);
        this.r = jSONObjectOptJSONObject.optInt("live_watch_count", -1);
        this.up = jSONObjectOptJSONObject.optString("live_description");
        this.m = jSONObjectOptJSONObject.optString("live_feed_url");
        this.ae = jSONObjectOptJSONObject.optString("live_cover_image_url");
        this.tl = jSONObjectOptJSONObject.optString("live_avatar_url");
        this.g = jSONObjectOptJSONObject.optInt("live_avatar_width");
        this.oq = jSONObjectOptJSONObject.optInt("live_avatar_height");
        this.qv = jSONObjectOptJSONObject.optInt("live_cover_width");
        this.vl = jSONObjectOptJSONObject.optInt("live_cover_height");
    }

    public static String ae(n nVar) {
        ed edVarWs = ws(nVar);
        return edVarWs == null ? "" : edVarWs.m;
    }

    public static String cw(n nVar) {
        ed edVarWs = ws(nVar);
        return edVarWs == null ? "" : edVarWs.xt;
    }

    public static String g(n nVar) {
        ed edVarWs = ws(nVar);
        return edVarWs == null ? "" : edVarWs.tl;
    }

    public static int jy(n nVar) {
        ed edVarWs = ws(nVar);
        if (edVarWs == null) {
            return 0;
        }
        return edVarWs.vl;
    }

    public static String m(n nVar) {
        ed edVarWs = ws(nVar);
        return edVarWs == null ? "" : edVarWs.up;
    }

    public static int oq(n nVar) {
        ed edVarWs = ws(nVar);
        if (edVarWs == null) {
            return 0;
        }
        return edVarWs.g;
    }

    public static int qv(n nVar) {
        ed edVarWs = ws(nVar);
        if (edVarWs == null) {
            return 0;
        }
        return edVarWs.oq;
    }

    public static int r(n nVar) {
        ed edVarWs = ws(nVar);
        if (edVarWs == null) {
            return 0;
        }
        return edVarWs.cw;
    }

    public static String tl(n nVar) {
        ed edVarWs = ws(nVar);
        return edVarWs == null ? "" : edVarWs.ae;
    }

    public static int up(n nVar) {
        ed edVarWs = ws(nVar);
        if (edVarWs == null) {
            return 0;
        }
        return edVarWs.r;
    }

    public static int vl(n nVar) {
        ed edVarWs = ws(nVar);
        if (edVarWs == null) {
            return 0;
        }
        return edVarWs.qv;
    }

    private static ed ws(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.xg();
    }

    public static int xt(n nVar) {
        ed edVarWs = ws(nVar);
        if (edVarWs == null) {
            return 0;
        }
        return edVarWs.j;
    }

    public boolean j() {
        return this.jy;
    }

    public void j(JSONObject jSONObject) {
        if (this.jy) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("live_show_time", this.j);
                jSONObject2.put("live_author_nickname", this.xt);
                jSONObject2.put("live_author_follower_count", this.cw);
                jSONObject2.put("live_watch_count", this.r);
                jSONObject2.put("live_description", this.up);
                jSONObject2.put("live_feed_url", this.m);
                jSONObject2.put("live_cover_image_url", this.ae);
                jSONObject2.put("live_avatar_url", this.tl);
                jSONObject2.put("live_cover_width", this.qv);
                jSONObject2.put("live_cover_height", this.vl);
                jSONObject2.put("live_avatar_width", this.g);
                jSONObject2.put("live_avatar_height", this.oq);
                jSONObject.put("live_ad", jSONObject2);
            } catch (Exception unused) {
            }
        }
    }

    public static boolean j(n nVar) {
        ed edVarWs = ws(nVar);
        if (edVarWs == null) {
            return false;
        }
        return edVarWs.jy;
    }

    public void j(int i) {
        if (i <= 0 || i > 300) {
            i = 60;
        }
        this.j = i;
    }
}
