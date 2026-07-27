package defpackage;

import com.bykv.vk.component.ttvideo.player.C;
import defpackage.sd3;

/* JADX INFO: loaded from: classes3.dex */
final class ib4 implements sd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final gb4 f22159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f22160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22161c;
    private final long d;
    private final long e;

    public ib4(gb4 gb4Var, int i, long j, long j2) {
        this.f22159a = gb4Var;
        this.f22160b = i;
        this.f22161c = j;
        long j3 = (j2 - j) / ((long) gb4Var.e);
        this.d = j3;
        this.e = a(j3);
    }

    private long a(long j) {
        return p54.R0(j * ((long) this.f22160b), C.MICROS_PER_SECOND, this.f22159a.f21518c);
    }

    @Override // defpackage.sd3
    public sd3.a f(long j) {
        long jR = p54.r((((long) this.f22159a.f21518c) * j) / (((long) this.f22160b) * C.MICROS_PER_SECOND), 0L, this.d - 1);
        long j2 = this.f22161c + (((long) this.f22159a.e) * jR);
        long jA = a(jR);
        ud3 ud3Var = new ud3(jA, j2);
        if (jA >= j || jR == this.d - 1) {
            return new sd3.a(ud3Var);
        }
        long j3 = jR + 1;
        return new sd3.a(ud3Var, new ud3(a(j3), this.f22161c + (((long) this.f22159a.e) * j3)));
    }

    @Override // defpackage.sd3
    public boolean h() {
        return true;
    }

    @Override // defpackage.sd3
    public long i() {
        return this.e;
    }
}
