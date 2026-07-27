package com.bytedance.sdk.openadsdk.core.jy;

import android.text.TextUtils;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j implements com.bytedance.sdk.component.tl.xt.r.j.xt {
    private static final AtomicLong cw = new AtomicLong(0);
    private String ae;
    private String g;
    public final String j;
    private long jy;
    private String m;
    private com.bytedance.sdk.openadsdk.m.j.j oq;
    private String qv;
    private JSONObject r;
    private String tl;
    private String up;
    private long vl;
    private AtomicBoolean ws = new AtomicBoolean(false);
    protected final JSONObject xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.jy.j$j, reason: collision with other inner class name */
    public static final class C0338j {
        private String ae;
        private String cw;
        private com.bytedance.sdk.openadsdk.m.j.xt g;
        private String j;
        private String m;
        private com.bytedance.sdk.openadsdk.m.j.j oq;
        private String r;
        private JSONObject tl;
        private String up;
        private String xt;

        public C0338j cw(String str) {
            this.r = str;
            return this;
        }

        public C0338j m(String str) {
            this.ae = str;
            return this;
        }

        public C0338j r(String str) {
            this.up = str;
            return this;
        }

        public C0338j up(String str) {
            this.m = str;
            return this;
        }

        public C0338j xt(String str) {
            this.cw = str;
            return this;
        }

        public C0338j j(String str) {
            this.xt = str;
            return this;
        }

        public C0338j j(JSONObject jSONObject) {
            if (jSONObject == null) {
                return this;
            }
            this.tl = jSONObject;
            return this;
        }

        public void j(com.bytedance.sdk.openadsdk.m.j.j jVar) {
            if (com.bytedance.sdk.openadsdk.core.kt.up.j(this.cw, 1.0d)) {
                this.oq = jVar;
                j jVar2 = new j(this);
                try {
                    com.bytedance.sdk.openadsdk.m.j.xt xtVar = this.g;
                    if (xtVar != null) {
                        xtVar.j(jVar2.xt);
                    } else {
                        new com.bytedance.sdk.openadsdk.m.j.cw().j(jVar2.xt);
                    }
                } catch (Throwable th) {
                    vl.xt("AdEvent", th);
                }
                com.bytedance.sdk.openadsdk.core.kt.xt.j(jVar2, this.cw);
            }
        }
    }

    j(C0338j c0338j) {
        this.r = new JSONObject();
        this.j = TextUtils.isEmpty(c0338j.j) ? UUID.randomUUID().toString() : c0338j.j;
        this.oq = c0338j.oq;
        this.qv = c0338j.up;
        this.up = c0338j.xt;
        this.m = c0338j.cw;
        if (TextUtils.isEmpty(c0338j.r)) {
            this.ae = "app_union";
        } else {
            this.ae = c0338j.r;
        }
        this.tl = c0338j.m;
        this.g = c0338j.ae;
        this.r = c0338j.tl = c0338j.tl != null ? c0338j.tl : new JSONObject();
        this.jy = System.currentTimeMillis();
        this.xt = new JSONObject();
        try {
            ae();
        } catch (Exception e) {
            vl.j(e);
        }
    }

    private void ae() {
        this.vl = cw.incrementAndGet();
    }

    private void tl() throws JSONException {
        this.xt.putOpt(RemoteMessageConst.Notification.TAG, this.up);
        this.xt.putOpt("label", this.m);
        this.xt.putOpt("category", this.ae);
        if (!TextUtils.isEmpty(this.tl)) {
            try {
                this.xt.putOpt("value", Long.valueOf(Long.parseLong(this.tl)));
            } catch (NumberFormatException unused) {
                this.xt.putOpt("value", 0L);
            }
        }
        if (!TextUtils.isEmpty(this.g)) {
            this.xt.putOpt("ext_value", this.g);
        }
        if (!TextUtils.isEmpty(this.qv)) {
            this.xt.putOpt(MediationConstant.EXTRA_LOG_EXTRA, this.qv);
        }
        if (!TextUtils.equals(this.m, "pangle_live_sdk_monitor")) {
            this.xt.putOpt("is_ad_event", "1");
        }
        this.xt.putOpt("nt", Integer.valueOf(ws.cw(v.getContext())));
        this.xt.putOpt("tob_ab_sdk_version", oq.i().hh());
        Iterator<String> itKeys = this.r.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            this.xt.putOpt(next, this.r.opt(next));
        }
    }

    public String cw() {
        if (!TextUtils.isEmpty(this.m)) {
            return this.m;
        }
        JSONObject jSONObject = this.xt;
        return jSONObject != null ? jSONObject.optString("label") : "";
    }

    @Override // com.bytedance.sdk.component.tl.xt.r.j.xt
    public long j() {
        return this.jy;
    }

    public boolean m() {
        JSONObject jSONObject = this.xt;
        if (jSONObject == null) {
            return false;
        }
        String strOptString = jSONObject.optString("label");
        if (!TextUtils.isEmpty(strOptString)) {
            return xt.j.contains(strOptString);
        }
        if (TextUtils.isEmpty(this.m)) {
            return false;
        }
        return xt.j.contains(this.m);
    }

    public String r() {
        return this.j;
    }

    public JSONObject up() {
        if (this.ws.get()) {
            return this.xt;
        }
        try {
            tl();
            com.bytedance.sdk.openadsdk.m.j.j jVar = this.oq;
            if (jVar != null) {
                jVar.j(this.xt);
            }
            j(this.xt);
            this.ws.set(true);
        } catch (Throwable th) {
            vl.xt("AdEvent", th);
        }
        return this.xt;
    }

    @Override // com.bytedance.sdk.component.tl.xt.r.j.xt
    public long xt() {
        return this.vl;
    }

    @Override // com.bytedance.sdk.component.tl.xt.r.j.xt
    public JSONObject j(String str) {
        JSONObject jSONObject;
        JSONObject jSONObjectUp = up();
        try {
            String strOptString = jSONObjectUp.optString("ad_extra_data");
            if (TextUtils.isEmpty(strOptString)) {
                jSONObject = new JSONObject();
                if (v.xt().tj() && !TextUtils.isEmpty(str)) {
                    jSONObject.put("will_save_labels", str);
                }
            } else {
                JSONObject jSONObject2 = new JSONObject(strOptString);
                if (v.xt().tj() && TextUtils.isEmpty(jSONObject2.optString("will_save_labels")) && !TextUtils.isEmpty(str)) {
                    jSONObject2.put("will_save_labels", str);
                }
                jSONObject = jSONObject2;
            }
            String strAe = com.bytedance.sdk.openadsdk.core.live.xt.j().ae();
            if (strAe != null) {
                jSONObject.putOpt("live_plugin_version", strAe.replaceAll("\\.", ""));
            }
            if (oq.i().ae()) {
                jSONObject.putOpt("first_of_two", 1);
            }
            jSONObjectUp.put("ad_extra_data", jSONObject.toString());
        } catch (Exception e) {
            vl.j(e);
        }
        return jSONObjectUp;
    }

    private void j(JSONObject jSONObject) {
        try {
            if (this.vl != 0) {
                String strOptString = jSONObject.optString("ad_extra_data");
                if (!TextUtils.isEmpty(strOptString)) {
                    JSONObject jSONObject2 = new JSONObject(strOptString);
                    if (jSONObject2.optInt("sdk_event_index") == 0) {
                        jSONObject2.put("sdk_event_index", this.vl);
                    }
                    if (jSONObject2.optInt("sdk_event_self_count") == 0) {
                        jSONObject2.put("sdk_event_self_count", com.bytedance.sdk.component.tl.xt.cw.j.j(this.m));
                    }
                    jSONObject2.put("create_ts", System.currentTimeMillis());
                    jSONObject2.put("csj_type", oq.i().nd() ? 1 : 0);
                    jSONObject2.put("sdk_boost_type", com.bytedance.sdk.openadsdk.core.r.j.r());
                    jSONObject2.put("sdk_session_id", com.bytedance.sdk.openadsdk.core.kt.xt.j);
                    if (!TextUtils.isEmpty(uf.g)) {
                        jSONObject2.put("wrong_stats_url", uf.g);
                    }
                    if (!TextUtils.isEmpty(uf.oq)) {
                        jSONObject2.put("wrong_applog_url", uf.oq);
                    }
                    com.bytedance.sdk.openadsdk.core.uf.j.j().j(jSONObject2);
                    jSONObject.put("ad_extra_data", jSONObject2.toString());
                    return;
                }
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("sdk_event_index", this.vl);
                jSONObject3.put("sdk_event_self_count", com.bytedance.sdk.component.tl.xt.cw.j.j(this.m));
                jSONObject3.put("sdk_session_id", com.bytedance.sdk.openadsdk.core.kt.xt.j);
                jSONObject3.put("csj_type", oq.i().nd() ? 1 : 0);
                jSONObject3.put("sdk_boost_type", com.bytedance.sdk.openadsdk.core.r.j.r());
                jSONObject3.put("create_ts", System.currentTimeMillis());
                if (!TextUtils.isEmpty(uf.g)) {
                    jSONObject3.put("wrong_stats_url", uf.g);
                }
                if (!TextUtils.isEmpty(uf.oq)) {
                    jSONObject3.put("wrong_applog_url", uf.oq);
                }
                com.bytedance.sdk.openadsdk.core.uf.j.j().j(jSONObject3);
                jSONObject.put("ad_extra_data", jSONObject3.toString());
            }
        } catch (Exception unused) {
        }
    }
}
