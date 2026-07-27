package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class n24 implements Comparable<n24> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f24466b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte f24467a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private /* synthetic */ n24(byte b2) {
        this.f24467a = b2;
    }

    public static final /* synthetic */ n24 a(byte b2) {
        return new n24(b2);
    }

    public static byte c(byte b2) {
        return b2;
    }

    public static boolean d(byte b2, Object obj) {
        return (obj instanceof n24) && b2 == ((n24) obj).g();
    }

    public static int e(byte b2) {
        return b2;
    }

    public static String f(byte b2) {
        return String.valueOf(b2 & 255);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(n24 n24Var) {
        return pn1.h(g() & 255, n24Var.g() & 255);
    }

    public boolean equals(Object obj) {
        return d(this.f24467a, obj);
    }

    public final /* synthetic */ byte g() {
        return this.f24467a;
    }

    public int hashCode() {
        return e(this.f24467a);
    }

    public String toString() {
        return f(this.f24467a);
    }
}
