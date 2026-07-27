package com.bytedance.sdk.openadsdk.core.jy;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.sdk.component.utils.qv;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.az.j;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.rn.n;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.umeng.analytics.pro.cj;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f8147a;
    private JSONObject f;
    private WeakReference<xt> h;
    private com.bytedance.sdk.component.jy.cw kt;
    private Runnable l;
    private final n m;
    private String r;
    private String up;
    private com.bytedance.sdk.openadsdk.m.j v;
    private int j = 0;
    private volatile boolean xt = false;
    private int cw = -1;
    private String ae = "landingpage";
    private long tl = 0;
    private long g = 0;
    private long oq = 0;
    private long qv = 0;
    private long vl = 0;
    private boolean jy = false;
    private long ws = 0;
    private long az = 0;
    private long av = 0;
    private long i = -1;
    private boolean w = false;
    private AtomicInteger mi = new AtomicInteger(0);
    private boolean tj = false;
    private AtomicBoolean x = new AtomicBoolean(false);
    private boolean ch = false;
    private boolean s = true;
    private final Map<String, n.j> p = new ConcurrentHashMap();

    private static class j {
        private final AtomicInteger j;
        private final WeakReference<xt> xt;

        j(AtomicInteger atomicInteger, WeakReference<xt> weakReference) {
            this.j = atomicInteger;
            this.xt = weakReference;
        }

        @JavascriptInterface
        public String getUrl() {
            return "";
        }

        @JavascriptInterface
        public void readHtml(String str, String str2) {
        }

        @JavascriptInterface
        public void readPercent(String str) {
            int i = 0;
            try {
                int iIntValue = Float.valueOf(str).intValue();
                if (iIntValue > 100) {
                    i = 100;
                } else if (iIntValue >= 0) {
                    i = iIntValue;
                }
            } catch (Throwable unused) {
            }
            AtomicInteger atomicInteger = this.j;
            if (atomicInteger != null) {
                atomicInteger.set(i);
            }
            WeakReference<xt> weakReference = this.xt;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            this.xt.get().j(str);
        }
    }

    public interface xt {
        void j(String str);
    }

    public r(com.bytedance.sdk.openadsdk.core.tj.n nVar, com.bytedance.sdk.component.jy.cw cwVar) {
        this.m = nVar;
        this.kt = cwVar;
        if (cwVar != null) {
            cwVar.addJavascriptInterface(new j(this.mi, this.h), "JS_LANDING_PAGE_LOG_OBJ");
        }
        this.f8147a = System.currentTimeMillis();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        try {
            if (!TextUtils.isEmpty(com.bytedance.sdk.openadsdk.core.az.j.j) && this.m != null) {
                StringBuilder sb = new StringBuilder(com.bytedance.sdk.openadsdk.core.az.j.j);
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("cid", this.m.fs());
                jSONObject.putOpt(MediationConstant.EXTRA_ADID, this.m.so());
                jSONObject.put(MediationConstant.EXTRA_LOG_EXTRA, this.m.os());
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("web_init_time", this.av);
                jSONObject2.put("click_time", this.az);
                jSONObject2.put("web_url", this.m.yb());
                jSONObject.put("client_info", jSONObject2);
                com.bytedance.sdk.openadsdk.core.az.j.j(sb, "\"/** adInfo **/\"", jSONObject.toString());
                String string = sb.toString();
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                String strConcat = HXBridgeUtil.JAVASCRIPT_STR.concat(String.valueOf(string));
                com.bytedance.sdk.component.jy.cw cwVar = this.kt;
                if (cwVar != null) {
                    qv.j(cwVar, strConcat);
                }
            }
        } catch (Throwable th) {
            vl.cw(th.getMessage());
        }
    }

    public void ae() {
        com.bytedance.sdk.openadsdk.core.az.j.j jVarYa;
        com.bytedance.sdk.component.jy.cw cwVar;
        if (!(this.j == 2 && this.jy) || (jVarYa = v.xt().ya()) == null || (cwVar = this.kt) == null) {
            return;
        }
        jVarYa.j(cwVar.getWebView(), this.m);
    }

    public void m() {
        com.bytedance.sdk.component.jy.cw cwVar = this.kt;
        if (cwVar != null) {
            cwVar.removeJavascriptInterface("JS_LANDING_PAGE_LOG_OBJ");
        }
        this.kt = null;
        if (!this.x.get() && this.xt) {
            cw.cw(this.m, this.ae, System.currentTimeMillis() - this.ws);
        }
        this.l = null;
        if (this.p.isEmpty()) {
            return;
        }
        ws.j().xt(new com.bytedance.sdk.openadsdk.vl.j.j() { // from class: com.bytedance.sdk.openadsdk.core.jy.r.2
            @Override // com.bytedance.sdk.openadsdk.vl.j.j
            public com.bytedance.sdk.openadsdk.core.kt.j.j j() {
                com.bytedance.sdk.openadsdk.core.kt.j.xt xtVarJ = com.bytedance.sdk.openadsdk.core.kt.j.xt.xt().j("web_cache_hit_report");
                if (r.this.m != null) {
                    xtVarJ.m(r.this.m.ej());
                }
                JSONObject jSONObject = new JSONObject();
                JSONArray jSONArray = new JSONArray();
                for (n.j jVar : r.this.p.values()) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("url", jVar.cw());
                        jSONObject2.put("hit", jVar.r());
                        jSONObject2.put("miss", jVar.up());
                        jSONArray.put(jSONObject2);
                    } catch (JSONException unused) {
                    }
                }
                try {
                    jSONObject.put("hit_records", jSONArray);
                } catch (JSONException unused2) {
                }
                xtVarJ.xt(jSONObject.toString());
                return xtVarJ;
            }
        }, "web_cache_hit_report");
    }

    public r r(long j2) {
        this.i = j2;
        return this;
    }

    public Map<String, n.j> tl() {
        return this.p;
    }

    public void up() {
        if (this.s) {
            this.s = false;
            final JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(cj.r, this.f8147a);
                jSONObject.put(cj.s, System.currentTimeMillis());
                com.bytedance.sdk.openadsdk.up.j.j(jSONObject, this.m);
            } catch (JSONException e) {
                vl.j(e);
            }
            cw.j(this.m, "landingpage", "agg_stay_page", new com.bytedance.sdk.openadsdk.m.j.j() { // from class: com.bytedance.sdk.openadsdk.core.jy.r.1
                @Override // com.bytedance.sdk.openadsdk.m.j.j
                public void j(JSONObject jSONObject2) throws JSONException {
                    jSONObject2.put("ad_extra_data", jSONObject);
                }
            });
        }
        if (this.j == 2) {
            if (this.oq > 0 || !xt()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.g = jCurrentTimeMillis;
                long jMax = jCurrentTimeMillis - Math.max(this.tl, this.oq);
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("load_status", this.j);
                    jSONObject2.put("max_scroll_percent", this.mi.get());
                    jSONObject2.putOpt("render_type", "h5");
                    jSONObject2.putOpt("render_type_2", 0);
                } catch (JSONException unused) {
                }
                j("stay_page", jSONObject2, Math.min(jMax, TTAdConstant.AD_MAX_EVENT_TIME));
            }
        }
    }

    public com.bytedance.sdk.openadsdk.m.j cw() {
        return this.v;
    }

    public void j(xt xtVar) {
        this.h = new WeakReference<>(xtVar);
    }

    public void r() {
        this.tl = System.currentTimeMillis();
        if (this.ws == 0) {
            this.ws = System.currentTimeMillis();
        }
    }

    public boolean xt() {
        return this.ch;
    }

    public r cw(long j2) {
        this.av = j2;
        return this;
    }

    public void j(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.ae = str;
    }

    public r xt(boolean z) {
        this.tj = z;
        return this;
    }

    public r xt(long j2) {
        this.az = j2;
        return this;
    }

    public String j() {
        return this.ae;
    }

    public void xt(String str) {
        if (this.tj) {
            if ("load_finish".equals(str) && "landingpage".equals(this.ae)) {
                Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.r.3
                    @Override // java.lang.Runnable
                    public void run() {
                        r.this.g();
                    }
                };
                this.l = runnable;
                com.bytedance.sdk.openadsdk.core.az.j.j(new j.RunnableC0311j(runnable));
            }
            long j2 = this.vl - this.qv;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, this.cw);
                jSONObject.put("error_msg", this.r);
                jSONObject.put("error_url", this.up);
                jSONObject.putOpt("render_type", "h5");
                jSONObject.putOpt("render_type_2", 0);
                long j3 = this.az;
                if (j3 > 0) {
                    jSONObject.put("exp_duration", this.vl - j3);
                }
                long j4 = this.av;
                if (j4 > 0) {
                    jSONObject.put("web_duration", this.vl - j4);
                }
                long j5 = this.i;
                if (j5 >= 0) {
                    jSONObject.put("webview_duration", j5);
                }
            } catch (Exception unused) {
            }
            j(str, jSONObject, Math.min(j2, TTAdConstant.AD_MAX_EVENT_TIME));
        }
    }

    public void j(long j2) {
        this.oq = j2;
    }

    public void j(boolean z) {
        this.ch = z;
    }

    public void j(com.bytedance.sdk.openadsdk.m.j jVar) {
        this.v = jVar;
    }

    public void j(JSONObject jSONObject) {
        this.f = jSONObject;
    }

    public void j(WebView webView, int i) {
        if (this.qv == 0 && i > 0) {
            this.j = 1;
            this.qv = System.currentTimeMillis();
        } else {
            if (i != 100 || this.jy) {
                return;
            }
            this.jy = true;
            this.vl = System.currentTimeMillis();
            if (!"landingpage".equals(this.ae) || this.j == 3) {
                return;
            }
            xt("landingpage_load_hundred");
        }
    }

    public void j(WebView webView, String str, Bitmap bitmap) {
        com.bytedance.sdk.openadsdk.m.j jVar = this.v;
        if (jVar != null) {
            jVar.m();
        }
        if (this.xt) {
            return;
        }
        this.ws = System.currentTimeMillis();
        this.xt = true;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("render_type", "h5");
            jSONObject.putOpt("render_type_2", 0);
        } catch (Exception unused) {
        }
        j("load_start", jSONObject);
    }

    public void j(WebView webView) {
        com.bytedance.sdk.openadsdk.m.j jVar = this.v;
        if (jVar != null) {
            jVar.ae();
        }
        if (this.vl <= 0) {
            this.vl = System.currentTimeMillis();
        }
        if (webView != null && !this.w && this.tj) {
            this.w = true;
            qv.j(webView, "javascript:\n    function sendScroll() {\n        try {\n            var totalH = document.body.scrollHeight || document.documentElement.scrollHeight;\n            var clientH = window.innerHeight || document.documentElement.clientHeight;\n            var scrollH = document.body.scrollTop || document.documentElement.scrollTop;\n            var validH = scrollH + clientH;\n            var result = (validH / totalH * 100).toFixed(2);\n            console.log('LandingPageLogscroll status: (' + scrollH + '+' + clientH + ')/' + totalH + '=' + result);\n            window.JS_LANDING_PAGE_LOG_OBJ.readPercent(result);\n        } catch (e) {\n            console.log('sendScroll error' + e)\n        }\n    }\nsendScroll();\nwindow.addEventListener('scroll', function (e) {\n    sendScroll();\n});");
        }
        if (this.x.get()) {
            return;
        }
        if (this.j != 3) {
            this.j = 2;
        }
        this.x.set(true);
        this.tl = System.currentTimeMillis();
        if (this.j == 2) {
            xt("load_finish");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, this.cw);
            jSONObject.put("error_msg", this.r);
            jSONObject.put("error_url", this.up);
            jSONObject.putOpt("render_type", "h5");
            jSONObject.putOpt("render_type_2", 0);
        } catch (Exception unused) {
        }
        j("load_fail", jSONObject);
    }

    public void j(int i, String str, String str2, String str3) {
        com.bytedance.sdk.openadsdk.m.j jVar = this.v;
        if (jVar != null) {
            jVar.tl();
        }
        if (!(str3 != null && str3.startsWith("image")) && this.j != 2) {
            this.j = 3;
        }
        this.cw = i;
        this.r = str;
        this.up = str2;
    }

    private void j(String str, JSONObject jSONObject) {
        j(str, jSONObject, -1L);
    }

    private void j(String str, JSONObject jSONObject, long j2) {
        if (!this.tj || this.m == null || TextUtils.isEmpty(str)) {
            return;
        }
        JSONObject jSONObject2 = null;
        if (jSONObject != null) {
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.put("ad_extra_data", jSONObject.toString());
                    if (j2 > 0) {
                        jSONObject3.put("duration", j2);
                    }
                } catch (JSONException unused) {
                }
                jSONObject2 = jSONObject3;
            } catch (JSONException unused2) {
            }
        }
        cw.cw(this.m, this.ae, str, jSONObject2);
    }
}
