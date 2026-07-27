package com.bytedance.sdk.openadsdk.tj.j.j.j;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.ValueSet;
import com.bytedance.sdk.openadsdk.TTAdNative;
import com.bytedance.sdk.openadsdk.i.j.j.az;
import com.bytedance.sdk.openadsdk.i.j.j.jy;
import defpackage.xy4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class up implements Function<SparseArray<Object>, Object> {
    private final TTAdNative.NativeExpressAdListener j;

    public up(TTAdNative.NativeExpressAdListener nativeExpressAdListener) {
        this.j = nativeExpressAdListener;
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
            case 153101:
                this.j.onError(valueSetK.intValue(0), valueSetK.stringValue(1));
                return null;
            case 153102:
                List arrayList = (List) valueSetK.objectValue(0, List.class);
                if (arrayList == null) {
                    arrayList = new ArrayList(0);
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new jy(az.j(it.next())));
                }
                this.j.onNativeExpressAdLoad(arrayList2);
                return null;
            default:
                return null;
        }
    }
}
