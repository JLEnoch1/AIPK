package com.bytedance.sdk.openadsdk.tj.j.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.i.j.j.oq;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class cw implements Function<SparseArray<Object>, Object> {
    private final TTAdNative.FullScreenVideoAdListener j;

    public cw(TTAdNative.FullScreenVideoAdListener fullScreenVideoAdListener) {
        this.j = fullScreenVideoAdListener;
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
            case 132101:
                this.j.onError(valueSetK.intValue(0), valueSetK.stringValue(1));
                return null;
            case 132102:
                this.j.onFullScreenVideoAdLoad(new oq((Function) valueSetK.objectValue(0, Function.class)));
                return null;
            case 132103:
                this.j.onFullScreenVideoCached(new oq((Function) valueSetK.objectValue(0, Function.class)));
                return null;
            case 132104:
                this.j.onFullScreenVideoCached();
                return null;
            default:
                return null;
        }
    }
}
