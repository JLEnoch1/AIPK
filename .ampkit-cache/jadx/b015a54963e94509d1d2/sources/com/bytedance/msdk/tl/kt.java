package com.bytedance.msdk.tl;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class kt {
    private static Map<Integer, Integer> j = new ConcurrentHashMap();

    public static Integer j(int i) {
        Integer num = j.get(Integer.valueOf(i));
        if (num != null) {
            return num;
        }
        Integer numValueOf = Integer.valueOf(i);
        j.put(Integer.valueOf(i), numValueOf);
        return numValueOf;
    }
}
