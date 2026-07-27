package com.netease.nimlib.o;

import android.text.TextUtils;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ boolean f15895a = true;

    public static Object a(Object obj, String str, Object[] objArr) {
        return a(obj, str, objArr, null);
    }

    public static Object a(Object obj, String str, Object[] objArr, Class<?>[] clsArr) {
        if (obj != null && !TextUtils.isEmpty(str)) {
            Class<?> cls = obj.getClass();
            if (clsArr == null && objArr != null) {
                try {
                    clsArr = new Class[objArr.length];
                    for (int i = 0; i < objArr.length; i++) {
                        clsArr[i] = objArr[i].getClass();
                    }
                } catch (NoSuchMethodException unused) {
                    com.netease.nimlib.log.c.b.a.f("ReflectionUtil", "method " + str + " not found in " + obj.getClass().getName());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            Method method = clsArr != null ? cls.getMethod(str, clsArr) : cls.getMethod(str, new Class[0]);
            method.setAccessible(true);
            return method.invoke(obj, objArr);
        }
        return null;
    }
}
