package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public class ew implements Iterable<Character>, os1 {
    public static final a d = new a(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char f20612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char f20613b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f20614c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }
    }

    public ew(char c2, char c3, int i) {
        if (i == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f20612a = c2;
        this.f20613b = (char) s13.c(c2, c3, i);
        this.f20614c = i;
    }

    public final char a() {
        return this.f20612a;
    }

    public final char c() {
        return this.f20613b;
    }

    @Override // java.lang.Iterable
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public cw iterator() {
        return new fw(this.f20612a, this.f20613b, this.f20614c);
    }
}
