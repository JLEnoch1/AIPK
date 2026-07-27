package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class s24 implements Comparable<s24> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f26071b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f26072a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private /* synthetic */ s24(long j) {
        this.f26072a = j;
    }

    public static final /* synthetic */ s24 a(long j) {
        return new s24(j);
    }

    public static long c(long j) {
        return j;
    }

    public static boolean d(long j, Object obj) {
        return (obj instanceof s24) && j == ((s24) obj).g();
    }

    public static int e(long j) {
        return lr4.a(j);
    }

    public static String f(long j) {
        return a44.c(j);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(s24 s24Var) {
        return a44.b(g(), s24Var.g());
    }

    public boolean equals(Object obj) {
        return d(this.f26072a, obj);
    }

    public final /* synthetic */ long g() {
        return this.f26072a;
    }

    public int hashCode() {
        return e(this.f26072a);
    }

    public String toString() {
        return f(this.f26072a);
    }
}
