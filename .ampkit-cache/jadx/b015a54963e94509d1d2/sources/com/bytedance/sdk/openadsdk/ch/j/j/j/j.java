package com.bytedance.sdk.openadsdk.ch.j.j.j;

import android.util.SparseArray;
import android.view.View;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeAd;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.i.j.j.vl;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private final ValueSet j = xy4.f27907c;
    private final TTNativeAd.AdInteractionListener xt;

    public j(TTNativeAd.AdInteractionListener adInteractionListener) {
        this.xt = adInteractionListener;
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
            case 141101:
                this.xt.onAdClicked((View) valueSetK.objectValue(0, View.class), new vl(az.j(valueSetK.objectValue(1, Object.class))));
                return null;
            case 141102:
                this.xt.onAdCreativeClick((View) valueSetK.objectValue(0, View.class), new vl(az.j(valueSetK.objectValue(1, Object.class))));
                return null;
            case 141103:
                this.xt.onAdShow(new vl(az.j(valueSetK.objectValue(0, Object.class))));
                return null;
            default:
                return null;
        }
    }
}
