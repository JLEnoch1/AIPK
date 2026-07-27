package com.bytedance.pangle.fragment;

import androidx.collection.SimpleArrayMap;
import androidx.fragment.app.Fragment;
import com.bytedance.sdk.openadsdk.api.m;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
class j {
    public static void j(Class cls) {
        try {
            if (Fragment.class.getName().contains("support")) {
                ((SimpleArrayMap) j(Fragment.class, "sClassMap").get(null)).put(cls.getName(), cls);
                return;
            }
            Field fieldJ = j(Fragment.class, "sClassMap");
            if (fieldJ != null) {
                ((SimpleArrayMap) fieldJ.get(null)).put(cls.getName(), cls);
                return;
            }
            Class clsJ = j("androidx.fragment.app.FragmentFactory");
            if (clsJ == null) {
                return;
            }
            Field fieldJ2 = j(clsJ, "sClassMap");
            if (fieldJ2 != null) {
                ((SimpleArrayMap) fieldJ2.get(null)).put(cls.getName(), cls);
                return;
            }
            Field fieldJ3 = j(clsJ, "sClassCacheMap");
            if (fieldJ3 != null) {
                SimpleArrayMap simpleArrayMap = (SimpleArrayMap) fieldJ3.get(null);
                SimpleArrayMap simpleArrayMap2 = new SimpleArrayMap();
                simpleArrayMap2.put(cls.getName(), cls);
                simpleArrayMap.put(cls.getClassLoader(), simpleArrayMap2);
            }
        } catch (Exception e) {
            m.j(e);
        }
    }

    private static Field j(Class cls, String str) {
        try {
            Field declaredField = cls.getDeclaredField(str);
            if (declaredField != null) {
                declaredField.setAccessible(true);
            }
            return declaredField;
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    private static Class j(String str) {
        try {
            return Class.forName(str);
        } catch (ClassNotFoundException unused) {
            return null;
        }
    }
}
