package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class oq extends jy {
    private SparseArray<Object> j;

    private SparseArray<Object> s() {
        com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j(super.u_());
        rVarJ.j(160001, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Double>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.oq.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Double get() {
                return Double.valueOf(oq.this.j());
            }
        }));
        rVarJ.j(160002, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<com.bytedance.sdk.openadsdk.v.j.xt.xt.j>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.oq.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public com.bytedance.sdk.openadsdk.v.j.xt.xt.j get() {
                return oq.this.xt();
            }
        }));
        rVarJ.j(160003, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.oq.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(oq.this.cw());
            }
        }));
        rVarJ.j(160004, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.oq.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(oq.this.r());
            }
        }));
        return rVarJ.xt();
    }

    public abstract int cw();

    public abstract double j();

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy, com.bytedance.sdk.openadsdk.i.cw.xt.tl, java.util.function.Function
    /* JADX INFO: renamed from: j */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        PluginValueSet pluginValueSetK = o95.i(sparseArray).k();
        int iIntValue = pluginValueSetK.intValue(-99999987);
        pluginValueSetK.objectValue(-99999985, Class.class);
        switch (iIntValue) {
            case -99999986:
                return u_();
            case 140111:
                Function function = (Function) pluginValueSetK.objectValue(0, Function.class);
                j(pluginValueSetK.intValue(1) == 1 ? new com.bytedance.sdk.openadsdk.mediation.ad.j.xt.j.up(function) : new com.bytedance.sdk.openadsdk.ch.j.xt.j.cw(function));
                return null;
            case 160101:
                j(new com.bytedance.sdk.openadsdk.v.j.xt.j.j((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            case 160102:
                j(new com.bytedance.sdk.openadsdk.v.j.xt.j.xt((Function) pluginValueSetK.objectValue(0, Function.class)));
                return null;
            default:
                return super.apply(sparseArray);
        }
    }

    public abstract void j(com.bytedance.sdk.openadsdk.v.j.xt.j.j jVar);

    public abstract void j(com.bytedance.sdk.openadsdk.v.j.xt.j.xt xtVar);

    public abstract int r();

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.jy
    public SparseArray<Object> u_() {
        SparseArray<Object> sparseArray = this.j;
        if (sparseArray != null) {
            return sparseArray;
        }
        SparseArray<Object> sparseArrayS = s();
        this.j = sparseArrayS;
        return sparseArrayS;
    }

    public abstract com.bytedance.sdk.openadsdk.v.j.xt.xt.j xt();
}
