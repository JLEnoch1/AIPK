package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public class su0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static vz1 f26313a = tu0.f();

    public static void a(Class<?> cls, String str, Object obj) {
        if (f26313a.c(3)) {
            f26313a.d(k(cls), j(str, obj));
        }
    }

    public static void b(String str, String str2) {
        if (f26313a.c(3)) {
            f26313a.d(str, str2);
        }
    }

    public static void c(String str, String str2, Throwable th) {
        if (f26313a.c(3)) {
            f26313a.d(str, str2, th);
        }
    }

    public static void d(Class<?> cls, String str) {
        if (f26313a.c(6)) {
            f26313a.e(k(cls), str);
        }
    }

    public static void e(Class<?> cls, String str, Throwable th) {
        if (f26313a.c(6)) {
            f26313a.e(k(cls), str, th);
        }
    }

    public static void f(Class<?> cls, String str, Object... objArr) {
        if (f26313a.c(6)) {
            f26313a.e(k(cls), j(str, objArr));
        }
    }

    public static void g(String str, String str2) {
        if (f26313a.c(6)) {
            f26313a.e(str, str2);
        }
    }

    public static void h(String str, String str2, Throwable th) {
        if (f26313a.c(6)) {
            f26313a.e(str, str2, th);
        }
    }

    public static void i(String str, String str2, Object... objArr) {
        if (f26313a.c(6)) {
            f26313a.e(str, j(str2, objArr));
        }
    }

    private static String j(String str, Object... objArr) {
        return String.format(null, str, objArr);
    }

    private static String k(Class<?> cls) {
        return cls.getSimpleName();
    }

    public static boolean l(int i) {
        return f26313a.c(i);
    }

    public static void m(Class<?> cls, String str) {
        if (f26313a.c(2)) {
            f26313a.v(k(cls), str);
        }
    }

    public static void n(Class<?> cls, String str, Object obj) {
        if (f26313a.c(2)) {
            f26313a.v(k(cls), j(str, obj));
        }
    }

    public static void o(Class<?> cls, String str, Object obj, Object obj2) {
        if (f26313a.c(2)) {
            f26313a.v(k(cls), j(str, obj, obj2));
        }
    }

    public static void p(Class<?> cls, String str, Object obj, Object obj2, Object obj3) {
        if (l(2)) {
            m(cls, j(str, obj, obj2, obj3));
        }
    }

    public static void q(Class<?> cls, String str, Object obj, Object obj2, Object obj3, Object obj4) {
        if (f26313a.c(2)) {
            f26313a.v(k(cls), j(str, obj, obj2, obj3, obj4));
        }
    }

    public static void r(Class<?> cls, String str, Object... objArr) {
        if (f26313a.c(2)) {
            f26313a.v(k(cls), j(str, objArr));
        }
    }

    public static void s(Class<?> cls, String str) {
        if (f26313a.c(5)) {
            f26313a.w(k(cls), str);
        }
    }

    public static void t(Class<?> cls, String str, Throwable th) {
        if (f26313a.c(5)) {
            f26313a.w(k(cls), str, th);
        }
    }

    public static void u(Class<?> cls, String str, Object... objArr) {
        if (f26313a.c(5)) {
            f26313a.w(k(cls), j(str, objArr));
        }
    }

    public static void v(Class<?> cls, Throwable th, String str, Object... objArr) {
        if (l(5)) {
            t(cls, j(str, objArr), th);
        }
    }

    public static void w(String str, String str2, Object... objArr) {
        if (f26313a.c(5)) {
            f26313a.w(str, j(str2, objArr));
        }
    }

    public static void x(Class<?> cls, String str, Throwable th) {
        if (f26313a.c(6)) {
            f26313a.b(k(cls), str, th);
        }
    }

    public static void y(String str, String str2, Object... objArr) {
        if (f26313a.c(6)) {
            f26313a.a(str, j(str2, objArr));
        }
    }
}
