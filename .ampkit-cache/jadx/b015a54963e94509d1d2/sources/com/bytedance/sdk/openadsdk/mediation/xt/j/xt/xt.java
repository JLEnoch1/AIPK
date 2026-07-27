package com.bytedance.sdk.openadsdk.mediation.xt.j.xt;

import android.os.Bundle;
import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.mediation.IMediationInterstitialFullAdListener;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class xt implements Function<SparseArray<Object>, Object> {
    private final IMediationInterstitialFullAdListener j;

    public xt(IMediationInterstitialFullAdListener iMediationInterstitialFullAdListener) {
        this.j = iMediationInterstitialFullAdListener;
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
            case 131101:
                this.j.onAdShow();
                return null;
            case 131102:
                this.j.onAdVideoBarClick();
                return null;
            case 131103:
                this.j.onAdClose();
                return null;
            case 131104:
                this.j.onVideoComplete();
                return null;
            case 131105:
                this.j.onSkippedVideo();
                return null;
            case 131106:
                this.j.onInterstitialFullShowFail(valueSetK.intValue(0), valueSetK.stringValue(1));
                return null;
            case 131107:
                this.j.onVideoError();
                return null;
            case 131108:
                this.j.onAdOpened();
                return null;
            case 131109:
                this.j.onAdLeftApplication();
                return null;
            case 131110:
                this.j.onRewardVerify((Bundle) valueSetK.objectValue(0, Bundle.class));
                return null;
            default:
                return null;
        }
    }
}
