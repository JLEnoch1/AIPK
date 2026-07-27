package com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ae extends cw {
    private SparseArray<Object> j;

    private SparseArray<Object> j() {
        return com.bytedance.sdk.openadsdk.i.r.j(super.values()).xt();
    }

    public abstract void destroy();

    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.cw
    public SparseArray<Object> values() {
        SparseArray<Object> sparseArray = this.j;
        if (sparseArray != null) {
            return sparseArray;
        }
        SparseArray<Object> sparseArrayJ = j();
        this.j = sparseArrayJ;
        return sparseArrayJ;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.cw, java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        if (iIntValue == -99999986) {
            return values();
        }
        if (iIntValue != 270007) {
            return super.apply(sparseArray);
        }
        destroy();
        return null;
    }
}
