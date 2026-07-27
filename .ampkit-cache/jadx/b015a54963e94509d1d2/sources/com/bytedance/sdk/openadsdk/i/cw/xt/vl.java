package com.bytedance.sdk.openadsdk.i.cw.xt;

import android.util.SparseArray;
import defpackage.o95;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public abstract class vl implements Function<SparseArray<Object>, Object> {
    private SparseArray<Object> j;

    private SparseArray<Object> ae() {
        com.bytedance.sdk.openadsdk.i.r rVarJ = com.bytedance.sdk.openadsdk.i.r.j();
        rVarJ.j(230002, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.vl.1
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(vl.this.j());
            }
        }));
        rVarJ.j(230001, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Integer>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.vl.2
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Integer get() {
                return Integer.valueOf(vl.this.xt());
            }
        }));
        rVarJ.j(230003, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<String>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.vl.3
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public String get() {
                return vl.this.cw();
            }
        }));
        rVarJ.j(230004, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Double>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.vl.4
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Double get() {
                return Double.valueOf(vl.this.r());
            }
        }));
        rVarJ.j(230005, com.bytedance.sdk.openadsdk.i.cw.r.j((Supplier) new Supplier<Boolean>() { // from class: com.bytedance.sdk.openadsdk.i.cw.xt.vl.5
            @Override // java.util.function.Supplier
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public Boolean get() {
                return Boolean.valueOf(vl.this.up());
            }
        }));
        return rVarJ.xt();
    }

    public abstract String cw();

    public abstract int j();

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray != null && o95.i(sparseArray).k().intValue(-99999987) == -99999986) {
            return m();
        }
        return null;
    }

    public SparseArray<Object> m() {
        SparseArray<Object> sparseArray = this.j;
        if (sparseArray != null) {
            return sparseArray;
        }
        SparseArray<Object> sparseArrayAe = ae();
        this.j = sparseArrayAe;
        return sparseArrayAe;
    }

    public abstract double r();

    public abstract boolean up();

    public abstract int xt();
}
