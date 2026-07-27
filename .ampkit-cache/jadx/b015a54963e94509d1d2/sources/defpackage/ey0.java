package defpackage;

import com.bykv.vk.component.ttvideo.player.C;
import defpackage.fy0;
import defpackage.sd3;

/* JADX INFO: loaded from: classes3.dex */
public final class ey0 implements sd3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final fy0 f20634a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f20635b;

    public ey0(fy0 fy0Var, long j) {
        this.f20634a = fy0Var;
        this.f20635b = j;
    }

    private ud3 a(long j, long j2) {
        return new ud3((j * C.MICROS_PER_SECOND) / ((long) this.f20634a.e), this.f20635b + j2);
    }

    @Override // defpackage.sd3
    public sd3.a f(long j) {
        mf.i(this.f20634a.k);
        fy0 fy0Var = this.f20634a;
        fy0.a aVar = fy0Var.k;
        long[] jArr = aVar.f21398a;
        long[] jArr2 = aVar.f21399b;
        int i = p54.i(jArr, fy0Var.i(j), true, false);
        ud3 ud3VarA = a(i == -1 ? 0L : jArr[i], i != -1 ? jArr2[i] : 0L);
        if (ud3VarA.f26769a == j || i == jArr.length - 1) {
            return new sd3.a(ud3VarA);
        }
        int i2 = i + 1;
        return new sd3.a(ud3VarA, a(jArr[i2], jArr2[i2]));
    }

    @Override // defpackage.sd3
    public boolean h() {
        return true;
    }

    @Override // defpackage.sd3
    public long i() {
        return this.f20634a.f();
    }
}
