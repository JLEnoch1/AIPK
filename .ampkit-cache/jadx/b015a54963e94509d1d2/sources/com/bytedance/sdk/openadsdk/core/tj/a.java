package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private xt cw;
    private boolean j;
    private int r;
    private j xt;

    public static class j {
        private int ae;
        private String cw;
        private String g;
        private int j;
        private int m;
        private String r;
        private int tl;
        private int up;
        private int xt;

        public j(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.xt = jSONObject.optInt("displayAreaAndroid");
            this.cw = jSONObject.optString("ugen_md5");
            this.r = jSONObject.optString("ugen_url");
            this.up = jSONObject.optInt("need_backup_convert_area", 0);
            this.m = jSONObject.optInt("min_height", 0);
            this.ae = jSONObject.optInt("min_width", 0);
            this.tl = jSONObject.optInt("min_ratio", 0);
            this.g = jSONObject.optString("ugen_id");
            this.j = jSONObject.optInt("render_sequence", 2);
        }

        public boolean ae() {
            return !TextUtils.isEmpty(this.r);
        }

        public int cw() {
            return this.xt;
        }

        public int j() {
            return this.j;
        }

        public boolean m() {
            return this.up == 1;
        }

        public String r() {
            return this.cw;
        }

        public String up() {
            return this.r;
        }

        public String xt() {
            return this.g;
        }

        public boolean j(int i, int i2) {
            int iR = com.bytedance.sdk.openadsdk.core.rn.ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), i);
            int iR2 = com.bytedance.sdk.openadsdk.core.rn.ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), i2);
            int i3 = this.ae;
            if (i3 != 0 && iR < i3) {
                return false;
            }
            int i4 = this.m;
            if (i4 == 0 || iR2 >= i4) {
                return iR == 0 || iR2 == 0 || ((float) iR2) / ((float) iR) >= ((float) this.tl);
            }
            return false;
        }
    }

    public a(JSONObject jSONObject) {
        this.j = false;
        if (jSONObject == null) {
            return;
        }
        this.j = jSONObject.optBoolean("use_interact_webview", false);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("easy_playable_client");
        if (jSONObjectOptJSONObject != null) {
            this.xt = new j(jSONObjectOptJSONObject.optJSONObject("components"));
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("easy_playable");
        if (jSONObjectOptJSONObject2 != null) {
            this.cw = new xt(jSONObjectOptJSONObject2.optJSONObject("components"));
        }
        this.r = jSONObject.optInt("style_category");
    }

    public static String cw(n nVar) {
        a aVarJv;
        j jVar;
        if (nVar == null || (aVarJv = nVar.jv()) == null || (jVar = aVarJv.xt) == null) {
            return null;
        }
        return jVar.xt();
    }

    public static boolean j(n nVar) {
        a aVarJv;
        j jVar;
        return (nVar == null || (aVarJv = nVar.jv()) == null || (jVar = aVarJv.xt) == null || !jVar.ae()) ? false : true;
    }

    public static j m(n nVar) {
        a aVarJv;
        if (nVar == null || (aVarJv = nVar.jv()) == null) {
            return null;
        }
        return aVarJv.xt;
    }

    public static int r(n nVar) {
        if (nVar == null) {
            return 0;
        }
        return nVar.jv().r;
    }

    public static xt up(n nVar) {
        a aVarJv;
        if (nVar == null || (aVarJv = nVar.jv()) == null) {
            return null;
        }
        return aVarJv.cw;
    }

    public static boolean xt(n nVar) {
        a aVarJv;
        xt xtVar;
        return (nVar == null || (aVarJv = nVar.jv()) == null || !aVarJv.j || (xtVar = aVarJv.cw) == null || !xtVar.j()) ? false : true;
    }

    public static class xt {
        j j;
        j xt;

        public static class j {
            String j;
            int xt;

            public j(JSONObject jSONObject) {
                if (jSONObject == null) {
                    return;
                }
                this.j = jSONObject.optString("entry");
                this.xt = jSONObject.optInt("displayAreaAndroid");
            }

            public boolean j() {
                return !TextUtils.isEmpty(this.j);
            }
        }

        public xt(JSONObject jSONObject) {
            if (jSONObject == null) {
                return;
            }
            this.j = new j(jSONObject.optJSONObject("vertical"));
            this.xt = new j(jSONObject.optJSONObject("horizontal"));
        }

        public boolean j() {
            j jVar = this.xt;
            if (jVar != null && jVar.j()) {
                return true;
            }
            j jVar2 = this.j;
            return jVar2 != null && jVar2.j();
        }

        public int xt() {
            j jVar = this.j;
            if (jVar != null) {
                return jVar.xt;
            }
            j jVar2 = this.xt;
            if (jVar2 != null) {
                return jVar2.xt;
            }
            return 0;
        }

        public String j(boolean z) {
            j jVar;
            if (z && (jVar = this.j) != null && jVar.j()) {
                return this.j.j;
            }
            j jVar2 = this.xt;
            if (jVar2 != null && jVar2.j()) {
                return this.xt.j;
            }
            j jVar3 = this.j;
            return (jVar3 == null || !jVar3.j()) ? "" : this.j.j;
        }
    }

    public static boolean j() {
        int i = com.bytedance.sdk.openadsdk.core.h.xt;
        return (i >= 6322 && i < 6400) || i >= 6406;
    }
}
