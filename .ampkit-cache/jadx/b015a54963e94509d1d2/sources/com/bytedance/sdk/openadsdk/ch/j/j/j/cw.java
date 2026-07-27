package com.bytedance.sdk.openadsdk.ch.j.j.j;

import android.util.SparseArray;
import android.view.View;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Function<SparseArray<Object>, Object> {
    private final TTNativeAd.ExpressRenderListener j;

    public cw(TTNativeAd.ExpressRenderListener expressRenderListener) {
        this.j = expressRenderListener;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        if (valueSetK.intValue(-99999987) == 142101) {
            this.j.onRenderSuccess((View) valueSetK.objectValue(0, View.class), valueSetK.floatValue(1), valueSetK.floatValue(2), valueSetK.booleanValue(3));
        }
        return null;
    }
}
