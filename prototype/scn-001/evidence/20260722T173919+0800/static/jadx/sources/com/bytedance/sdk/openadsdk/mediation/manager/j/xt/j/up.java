package com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class up extends cw {
    private SparseArray<Object> j;

    private SparseArray<Object> j() {
        com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j(super.values());
        rVarJ.j(270008, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.up.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(up.this.hasDislike());
            }
        }));
        rVarJ.j(270011, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.up.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(up.this.isExpress());
            }
        }));
        return rVarJ.xt();
    }

    public abstract boolean hasDislike();

    public abstract boolean isExpress();

    public abstract void onPause();

    public abstract void onResume();

    public abstract void setShakeViewListener(com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.m mVar);

    public abstract void setUseCustomVideo(boolean z);

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.cw, java.util.function.Function
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        switch (iIntValue) {
            case -99999986:
                SparseArray<Object> sparseArray2 = this.j;
                if (sparseArray2 != null) {
                    return sparseArray2;
                }
                SparseArray<Object> sparseArrayJ = j();
                this.j = sparseArrayJ;
                return sparseArrayJ;
            case 270009:
                setUseCustomVideo(pluginValueSetK.booleanValue(0));
                return null;
            case 270010:
                setShakeViewListener(new com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.m((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 271048:
                onResume();
                return null;
            case 271049:
                onPause();
                return null;
            default:
                return super.apply(sparseArray);
        }
    }
}
