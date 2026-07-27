package com.bytedance.sdk.openadsdk.i.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements Function<SparseArray<Object>, Object> {
    private final TTAdNative.CSJSplashAdListener j;

    public xt(TTAdNative.CSJSplashAdListener cSJSplashAdListener) {
        this.j = cSJSplashAdListener;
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
            case 114102:
                this.j.onSplashLoadSuccess(new com.bytedance.sdk.openadsdk.i.j.j.xt(az.j(valueSetK.objectValue(0, Object.class))));
                return null;
            case 114103:
                this.j.onSplashLoadFail(new com.bytedance.sdk.openadsdk.i.j.j.j(az.j(valueSetK.objectValue(0, Object.class))));
                return null;
            case 114104:
                this.j.onSplashRenderSuccess(new com.bytedance.sdk.openadsdk.i.j.j.xt((Function) valueSetK.objectValue(0, Function.class)));
                return null;
            case 114105:
                this.j.onSplashRenderFail(new com.bytedance.sdk.openadsdk.i.j.j.xt(az.j(valueSetK.objectValue(0, Object.class))), new com.bytedance.sdk.openadsdk.i.j.j.j(az.j(valueSetK.objectValue(1, Object.class))));
                return null;
            default:
                return null;
        }
    }
}
