package defpackage;

import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: loaded from: classes5.dex */
public final class q24 implements Comparable<q24> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f25441b = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f25442a;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    private /* synthetic */ q24(int i) {
        this.f25442a = i;
    }

    public static final /* synthetic */ q24 a(int i) {
        return new q24(i);
    }

    public static int c(int i) {
        return i;
    }

    public static boolean d(int i, Object obj) {
        return (obj instanceof q24) && i == ((q24) obj).g();
    }

    public static int e(int i) {
        return i;
    }

    public static String f(int i) {
        return String.valueOf(((long) i) & KeyboardMap.kValueMask);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(q24 q24Var) {
        return a44.a(g(), q24Var.g());
    }

    public boolean equals(Object obj) {
        return d(this.f25442a, obj);
    }

    public final /* synthetic */ int g() {
        return this.f25442a;
    }

    public int hashCode() {
        return e(this.f25442a);
    }

    public String toString() {
        return f(this.f25442a);
    }
}
