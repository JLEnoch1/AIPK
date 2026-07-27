package com.bytedance.sdk.gromore.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.cw;
import com.bytedance.sdk.openadsdk.mediation.xt.xt.xt;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private PluginValueSet j;
    private com.bytedance.sdk.openadsdk.mediation.xt.xt.j xt;

    public j(SparseArray<Object> sparseArray) {
        this.j = o95.i(sparseArray).k();
        this.xt = new com.bytedance.sdk.openadsdk.mediation.xt.xt.j(sparseArray);
    }

    public cw ae() {
        if (m() != null) {
            return m().jy();
        }
        return null;
    }

    public float cw() {
        return this.xt.tl();
    }

    public int g() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet.intValue(3);
        }
        return 0;
    }

    public int j() {
        return this.xt.m();
    }

    public xt m() {
        com.bytedance.sdk.openadsdk.mediation.xt.xt.j jVar = this.xt;
        if (jVar != null) {
            return jVar.l();
        }
        return null;
    }

    public float r() {
        return this.xt.g();
    }

    public Function<SparseArray<Object>, Object> tl() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return com.bytedance.sdk.openadsdk.p.cw.j(pluginValueSet.objectValue(8302, Object.class));
        }
        return null;
    }

    public String up() {
        return this.xt.r();
    }

    public int xt() {
        return this.xt.ae();
    }
}
