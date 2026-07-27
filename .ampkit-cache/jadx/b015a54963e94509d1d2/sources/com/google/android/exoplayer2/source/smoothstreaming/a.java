package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.smoothstreaming.b;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.google.android.exoplayer2.upstream.c;
import com.google.android.exoplayer2.v0;
import defpackage.bs0;
import defpackage.g22;
import defpackage.h22;
import defpackage.jz3;
import defpackage.k21;
import defpackage.mf;
import defpackage.qw;
import defpackage.rq;
import defpackage.rw;
import defpackage.sw;
import defpackage.td3;
import defpackage.ty3;
import defpackage.uv1;
import defpackage.uy3;
import defpackage.x20;
import defpackage.x70;
import defpackage.xk;
import defpackage.xz3;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class a implements com.google.android.exoplayer2.source.smoothstreaming.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final uv1 f9988a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f9989b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final rw[] f9990c;
    private final x70 d;
    private bs0 e;
    private com.google.android.exoplayer2.source.smoothstreaming.manifest.a f;
    private int g;

    @Nullable
    private IOException h;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.smoothstreaming.a$a, reason: collision with other inner class name */
    public static final class C0434a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x70.a f9991a;

        public C0434a(x70.a aVar) {
            this.f9991a = aVar;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.b.a
        public com.google.android.exoplayer2.source.smoothstreaming.b a(uv1 uv1Var, com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, int i, bs0 bs0Var, @Nullable xz3 xz3Var) {
            x70 x70VarA = this.f9991a.a();
            if (xz3Var != null) {
                x70VarA.g(xz3Var);
            }
            return new a(uv1Var, aVar, i, bs0Var, x70VarA);
        }
    }

    private static final class b extends xk {
        private final a.b e;
        private final int f;

        public b(a.b bVar, int i, int i2) {
            super(i2, bVar.k - 1);
            this.e = bVar;
            this.f = i;
        }

        @Override // defpackage.h22
        public long a() {
            c();
            return this.e.e((int) d());
        }

        @Override // defpackage.h22
        public long b() {
            return a() + this.e.c((int) d());
        }
    }

    public a(uv1 uv1Var, com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, int i, bs0 bs0Var, x70 x70Var) {
        this.f9988a = uv1Var;
        this.f = aVar;
        this.f9989b = i;
        this.e = bs0Var;
        this.d = x70Var;
        a.b bVar = aVar.f[i];
        this.f9990c = new rw[bs0Var.length()];
        int i2 = 0;
        while (i2 < this.f9990c.length) {
            int iB = bs0Var.b(i2);
            v0 v0Var = bVar.j[iB];
            uy3[] uy3VarArr = v0Var.o != null ? ((a.C0435a) mf.e(aVar.e)).f10004c : null;
            int i3 = bVar.f10005a;
            int i4 = i2;
            this.f9990c[i4] = new rq(new k21(3, null, new ty3(iB, i3, bVar.f10007c, -9223372036854775807L, aVar.g, v0Var, 0, uy3VarArr, i3 == 2 ? 4 : 0, null, null)), bVar.f10005a, v0Var);
            i2 = i4 + 1;
        }
    }

    private static g22 k(v0 v0Var, x70 x70Var, Uri uri, int i, long j, long j2, long j3, int i2, @Nullable Object obj, rw rwVar) {
        return new x20(x70Var, new com.google.android.exoplayer2.upstream.a(uri), v0Var, i2, obj, j, j2, j3, -9223372036854775807L, i, 1, j, rwVar);
    }

    private long l(long j) {
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.f;
        if (!aVar.d) {
            return -9223372036854775807L;
        }
        a.b bVar = aVar.f[this.f9989b];
        int i = bVar.k - 1;
        return (bVar.e(i) + bVar.c(i)) - j;
    }

    @Override // defpackage.ww
    public void a() throws IOException {
        IOException iOException = this.h;
        if (iOException != null) {
            throw iOException;
        }
        this.f9988a.a();
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.b
    public void b(bs0 bs0Var) {
        this.e = bs0Var;
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.b
    public void c(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar) {
        a.b[] bVarArr = this.f.f;
        int i = this.f9989b;
        a.b bVar = bVarArr[i];
        int i2 = bVar.k;
        a.b bVar2 = aVar.f[i];
        if (i2 == 0 || bVar2.k == 0) {
            this.g += i2;
        } else {
            int i3 = i2 - 1;
            long jE = bVar.e(i3) + bVar.c(i3);
            long jE2 = bVar2.e(0);
            if (jE <= jE2) {
                this.g += i2;
            } else {
                this.g += bVar.d(jE2);
            }
        }
        this.f = aVar;
    }

    @Override // defpackage.ww
    public long d(long j, td3 td3Var) {
        a.b bVar = this.f.f[this.f9989b];
        int iD = bVar.d(j);
        long jE = bVar.e(iD);
        return td3Var.a(j, jE, (jE >= j || iD >= bVar.k + (-1)) ? jE : bVar.e(iD + 1));
    }

    @Override // defpackage.ww
    public void e(qw qwVar) {
    }

    @Override // defpackage.ww
    public boolean f(long j, qw qwVar, List<? extends g22> list) {
        if (this.h != null) {
            return false;
        }
        return this.e.g(j, qwVar, list);
    }

    @Override // defpackage.ww
    public boolean h(qw qwVar, boolean z, c.C0438c c0438c, com.google.android.exoplayer2.upstream.c cVar) {
        c.b bVarC = cVar.c(jz3.c(this.e), c0438c);
        if (z && bVarC != null && bVarC.f10141a == 2) {
            bs0 bs0Var = this.e;
            if (bs0Var.h(bs0Var.q(qwVar.d), bVarC.f10142b)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ww
    public final void i(long j, long j2, List<? extends g22> list, sw swVar) {
        int iG;
        long j3 = j2;
        if (this.h != null) {
            return;
        }
        a.b bVar = this.f.f[this.f9989b];
        if (bVar.k == 0) {
            swVar.f26328b = !r4.d;
            return;
        }
        if (list.isEmpty()) {
            iG = bVar.d(j3);
        } else {
            iG = (int) (list.get(list.size() - 1).g() - ((long) this.g));
            if (iG < 0) {
                this.h = new BehindLiveWindowException();
                return;
            }
        }
        if (iG >= bVar.k) {
            swVar.f26328b = !this.f.d;
            return;
        }
        long j4 = j3 - j;
        long jL = l(j);
        int length = this.e.length();
        h22[] h22VarArr = new h22[length];
        for (int i = 0; i < length; i++) {
            h22VarArr[i] = new b(bVar, this.e.b(i), iG);
        }
        this.e.m(j, j4, jL, list, h22VarArr);
        long jE = bVar.e(iG);
        long jC = jE + bVar.c(iG);
        if (!list.isEmpty()) {
            j3 = -9223372036854775807L;
        }
        long j5 = j3;
        int i2 = iG + this.g;
        int iF = this.e.f();
        swVar.f26327a = k(this.e.s(), this.d, bVar.a(this.e.b(iF), iG), i2, jE, jC, j5, this.e.t(), this.e.k(), this.f9990c[iF]);
    }

    @Override // defpackage.ww
    public int j(long j, List<? extends g22> list) {
        return (this.h != null || this.e.length() < 2) ? list.size() : this.e.p(j, list);
    }

    @Override // defpackage.ww
    public void release() {
        for (rw rwVar : this.f9990c) {
            rwVar.release();
        }
    }
}
