package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.o;
import defpackage.bs0;
import defpackage.mf;
import defpackage.nb3;
import defpackage.p54;
import defpackage.td3;
import defpackage.u5;
import defpackage.zy3;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class l implements n, n.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o.b f9842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f9843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final u5 f9844c;
    private o d;
    private n e;

    @Nullable
    private n.a f;

    @Nullable
    private a g;
    private boolean h;
    private long i = -9223372036854775807L;

    public interface a {
        void a(o.b bVar);

        void b(o.b bVar, IOException iOException);
    }

    public l(o.b bVar, u5 u5Var, long j) {
        this.f9842a = bVar;
        this.f9844c = u5Var;
        this.f9843b = j;
    }

    private long q(long j) {
        long j2 = this.i;
        return j2 != -9223372036854775807L ? j2 : j;
    }

    public void a(o.b bVar) {
        long jQ = q(this.f9843b);
        n nVarE = ((o) mf.e(this.d)).e(bVar, this.f9844c, jQ);
        this.e = nVarE;
        if (this.f != null) {
            nVarE.n(this, jQ);
        }
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean b() {
        n nVar = this.e;
        return nVar != null && nVar.b();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long c() {
        return ((n) p54.j(this.e)).c();
    }

    @Override // com.google.android.exoplayer2.source.n
    public long d(long j, td3 td3Var) {
        return ((n) p54.j(this.e)).d(j, td3Var);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public boolean e(long j) {
        n nVar = this.e;
        return nVar != null && nVar.e(j);
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public long g() {
        return ((n) p54.j(this.e)).g();
    }

    @Override // com.google.android.exoplayer2.source.n, com.google.android.exoplayer2.source.b0
    public void h(long j) {
        ((n) p54.j(this.e)).h(j);
    }

    @Override // com.google.android.exoplayer2.source.n
    public long j(bs0[] bs0VarArr, boolean[] zArr, nb3[] nb3VarArr, boolean[] zArr2, long j) {
        long j2;
        long j3 = this.i;
        if (j3 == -9223372036854775807L || j != this.f9843b) {
            j2 = j;
        } else {
            this.i = -9223372036854775807L;
            j2 = j3;
        }
        return ((n) p54.j(this.e)).j(bs0VarArr, zArr, nb3VarArr, zArr2, j2);
    }

    @Override // com.google.android.exoplayer2.source.n.a
    public void k(n nVar) {
        ((n.a) p54.j(this.f)).k(this);
        a aVar = this.g;
        if (aVar != null) {
            aVar.a(this.f9842a);
        }
    }

    @Override // com.google.android.exoplayer2.source.n
    public long l(long j) {
        return ((n) p54.j(this.e)).l(j);
    }

    @Override // com.google.android.exoplayer2.source.n
    public long m() {
        return ((n) p54.j(this.e)).m();
    }

    @Override // com.google.android.exoplayer2.source.n
    public void n(n.a aVar, long j) {
        this.f = aVar;
        n nVar = this.e;
        if (nVar != null) {
            nVar.n(this, q(this.f9843b));
        }
    }

    public long o() {
        return this.i;
    }

    public long p() {
        return this.f9843b;
    }

    @Override // com.google.android.exoplayer2.source.n
    public void r() throws IOException {
        try {
            n nVar = this.e;
            if (nVar != null) {
                nVar.r();
            } else {
                o oVar = this.d;
                if (oVar != null) {
                    oVar.n();
                }
            }
        } catch (IOException e) {
            a aVar = this.g;
            if (aVar == null) {
                throw e;
            }
            if (this.h) {
                return;
            }
            this.h = true;
            aVar.b(this.f9842a, e);
        }
    }

    @Override // com.google.android.exoplayer2.source.b0.a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public void f(n nVar) {
        ((n.a) p54.j(this.f)).f(this);
    }

    @Override // com.google.android.exoplayer2.source.n
    public zy3 t() {
        return ((n) p54.j(this.e)).t();
    }

    @Override // com.google.android.exoplayer2.source.n
    public void u(long j, boolean z) {
        ((n) p54.j(this.e)).u(j, z);
    }

    public void v(long j) {
        this.i = j;
    }

    public void w() {
        if (this.e != null) {
            ((o) mf.e(this.d)).f(this.e);
        }
    }

    public void x(o oVar) {
        mf.g(this.d == null);
        this.d = oVar;
    }
}
