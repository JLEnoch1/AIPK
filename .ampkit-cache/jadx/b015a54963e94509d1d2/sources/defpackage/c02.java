package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class c02 extends a02 implements fy<Long> {
    public static final a e = new a(null);
    private static final c02 f = new c02(1, 0);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final c02 a() {
            return c02.f;
        }
    }

    public c02(long j, long j2) {
        super(j, j2, 1L);
    }

    @Override // defpackage.a02
    public boolean equals(Object obj) {
        if (obj instanceof c02) {
            if (!isEmpty() || !((c02) obj).isEmpty()) {
                c02 c02Var = (c02) obj;
                if (a() != c02Var.a() || c() != c02Var.c()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.a02
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (int) ((((long) 31) * (a() ^ (a() >>> 32))) + (c() ^ (c() >>> 32)));
    }

    @Override // defpackage.a02
    public boolean isEmpty() {
        return a() > c();
    }

    public boolean j(long j) {
        return a() <= j && j <= c();
    }

    @Override // defpackage.fy
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Long getEndInclusive() {
        return Long.valueOf(c());
    }

    @Override // defpackage.fy
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Long getStart() {
        return Long.valueOf(a());
    }

    @Override // defpackage.a02
    public String toString() {
        return a() + ".." + c();
    }
}
