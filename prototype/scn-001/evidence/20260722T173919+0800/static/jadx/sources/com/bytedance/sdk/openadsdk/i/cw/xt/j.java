package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements Function<SparseArray<Object>, Object> {
    private PluginValueSet j;

    private PluginValueSet r() {
        o95 o95VarA = o95.a();
        o95VarA.f(263001, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Object>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.j.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(j.this.j());
            }
        }));
        o95VarA.f(263002, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.j.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return j.this.xt();
            }
        }));
        return o95VarA.k();
    }

    public PluginValueSet cw() {
        PluginValueSet pluginValueSet = this.j;
        if (pluginValueSet != null) {
            return pluginValueSet;
        }
        PluginValueSet pluginValueSetR = r();
        this.j = pluginValueSetR;
        return pluginValueSetR;
    }

    public abstract int j();

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        if (iIntValue != -99999986) {
            return null;
        }
        return cw().sparseArray();
    }

    public abstract String xt();
}
