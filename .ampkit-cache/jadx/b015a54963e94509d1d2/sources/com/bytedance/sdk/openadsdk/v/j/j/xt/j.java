package com.bytedance.sdk.openadsdk.v.j.j.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTFeedAd;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.i.j.j.g;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private ValueSet j = xy4.f27907c;
    private final TTFeedAd.VideoAdListener xt;

    public j(TTFeedAd.VideoAdListener videoAdListener) {
        this.xt = videoAdListener;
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
            case 161101:
                this.xt.onVideoLoad(new g(az.j(valueSetK.objectValue(0, Object.class))));
                return null;
            case 161102:
                this.xt.onVideoError(valueSetK.intValue(0), valueSetK.intValue(1));
                return null;
            case 161103:
                this.xt.onVideoAdPaused(new g(az.j(valueSetK.objectValue(0, Object.class))));
                return null;
            case 161104:
                this.xt.onVideoAdStartPlay(new g(az.j(valueSetK.objectValue(0, Object.class))));
                return null;
            case 161105:
                this.xt.onVideoAdContinuePlay(new g(az.j(valueSetK.objectValue(0, Object.class))));
                return null;
            case 161106:
                this.xt.onProgressUpdate(valueSetK.longValue(0), valueSetK.longValue(1));
                return null;
            case 161107:
                this.xt.onVideoAdComplete(new g(az.j(valueSetK.objectValue(0, Object.class))));
                return null;
            default:
                return null;
        }
    }
}
