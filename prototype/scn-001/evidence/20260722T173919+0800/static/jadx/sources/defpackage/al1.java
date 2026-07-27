package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import com.google.android.exoplayer2.v0;
import defpackage.rw;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class al1 extends qw {
    private final rw j;
    private rw.b k;
    private long l;
    private volatile boolean m;

    public al1(x70 x70Var, a aVar, v0 v0Var, int i, @Nullable Object obj, rw rwVar) {
        super(x70Var, aVar, 2, v0Var, i, obj, -9223372036854775807L, -9223372036854775807L);
        this.j = rwVar;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void a() throws IOException {
        if (this.l == 0) {
            this.j.b(this.k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            a aVarE = this.f25727b.e(this.l);
            mp3 mp3Var = this.i;
            te0 te0Var = new te0(mp3Var, aVarE.g, mp3Var.a(aVarE));
            while (!this.m && this.j.a(te0Var)) {
                try {
                } finally {
                    this.l = te0Var.getPosition() - this.f25727b.g;
                }
            }
        } finally {
            a80.a(this.i);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void c() {
        this.m = true;
    }

    public void g(rw.b bVar) {
        this.k = bVar;
    }
}
