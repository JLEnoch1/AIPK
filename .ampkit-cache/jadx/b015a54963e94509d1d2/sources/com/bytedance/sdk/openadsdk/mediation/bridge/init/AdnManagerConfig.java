package com.bytedance.sdk.openadsdk.mediation.bridge.init;

import android.util.SparseArray;
import com.bytedance.sdk.openadsdk.api.m;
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
    */
    private static boolean j(String str, String str2) {
        Function<SparseArray<Object>, Object> function;
        if (str2 == null) {
            return false;
        }
        try {
            Object objNewInstance = Class.forName(str).newInstance();
            if (objNewInstance instanceof Function) {
                SparseArray sparseArray = new SparseArray();
                sparseArray.put(-99999987, 9000);
                sparseArray.put(-99999985, Object.class);
                Object objApply = ((Function) objNewInstance).apply(sparseArray);
                if (objApply instanceof Function) {
                    function = (Function) objApply;
                    switch (str2) {
                        case "ks":
                            r = function;
                            return true;
                        case "gdt":
                            cw = function;
                            return true;
                        case "baidu":
                            xt = function;
                            return true;
                        case "mintegral":
                            up = function;
                            return true;
                        case "admob":
                            j = function;
                            return true;
                        case "sigmob":
                            m = function;
                            return true;
                        case "unity":
                            ae = function;
                            return true;
                        case "xiaomi":
                            tl = function;
                            return true;
                        default:
                            return true;
                    }
                }
            }
        } catch (Throwable th) {
            m.j(th);
        }
        return false;
    }
}
