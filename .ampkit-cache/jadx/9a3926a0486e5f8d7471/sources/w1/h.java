package w1;

/* JADX INFO: loaded from: classes.dex */
public class h implements s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final s0[] f14255a;

    public h(s0[] s0VarArr) {
        this.f14255a = s0VarArr;
    }

    @Override // w1.s0
    public boolean a() {
        for (s0 s0Var : this.f14255a) {
            if (s0Var.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // w1.s0
    public final long d() {
        long jMin = Long.MAX_VALUE;
        for (s0 s0Var : this.f14255a) {
            long jD = s0Var.d();
            if (jD != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jD);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // w1.s0
    public final long f() {
        long jMin = Long.MAX_VALUE;
        for (s0 s0Var : this.f14255a) {
            long jF = s0Var.f();
            if (jF != Long.MIN_VALUE) {
                jMin = Math.min(jMin, jF);
            }
        }
        if (jMin == Long.MAX_VALUE) {
            return Long.MIN_VALUE;
        }
        return jMin;
    }

    @Override // w1.s0
    public boolean h(long j6) {
        boolean zH;
        boolean z5 = false;
        do {
            long jD = d();
            if (jD == Long.MIN_VALUE) {
                break;
            }
            zH = false;
            for (s0 s0Var : this.f14255a) {
                long jD2 = s0Var.d();
                boolean z6 = jD2 != Long.MIN_VALUE && jD2 <= j6;
                if (jD2 == jD || z6) {
                    zH |= s0Var.h(j6);
                }
            }
            z5 |= zH;
        } while (zH);
        return z5;
    }

    @Override // w1.s0
    public final void i(long j6) {
        for (s0 s0Var : this.f14255a) {
            s0Var.i(j6);
        }
    }
}
