package com.bytedance.msdk.core.qv;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.core.oq;
import com.xiaomi.mipush.sdk.Constants;
import java.util.function.Function;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j j;
    private Function<SparseArray<Object>, Object> m;
    private xt r;
    private boolean xt = false;
    private boolean cw = false;
    private boolean up = false;

    private j() {
    }

    public static j j() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    public Function<SparseArray<Object>, Object> ae() {
        return this.m;
    }

    public boolean cw() {
        return this.xt;
    }

    public void m() {
        this.up = true;
    }

    public boolean r() {
        return this.cw;
    }

    public void up() {
        xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.j();
        }
    }

    public void xt() {
        this.xt = true;
    }

    public String cw(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        JSONObject jSONObjectXt = xt(jSONObject);
        if (jSONObjectXt != null) {
            return jSONObjectXt.toString();
        }
        return null;
    }

    public String xt(String str) {
        JSONObject jSONObject;
        if (str != null) {
            try {
                jSONObject = new JSONObject(str);
            } catch (JSONException unused) {
                jSONObject = null;
            }
        } else {
            jSONObject = null;
        }
        JSONObject jSONObjectJ = j(jSONObject);
        if (jSONObjectJ != null) {
            return jSONObjectJ.toString();
        }
        return null;
    }

    public JSONObject xt(JSONObject jSONObject) {
        String strFf = oq.i().ff();
        if (TextUtils.isEmpty(strFf)) {
            return jSONObject;
        }
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("waterfall_ab_version", strFf);
                return jSONObject2;
            } catch (JSONException unused) {
                return null;
            }
        }
        try {
            if (jSONObject.has("waterfall_ab_version")) {
                String strOptString = jSONObject.optString("waterfall_ab_version");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject.put("waterfall_ab_version", strFf);
                } else {
                    jSONObject.put("waterfall_ab_version", strOptString + Constants.ACCEPT_TIME_SEPARATOR_SP + strFf);
                }
            } else {
                jSONObject.put("waterfall_ab_version", strFf);
            }
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }

    public void j(boolean z) {
        this.cw = z;
    }

    public boolean j(String str, int i, boolean z) {
        return z || j(str) || com.bytedance.msdk.core.xt.xt().j(str, i, 101) != null;
    }

    public boolean j(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if ("200000000".equals(str)) {
            return true;
        }
        return str.matches("^1[0-9]{8}$");
    }

    public void j(xt xtVar) {
        this.r = xtVar;
    }

    public void j(int i, String str) {
        xt xtVar = this.r;
        if (xtVar != null) {
            xtVar.j(i, str);
        }
    }

    public void j(Function<SparseArray<Object>, Object> function) {
        this.m = function;
    }

    public JSONObject j(JSONObject jSONObject) {
        String strFf = oq.i().ff();
        if (TextUtils.isEmpty(strFf)) {
            return jSONObject;
        }
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("app_ab_version", strFf);
                return jSONObject2;
            } catch (JSONException unused) {
                return null;
            }
        }
        try {
            if (jSONObject.has("app_ab_version")) {
                String strOptString = jSONObject.optString("app_ab_version");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject.put("app_ab_version", strFf);
                } else {
                    jSONObject.put("app_ab_version", strOptString + Constants.ACCEPT_TIME_SEPARATOR_SP + strFf);
                }
            } else {
                jSONObject.put("app_ab_version", strFf);
            }
        } catch (JSONException unused2) {
        }
        return jSONObject;
    }
}
