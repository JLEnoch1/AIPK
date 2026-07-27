package defpackage;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class zw3 {
    public static RuntimeException a(Throwable th) {
        c((Throwable) kz2.g(th));
        throw new RuntimeException(th);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: X extends java.lang.Throwable */
    public static <X extends Throwable> void b(@Nullable Throwable th, Class<X> cls) throws Throwable {
        if (th != null && cls.isInstance(th)) {
            throw cls.cast(th);
        }
    }

    public static void c(@Nullable Throwable th) throws Throwable {
        b(th, Error.class);
        b(th, RuntimeException.class);
    }
}
