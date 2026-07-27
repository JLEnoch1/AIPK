package com.bytedance.sdk.openadsdk.core;

import android.util.SparseArray;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
public class x {
    private static final SparseArray<HashMap> j = new SparseArray<>();

    public static <T> void j(String str, T t, Class cls) {
        if (t == null) {
            return;
        }
        int iHashCode = cls.hashCode();
        SparseArray<HashMap> sparseArray = j;
        HashMap map = sparseArray.get(iHashCode);
        if (map == null) {
            map = new HashMap();
            sparseArray.put(iHashCode, map);
        }
        map.put(str, t);
    }

    public static <T> T xt(String str, Class<T> cls) {
        HashMap map;
        if (cls == null || str == null || (map = j.get(cls.hashCode())) == null) {
            return null;
        }
        return (T) map.remove(str);
    }

    public static <T> void j(String str) {
        int size = j.size();
        for (int i = 0; i < size; i++) {
            SparseArray<HashMap> sparseArray = j;
            HashMap map = sparseArray.get(sparseArray.keyAt(i));
            if (map != null) {
                map.remove(str);
            }
        }
    }

    public static <T> T j(String str, Class<T> cls) {
        HashMap map;
        if (cls == null || str == null || (map = j.get(cls.hashCode())) == null) {
            return null;
        }
        return (T) map.get(str);
    }
}
