package com.bytedance.sdk.openadsdk.s.j.j.j;

import android.util.SparseArray;
import android.view.View;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements Function<SparseArray<Object>, Object> {
    private final ValueSet j = xy4.f27907c;
    private final TTNativeExpressAd.ExpressAdInteractionListener xt;

    public xt(TTNativeExpressAd.ExpressAdInteractionListener expressAdInteractionListener) {
        this.xt = expressAdInteractionListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.xt == null) {
            return null;
        }
        ValueSet valueSetK = xy4.j(sparseArray).k();
        switch (valueSetK.intValue(-99999987)) {
            case 151101:
                this.xt.onAdClicked((View) valueSetK.objectValue(0, View.class), valueSetK.intValue(1));
                return null;
            case 151102:
                this.xt.onAdShow((View) valueSetK.objectValue(0, View.class), valueSetK.intValue(1));
                return null;
            case 151103:
                this.xt.onRenderFail((View) valueSetK.objectValue(0, View.class), valueSetK.stringValue(1), valueSetK.intValue(2));
                return null;
            case 151104:
                this.xt.onRenderSuccess((View) valueSetK.objectValue(0, View.class), valueSetK.floatValue(1), valueSetK.floatValue(2));
                return null;
            default:
                return null;
        }
    }
}
