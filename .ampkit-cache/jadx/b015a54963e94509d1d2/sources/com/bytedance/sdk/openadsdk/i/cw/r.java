package com.bytedance.sdk.openadsdk.i.cw;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bykv.vk.openvk.api.proto.ValueSet;
import defpackage.o95;
import defpackage.ua5;
import defpackage.xy4;
import java.util.function.Function;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes3.dex */
public class r {
    public static <T> Object j(final Supplier<T> supplier) {
        return j(ua5.a().c()) ? new ValueSet.ValueGetter<Object>() { // from class: com.bytedance.sdk.openadsdk.i.cw.r.1
            /* JADX WARN: Type inference failed for: r0v1, types: [T, java.lang.Object] */
            @Override // com.bykv.vk.openvk.api.proto.ValueSet.ValueGetter, java.util.function.Supplier
            public T get() {
                return supplier.get();
            }
        } : supplier;
    }

    public static boolean j(int i) {
        return i >= 6803 && i < 7000;
    }

    public static boolean xt(int i) {
        return i >= 7000;
    }

    public static Object j(SparseArray<Object> sparseArray) {
        return j(ua5.a().c()) ? xy4.j(sparseArray).k() : sparseArray;
    }

    public static PluginValueSet j(int i, PluginValueSet pluginValueSet) {
        if (j(ua5.a().c())) {
            return o95.i(((ValueSet) pluginValueSet.objectValue(i, ValueSet.class)).sparseArray()).k();
        }
        return o95.i((SparseArray) pluginValueSet.objectValue(i, SparseArray.class)).k();
    }

    public static Object j(Object obj) {
        return (ua5.a().c() < 6803 || ua5.a().c() >= 6900 || !(obj instanceof Function)) ? obj : new com.bytedance.sdk.openadsdk.i.xt.j.j((Function) obj);
    }
}
