package y1;

import com.google.android.exoplayer2.s0;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends m {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f14667k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f14668l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private c f14669m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int[] f14670n;

    public a(q2.l lVar, q2.o oVar, s0 s0Var, int i6, Object obj, long j6, long j7, long j8, long j9, long j10) {
        super(lVar, oVar, s0Var, i6, obj, j6, j7, j10);
        this.f14667k = j8;
        this.f14668l = j9;
    }

    public final int i(int i6) {
        return ((int[]) com.google.android.exoplayer2.util.a.i(this.f14670n))[i6];
    }

    protected final c j() {
        return (c) com.google.android.exoplayer2.util.a.i(this.f14669m);
    }

    public void k(c cVar) {
        this.f14669m = cVar;
        this.f14670n = cVar.a();
    }
}
