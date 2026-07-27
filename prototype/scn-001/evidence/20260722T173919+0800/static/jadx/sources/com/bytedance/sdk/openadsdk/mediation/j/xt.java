package com.bytedance.sdk.openadsdk.mediation.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends j {
    private final Bridge j;

    public xt(Bridge bridge) {
        this.j = bridge == null ? xy4.d : bridge;
    }

    public static Function<SparseArray<Object>, Object> j(Object obj) {
        if (obj instanceof Function) {
            return (Function) obj;
        }
        if (obj instanceof Bridge) {
            return new xt((Bridge) obj);
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.j.j
    public <T> T applyFunction(int i, ValueSet valueSet, Class<T> cls) {
        return (T) this.j.call(i, valueSet, cls);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.j.j
    public SparseArray<Object> get() {
        if (this.j.values() == null) {
            return null;
        }
        SparseArray<Object> sparseArray = this.j.values().sparseArray();
        return sparseArray == null ? new SparseArray<>() : sparseArray;
    }
}
