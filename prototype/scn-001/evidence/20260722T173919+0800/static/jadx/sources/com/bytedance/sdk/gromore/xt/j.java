package com.bytedance.sdk.gromore.xt;

import android.util.SparseArray;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import defpackage.o95;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class j implements Function<SparseArray<Object>, Object> {
    private static volatile j j;
    private static Function<SparseArray<Object>, Object> xt;

    private j() {
    }

    public static void j(Function<SparseArray<Object>, Object> function) {
        xt = function;
    }

    @Override // java.util.function.Function
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Object apply(SparseArray<Object> sparseArray) {
        return null;
    }

    public static j j() {
        if (j == null) {
            synchronized (j.class) {
                if (j == null) {
                    j = new j();
                }
            }
        }
        return j;
    }

    public void j(String str, String str2) {
        if (xt != null) {
            o95 o95VarA = o95.a();
            o95VarA.g(AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH, str);
            o95VarA.g(20001, str2);
            o95VarA.e(-99999987, 10000);
            o95VarA.f(-99999985, Void.class);
            xt.apply(o95VarA.k().sparseArray());
        }
    }
}
