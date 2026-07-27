package com.bytedance.sdk.openadsdk.i.xt.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Loader;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Loader {
    private Function<SparseArray<Object>, Object> j;

    public cw(Function<SparseArray<Object>, Object> function) {
        this.j = function;
    }

    @Override // com.bykv.vk.openvk.api.proto.Loader
    public void load(int i, ValueSet valueSet, EventListener eventListener) {
        if (valueSet == null || this.j == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.i.xt.j jVar = new com.bytedance.sdk.openadsdk.i.xt.j(valueSet);
        jVar.put(-99999987, Integer.valueOf(i));
        jVar.put(-99999982, Integer.valueOf(i));
        this.j.apply(jVar);
    }
}
