package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.embedapplog.up;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.netease.nimlib.sdk.SDKOptions;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private AtomicBoolean cw;
    private volatile String j;
    private final AtomicBoolean r;
    private String xt;

    private static final class j {
        static final m j = new m();
    }

    private void tl() {
        final boolean zTl = oq.i().tl();
        boolean zG = oq.i().g();
        com.bytedance.embedapplog.j.j(zTl && !zG);
        final boolean zQv = oq.i().qv();
        com.bytedance.embedapplog.j.j(new com.bytedance.embedapplog.up() { // from class: com.bytedance.sdk.openadsdk.core.m.2
            @Override // com.bytedance.embedapplog.up
            public void j(up.j jVar) {
                if (jVar != null) {
                    com.bytedance.sdk.openadsdk.core.rn.f.j(jVar.j);
                }
                if (zQv || !zTl || m.this.cw.get()) {
                    return;
                }
                m.this.j(new com.bytedance.sdk.openadsdk.av.r(jVar));
            }
        });
        if (zG) {
            com.bytedance.sdk.component.utils.tl.j().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.m.3
                @Override // java.lang.Runnable
                public void run() {
                    m.this.j(new com.bytedance.sdk.openadsdk.av.r(com.bytedance.sdk.openadsdk.core.rn.f.cw(com.bytedance.sdk.openadsdk.core.rn.f.j(false))));
                }
            });
        } else {
            if (zQv || !zTl) {
                return;
            }
            com.bytedance.sdk.component.utils.tl.j().postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.m.4
                @Override // java.lang.Runnable
                public void run() {
                    if (m.this.cw.get()) {
                        return;
                    }
                    m.this.j(new com.bytedance.sdk.openadsdk.av.r("timeout"));
                }
            }, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
        }
    }

    public String ae() {
        return "unionser_slardar_applog";
    }

    public String cw() {
        if (TextUtils.isEmpty(this.j)) {
            this.j = com.bytedance.embedapplog.j.tl();
            com.bytedance.sdk.openadsdk.tools.xt.cw(16, this.j);
            com.bytedance.sdk.openadsdk.core.cw.r.j().vl(this.j == null ? "" : this.j);
        }
        return this.j;
    }

    public int hashCode() {
        return super.hashCode();
    }

    public String m() {
        return "164362";
    }

    public String r() {
        if (TextUtils.isEmpty(this.xt)) {
            this.xt = com.bytedance.embedapplog.j.oq();
        }
        return this.xt;
    }

    public String up() {
        return (String) com.bytedance.embedapplog.j.j("sdk_version_name", "");
    }

    private m() {
        this.j = null;
        this.xt = null;
        this.cw = new AtomicBoolean(false);
        this.r = new AtomicBoolean(false);
        j(v.getContext());
    }

    public void xt() {
        if (!oq.i().g()) {
            com.bytedance.embedapplog.j.j(oq.i().tl());
            com.bytedance.embedapplog.j.j();
        } else {
            if (this.r.get()) {
                return;
            }
            this.r.set(true);
            new com.bytedance.sdk.openadsdk.core.r.xt("device_acquire_od").j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.m.6
                @Override // java.lang.Runnable
                public void run() {
                    if (m.this.r != null) {
                        m.this.r.set(false);
                    }
                }
            }).xt(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.m.5
                @Override // java.lang.Runnable
                public void run() {
                    com.bytedance.embedapplog.j.j(oq.i().tl());
                    com.bytedance.embedapplog.j.j();
                    if (m.this.r != null) {
                        m.this.r.set(false);
                    }
                }
            });
        }
    }

    private void j(Context context) {
        final com.bytedance.sdk.openadsdk.i.cw.cw.r rVarW = oq.i().w();
        com.bytedance.embedapplog.tl tlVar = new com.bytedance.embedapplog.tl("164362", "unionser_slardar_applog");
        if (rVarW != null) {
            boolean zCw = rVarW.cw();
            tlVar.xt(zCw);
            if (!zCw) {
                tlVar.xt(rVarW.oq());
            }
            tlVar.j(rVarW.r());
            if (h.xt >= 4600) {
                tlVar.cw(rVarW.m());
                if (h.m() && h.xt >= 4900) {
                    tlVar.j(rVarW.ws());
                }
            }
        }
        tlVar.r(!com.bytedance.sdk.openadsdk.core.r.j.cw());
        tlVar.j(new com.bytedance.embedapplog.ae() { // from class: com.bytedance.sdk.openadsdk.core.m.1
            @Override // com.bytedance.embedapplog.ae
            public boolean cw() {
                return v.xt().gq();
            }

            @Override // com.bytedance.embedapplog.ae
            public String j() {
                com.bytedance.sdk.openadsdk.i.cw.cw.r rVar = rVarW;
                if (rVar == null || rVar.r()) {
                    return com.bytedance.sdk.openadsdk.av.xt.j();
                }
                return null;
            }

            @Override // com.bytedance.embedapplog.ae
            public Looper m() {
                return com.bytedance.sdk.component.utils.tl.j().getLooper();
            }

            @Override // com.bytedance.embedapplog.ae
            public boolean r() {
                return com.bytedance.sdk.openadsdk.core.rn.az.j();
            }

            @Override // com.bytedance.embedapplog.ae
            public Looper up() {
                return com.bytedance.sdk.component.utils.tl.j().getLooper();
            }

            @Override // com.bytedance.embedapplog.ae
            public String xt() {
                return kt.v();
            }

            @Override // com.bytedance.embedapplog.ae
            public String j(Context context2) {
                return com.bytedance.sdk.component.utils.i.xt(context2);
            }

            @Override // com.bytedance.embedapplog.ae
            public String j(String str) {
                return com.bytedance.sdk.openadsdk.core.rn.ch.xt(str);
            }

            @Override // com.bytedance.embedapplog.ae
            public JSONObject j(JSONObject jSONObject) {
                if (jSONObject != null) {
                    JSONArray jSONArrayTl = com.bytedance.sdk.openadsdk.core.rn.oq.tl();
                    try {
                        if (jSONArrayTl.length() != 0) {
                            jSONObject.put("ipv6_list", jSONArrayTl);
                        }
                    } catch (Exception unused) {
                    }
                }
                return jSONObject;
            }
        });
        tlVar.xt(0);
        tl();
        com.bytedance.embedapplog.j.j(context, tlVar);
        HashMap map = new HashMap();
        String strF = oq.i().f();
        map.put("host_appid", TextUtils.isEmpty(strF) ? "164362" : strF);
        map.put("is_plugin", Boolean.valueOf(h.j()));
        map.put("sdk_version", "7.0.1.2");
        map.put(PluginConstants.KEY_PLUGIN_VERSION, "7.0.1.2");
        map.put("sdk_api_version", h.cw);
        map.put("channel", h.up());
        if (v.xt().w()) {
            map.put("use_apm_sdk", "1");
        }
        com.bytedance.embedapplog.j.j((HashMap<String, Object>) map);
    }

    public static void xt(String str, JSONObject jSONObject) {
        com.bytedance.embedapplog.j.j(str, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.openadsdk.av.r rVar) {
        this.cw.set(true);
        com.bytedance.sdk.openadsdk.core.rn.f.j(rVar);
    }

    public static m j() {
        return j.j;
    }

    public void j(String str, JSONObject jSONObject) {
        if (TextUtils.isEmpty(str) || jSONObject == null) {
            return;
        }
        com.bytedance.embedapplog.j.xt(str, jSONObject);
    }
}
