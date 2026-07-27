package com.bytedance.sdk.openadsdk.mediation.bridge.init;

import android.util.SparseArray;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class AdnManagerConfig {
    private static volatile Function<SparseArray<Object>, Object> ae;
    private static volatile Function<SparseArray<Object>, Object> cw;
    private static volatile Function<SparseArray<Object>, Object> j;
    private static volatile Function<SparseArray<Object>, Object> m;
    private static volatile Function<SparseArray<Object>, Object> r;
    private static volatile Function<SparseArray<Object>, Object> tl;
    private static volatile Function<SparseArray<Object>, Object> up;
    private static volatile Function<SparseArray<Object>, Object> xt;

    public static Function<SparseArray<Object>, Object> getAdapterManager(String str) {
        if (str == null) {
            return null;
        }
        switch (str) {
        }
        return null;
    }

    public static boolean initAdnManager(String str, String str2) {
        return j(str, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean j(java.lang.String r4, java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.bridge.init.AdnManagerConfig.j(java.lang.String, java.lang.String):boolean");
    }
}
