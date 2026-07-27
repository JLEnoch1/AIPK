package com.bytedance.sdk.openadsdk.x.j.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTFullScreenVideoAd;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private ValueSet j = xy4.f27907c;
    private final TTFullScreenVideoAd.FullScreenVideoAdInteractionListener xt;

    public j(TTFullScreenVideoAd.FullScreenVideoAdInteractionListener fullScreenVideoAdInteractionListener) {
        this.xt = fullScreenVideoAdInteractionListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.xt == null) {
            return null;
        }
        switch (xy4.j(sparseArray).k().intValue(-99999987)) {
            case 131101:
                this.xt.onAdShow();
                return null;
            case 131102:
                this.xt.onAdVideoBarClick();
                return null;
            case 131103:
                this.xt.onAdClose();
                return null;
            case 131104:
                this.xt.onVideoComplete();
                return null;
            case 131105:
                this.xt.onSkippedVideo();
                return null;
            default:
                return null;
        }
    }
}
