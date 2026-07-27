package com.bytedance.sdk.openadsdk.i.j.xt;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAppDownloadListener;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Function<SparseArray<Object>, Object> {
    private final TTAppDownloadListener j;

    public cw(TTAppDownloadListener tTAppDownloadListener) {
        this.j = tTAppDownloadListener;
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
            case 221101:
                this.j.onIdle();
                return null;
            case 221102:
                this.j.onDownloadActive(valueSetK.longValue(0), valueSetK.longValue(1), valueSetK.stringValue(2), valueSetK.stringValue(3));
                return null;
            case 221103:
                this.j.onDownloadPaused(valueSetK.longValue(0), valueSetK.longValue(1), valueSetK.stringValue(2), valueSetK.stringValue(3));
                return null;
            case 221104:
                this.j.onDownloadFailed(valueSetK.longValue(0), valueSetK.longValue(1), valueSetK.stringValue(2), valueSetK.stringValue(3));
                return null;
            case 221105:
                this.j.onDownloadFinished(valueSetK.longValue(0), valueSetK.stringValue(1), valueSetK.stringValue(2));
                return null;
            case 221106:
                this.j.onInstalled(valueSetK.stringValue(0), valueSetK.stringValue(1));
                return null;
            default:
                return null;
        }
    }
}
