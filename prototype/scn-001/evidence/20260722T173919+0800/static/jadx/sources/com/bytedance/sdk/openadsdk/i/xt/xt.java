package com.bytedance.sdk.openadsdk.i.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.ValueSet;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements Bridge {
    private final Function<SparseArray<Object>, Object> j;

    public xt(Function<SparseArray<Object>, Object> function) {
        this.j = function;
    }

    @Override // com.bykv.vk.openvk.api.proto.Caller
    public <T> T call(int i, ValueSet valueSet, Class<T> cls) {
        if (i == -99999977) {
            if (this.j instanceof cw) {
                T t = (T) this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(-99999977).j(Bridge.class).xt());
                if (t instanceof Bridge) {
                    return t;
                }
            }
            return (T) this.j;
        }
        if (this.j == null) {
            return null;
        }
        j jVar = new j(valueSet);
        jVar.put(-99999987, Integer.valueOf(i));
        jVar.put(-99999985, cls);
        T t2 = (T) com.bytedance.sdk.openadsdk.i.xt.cw.j.xt(this.j.apply(jVar));
        return t2 != null ? t2 : (T) xy4.e.apply(jVar);
    }

    @Override // com.bykv.vk.openvk.api.proto.Bridge
    public ValueSet values() {
        Function<SparseArray<Object>, Object> function = this.j;
        if (function != null) {
            return com.bytedance.sdk.openadsdk.i.xt.cw.j.xt(com.bytedance.sdk.openadsdk.i.xt.cw.j.j(function));
        }
        return null;
    }
}
