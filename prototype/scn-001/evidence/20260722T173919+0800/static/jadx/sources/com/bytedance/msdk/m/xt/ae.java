package com.bytedance.msdk.m.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.List;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends com.bytedance.sdk.openadsdk.core.wq.r implements Supplier<SparseArray<Object>> {
    private com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.xt j;

    public ae(com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.xt xtVar) {
        this.j = xtVar;
    }

    @Override // java.util.function.Supplier
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public SparseArray<Object> get() {
        PluginValueSet pluginValueSetCw = cw();
        if (pluginValueSetCw != null) {
            return pluginValueSetCw.sparseArray();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) cw().sparseArray();
        }
        return null;
    }

    public PluginValueSet cw() {
        o95 o95VarA = o95.a();
        o95VarA.f(8476, r());
        o95VarA.f(8477, up());
        o95VarA.h(8478, m());
        o95VarA.h(8027, j());
        o95VarA.h(8028, xt());
        return o95VarA.k();
    }

    public boolean j() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.r();
        }
        return false;
    }

    public boolean m() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.cw();
        }
        return true;
    }

    public List<String> r() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.j();
        }
        return null;
    }

    public List<String> up() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.xt();
        }
        return null;
    }

    public boolean xt() {
        com.bytedance.sdk.openadsdk.mediation.init.j.xt.j.xt xtVar = this.j;
        if (xtVar != null) {
            return xtVar.up();
        }
        return true;
    }
}
