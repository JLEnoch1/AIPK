package defpackage;

/* JADX INFO: loaded from: classes2.dex */
public final class ra1 {

    /* JADX INFO: Add missing generic type declarations: [T] */
    class a<T> implements b<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile T f25850a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ b f25851b;

        a(b bVar) {
            this.f25851b = bVar;
        }

        @Override // ra1.b
        public T get() {
            if (this.f25850a == null) {
                synchronized (this) {
                    if (this.f25850a == null) {
                        this.f25850a = (T) pz2.d(this.f25851b.get());
                    }
                }
            }
            return this.f25850a;
        }
    }

    public interface b<T> {
        T get();
    }

    public static <T> b<T> a(b<T> bVar) {
        return new a(bVar);
    }
}
