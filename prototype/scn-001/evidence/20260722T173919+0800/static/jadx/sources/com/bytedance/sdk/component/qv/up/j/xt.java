package com.bytedance.sdk.component.qv.up.j;

import com.bytedance.sdk.component.qv.up.j.j.ae;
import com.bytedance.sdk.component.qv.up.j.j.cw;
import com.bytedance.sdk.component.qv.up.j.j.m;
import com.bytedance.sdk.component.qv.up.j.j.r;
import com.bytedance.sdk.component.qv.up.j.j.tl;
import com.bytedance.sdk.component.qv.up.j.j.up;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static final Map<Class, j> j;

    static {
        HashMap map = new HashMap();
        j = map;
        m mVar = new m();
        tl tlVar = new tl();
        ae aeVar = new ae();
        com.bytedance.sdk.component.qv.up.j.j.xt xtVar = new com.bytedance.sdk.component.qv.up.j.j.xt();
        r rVar = new r();
        up upVar = new up();
        com.bytedance.sdk.component.qv.up.j.j.j jVar = new com.bytedance.sdk.component.qv.up.j.j.j();
        cw cwVar = new cw();
        map.put(Integer.class, mVar);
        map.put(Integer.TYPE, mVar);
        map.put(Short.class, tlVar);
        map.put(Short.TYPE, tlVar);
        map.put(Long.class, aeVar);
        map.put(Long.TYPE, aeVar);
        map.put(Byte.class, xtVar);
        map.put(Byte.TYPE, xtVar);
        map.put(Double.class, rVar);
        map.put(Double.TYPE, rVar);
        map.put(Float.class, upVar);
        map.put(Float.TYPE, upVar);
        map.put(Boolean.class, jVar);
        map.put(Boolean.TYPE, jVar);
        map.put(Character.class, cwVar);
        map.put(Character.TYPE, cwVar);
    }

    public static void j(Object obj, Field field, Object obj2) {
        Object objJ;
        if (field == null || obj2 == null) {
            return;
        }
        Class<?> type = field.getType();
        try {
            objJ = type.getConstructor(new Class[0]).newInstance(obj2);
        } catch (Throwable unused) {
            objJ = j(type, obj2);
        }
        try {
            field.setAccessible(true);
            field.set(obj, objJ);
        } catch (Throwable unused2) {
        }
    }

    public static void j(Object obj, Map<String, Object> map, Field field, String str) {
        Object obj2;
        if (field == null || (obj2 = map.get(str)) == null) {
            return;
        }
        field.setAccessible(true);
        try {
            field.set(obj, obj2);
        } catch (Throwable unused) {
            j(obj, field, obj2);
        }
    }

    public static Object j(Class cls, Object obj) {
        String strValueOf = String.valueOf(obj);
        if (String.class.equals(cls)) {
            return strValueOf;
        }
        j jVar = j.get(cls);
        return jVar == null ? obj : jVar.j(cls, strValueOf);
    }
}
