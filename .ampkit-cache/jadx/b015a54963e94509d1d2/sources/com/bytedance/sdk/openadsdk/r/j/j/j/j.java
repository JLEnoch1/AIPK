package com.bytedance.sdk.openadsdk.r.j.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.CSJSplashAd;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private final CSJSplashAd.SplashAdListener j;

    public j(CSJSplashAd.SplashAdListener splashAdListener) {
        this.j = splashAdListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j != null && sparseArray != null) {
            ValueSet valueSetK = xy4.j(sparseArray).k();
            switch (valueSetK.intValue(-99999987)) {
                case 111101:
                    this.j.onSplashAdShow(new com.bytedance.sdk.openadsdk.i.j.j.xt(az.j(valueSetK.objectValue(0, Object.class))));
                    break;
                case 111102:
                    this.j.onSplashAdClick(new com.bytedance.sdk.openadsdk.i.j.j.xt(az.j(valueSetK.objectValue(0, Object.class))));
                    break;
                case 111103:
                    this.j.onSplashAdClose(new com.bytedance.sdk.openadsdk.i.j.j.xt(az.j(valueSetK.objectValue(0, Object.class))), valueSetK.intValue(1));
                    break;
            }
        }
        return null;
    }
}
