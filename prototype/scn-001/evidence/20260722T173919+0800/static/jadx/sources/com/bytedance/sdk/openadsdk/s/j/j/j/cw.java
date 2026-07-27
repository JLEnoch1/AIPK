package com.bytedance.sdk.openadsdk.s.j.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTNativeExpressAd;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Function<SparseArray<Object>, Object> {
    private final ValueSet j = xy4.f27907c;
    private final TTNativeExpressAd.ExpressVideoAdListener xt;

    public cw(TTNativeExpressAd.ExpressVideoAdListener expressVideoAdListener) {
        this.xt = expressVideoAdListener;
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
            case 152101:
                this.xt.onVideoLoad();
                return null;
            case 152102:
                this.xt.onVideoError(valueSetK.intValue(0), valueSetK.intValue(1));
                return null;
            case 152103:
                this.xt.onVideoAdStartPlay();
                return null;
            case 152104:
                this.xt.onVideoAdPaused();
                return null;
            case 152105:
                this.xt.onVideoAdContinuePlay();
                return null;
            case 152106:
                this.xt.onProgressUpdate(valueSetK.longValue(0), valueSetK.longValue(1));
                return null;
            case 152107:
                this.xt.onVideoAdComplete();
                return null;
            case 152108:
                this.xt.onClickRetry();
                return null;
            default:
                return null;
        }
    }
}
