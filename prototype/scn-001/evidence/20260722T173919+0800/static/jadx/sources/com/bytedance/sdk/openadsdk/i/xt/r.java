package com.bytedance.sdk.openadsdk.i.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.EventListener;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class r implements Function<SparseArray<Object>, Object> {
    private EventListener j;

    public r(EventListener eventListener) {
        this.j = eventListener;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (sparseArray == null || this.j == null) {
            return null;
        }
        return this.j.onEvent(((Integer) sparseArray.get(-99999987)).intValue(), com.bytedance.sdk.openadsdk.i.xt.cw.j.j((SparseArray<Object>) sparseArray.get(-99999979)));
    }
}
