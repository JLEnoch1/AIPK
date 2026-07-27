package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.v0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class wk extends g22 {
    public final long k;
    public final long l;
    private yk m;
    private int[] n;

    public wk(x70 x70Var, a aVar, v0 v0Var, int i, @Nullable Object obj, long j, long j2, long j3, long j4, long j5) {
        super(x70Var, aVar, v0Var, i, obj, j, j2, j5);
        this.k = j3;
        this.l = j4;
    }

    public final int i(int i) {
        return ((int[]) mf.i(this.n))[i];
    }

    protected final yk j() {
        return (yk) mf.i(this.m);
    }

    public void k(yk ykVar) {
        this.m = ykVar;
        this.n = ykVar.a();
    }
}
