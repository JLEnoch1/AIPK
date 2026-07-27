package com.bytedance.sdk.openadsdk.core.a;

import android.os.Build;
import com.bytedance.sdk.openadsdk.core.a.j.cw;
import com.bytedance.sdk.openadsdk.core.a.j.xt;
import com.bytedance.sdk.openadsdk.core.cw.r;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.v;
import com.sun.jna.Callback;
import com.taobao.agoo.a.a.c;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private static j j = new j();
    private volatile int xt = -1;
    private volatile long cw = 0;
    private volatile long r = 0;

    private j() {
    }

    public static j j() {
        return j;
    }

    public long cw() {
        return this.r;
    }

    public int m() {
        if (!oq.i().up()) {
            return 0;
        }
        if (this.xt == -1) {
            int iKt = r.j().kt();
            if (iKt != -1) {
                this.xt = iKt;
            } else if (v.xt().wf() == null) {
                this.xt = 1;
            } else {
                this.xt = 2;
            }
        }
        return this.xt;
    }

    public void r() {
        JSONObject jSONObjectWf = v.xt().wf();
        if (jSONObjectWf == null) {
            this.xt = 1;
        }
        if (j(jSONObjectWf)) {
            new cw().j(jSONObjectWf, this.xt);
        } else if (xt(jSONObjectWf)) {
            new xt().j(jSONObjectWf, this.xt);
        } else {
            this.xt = 1;
        }
    }

    public boolean up() {
        return this.xt == 0 || this.xt == 3;
    }

    public long xt() {
        return this.cw;
    }

    public void j(long j2, long j3) {
        this.cw = j2;
        this.r = j3;
    }

    public boolean xt(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray(Callback.METHOD_NAME)) != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                if (j(jSONArrayOptJSONArray.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean j(String str) {
        String str2 = Build.MANUFACTURER;
        String str3 = Build.BRAND;
        if (str2 != null && str3 != null) {
            return str2.equalsIgnoreCase(str) || str3.equalsIgnoreCase(str);
        }
        if (str2 != null) {
            return str2.equalsIgnoreCase(str);
        }
        if (str3 != null) {
            return str3.equalsIgnoreCase(str);
        }
        return false;
    }

    public void j(int i) {
        if (this.xt != i) {
            r.j().m(i);
        }
        this.xt = i;
    }

    public boolean j(JSONObject jSONObject) {
        JSONArray jSONArrayOptJSONArray;
        if (jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray(c.JSON_CMD_REGISTER)) != null && jSONArrayOptJSONArray.length() != 0) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                if (j(jSONArrayOptJSONArray.optString(i))) {
                    return true;
                }
            }
        }
        return false;
    }
}
