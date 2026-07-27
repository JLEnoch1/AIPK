package com.umeng.analytics.pro;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.umeng.analytics.pro.do, reason: invalid class name */
/* JADX INFO: loaded from: classes5.dex */
public class Cdo implements Serializable {
    private static Map<Class<? extends dc>, Map<? extends dj, Cdo>> d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f18420a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f18421b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final dp f18422c;

    public Cdo(String str, byte b2, dp dpVar) {
        this.f18420a = str;
        this.f18421b = b2;
        this.f18422c = dpVar;
    }

    public static void a(Class<? extends dc> cls, Map<? extends dj, Cdo> map) {
        d.put(cls, map);
    }

    public static Map<? extends dj, Cdo> a(Class<? extends dc> cls) {
        if (!d.containsKey(cls)) {
            try {
                cls.newInstance();
            } catch (IllegalAccessException e) {
                throw new RuntimeException("IllegalAccessException for TBase class: " + cls.getName() + ", message: " + e.getMessage());
            } catch (InstantiationException e2) {
                throw new RuntimeException("InstantiationException for TBase class: " + cls.getName() + ", message: " + e2.getMessage());
            }
        }
        return d.get(cls);
    }
}
