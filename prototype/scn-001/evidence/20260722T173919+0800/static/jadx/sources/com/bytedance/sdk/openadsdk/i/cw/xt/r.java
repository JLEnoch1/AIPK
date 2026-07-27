package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class r implements Function<SparseArray<Object>, Object> {
    private SparseArray<Object> j;

    private SparseArray<Object> cw() {
        com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j();
        rVarJ.j(243001, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<List<m>>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.r.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public List<m> get() {
                return r.this.j();
            }
        }));
        return rVarJ.xt();
    }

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
        return xt();
    }

    public abstract List<m> j();

    public SparseArray<Object> xt() {
        SparseArray<Object> sparseArray = this.j;
        if (sparseArray != null) {
            return sparseArray;
        }
        SparseArray<Object> sparseArrayCw = cw();
        this.j = sparseArrayCw;
        return sparseArrayCw;
    }
}
