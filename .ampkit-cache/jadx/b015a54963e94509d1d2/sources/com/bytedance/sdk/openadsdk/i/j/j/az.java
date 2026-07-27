package com.bytedance.sdk.openadsdk.i.j.j;

import android.util.SparseArray;
import defpackage.xy4;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class az {
    public static Function<SparseArray<Object>, Object> j(Object obj) {
        return obj instanceof Function ? (Function) obj : xy4.e;
    }

    public static Integer[] j(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return null;
        }
        Integer[] numArr = new Integer[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            numArr[i] = Integer.valueOf(iArr[i]);
        }
        return numArr;
    }
}
