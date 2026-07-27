package com.bytedance.sdk.openadsdk.kt.j.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdDislike;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private final TTAdDislike.DislikeInteractionCallback j;

    public j(TTAdDislike.DislikeInteractionCallback dislikeInteractionCallback) {
        this.j = dislikeInteractionCallback;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        switch (valueSetK.intValue(-99999987)) {
            case 244101:
                this.j.onShow();
                return null;
            case 244102:
                this.j.onSelected(valueSetK.intValue(0), valueSetK.stringValue(1), valueSetK.booleanValue(2));
                return null;
            case 244103:
                this.j.onCancel();
                return null;
            default:
                return null;
        }
    }
}
