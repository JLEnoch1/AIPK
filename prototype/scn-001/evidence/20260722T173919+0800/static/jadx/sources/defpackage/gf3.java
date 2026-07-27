package defpackage;

/* JADX INFO: loaded from: classes5.dex */
public abstract class gf3 implements Comparable<gf3> {
    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(gf3 gf3Var) {
        return Long.valueOf(g()).compareTo(Long.valueOf(gf3Var.g()));
    }

    public long c(gf3 gf3Var) {
        return g() - gf3Var.g();
    }

    public final boolean d(gf3 gf3Var) {
        return c(gf3Var) > 0;
    }

    public final boolean e(gf3 gf3Var) {
        return c(gf3Var) < 0;
    }

    public long f(gf3 gf3Var) {
        return (gf3Var == null || compareTo(gf3Var) >= 0) ? g() : gf3Var.g();
    }

    public abstract long g();
}
