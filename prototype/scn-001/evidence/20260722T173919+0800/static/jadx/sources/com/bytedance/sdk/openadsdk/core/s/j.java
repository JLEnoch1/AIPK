package com.bytedance.sdk.openadsdk.core.s;

import com.baidu.location.LocationConst;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.bytedance.sdk.component.oq.g;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.live.up.xt;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.l.ae;
import com.bytedance.sdk.openadsdk.l.qv;
import com.huawei.hms.framework.common.ContainerUtils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j {
    private final int j;

    public j(int i) {
        this.j = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        ae.j(new g("csj-plugin-check") { // from class: com.bytedance.sdk.openadsdk.core.s.j.2
            @Override // java.lang.Runnable
            public void run() {
                if (j.this.xt() == 5) {
                    xt.j();
                }
            }
        });
    }

    public int cw() {
        return j(8);
    }

    public int r() {
        return 2;
    }

    public String toString() {
        return String.valueOf(this.j);
    }

    public void up() {
        JSONObject jSONObjectHk = v.xt().hk();
        if (jSONObjectHk == null) {
            return;
        }
        try {
            j(jSONObjectHk, "com.byted.live.lite", 4, true);
            j(jSONObjectHk, "com.byted.csj.ext", 8, true);
            j(jSONObjectHk, "com.byted.mixed", 0, true);
            j(jSONObjectHk, "com.byted.pangle", 0, false);
        } catch (Throwable th) {
            vl.xt("onReceiveServerStatus", th);
        }
    }

    public int xt() {
        return j(4);
    }

    public int j(int i) {
        int i2 = this.j >> i;
        int i3 = i2 & 7;
        return i3 == 0 ? r() : ((i2 & 8) >> 3) == 1 ? -i3 : i3;
    }

    public j(int i, boolean z) {
        this.j = i;
        tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.s.j.1
            @Override // java.lang.Runnable
            public void run() {
                j.this.m();
            }
        }, PushUIConfig.dismissTime);
    }

    public int j() {
        return j(0);
    }

    public int j(String str) {
        if ("com.byted.live.lite".equals(str)) {
            if (v.xt().id()) {
                return xt();
            }
            return 4;
        }
        if ("com.byted.csj.ext".equals(str)) {
            return cw();
        }
        if ("com.byted.pangle".equals(str)) {
            return j();
        }
        return r();
    }

    private void j(JSONObject jSONObject, String str, int i, boolean z) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        int iOptInt = jSONObjectOptJSONObject.optInt(LocationConst.HDYawConst.KEY_HD_YAW_STATE, 2);
        if (iOptInt == 5) {
            int iXt = qv.xt(str);
            int iCw = qv.cw(str);
            int iR = qv.r(str);
            if (z || iCw > iR) {
                String strOptString = jSONObjectOptJSONObject.optString("api_rule", ContainerUtils.KEY_VALUE_DELIMITER);
                String strOptString2 = jSONObjectOptJSONObject.optString("plugin_rule", ContainerUtils.KEY_VALUE_DELIMITER);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("api_v", 0);
                int iOptInt3 = jSONObjectOptJSONObject.optInt("plugin_v", 0);
                if (j(iXt, iOptInt2, strOptString) && j(iCw, iOptInt3, strOptString2)) {
                    qv.j(str);
                    return;
                }
                return;
            }
            return;
        }
        if (iOptInt == -1 && j(i) == 5 && qv.cw(str) > qv.r(str)) {
            qv.j(str);
        }
    }

    private boolean j(int i, int i2, String str) {
        str.hashCode();
        switch (str) {
            case "<":
                return i < i2;
            case "=":
            case "==":
                return i == i2;
            case ">":
                return i > i2;
            case "<=":
                return i <= i2;
            case ">=":
                return i >= i2;
            default:
                return false;
        }
    }
}
