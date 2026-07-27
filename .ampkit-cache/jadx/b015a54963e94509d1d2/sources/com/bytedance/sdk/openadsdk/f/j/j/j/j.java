package com.bytedance.sdk.openadsdk.f.j.j.j;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.TTDrawFeedAd;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private final TTDrawFeedAd.DrawVideoListener j;

    public j(TTDrawFeedAd.DrawVideoListener drawVideoListener) {
        this.j = drawVideoListener;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        if (this.j == null) {
            return null;
        }
        switch (xy4.j(sparseArray).k().intValue(-99999987)) {
            case 171101:
                this.j.onClick();
                return null;
            case 171102:
                this.j.onClickRetry();
                return null;
            default:
                return null;
        }
    }
}
