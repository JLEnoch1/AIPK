package com.bytedance.sdk.openadsdk.i.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class up implements EventListener {
    private Function<SparseArray<Object>, Object> j;

    public up(Function<SparseArray<Object>, Object> function) {
        this.j = function;
    }

    @Override // com.bykv.vk.openvk.api.proto.EventListener
    public ValueSet onEvent(int i, Result result) {
        if (this.j == null) {
            return null;
        }
        Object objApply = this.j.apply(com.bytedance.sdk.openadsdk.i.r.j().j(i).j(-99999979, result != null ? com.bytedance.sdk.openadsdk.i.up.j().j(result.code()).j(result.isSuccess()).j(result.message()).j(new j(result.values())).xt() : null).j(SparseArray.class).xt());
        if (objApply instanceof SparseArray) {
            return com.bytedance.sdk.openadsdk.i.xt.cw.j.xt((SparseArray<Object>) objApply);
        }
        return null;
    }
}
