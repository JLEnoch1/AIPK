package com.bytedance.sdk.openadsdk.core.cw;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.core.v;
import com.qq.e.ads.nativ.NativeUnifiedADAppInfoImpl;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile String f8142a;
    protected volatile String ae;
    private volatile JSONArray ch;
    protected volatile String cw;
    private volatile String f;
    protected volatile String g;
    private volatile String h;
    private volatile String i;
    protected volatile String j;
    private volatile String jy;
    private volatile String l;
    protected volatile String m;
    protected volatile String oq;
    protected volatile String r;
    private volatile String s;
    private volatile String tj;
    protected volatile String tl;
    protected volatile String up;
    private volatile String v;
    private volatile String w;
    private volatile String ws;
    private volatile String x;
    protected volatile String xt;
    private volatile int vl = -1;
    private volatile int az = -1;
    private volatile int av = -1;
    private volatile int mi = -1;
    private volatile int kt = -1;
    private volatile int p = -1;
    private volatile SharedPreferences qv = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(v.getContext(), "sp_exec_getad_config", 0);

    private static class j {
        private static r j = new r();
    }

    public static r j() {
        return j.j;
    }

    private void x() {
        try {
            this.v = com.bytedance.sdk.openadsdk.core.m.j().up();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, 7012);
            jSONObject.put("log_version", this.v);
            xt("logsdk_version", jSONObject.toString());
        } catch (JSONException unused) {
        }
    }

    public void ae(String str) {
        if (str == null || !str.equals(this.tj)) {
            this.tj = str;
            xt("extra_data", str);
        }
    }

    public boolean ae(int i) {
        return i == 3 || i == 4;
    }

    public String av() {
        if (this.oq == null) {
            this.oq = cw("dev11", (String) null);
        }
        return this.oq;
    }

    public String az() {
        if (this.x == null) {
            this.x = cw("dev10", (String) null);
        }
        return this.x;
    }

    public int cw() {
        if (this.vl == -1) {
            this.vl = xt("live_ad_clk_cnt", 0);
        }
        return this.vl;
    }

    public String f() {
        if (this.h == null) {
            this.h = cw("spl_strategy", "");
        }
        return this.h;
    }

    public void g(String str) {
        if (str == null || !str.equals(this.f)) {
            this.f = str;
            xt("extra_internal_data", str);
        }
    }

    public JSONArray i() {
        String strCw;
        if (this.ch == null && (strCw = cw("dev12", (String) null)) != null) {
            try {
                this.ch = new JSONArray(strCw);
            } catch (JSONException e) {
                vl.j(e);
            }
        }
        return this.ch;
    }

    public String jy() {
        if (this.tl == null) {
            this.tl = cw("dev18", (String) null);
        }
        return this.tl;
    }

    public int kt() {
        return xt("sp_device_app_direction", -1);
    }

    public String m(String str) {
        if (this.w == null) {
            this.w = cw("keywords", str);
        }
        return this.w;
    }

    public String mi() {
        if (this.f8142a == null) {
            this.f8142a = cw("dev15", (String) null);
        }
        return this.f8142a;
    }

    public String oq(String str) {
        if (this.f == null) {
            this.f = cw("extra_internal_data", str);
        }
        return this.f;
    }

    public String qv(String str) {
        if (this.j == null) {
            this.j = cw("dev01", str);
        }
        return this.j;
    }

    public String r() {
        if (this.jy == null) {
            this.jy = cw("app_id", "");
        }
        return this.jy;
    }

    public String tj() {
        if (this.l == null) {
            this.l = cw("dev16", "");
        }
        return this.l;
    }

    public String tl(String str) {
        if (this.tj == null) {
            this.tj = cw("extra_data", str);
        }
        return this.tj;
    }

    public String up() {
        if (this.ws == null) {
            this.ws = cw(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, "");
        }
        return this.ws;
    }

    public void v() {
        try {
            SharedPreferences.Editor editorEdit = xt().edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public String vl() {
        if (this.ae == null) {
            this.ae = cw("dev17", (String) null);
        }
        return this.ae;
    }

    public String w() {
        if (this.s == null) {
            this.s = cw("dev13", (String) null);
        }
        return this.s;
    }

    public String ws() {
        if (this.g == null) {
            this.g = cw("dev09", (String) null);
        }
        return this.g;
    }

    public SharedPreferences xt() {
        return this.qv;
    }

    public void j(int i) {
        if (this.vl == i) {
            return;
        }
        this.vl = i;
        j("live_ad_clk_cnt", i);
    }

    public void xt(String str) {
        if (str == null || !str.equals(this.ws)) {
            this.ws = str;
            xt(NativeUnifiedADAppInfoImpl.Keys.APP_NAME, str);
        }
    }

    public static class xt {
        private Map<String, Object> j = new HashMap();

        public xt ae(String str) {
            if (str == null || str.equals(r.j().m)) {
                return this;
            }
            r.j().m = str;
            this.j.put("dev08", str);
            return this;
        }

        public xt cw(String str) {
            if (str == null || str.equals(r.j().cw)) {
                return this;
            }
            r.j().cw = str;
            this.j.put("dev04", str);
            return this;
        }

        public xt g(String str) {
            if (str == null || str.equals(r.j().tl)) {
                return this;
            }
            r.j().tl = str;
            this.j.put("dev18", str);
            return this;
        }

        public xt j(String str) {
            if (str == null || str.equals(r.j().j)) {
                return this;
            }
            r.j().j = str;
            this.j.put("dev01", str);
            return this;
        }

        public xt m(String str) {
            if (str == null || str.equals(r.j().up)) {
                return this;
            }
            r.j().up = str;
            this.j.put("dev07", str);
            return this;
        }

        public xt oq(String str) {
            if (str == null || str.equals(r.j().g)) {
                return this;
            }
            r.j().g = str;
            this.j.put("dev09", str);
            return this;
        }

        public xt r(String str) {
            if (str == null || str.equals(r.j().r)) {
                return this;
            }
            r.j().r = str;
            this.j.put("dev05", str);
            return this;
        }

        public xt tl(String str) {
            if (str == null || str.equals(r.j().ae)) {
                return this;
            }
            r.j().ae = str;
            this.j.put("dev17", str);
            return this;
        }

        public xt up(String str) {
            if (str == null || str.equals(r.j().oq)) {
                return this;
            }
            r.j().oq = str;
            this.j.put("dev11", str);
            return this;
        }

        public xt xt(String str) {
            if (str == null || str.equals(r.j().xt)) {
                return this;
            }
            r.j().xt = str;
            this.j.put("dev02", com.bytedance.sdk.component.utils.j.xt(str));
            return this;
        }

        public void j() {
            try {
                if (cw.j().xt()) {
                    for (Map.Entry<String, Object> entry : this.j.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof Boolean) {
                            com.bytedance.sdk.component.ae.cw.j.xt.j("sp_exec_getad_config", key, (Boolean) value);
                        } else if (value instanceof Long) {
                            com.bytedance.sdk.component.ae.cw.j.xt.j("sp_exec_getad_config", key, (Long) value);
                        } else if (value instanceof Float) {
                            com.bytedance.sdk.component.ae.cw.j.xt.j("sp_exec_getad_config", key, (Float) value);
                        } else if (value instanceof Integer) {
                            com.bytedance.sdk.component.ae.cw.j.xt.j("sp_exec_getad_config", key, (Integer) value);
                        } else if (value instanceof String) {
                            com.bytedance.sdk.component.ae.cw.j.xt.j("sp_exec_getad_config", key, (String) value);
                        }
                    }
                    return;
                }
                SharedPreferences.Editor editorEdit = r.j().xt().edit();
                for (Map.Entry<String, Object> entry2 : this.j.entrySet()) {
                    String key2 = entry2.getKey();
                    Object value2 = entry2.getValue();
                    if (value2 instanceof Boolean) {
                        editorEdit.putBoolean(key2, ((Boolean) value2).booleanValue());
                    } else if (value2 instanceof Long) {
                        editorEdit.putLong(key2, ((Long) value2).longValue());
                    } else if (value2 instanceof Float) {
                        editorEdit.putFloat(key2, ((Float) value2).floatValue());
                    } else if (value2 instanceof Integer) {
                        editorEdit.putInt(key2, ((Integer) value2).intValue());
                    } else if (value2 instanceof String) {
                        editorEdit.putString(key2, (String) value2);
                    }
                }
                editorEdit.apply();
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    public String ae() {
        if (this.xt == null) {
            this.xt = com.bytedance.sdk.component.utils.j.cw(cw("dev02", (String) null));
        }
        return this.xt;
    }

    public void av(String str) {
        if (str == null || !str.equals(this.h)) {
            this.h = str;
            xt("spl_strategy", this.h);
        }
    }

    public void az(String str) {
        if (str == null || !str.equals(this.l)) {
            this.l = str;
            xt("dev16", str);
        }
    }

    public String cw(String str) {
        if (this.i == null) {
            this.i = cw("dev03", str);
        }
        return this.i;
    }

    public String g() {
        if (this.r == null) {
            this.r = cw("dev05", (String) null);
        }
        return this.r;
    }

    public void jy(String str) {
        if (str == null || str.equals(this.s)) {
            return;
        }
        this.s = str;
        r("dev13", str);
    }

    public int m() {
        if (this.mi == -1) {
            this.mi = xt("age_group", Integer.MIN_VALUE);
        }
        return this.mi;
    }

    public String oq() {
        if (this.up == null) {
            this.up = cw("dev07", (String) null);
        }
        return this.up;
    }

    public String qv() {
        if (this.m == null) {
            this.m = cw("dev08", (String) null);
        }
        return this.m;
    }

    public void r(String str) {
        this.i = str;
        xt("dev03", str);
    }

    public String tl() {
        if (this.cw == null) {
            this.cw = cw("dev04", (String) null);
        }
        return this.cw;
    }

    public void up(String str) {
        if (str == null || !str.equals(this.w)) {
            this.w = str;
            xt("keywords", str);
        }
    }

    public void vl(String str) {
        if (str == null || str.equals(this.x)) {
            return;
        }
        this.x = str;
        xt("dev10", str);
    }

    public void ws(String str) {
        if (str == null || str.equals(this.f8142a)) {
            return;
        }
        this.f8142a = str;
        r("dev15", str);
    }

    public void j(String str) {
        if (str == null || !str.equals(this.jy)) {
            this.jy = str;
            xt("app_id", str);
        }
    }

    public void xt(boolean z) {
        this.az = z ? 1 : 2;
        j("is_paid", this.az);
    }

    public int r(int i) {
        if (this.kt == -1) {
            this.kt = xt("sdk_theme_status", i);
        }
        return this.kt;
    }

    public void cw(int i) {
        if (i == this.kt) {
            return;
        }
        this.kt = i;
        j("sdk_theme_status", i);
    }

    public void m(int i) {
        j("sp_device_app_direction", i);
    }

    public void tl(int i) {
        if (this.p == i) {
            return;
        }
        this.p = i;
        j("dev_level", i);
    }

    public String up(int i) {
        if (TextUtils.isEmpty(this.v)) {
            try {
                String strCw = cw("logsdk_version", "");
                if (!TextUtils.isEmpty(strCw)) {
                    JSONObject jSONObject = new JSONObject(strCw);
                    int iOptInt = jSONObject.optInt(PluginConstants.KEY_PLUGIN_VERSION);
                    this.v = jSONObject.optString("log_version");
                    if (iOptInt != 7012 || TextUtils.isEmpty(this.v)) {
                        x();
                    }
                } else {
                    x();
                }
            } catch (Exception unused) {
            }
        }
        return this.v;
    }

    public void xt(int i) {
        if (i == this.mi) {
            return;
        }
        this.mi = i;
        j("age_group", i);
    }

    public boolean j(boolean z) {
        if (this.az == -1) {
            this.az = xt("is_paid", z ? 1 : 2);
        }
        return this.az == 1;
    }

    public void r(boolean z) {
        int i = z ? 1 : 2;
        if (this.av != i) {
            this.av = i;
            j("is_use_mediation", i);
        }
    }

    public boolean cw(boolean z) {
        if (this.av == -1) {
            this.av = xt("is_use_mediation", z ? 1 : 2);
        }
        return this.av == 1;
    }

    public long xt(String str, long j2) {
        try {
            if (cw.j().xt()) {
                return com.bytedance.sdk.component.ae.cw.j.xt.j("sp_exec_getad_config", str, j2);
            }
            return xt().getLong(str, j2);
        } catch (Throwable unused) {
            return j2;
        }
    }

    public String j(String str, String str2) {
        return cw("code_group_rit_".concat(String.valueOf(str)), str2);
    }

    public void j(JSONArray jSONArray) {
        if (jSONArray == null) {
            return;
        }
        if (jSONArray.toString().equals(this.ch == null ? null : this.ch.toString())) {
            return;
        }
        this.ch = jSONArray;
        xt("dev12", jSONArray.toString());
    }

    public String r(String str, long j2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String strCw = cw(str, "");
            if (TextUtils.isEmpty(strCw)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strCw);
            if (System.currentTimeMillis() - jSONObject.getLong("time") <= j2) {
                return jSONObject.getString("value");
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public String cw(String str, String str2) {
        try {
            if (cw.j().xt()) {
                return com.bytedance.sdk.component.ae.cw.j.xt.xt("sp_exec_getad_config", str, str2);
            }
            return xt().getString(str, str2);
        } catch (Throwable unused) {
            return str2;
        }
    }

    public int xt(String str, int i) {
        try {
            if (cw.j().xt()) {
                return com.bytedance.sdk.component.ae.cw.j.xt.j("sp_exec_getad_config", str, i);
            }
            return xt().getInt(str, i);
        } catch (Throwable unused) {
            return i;
        }
    }

    public String cw(String str, long j2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String strCw = cw(str, "");
            if (TextUtils.isEmpty(strCw)) {
                return null;
            }
            JSONObject jSONObject = new JSONObject(strCw);
            if (System.currentTimeMillis() - jSONObject.getLong("time") <= j2) {
                return jSONObject.getString("value");
            }
        } catch (Exception unused) {
        }
        return null;
    }

    public void xt(String str, String str2) {
        try {
            if (cw.j().xt()) {
                com.bytedance.sdk.component.ae.cw.j.xt.j("sp_exec_getad_config", str, str2);
                return;
            }
            SharedPreferences.Editor editorEdit = xt().edit();
            editorEdit.putString(str, str2);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public void j(String str, long j2) {
        try {
            if (cw.j().xt()) {
                com.bytedance.sdk.component.ae.cw.j.xt.j("sp_exec_getad_config", str, Long.valueOf(j2));
                return;
            }
            SharedPreferences.Editor editorEdit = xt().edit();
            editorEdit.putLong(str, j2);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }

    public void r(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("value", str2);
            jSONObject.put("time", System.currentTimeMillis());
            jSONObject.put("p_version", 7012);
            xt(str, jSONObject.toString());
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    public void j(String str, int i) {
        try {
            if (cw.j().xt()) {
                com.bytedance.sdk.component.ae.cw.j.xt.j("sp_exec_getad_config", str, Integer.valueOf(i));
                return;
            }
            SharedPreferences.Editor editorEdit = xt().edit();
            editorEdit.putInt(str, i);
            editorEdit.apply();
        } catch (Throwable unused) {
        }
    }
}
