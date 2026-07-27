package com.bytedance.sdk.openadsdk.core.ugeno.oq;

import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.cw.az;
import com.bytedance.adsdk.ugeno.xt.cw;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.openadsdk.core.ugeno.component.skip.xt;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j implements l.j {
    private cw ae;
    private boolean av;
    private int az;
    private cw cw;
    private int g;
    private int i;
    protected final l j = new l(Looper.getMainLooper(), this);
    private int jy;
    private cw m;
    private int oq;
    private int qv;
    private cw r;
    private cw tl;
    private cw up;
    private int vl;
    private int w;
    private int ws;
    private az xt;

    public j(JSONObject jSONObject) {
        if (jSONObject != null) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("xCreative");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("xSetting");
            String strOptString = jSONObject.optString("dynamic_configs", "");
            if (jSONObjectOptJSONObject != null) {
                JSONObject jSONObjectOptJSONObject3 = jSONObjectOptJSONObject.optJSONObject("video");
                if (jSONObjectOptJSONObject3 != null) {
                    this.oq = jSONObjectOptJSONObject3.optInt("video_duration");
                }
                int iOptInt = jSONObjectOptJSONObject.optInt("reward_full_time_type", 0);
                int iOptInt2 = jSONObjectOptJSONObject.optInt("reward_full_play_time", 0);
                if (iOptInt == 1) {
                    this.qv = iOptInt2;
                    this.av = true;
                }
            }
            if (jSONObjectOptJSONObject2 != null) {
                if (jSONObjectOptJSONObject2.optInt("ad_slot_type", 0) == 8) {
                    this.g = jSONObjectOptJSONObject2.optInt("iv_skip_time", 0);
                } else {
                    this.g = jSONObjectOptJSONObject2.optInt("rv_skip_time", 0);
                }
            }
            if (TextUtils.isEmpty(strOptString)) {
                return;
            }
            try {
                if (new JSONObject(strOptString).optBoolean("is_show_video_duration", false)) {
                    this.av = false;
                }
            } catch (JSONException unused) {
            }
        }
    }

    private void cw() {
        int i;
        int i2;
        cw cwVar;
        if (this.av) {
            i = this.qv;
            i2 = this.jy;
        } else {
            i = this.oq;
            i2 = this.vl;
        }
        az azVar = this.xt;
        boolean z = true;
        if (azVar != null && (cwVar = this.cw) != null) {
            azVar.j(cwVar, "videoProgress", Integer.valueOf(i2));
        }
        int i3 = i2 + this.ws;
        int iMax = Math.max(0, i - i3);
        if (i3 < this.g && iMax != 0) {
            z = false;
        }
        cw cwVar2 = this.r;
        if (cwVar2 instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.j) {
            cwVar2.xt(0);
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.j) this.r).j(iMax, i3, this.az);
        }
        cw cwVar3 = this.up;
        if (cwVar3 instanceof xt) {
            ((xt) cwVar3).r(z);
        }
        cw cwVar4 = this.ae;
        if (cwVar4 instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.xt) {
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.xt) cwVar4).j(i, i3, iMax, z);
        }
        cw cwVar5 = this.tl;
        if (cwVar5 instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.cw) {
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.cw) cwVar5).j(iMax, i3, this.az);
        }
        cw cwVar6 = this.ae;
        if (cwVar6 instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.xt) {
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.countdown.xt) cwVar6).j(i, i3, iMax, z);
        }
        cw cwVar7 = this.m;
        if (cwVar7 instanceof com.bytedance.sdk.openadsdk.core.ugeno.component.skip.j) {
            ((com.bytedance.sdk.openadsdk.core.ugeno.component.skip.j) cwVar7).xt(this.i, this.w);
        }
    }

    private boolean r() {
        return (this.r == null && this.up == null && this.ae == null && this.m == null) ? false : true;
    }

    public void j(az azVar, cw cwVar) {
        this.xt = azVar;
        this.cw = cwVar;
    }

    public void xt() {
        this.j.removeCallbacksAndMessages(null);
    }

    public void j(cw cwVar, cw cwVar2, cw cwVar3, cw cwVar4, cw cwVar5) {
        this.r = cwVar;
        this.up = cwVar2;
        this.ae = cwVar3;
        this.tl = cwVar4;
        this.m = cwVar5;
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        if (message.what != 100) {
            return;
        }
        this.j.sendEmptyMessageDelayed(100, 200L);
        cw();
    }

    public void j() {
        if (r()) {
            this.j.sendEmptyMessage(100);
        }
    }

    public void j(int i, int i2, int i3, int i4) {
        this.vl = i;
        this.jy = i2;
        this.ws = i3;
        this.az = i4;
    }

    public void j(int i, int i2) {
        this.i = i;
        this.w = i2;
    }
}
