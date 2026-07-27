package defpackage;

import freemarker.template.a;

/* JADX INFO: loaded from: classes5.dex */
final class xt3 {
    public static String a(wt3 wt3Var) {
        Class<?> cls = wt3Var.getClass();
        Package r0 = cls.getPackage();
        return (r0 == a.class.getPackage() || r0 == wt3.class.getPackage()) ? cls.getSimpleName() : cls.getName();
    }
}
