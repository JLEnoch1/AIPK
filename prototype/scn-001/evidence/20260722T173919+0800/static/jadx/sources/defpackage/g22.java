package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.v0;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g22 extends qw {
    public final long j;

    public g22(x70 x70Var, a aVar, v0 v0Var, int i, @Nullable Object obj, long j, long j2, long j3) {
        super(x70Var, aVar, 1, v0Var, i, obj, j, j2);
        mf.e(v0Var);
        this.j = j3;
    }

    public long g() {
        long j = this.j;
        if (j != -1) {
            return 1 + j;
        }
        return -1L;
    }

    public abstract boolean h();
}
