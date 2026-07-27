package com.bytedance.msdk.tl.r;

import android.util.SparseArray;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class r {
    private static Function<SparseArray<Object>, Object> j;

    public static String cw() {
        Function<SparseArray<Object>, Object> function = j;
        if (function != null) {
            Object objApply = function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(10006).j(String.class).xt());
            if (objApply instanceof String) {
                return objApply.toString();
            }
        }
        return null;
    }

    public static void j(Function<SparseArray<Object>, Object> function) {
        j = function;
    }

    public static String xt() {
        Function<SparseArray<Object>, Object> function = j;
        if (function != null) {
            Object objApply = function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(10005).j(String.class).xt());
            if (objApply instanceof String) {
                return objApply.toString();
            }
        }
        return null;
    }

    public static String j() {
        Function<SparseArray<Object>, Object> function = j;
        if (function != null) {
            Object objApply = function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(10004).j(String.class).xt());
            if (objApply instanceof String) {
                return objApply.toString();
            }
        }
        return null;
    }
}
