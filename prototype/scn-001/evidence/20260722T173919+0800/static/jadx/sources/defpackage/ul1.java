package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class ul1<T> implements uu0<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ul1<Object> f26835b = new ul1<>(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final T f26836a;

    private ul1(T t) {
        this.f26836a = t;
    }

    public static <T> uu0<T> a(T t) {
        return new ul1(lz2.c(t, "instance cannot be null"));
    }

    @Override // javax.inject.Provider
    public T get() {
        return this.f26836a;
    }
}
