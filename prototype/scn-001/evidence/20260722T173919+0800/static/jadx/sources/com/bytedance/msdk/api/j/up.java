package com.bytedance.msdk.api.j;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class up implements r {
    private Map<String, Object> cw;
    private com.bytedance.sdk.openadsdk.mediation.xt.xt.j j;
    private int r;
    private PluginValueSet up;
    private com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xt;
    private int m = -1;
    private String ae = "";

    public up(int i, PluginValueSet pluginValueSet) {
        if (pluginValueSet == null) {
            com.bytedance.msdk.j.up.cw.xt("AdLinkInfo", "valueset is null");
            return;
        }
        this.up = pluginValueSet;
        this.r = i;
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = new com.bytedance.sdk.openadsdk.mediation.xt.xt.j(pluginValueSet.sparseArray());
        this.j = jVar;
        this.xt = jVar.l();
    }

    @Override // com.bytedance.msdk.api.j.r
    public int a() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        if (jVar != null) {
            return jVar.vl();
        }
        return 1;
    }

    @Override // com.bytedance.msdk.api.j.r
    public boolean av() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        if (jVar != null) {
            return jVar.qv();
        }
        return false;
    }

    @Override // com.bytedance.msdk.api.j.r
    public float az() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        if (jVar != null) {
            return jVar.g();
        }
        return 0.0f;
    }

    @Override // com.bytedance.msdk.api.j.r
    public Map<String, Object> c() {
        Map<String, Object> map = this.cw;
        if (map != null) {
            return map;
        }
        if (this.xt != null) {
            this.cw = new ConcurrentHashMap();
            Map<String, Object> mapM = this.xt.m();
            if (mapM != null && mapM.size() > 0) {
                for (Map.Entry<String, Object> entry : mapM.entrySet()) {
                    if (entry.getKey() != null && entry.getValue() != null) {
                        this.cw.put(entry.getKey(), entry.getValue());
                    }
                }
            }
        }
        if (this.cw == null) {
            this.cw = new ConcurrentHashMap();
        }
        return this.cw;
    }

    @Override // com.bytedance.msdk.api.j.r
    public int ch() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        if (jVar != null) {
            return jVar.m();
        }
        return 0;
    }

    @Override // com.bytedance.msdk.api.j.r
    public boolean ed() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVar = this.xt;
        if (xtVar != null) {
            return xtVar.ae();
        }
        return false;
    }

    @Override // com.bytedance.msdk.api.j.r
    public int f() {
        return this.r;
    }

    @Override // com.bytedance.msdk.api.j.r
    public void g(int i) {
        this.r = i;
    }

    @Override // com.bytedance.msdk.api.j.r
    public String gq() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        return jVar != null ? jVar.ws() : "";
    }

    @Override // com.bytedance.msdk.api.j.r
    public SparseArray<Object> gx() {
        PluginValueSet pluginValueSet = this.up;
        if (pluginValueSet != null) {
            return pluginValueSet.sparseArray();
        }
        return null;
    }

    @Override // com.bytedance.msdk.api.j.r
    public int h() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVar;
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        int iCh = jVar != null ? jVar.ch() : 0;
        return (iCh != 0 || (xtVar = this.xt) == null) ? iCh : xtVar.az();
    }

    @Override // com.bytedance.msdk.api.j.r
    public int i() {
        return this.m;
    }

    @Override // com.bytedance.msdk.api.j.r
    public boolean kt() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVar = this.xt;
        if (xtVar != null) {
            return xtVar.xt();
        }
        return false;
    }

    @Override // com.bytedance.msdk.api.j.r
    public boolean l() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        if (jVar != null) {
            return jVar.oq();
        }
        return false;
    }

    @Override // com.bytedance.msdk.api.j.r
    public String la() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        return jVar != null ? jVar.jy() : "";
    }

    @Override // com.bytedance.msdk.api.j.r
    public boolean mi() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVar = this.xt;
        if (xtVar != null) {
            return xtVar.j();
        }
        return false;
    }

    @Override // com.bytedance.msdk.api.j.r
    public String nd() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        if (jVar != null) {
            return jVar.p();
        }
        return null;
    }

    @Override // com.bytedance.msdk.api.j.r
    public String p() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVar;
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        String strX = jVar != null ? jVar.x() : "";
        return (!TextUtils.isEmpty(strX) || (xtVar = this.xt) == null) ? strX : xtVar.ws();
    }

    @Override // com.bytedance.msdk.api.j.r
    public void r(String str) {
        this.ae = str;
    }

    @Override // com.bytedance.msdk.api.j.r
    public boolean rh() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        if (jVar != null) {
            return jVar.a();
        }
        return false;
    }

    @Override // com.bytedance.msdk.api.j.r
    public int rn() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        if (jVar != null) {
            return jVar.az();
        }
        return 0;
    }

    @Override // com.bytedance.msdk.api.j.r
    public int s() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        if (jVar != null) {
            return jVar.ae();
        }
        return 0;
    }

    @Override // com.bytedance.msdk.api.j.r
    public com.bytedance.sdk.openadsdk.mediation.xt.xt.j tj() {
        return this.j;
    }

    @Override // com.bytedance.msdk.api.j.r
    public void tl(int i) {
        this.m = i;
    }

    @Override // com.bytedance.msdk.api.j.r
    public String uf() {
        Map<String, Object> mapM;
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVar = this.xt;
        if (xtVar == null || (mapM = xtVar.m()) == null) {
            return "";
        }
        Object obj = mapM.get("testToolSlotId");
        return obj instanceof String ? (String) obj : "";
    }

    @Override // com.bytedance.msdk.api.j.r
    public String v() {
        if (!TextUtils.isEmpty(this.ae)) {
            return this.ae;
        }
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        return jVar != null ? jVar.r() : "";
    }

    @Override // com.bytedance.msdk.api.j.r
    public boolean w() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVar = this.xt;
        if (xtVar != null) {
            return xtVar.g();
        }
        return false;
    }

    @Override // com.bytedance.msdk.api.j.r
    public boolean wq() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVar = this.xt;
        if (xtVar != null) {
            return xtVar.cw();
        }
        return false;
    }

    @Override // com.bytedance.msdk.api.j.r
    public float ws() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.j;
        if (jVar != null) {
            return jVar.tl();
        }
        return 0.0f;
    }

    @Override // com.bytedance.msdk.api.j.r
    public String x() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.xt xtVar = this.xt;
        return xtVar != null ? xtVar.tl() : "";
    }
}
