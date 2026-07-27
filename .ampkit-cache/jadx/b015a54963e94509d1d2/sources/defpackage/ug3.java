package defpackage;

import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
public final class ug3 extends gf3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Date f26788a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f26789b;

    public ug3() {
        this(b90.c(), System.nanoTime());
    }

    private long h(ug3 ug3Var, ug3 ug3Var2) {
        return ug3Var.g() + (ug3Var2.f26789b - ug3Var.f26789b);
    }

    @Override // defpackage.gf3, java.lang.Comparable
    /* JADX INFO: renamed from: a */
    public int compareTo(gf3 gf3Var) {
        if (!(gf3Var instanceof ug3)) {
            return super.compareTo(gf3Var);
        }
        ug3 ug3Var = (ug3) gf3Var;
        long time = this.f26788a.getTime();
        long time2 = ug3Var.f26788a.getTime();
        return time == time2 ? Long.valueOf(this.f26789b).compareTo(Long.valueOf(ug3Var.f26789b)) : Long.valueOf(time).compareTo(Long.valueOf(time2));
    }

    @Override // defpackage.gf3
    public long c(gf3 gf3Var) {
        return gf3Var instanceof ug3 ? this.f26789b - ((ug3) gf3Var).f26789b : super.c(gf3Var);
    }

    @Override // defpackage.gf3
    public long f(gf3 gf3Var) {
        if (gf3Var == null || !(gf3Var instanceof ug3)) {
            return super.f(gf3Var);
        }
        ug3 ug3Var = (ug3) gf3Var;
        return compareTo(gf3Var) < 0 ? h(this, ug3Var) : h(ug3Var, this);
    }

    @Override // defpackage.gf3
    public long g() {
        return b90.a(this.f26788a);
    }

    public ug3(Date date, long j) {
        this.f26788a = date;
        this.f26789b = j;
    }
}
