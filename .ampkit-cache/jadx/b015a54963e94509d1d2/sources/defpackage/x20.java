package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.v0;
import defpackage.rw;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class x20 extends wk {
    private final int o;
    private final long p;
    private final rw q;
    private long r;
    private volatile boolean s;
    private boolean t;

    public x20(x70 x70Var, a aVar, v0 v0Var, int i, @Nullable Object obj, long j, long j2, long j3, long j4, long j5, int i2, long j6, rw rwVar) {
        super(x70Var, aVar, v0Var, i, obj, j, j2, j3, j4, j5);
        this.o = i2;
        this.p = j6;
        this.q = rwVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void a() throws IOException {
        if (this.r == 0) {
            yk ykVarJ = j();
            ykVarJ.b(this.p);
            rw rwVar = this.q;
            rw.b bVarL = l(ykVarJ);
            long j = this.k;
            long j2 = j == -9223372036854775807L ? -9223372036854775807L : j - this.p;
            long j3 = this.l;
            rwVar.b(bVarL, j2, j3 == -9223372036854775807L ? -9223372036854775807L : j3 - this.p);
        }
        try {
            a aVarE = this.f25727b.e(this.r);
            mp3 mp3Var = this.i;
            te0 te0Var = new te0(mp3Var, aVarE.g, mp3Var.a(aVarE));
            do {
                try {
                    if (this.s) {
                        break;
                    }
                } finally {
                    this.r = te0Var.getPosition() - this.f25727b.g;
                }
            } while (this.q.a(te0Var));
            a80.a(this.i);
            this.t = !this.s;
        } catch (Throwable th) {
            a80.a(this.i);
            throw th;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void c() {
        this.s = true;
    }

    @Override // defpackage.g22
    public long g() {
        return this.j + ((long) this.o);
    }

    @Override // defpackage.g22
    public boolean h() {
        return this.t;
    }

    protected rw.b l(yk ykVar) {
        return ykVar;
    }
}
