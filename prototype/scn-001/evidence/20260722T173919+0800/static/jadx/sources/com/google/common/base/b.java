package com.google.common.base;

/* JADX INFO: loaded from: classes2.dex */
abstract class b {
    b() {
    }

    public static b compile(String str) {
        return g.a(str);
    }

    public static boolean isPcreLike() {
        return g.f();
    }

    public abstract int flags();

    public abstract a matcher(CharSequence charSequence);

    public abstract String pattern();

    public abstract String toString();
}
