package com.bytedance.sdk.openadsdk.core.jy;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.ugeno.oq;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private final n xt;
    private volatile boolean j = false;
    private String cw = "landingpage";
    private long r = 0;
    private long up = 0;
    private long m = 0;
    private long ae = 0;
    private long tl = 0;
    private long g = 0;
    private AtomicInteger oq = new AtomicInteger(0);
    private boolean qv = false;
    private AtomicBoolean vl = new AtomicBoolean(false);

    public up(n nVar) {
        this.xt = nVar;
    }

    public void cw() {
        this.m = System.currentTimeMillis();
        this.r = System.currentTimeMillis();
    }

    public void r() {
        if (this.vl.get() || !this.j) {
            return;
        }
        cw.j(this.xt, this.cw, "load", new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.core.jy.up.1
            @Override // com.bytedance.sdk.openadsdk.m.j.j
            public void j(JSONObject jSONObject) throws JSONException {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.putOpt("render_type", "ugen");
                if (up.this.xt != null && oq.tl(up.this.xt)) {
                    jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(up.this.xt.kt()));
                }
                com.bytedance.sdk.openadsdk.up.j.j(jSONObject2, up.this.xt);
                jSONObject.putOpt("ad_extra_data", jSONObject2);
                jSONObject.put("duration", Math.min(System.currentTimeMillis() - up.this.g, TTAdConstant.AD_MAX_EVENT_TIME));
            }
        });
    }

    public up j(boolean z) {
        this.qv = z;
        return this;
    }

    public void xt() {
        if (this.j) {
            return;
        }
        this.ae = System.currentTimeMillis();
        this.g = System.currentTimeMillis();
        this.j = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "ugen");
            n nVar = this.xt;
            if (nVar != null && oq.tl(nVar)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.xt.kt()));
            }
        } catch (Exception unused) {
        }
        j("load_start", jSONObject);
    }

    public void j() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "ugen");
            n nVar = this.xt;
            if (nVar != null && oq.tl(nVar)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.xt.kt()));
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        j("open_url_h5", jSONObject);
    }

    public void j(int i, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "ugen");
            n nVar = this.xt;
            if (nVar != null && oq.tl(nVar)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.xt.kt()));
            }
            jSONObject.putOpt("code", Integer.valueOf(i));
            jSONObject.putOpt("msg", str);
        } catch (JSONException e) {
            vl.j(e);
        }
        j("load_fail", jSONObject);
    }

    public void j(long j) {
        if (this.vl.get()) {
            return;
        }
        this.vl.set(true);
        this.tl = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        long j2 = this.tl - this.ae;
        try {
            jSONObject.putOpt("render_type", "ugen");
            jSONObject.put("net_work_duration", j);
            n nVar = this.xt;
            if (nVar != null && oq.tl(nVar)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.xt.kt()));
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        j("load_finish", jSONObject, Math.min(j2, TTAdConstant.AD_MAX_EVENT_TIME));
    }

    public void j(int i) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.up = jCurrentTimeMillis;
        long jMax = jCurrentTimeMillis - Math.max(this.r, this.m);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("load_status", 2);
            jSONObject.put("max_scroll_percent", this.oq.get());
            jSONObject.put("is_slide", i);
            jSONObject.putOpt("render_type", "ugen");
            n nVar = this.xt;
            if (nVar != null && oq.tl(nVar)) {
                jSONObject.putOpt("native_lp_tpl_id", Integer.valueOf(this.xt.kt()));
            }
        } catch (JSONException e) {
            vl.j(e);
        }
        j("stay_page", jSONObject, Math.min(jMax, TTAdConstant.AD_MAX_EVENT_TIME));
    }

    private void j(String str, JSONObject jSONObject) {
        j(str, jSONObject, -1L);
    }

    private void j(String str, JSONObject jSONObject, long j) {
        JSONObject jSONObject2;
        if (!this.qv || this.xt == null || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject3 = null;
        if (jSONObject != null) {
            try {
                jSONObject2 = new JSONObject();
            } catch (JSONException e) {
                e = e;
            }
            try {
                jSONObject2.put("ad_extra_data", jSONObject.toString());
                if (j > 0) {
                    jSONObject2.put("duration", j);
                }
                jSONObject3 = jSONObject2;
            } catch (JSONException e2) {
                e = e2;
                jSONObject3 = jSONObject2;
                vl.j(e);
            }
        }
        cw.cw(this.xt, this.cw, str, jSONObject3);
    }
}
