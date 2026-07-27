package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public final class em1 extends bm1 implements fy<Integer> {
    public static final a e = new a(null);
    private static final em1 f = new em1(1, 0);

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final em1 a() {
            return em1.f;
        }
    }

    public em1(int i, int i2) {
        super(i, i2, 1);
    }

    @Override // defpackage.bm1
    public boolean equals(Object obj) {
        if (obj instanceof em1) {
            if (!isEmpty() || !((em1) obj).isEmpty()) {
                em1 em1Var = (em1) obj;
                if (a() != em1Var.a() || c() != em1Var.c()) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.bm1
    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (a() * 31) + c();
    }

    @Override // defpackage.bm1
    public boolean isEmpty() {
        return a() > c();
    }

    public boolean j(int i) {
        return a() <= i && i <= c();
    }

    @Override // defpackage.fy
    /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
    public Integer getEndInclusive() {
        return Integer.valueOf(c());
    }

    @Override // defpackage.fy
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public Integer getStart() {
        return Integer.valueOf(a());
    }

    @Override // defpackage.bm1
    public String toString() {
        return a() + ".." + c();
    }
}
