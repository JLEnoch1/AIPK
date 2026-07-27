package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class bw<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f2279b = new b(null);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final c f2280c = new c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f2281a;

    public static final class a extends c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f2282a;

        public a(Throwable th) {
            this.f2282a = th;
        }

        public boolean equals(Object obj) {
            return (obj instanceof a) && pn1.a(this.f2282a, ((a) obj).f2282a);
        }

        public int hashCode() {
            Throwable th = this.f2282a;
            if (th != null) {
                return th.hashCode();
            }
            return 0;
        }

        @Override // bw.c
        public String toString() {
            return "Closed(" + this.f2282a + ')';
        }
    }

    public static final class b {
        private b() {
        }

        public /* synthetic */ b(ce0 ce0Var) {
            this();
        }

        public final <E> Object a(Throwable th) {
            return bw.c(new a(th));
        }

        public final <E> Object b() {
            return bw.c(bw.f2280c);
        }

        public final <E> Object c(E e) {
            return bw.c(e);
        }
    }

    public static class c {
        public String toString() {
            return "Failed";
        }
    }

    private /* synthetic */ bw(Object obj) {
        this.f2281a = obj;
    }

    public static final /* synthetic */ bw b(Object obj) {
        return new bw(obj);
    }

    public static <T> Object c(Object obj) {
        return obj;
    }

    public static boolean d(Object obj, Object obj2) {
        return (obj2 instanceof bw) && pn1.a(obj, ((bw) obj2).k());
    }

    public static final Throwable e(Object obj) {
        a aVar = obj instanceof a ? (a) obj : null;
        if (aVar != null) {
            return aVar.f2282a;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final T f(Object obj) {
        if (obj instanceof c) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final T g(Object obj) throws Throwable {
        Throwable th;
        if (!(obj instanceof c)) {
            return obj;
        }
        if ((obj instanceof a) && (th = ((a) obj).f2282a) != null) {
            throw th;
        }
        throw new IllegalStateException(("Trying to call 'getOrThrow' on a failed channel result: " + obj).toString());
    }

    public static int h(Object obj) {
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public static final boolean i(Object obj) {
        return obj instanceof a;
    }

    public static String j(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }

    public boolean equals(Object obj) {
        return d(this.f2281a, obj);
    }

    public int hashCode() {
        return h(this.f2281a);
    }

    public final /* synthetic */ Object k() {
        return this.f2281a;
    }

    public String toString() {
        return j(this.f2281a);
    }
}
