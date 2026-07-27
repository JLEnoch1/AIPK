package com.bytedance.embedapplog;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class v extends kt {
    private boolean up;
    static final long[] xt = {920000};
    static final long[] cw = {920000};
    private static final long[] r = {ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT, 20000, 20000, 60000, 6000, 180000, 180000, 540000, 540000};

    v(f fVar) {
        super(fVar);
        this.up = true;
    }

    @Override // com.bytedance.embedapplog.kt
    boolean cw() throws JSONException {
        JSONObject jSONObjectJ;
        JSONObject jSONObject = new JSONObject();
        wq wqVarUp = this.j.up();
        JSONObject jSONObjectJ2 = wqVarUp.j();
        if (jSONObjectJ2 != null) {
            jSONObject.put("magic_tag", "ss_app_log");
            synchronized (wqVarUp) {
                jSONObjectJ = ri.j(jSONObjectJ2);
            }
            jSONObject.put("header", jSONObjectJ);
            jSONObject.put("_gen_time", System.currentTimeMillis());
            if (!TextUtils.isEmpty(jSONObjectJ.optString("device_id")) && ri.r() && this.up) {
                this.up = false;
                return false;
            }
            JSONObject jSONObjectJ3 = q.j(qb.j(this.j.xt(), this.j.up().j(), this.j.tl().j(), true, j.r()), jSONObject);
            if (jSONObjectJ3 != null) {
                return this.j.up().j(jSONObjectJ3, jSONObjectJ3.optString("device_id", ""), jSONObjectJ3.optString("install_id", ""), jSONObjectJ3.optString("ssid", ""));
            }
        } else {
            uc.xt((Throwable) null);
        }
        return false;
    }

    @Override // com.bytedance.embedapplog.kt
    long j() {
        return this.j.up().vl() + ((long) (this.j.ae().cw() ? 21600000 : 43200000));
    }

    @Override // com.bytedance.embedapplog.kt
    String r() {
        return "r";
    }

    @Override // com.bytedance.embedapplog.kt
    long[] xt() {
        int iQv = this.j.up().qv();
        if (iQv == 0) {
            return r;
        }
        if (iQv == 1) {
            return cw;
        }
        if (iQv == 2) {
            return xt;
        }
        uc.xt((Throwable) null);
        return cw;
    }
}
