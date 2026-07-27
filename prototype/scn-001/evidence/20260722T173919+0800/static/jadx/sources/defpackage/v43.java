package defpackage;

import java.lang.reflect.AccessibleObject;

/* JADX INFO: loaded from: classes4.dex */
public abstract class v43 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final v43 f26984a;

    static {
        f26984a = fo1.c() < 9 ? new sy2() : new y34();
    }

    public static v43 a() {
        return f26984a;
    }

    public abstract void b(AccessibleObject accessibleObject);
}
