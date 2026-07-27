package com.bytedance.sdk.openadsdk.core.jy;

import android.text.TextUtils;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.hh;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.rr;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class tl implements com.bytedance.sdk.openadsdk.m.j {
    private JSONArray ae;
    private Boolean cw;
    private boolean g;
    private String j;
    private volatile int jy;
    private JSONObject m;
    private int oq;
    private AtomicLong qv;
    private Boolean r;
    private JSONArray tl;
    private Boolean up;
    private JSONObject vl;
    private volatile boolean ws;
    private n xt;

    public tl(String str, n nVar, JSONObject jSONObject) {
        this.j = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.cw = bool;
        this.r = bool;
        this.up = bool;
        this.g = false;
        this.qv = new AtomicLong();
        this.jy = 0;
        this.ws = false;
        this.j = str;
        this.xt = nVar;
        this.m = jSONObject;
        this.ae = new JSONArray();
        this.tl = new JSONArray();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        if (this.up.booleanValue()) {
            return true;
        }
        return this.r.booleanValue() && this.cw.booleanValue();
    }

    @Override // com.bytedance.sdk.openadsdk.m.j
    public void av() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.25
                @Override // java.lang.Runnable
                public void run() {
                    if (tl.this.i() && !tl.this.g) {
                        if (tl.this.ae != null && tl.this.ae.length() != 0) {
                            try {
                                tl.this.m.put("native_switchBackgroundAndForeground", tl.this.ae);
                            } catch (Exception unused) {
                            }
                        }
                        if (tl.this.tl != null && tl.this.tl.length() != 0) {
                            try {
                                tl.this.m.put("intercept_source", tl.this.tl);
                            } catch (Exception unused2) {
                            }
                        }
                        HashMap map = new HashMap();
                        map.put("webview_time_track", tl.this.m);
                        oq.i().z();
                        cw.ae(tl.this.xt, tl.this.j, "webview_time_track", map);
                        tl.this.g = true;
                    }
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.j
    public void az() {
        this.cw = Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.xt
    public void jy() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.21
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "no_native_render", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    public void oq() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.14
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "native_endcard_close", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    public void qv() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.15
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl.this.j(jSONObject, "type", "native_enterBackground");
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.ae, jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    public void vl() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.16
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl.this.j(jSONObject, "type", "native_enterForeground");
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.ae, jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.cw
    public void ws() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.22
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "render_failed", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.r
    public void ae() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.10
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "webview_load_success", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.xt
    public void cw() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.27
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "native_render_start", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    public void g() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.13
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "native_endcard_show", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.r
    public void m() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.9
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "webview_load_start", (Object) jSONObject, false);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.j
    public void r(final String str) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.2
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.r
    public void tl() {
        xt((JSONObject) null);
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.j
    public void up(final String str) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.3
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, str, jSONObject);
                    if (tl.this.j.equals("splash_ad") || tl.this.j.equals("cache_splash_ad")) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.ch.j.j().j("ugen_render", "native_render_success", String.valueOf(jCurrentTimeMillis) + "0");
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.cw
    public void xt() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.12
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "render_success", jSONObject);
                    if (tl.this.j.equals("splash_ad") || tl.this.j.equals("cache_splash_ad")) {
                        return;
                    }
                    if (tl.this.m.optInt("webview_source", -1) == 2) {
                        vl.j(tl.this.j, "no count ENDCARD_SOURCE");
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.ch.j.j().j("ugen_render", "h5_render_success", String.valueOf(jCurrentTimeMillis) + "0");
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.r
    public void ae(final String str) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.20
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl.this.j(jSONObject, "jsb", str);
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "webview_jsb_end", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.j
    public void cw(final String str) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.30
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, str, jSONObject);
                    if (tl.this.j.equals("splash_ad") || tl.this.j.equals("cache_splash_ad")) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.ch.j.j().j("ugen_render", "native_render_success", String.valueOf(jCurrentTimeMillis) + "0");
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.r
    public void m(final String str) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.19
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl.this.j(jSONObject, "jsb", str);
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "webview_jsb_start", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    public void r() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.7
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "native_render_end", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.xt
    public void up() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.8
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "native_render_end", jSONObject);
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    JSONObject jSONObject2 = new JSONObject();
                    tl.this.j(jSONObject2, "ts", Long.valueOf(jCurrentTimeMillis2));
                    tl tlVar2 = tl.this;
                    tlVar2.j(tlVar2.m, "render_success", jSONObject2);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.j
    public void xt(final String str) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.29
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.j
    public void cw(final int i, final String str) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.4
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl.this.j(jSONObject, "code", Integer.valueOf(i));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, str, jSONObject);
                    if (tl.this.j.equals("splash_ad") || tl.this.j.equals("cache_splash_ad")) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.ch.j.j().j("ugen_render", "native_render_fail", String.valueOf(jCurrentTimeMillis) + "1");
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.cw
    public void j() {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.1
                @Override // java.lang.Runnable
                public void run() {
                    tl.this.qv.set(System.currentTimeMillis());
                    JSONObject jSONObject = new JSONObject();
                    tl tlVar = tl.this;
                    tlVar.j(jSONObject, "ts", Long.valueOf(tlVar.qv.get()));
                    tl tlVar2 = tl.this;
                    tlVar2.j(jSONObject, "render_sequence", Integer.valueOf(hh.xt(tlVar2.xt)));
                    tl tlVar3 = tl.this;
                    tlVar3.j(jSONObject, "render_timeout", Integer.valueOf(tlVar3.oq));
                    tl.this.j(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.up.up.j().up()));
                    tl.this.j(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.up.up.j().cw()));
                    rr rrVarAe = hh.ae(tl.this.xt);
                    if (rrVarAe != null) {
                        tl.this.j(jSONObject, "rule_id", rrVarAe.tl());
                    } else {
                        tl.this.j(jSONObject, "rule_id", "0");
                    }
                    tl tlVar4 = tl.this;
                    tlVar4.j(tlVar4.m, "render_start", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.j
    public void r(final JSONObject jSONObject) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.24
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject2;
                    if (tl.this.m == null || (jSONObject2 = jSONObject) == null) {
                        return;
                    }
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        tl tlVar = tl.this;
                        tlVar.j(tlVar.m, next, jSONObject.opt(next));
                    }
                    tl.this.r = Boolean.TRUE;
                    tl.this.av();
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.j
    public void xt(final int i, final String str) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.31
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl.this.j(jSONObject, "code", Integer.valueOf(i));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, str, jSONObject);
                    if (tl.this.j.equals("splash_ad") || tl.this.j.equals("cache_splash_ad")) {
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.ch.j.j().j("ugen_render", "native_render_fail", String.valueOf(jCurrentTimeMillis) + "1");
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.cw
    public void cw(final JSONObject jSONObject) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.23
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    tl.this.j(jSONObject2, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "render_did_finish", jSONObject2);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.cw
    public void j(final int i, final String str) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.26
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl.this.j(jSONObject, "code", Integer.valueOf(i));
                    String str2 = str;
                    if (str2 != null) {
                        tl.this.j(jSONObject, MediationConstant.KEY_REASON, str2);
                    }
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "render_error", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    public void xt(final JSONObject jSONObject) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.11
                @Override // java.lang.Runnable
                public void run() {
                    JSONObject jSONObject2 = jSONObject;
                    if (jSONObject2 == null) {
                        jSONObject2 = new JSONObject();
                    }
                    tl.this.j(jSONObject2, "ts", Long.valueOf(System.currentTimeMillis()));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "webview_load_error", jSONObject2);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.j
    public void j(final String str) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.28
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.r
    public void xt(final String str, final long j, final long j2, final int i) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.18
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str) || j2 < j) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "start_ts", Long.valueOf(j));
                    tl.this.j(jSONObject, "end_ts", Long.valueOf(j2));
                    tl.this.j(jSONObject, "intercept_type", Integer.valueOf(i));
                    tl.this.j(jSONObject, "type", "intercept_js");
                    tl.this.j(jSONObject, "url", str);
                    tl.this.j(jSONObject, "duration", Long.valueOf(j2 - j));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.tl, jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.j
    public void j(final JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.5
                @Override // java.lang.Runnable
                public void run() {
                    tl.this.j(jSONObject, "ts", Long.valueOf(System.currentTimeMillis()));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "render_exception", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.j
    public void xt(boolean z) {
        try {
            if (!this.ws && this.xt != null) {
                this.ws = true;
                if (hh.xt(this.xt) == 0 && this.jy != 0) {
                    if (this.vl == null) {
                        this.vl = new JSONObject();
                    }
                    this.vl.put("render_sequence", hh.xt(this.xt));
                    this.vl.put("render_control", hh.j(this.xt));
                    this.vl.put("fetch_tpl_time_out", v.xt().j(this.j, hh.xt(this.xt)));
                    this.vl.put("req_id", this.xt.ej());
                    this.vl.put(MediationConstant.EXTRA_ADID, this.xt.fs());
                    this.vl.put("ad_slot_type", uf.tl(this.xt));
                    if (z) {
                        this.vl.put("webview_time_cost", System.currentTimeMillis() - this.qv.get());
                        this.vl.put("webview_result", 2);
                    }
                    ws.j().j(this.vl);
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.r
    public void j(final int i) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.6
                @Override // java.lang.Runnable
                public void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "ts", Long.valueOf(jCurrentTimeMillis));
                    tl.this.j(jSONObject, "isWebViewCache", Integer.valueOf(i));
                    if (tl.this.xt != null) {
                        if (hh.tl(tl.this.xt)) {
                            tl.this.j(jSONObject, "engine_version", "v3");
                        } else {
                            tl.this.j(jSONObject, "engine_version", "v1");
                        }
                    }
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.m, "before_webview_request", jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    protected tl() {
        this.j = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.cw = bool;
        this.r = bool;
        this.up = bool;
        this.g = false;
        this.qv = new AtomicLong();
        this.jy = 0;
        this.ws = false;
    }

    @Override // com.bytedance.sdk.openadsdk.m.r.r
    public void j(final String str, final long j, final long j2, final int i) {
        try {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.jy.tl.17
                @Override // java.lang.Runnable
                public void run() {
                    if (TextUtils.isEmpty(str) || j2 < j) {
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    tl.this.j(jSONObject, "start_ts", Long.valueOf(j));
                    tl.this.j(jSONObject, "end_ts", Long.valueOf(j2));
                    tl.this.j(jSONObject, "intercept_type", Integer.valueOf(i));
                    tl.this.j(jSONObject, "type", "intercept_html");
                    tl.this.j(jSONObject, "url", str);
                    tl.this.j(jSONObject, "duration", Long.valueOf(j2 - j));
                    tl tlVar = tl.this;
                    tlVar.j(tlVar.tl, jSONObject);
                }
            });
        } catch (Throwable th) {
            vl.xt("WebviewTimeTrack", th.getMessage());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.j
    public void j(boolean z) {
        this.up = Boolean.valueOf(z);
    }

    @Override // com.bytedance.sdk.openadsdk.m.j
    public void j(boolean z, int i) {
        try {
            if (this.vl == null) {
                this.vl = new JSONObject();
            }
            this.vl.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, i);
            this.vl.put("webview_time_cost", System.currentTimeMillis() - this.qv.get());
            this.vl.put("webview_result", z ? 0 : 1);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.m.j
    public void j(int i, int i2, String str) {
        try {
            this.jy = i;
            if (this.vl == null) {
                this.vl = new JSONObject();
            }
            this.vl.put("render_type", i);
            this.vl.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, i2);
        } catch (Exception e) {
            vl.j(e);
        }
    }

    public void xt(int i) {
        this.oq = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(JSONObject jSONObject, String str, Object obj, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception e) {
                vl.xt("WebviewTimeTrack", e.getMessage());
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    public void j(JSONObject jSONObject, String str, Object obj) {
        j(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(JSONArray jSONArray, Object obj) {
        if (jSONArray == null || jSONArray.length() >= 10) {
            return;
        }
        try {
            jSONArray.put(obj);
        } catch (Exception e) {
            vl.xt("WebviewTimeTrack", e.getMessage());
        }
    }
}
