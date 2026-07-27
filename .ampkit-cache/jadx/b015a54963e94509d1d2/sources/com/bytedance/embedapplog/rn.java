package com.bytedance.embedapplog;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class rn {
    private volatile JSONObject ae;
    private final SharedPreferences cw;
    private final Context j;
    private volatile JSONObject m;
    private final SharedPreferences r;
    private final SharedPreferences up;
    private final tl xt;

    public rn(Context context, tl tlVar) {
        this.j = context;
        this.xt = tlVar;
        this.up = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context, "embed_applog_stats", 0);
        this.cw = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context, "embed_header_custom", 0);
        this.r = com.bytedance.sdk.openadsdk.api.plugin.xt.xt(context, "embed_last_sp_session", 0);
    }

    @Nullable
    String a() {
        return this.up.getString("user_agent", null);
    }

    public long ae() {
        return this.up.getLong("app_log_last_config_time", 0L);
    }

    String av() {
        return this.cw.getString("user_unique_id", null);
    }

    String az() {
        return this.cw.getString("ab_sdk_version", "");
    }

    public String c() {
        return this.xt.f();
    }

    String ch() {
        return null;
    }

    public int cw() {
        return this.r.getInt("session_order", 0);
    }

    public String ed() {
        return this.xt.tj();
    }

    public boolean f() {
        return this.up.getBoolean("bav_log_collect", false);
    }

    public String g() {
        return this.xt.cw();
    }

    public String gq() {
        return this.xt.jy();
    }

    public String gx() {
        return this.xt.l() == null ? "" : this.xt.l();
    }

    public int h() {
        return this.xt.av();
    }

    public tl hh() {
        return this.xt;
    }

    public boolean i() {
        if (this.xt.g() == 0) {
            String strJ = ri.j(this.j);
            if (TextUtils.isEmpty(strJ)) {
                this.xt.j(0);
            } else {
                this.xt.j(strJ.contains(Constants.COLON_SEPARATOR) ? 2 : 1);
            }
        }
        return this.xt.g() == 1;
    }

    String j() {
        return this.xt.tl();
    }

    public boolean j(ArrayList<ya> arrayList) {
        return true;
    }

    String jy() {
        return this.xt.ae();
    }

    public JSONObject kt() {
        JSONObject jSONObject = this.m;
        if (jSONObject == null) {
            synchronized (this) {
                try {
                    if (tj()) {
                        jSONObject = new JSONObject(this.cw.getString("ab_configure", ""));
                    }
                } catch (JSONException unused) {
                }
                if (jSONObject == null) {
                    jSONObject = new JSONObject();
                }
                this.m = jSONObject;
            }
        }
        return jSONObject;
    }

    public String l() {
        return this.xt.vl();
    }

    public int la() {
        return this.xt.i();
    }

    public JSONObject m() {
        return this.ae;
    }

    public String mi() {
        return !TextUtils.isEmpty(this.xt.mi()) ? this.xt.mi() : this.cw.getString("ab_version", null);
    }

    public String n() {
        return this.xt.p() == null ? "" : this.xt.p();
    }

    public boolean nd() {
        return this.xt.x();
    }

    public String ol() {
        return this.xt.a();
    }

    String oq() {
        return this.xt.r();
    }

    public int p() {
        return this.xt.az();
    }

    String qv() {
        return this.xt.up();
    }

    public SharedPreferences r() {
        return this.up;
    }

    public boolean rh() {
        return this.xt.ch();
    }

    public String rn() {
        return this.xt.ws();
    }

    String s() {
        return this.xt.j();
    }

    public boolean tj() {
        return this.up.getBoolean("bav_ab_config", false);
    }

    public int tl() {
        return this.up.getInt("bav_monitor_rate", 0);
    }

    public String uf() {
        return this.xt.kt();
    }

    public boolean up() {
        return this.xt.xt();
    }

    public long v() {
        return this.up.getLong("session_interval", 30000L);
    }

    String vl() {
        return this.xt.m();
    }

    public long w() {
        return this.up.getLong("abtest_fetch_interval", 0L);
    }

    public String wq() {
        return this.xt.w();
    }

    String ws() {
        return this.cw.getString("header_custom_info", null);
    }

    public long x() {
        return this.up.getLong("batch_event_interval", 30000L);
    }

    public String xt() {
        return this.r.getString("session_last_day", "");
    }

    public CharSequence z() {
        return this.xt.v();
    }

    void cw(JSONObject jSONObject) {
        uc.j("setAbConfig, " + jSONObject.toString(), null);
        this.cw.edit().putString("ab_configure", jSONObject.toString()).apply();
        this.m = null;
    }

    public void j(String str, int i) {
        this.r.edit().putString("session_last_day", str).putInt("session_order", i).apply();
    }

    void xt(JSONObject jSONObject) {
        this.cw.edit().putString("header_custom_info", jSONObject != null ? jSONObject.toString() : "").apply();
    }

    public void j(JSONObject jSONObject) {
        if (uc.xt) {
            uc.j("setConfig, " + jSONObject.toString(), null);
        }
        this.ae = jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis();
        SharedPreferences.Editor editorEdit = this.up.edit();
        long jOptInt = jSONObject.optInt("session_interval", 0);
        if (jOptInt > 0 && jOptInt <= 604800) {
            editorEdit.putLong("session_interval", jOptInt * 1000);
        } else {
            editorEdit.remove("session_interval");
        }
        long jOptInt2 = jSONObject.optInt("batch_event_interval", 0);
        if (jOptInt2 > 0 && jOptInt2 <= 604800) {
            editorEdit.putLong("batch_event_interval", jOptInt2 * 1000);
        } else {
            editorEdit.remove("batch_event_interval");
        }
        int iOptInt = jSONObject.optInt("send_launch_timely", 0);
        if (iOptInt > 0 && iOptInt <= 604800) {
            editorEdit.putInt("send_launch_timely", iOptInt);
        } else {
            editorEdit.remove("send_launch_timely");
        }
        long jOptInt3 = jSONObject.optInt("abtest_fetch_interval", 0);
        if (jOptInt3 > 20 && jOptInt3 <= 604800) {
            editorEdit.putLong("abtest_fetch_interval", jOptInt3 * 1000);
        } else {
            editorEdit.remove("abtest_fetch_interval");
        }
        boolean zOptBoolean = jSONObject.optBoolean("bav_log_collect", true);
        if (zOptBoolean) {
            editorEdit.putBoolean("bav_log_collect", true);
        } else {
            editorEdit.remove("bav_log_collect");
        }
        uc.j = zOptBoolean;
        if (jSONObject.optBoolean("bav_ab_config", false)) {
            editorEdit.putBoolean("bav_ab_config", true);
        } else {
            editorEdit.remove("bav_ab_config");
        }
        int iOptInt2 = jSONObject.optInt("bav_monitor_rate", 0);
        if (iOptInt2 > 0 && iOptInt2 <= 100) {
            editorEdit.putInt("bav_monitor_rate", iOptInt2);
            im.j(true);
        } else {
            editorEdit.remove("bav_monitor_rate");
            im.j(false);
        }
        editorEdit.putLong("app_log_last_config_time", jCurrentTimeMillis);
        editorEdit.apply();
    }
}
