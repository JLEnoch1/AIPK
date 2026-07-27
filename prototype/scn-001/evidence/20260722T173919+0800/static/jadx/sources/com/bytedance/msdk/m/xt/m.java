package com.bytedance.msdk.m.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public class m extends com.bytedance.sdk.openadsdk.core.wq.r implements Supplier<SparseArray<Object>> {
    private com.bytedance.sdk.openadsdk.i.cw.cw.cw j;

    public m(com.bytedance.sdk.openadsdk.i.cw.cw.cw cwVar) {
        this.j = cwVar;
    }

    @Override // com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == -99999986) {
            return (T) j().sparseArray();
        }
        return null;
    }

    public PluginValueSet j() {
        o95 o95VarA = o95.a();
        com.bytedance.sdk.openadsdk.i.cw.cw.cw cwVar = this.j;
        o95VarA.c(8481, cwVar != null ? cwVar.j() : 0.0d);
        com.bytedance.sdk.openadsdk.i.cw.cw.cw cwVar2 = this.j;
        o95VarA.c(8482, cwVar2 != null ? cwVar2.xt() : 0.0d);
        return o95VarA.k();
    }

    @Override // java.util.function.Supplier
    /* JADX INFO: renamed from: xt, reason: merged with bridge method [inline-methods] */
    public SparseArray<Object> get() {
        PluginValueSet pluginValueSetJ = j();
        if (pluginValueSetJ != null) {
            return pluginValueSetJ.sparseArray();
        }
        return null;
    }
}
