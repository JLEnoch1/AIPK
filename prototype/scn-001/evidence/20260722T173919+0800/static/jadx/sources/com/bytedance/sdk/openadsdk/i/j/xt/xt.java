package com.bytedance.sdk.openadsdk.i.j.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdInteractionListener;
import defpackage.xy4;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements Function<SparseArray<Object>, Object> {
    private final TTAdInteractionListener j;

    public xt(TTAdInteractionListener tTAdInteractionListener) {
        this.j = tTAdInteractionListener;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        if (valueSetK.intValue(-99999987) == 100101) {
            this.j.onAdEvent(valueSetK.intValue(0), (Map) valueSetK.objectValue(1, Map.class));
        }
        return null;
    }
}
