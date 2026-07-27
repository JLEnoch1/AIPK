package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.v0;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class fm3 extends wk {
    private final int o;
    private final v0 p;
    private long q;
    private boolean r;

    public fm3(x70 x70Var, a aVar, v0 v0Var, int i, @Nullable Object obj, long j, long j2, long j3, int i2, v0 v0Var2) {
        super(x70Var, aVar, v0Var, i, obj, j, j2, -9223372036854775807L, -9223372036854775807L, j3);
        this.o = i2;
        this.p = v0Var2;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void a() throws IOException {
        yk ykVarJ = j();
        ykVarJ.b(0L);
        cz3 cz3VarF = ykVarJ.f(0, this.o);
        cz3VarF.d(this.p);
        try {
            long jA = this.i.a(this.f25727b.e(this.q));
            if (jA != -1) {
                jA += this.q;
            }
            te0 te0Var = new te0(this.i, this.q, jA);
            for (int iE = 0; iE != -1; iE = cz3VarF.e(te0Var, Integer.MAX_VALUE, true)) {
                this.q += (long) iE;
            }
            cz3VarF.b(this.g, 1, (int) this.q, 0, null);
            a80.a(this.i);
            this.r = true;
        } catch (Throwable th) {
            a80.a(this.i);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void c() {
    }

    @Override // defpackage.g22
    public boolean h() {
        return this.r;
    }
}
