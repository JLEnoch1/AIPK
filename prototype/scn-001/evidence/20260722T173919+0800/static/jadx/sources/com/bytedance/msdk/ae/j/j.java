package com.bytedance.msdk.ae.j;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.bytedance.msdk.core.up.xt.r;
import com.bytedance.msdk.tl.l;
import com.bytedance.sdk.component.utils.vl;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private static volatile j j;
    private int cw = -1;
    private long r = -1;
    private int up = -1;
    private int m = -1;
    private int ae = -1;
    private int tl = -1;
    private int g = -1;
    private l xt = com.bytedance.msdk.ae.j.xt();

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

    private synchronized JSONObject oq() {
        String strXt = this.xt.xt("app_common_config");
        if (TextUtils.isEmpty(strXt)) {
            return null;
        }
        if (!strXt.startsWith("[") && !strXt.startsWith("{")) {
            strXt = com.bytedance.msdk.tl.j.xt(strXt, com.bytedance.msdk.tl.xt.j());
        }
        if (!TextUtils.isEmpty(strXt)) {
            try {
                return new JSONObject(strXt);
            } catch (Throwable th) {
                vl.j(th);
                return null;
            }
        }
        return null;
    }

    private synchronized void xt(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("event_batch_size", 100);
        this.cw = iOptInt;
        if (iOptInt <= 0 || iOptInt > 1000) {
            this.cw = 100;
        }
        long jOptLong = jSONObject.optLong("event_routine_interval", 120000L);
        this.r = jOptLong;
        if (jOptLong < ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT || jOptLong > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            this.r = 120000L;
        }
        int iOptInt2 = jSONObject.optInt("dynamic_adapter_type", 0);
        this.up = iOptInt2;
        if (iOptInt2 != 0 && iOptInt2 != 1) {
            this.up = 0;
        }
        this.ae = jSONObject.optInt("rv_start_time", 5000);
        int iOptInt3 = jSONObject.optInt("wf_dynamic_adapter_type", 0);
        this.m = iOptInt3;
        if (iOptInt3 != 0 && iOptInt3 != 1) {
            this.m = 0;
        }
        r.j().j(jSONObject.optInt("pre_fetch_count", 20));
        this.tl = jSONObject.optInt("adapter_plugin_loader_gdt", -1);
        this.g = jSONObject.optInt("can_log", -1);
    }

    public synchronized boolean ae() {
        JSONObject jSONObjectOq;
        int i = this.tl;
        if (i != -1) {
            return i == 1;
        }
        if (this.xt == null || (jSONObjectOq = oq()) == null) {
            return false;
        }
        xt(jSONObjectOq);
        return this.tl == 1;
    }

    public synchronized long cw() {
        JSONObject jSONObjectOq;
        long j2 = this.r;
        if (j2 != -1) {
            return j2;
        }
        if (this.xt == null || (jSONObjectOq = oq()) == null) {
            return 120000L;
        }
        xt(jSONObjectOq);
        return this.r;
    }

    public boolean g() {
        JSONObject jSONObjectOq;
        int i = this.g;
        if (i != -1) {
            return i == 1;
        }
        if (this.xt != null && (jSONObjectOq = oq()) != null) {
            xt(jSONObjectOq);
            if (this.g == 1) {
                return true;
            }
        }
        return false;
    }

    public int m() {
        JSONObject jSONObjectOq;
        int i = this.ae;
        if (i != -1) {
            return i;
        }
        if (this.xt == null || (jSONObjectOq = oq()) == null) {
            return 5000;
        }
        xt(jSONObjectOq);
        return this.ae;
    }

    public int r() {
        JSONObject jSONObjectOq;
        int i = this.up;
        if (i != -1) {
            return i;
        }
        if (this.xt == null || (jSONObjectOq = oq()) == null) {
            return 0;
        }
        xt(jSONObjectOq);
        return this.up;
    }

    public int tl() {
        return this.tl;
    }

    public int up() {
        JSONObject jSONObjectOq;
        int i = this.m;
        if (i != -1) {
            return i;
        }
        if (this.xt == null || (jSONObjectOq = oq()) == null) {
            return 0;
        }
        xt(jSONObjectOq);
        return this.m;
    }

    public synchronized void j(JSONObject jSONObject) {
        if (jSONObject != null) {
            xt(jSONObject);
            String string = jSONObject.toString();
            if (!TextUtils.isEmpty(string)) {
                this.xt.j("app_common_config", string);
            }
        }
    }

    public synchronized int xt() {
        JSONObject jSONObjectOq;
        int i = this.cw;
        if (i != -1) {
            return i;
        }
        if (this.xt == null || (jSONObjectOq = oq()) == null) {
            return 100;
        }
        xt(jSONObjectOq);
        return this.cw;
    }
}
