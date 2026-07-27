package com.bytedance.sdk.openadsdk.i;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import defpackage.o95;
import defpackage.ua5;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public static SparseArray<Object> j(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return new SparseArray<>();
        }
        Object objApply = function.apply(r.j().j(-99999986).j(SparseArray.class).xt());
        return objApply instanceof SparseArray ? (SparseArray) objApply : new SparseArray<>();
    }

    public static boolean j(int i) {
        return i >= 6803 && i < 7000;
    }

    public static PluginValueSet xt(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return o95.a().k();
        }
        Object objApply = ((function instanceof Supplier) && j(ua5.a().c())) ? ((Supplier) function).get() : function.apply(r.j().j(-99999986).j(SparseArray.class).xt());
        return objApply instanceof SparseArray ? o95.i((SparseArray) objApply).k() : o95.a().k();
    }
}
