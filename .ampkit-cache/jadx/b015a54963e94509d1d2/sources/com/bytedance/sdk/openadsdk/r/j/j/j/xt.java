package com.bytedance.sdk.openadsdk.r.j.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements Function<SparseArray<Object>, Object> {
    private final CSJSplashAd.SplashCardListener j;

    public xt(CSJSplashAd.SplashCardListener splashCardListener) {
        this.j = splashCardListener;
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
            case 112102:
                this.j.onSplashCardClick();
                return null;
            case 112103:
                this.j.onSplashCardClose();
                return null;
            case 121201:
                this.j.onSplashCardReadyToShow(new com.bytedance.sdk.openadsdk.i.j.j.xt(az.j(valueSetK.objectValue(0, Object.class))));
                return null;
            default:
                return null;
        }
    }
}
