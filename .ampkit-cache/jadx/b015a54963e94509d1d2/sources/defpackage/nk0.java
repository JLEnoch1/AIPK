package defpackage;

import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class nk0<T> implements Provider<T> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Object f24584c = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile Provider<T> f24585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Object f24586b = f24584c;

    private nk0(Provider<T> provider) {
        this.f24585a = provider;
    }

    public static <P extends Provider<T>, T> Provider<T> a(P p) {
        lz2.b(p);
        return p instanceof nk0 ? p : new nk0(p);
    }

    public static Object b(Object obj, Object obj2) {
        if (!(obj != f24584c) || obj == obj2) {
            return obj2;
        }
        throw new IllegalStateException("Scoped provider was invoked recursively returning different results: " + obj + " & " + obj2 + ". This is likely due to a circular dependency.");
    }

    @Override // javax.inject.Provider
    public T get() {
        T t = (T) this.f24586b;
        Object obj = f24584c;
        if (t == obj) {
            synchronized (this) {
                t = (T) this.f24586b;
                if (t == obj) {
                    t = this.f24585a.get();
                    this.f24586b = b(this.f24586b, t);
                    this.f24585a = null;
                }
            }
        }
        return t;
    }
}
