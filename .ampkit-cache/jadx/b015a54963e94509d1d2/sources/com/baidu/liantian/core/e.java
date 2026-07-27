package com.baidu.liantian.core;

import dalvik.system.DexClassLoader;

/* JADX INFO: loaded from: classes.dex */
public final class e extends DexClassLoader {
    public e(String str, String str2, String str3, ClassLoader classLoader) {
        super(str, str2, str3, classLoader);
    }

    public final Class<?> a(String str) throws ClassNotFoundException {
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        if (clsFindLoadedClass != null) {
            return clsFindLoadedClass;
        }
        try {
            return findClass(str);
        } catch (Throwable unused) {
            com.baidu.liantian.g.e.a();
            return clsFindLoadedClass;
        }
    }

    @Override // java.lang.ClassLoader
    protected final Class<?> loadClass(String str, boolean z) throws ClassNotFoundException {
        Class<?> clsFindLoadedClass = findLoadedClass(str);
        if (clsFindLoadedClass == null) {
            try {
                clsFindLoadedClass = findClass(str);
            } catch (Throwable unused) {
            }
            if (clsFindLoadedClass == null) {
                try {
                    clsFindLoadedClass = getParent() != null ? getParent().loadClass(str) : (Class) e.class.getDeclaredMethod("findBootstrapClassOrNull", String.class).invoke(this, str);
                } catch (Throwable unused2) {
                    com.baidu.liantian.g.e.a();
                }
            }
        }
        if (z) {
            resolveClass(clsFindLoadedClass);
        }
        if (clsFindLoadedClass == null) {
            try {
                return super.loadClass(str, z);
            } catch (Throwable unused3) {
                com.baidu.liantian.g.e.a();
            }
        }
        return clsFindLoadedClass;
    }
}
