package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.s1;
import com.google.android.exoplayer2.source.smoothstreaming.b;
import d2.a;
import i1.g;
import i1.o;
import i1.p;
import java.io.IOException;
import java.util.List;
import o2.j;
import q2.e0;
import q2.i0;
import q2.l;
import y1.d;
import y1.e;
import y1.f;
import y1.m;
import y1.n;

/* JADX INFO: loaded from: classes.dex */
public class a implements com.google.android.exoplayer2.source.smoothstreaming.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final e0 f4543a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4544b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f[] f4545c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final l f4546d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private j f4547e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private d2.a f4548f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f4549g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private IOException f4550h;

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.smoothstreaming.a$a, reason: collision with other inner class name */
    public static final class C0042a implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l.a f4551a;

        public C0042a(l.a aVar) {
            this.f4551a = aVar;
        }

        @Override // com.google.android.exoplayer2.source.smoothstreaming.b.a
        public com.google.android.exoplayer2.source.smoothstreaming.b a(e0 e0Var, d2.a aVar, int i6, j jVar, i0 i0Var) {
            l lVarA = this.f4551a.a();
            if (i0Var != null) {
                lVarA.i(i0Var);
            }
            return new a(e0Var, aVar, i6, jVar, lVarA);
        }
    }

    private static final class b extends y1.b {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final a.b f4552e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f4553f;

        public b(a.b bVar, int i6, int i7) {
            super(i7, bVar.f9363k - 1);
            this.f4552e = bVar;
            this.f4553f = i6;
        }
    }

    public a(e0 e0Var, d2.a aVar, int i6, j jVar, l lVar) {
        this.f4543a = e0Var;
        this.f4548f = aVar;
        this.f4544b = i6;
        this.f4547e = jVar;
        this.f4546d = lVar;
        a.b bVar = aVar.f9347f[i6];
        this.f4545c = new f[jVar.length()];
        int i7 = 0;
        while (i7 < this.f4545c.length) {
            int iF = jVar.f(i7);
            s0 s0Var = bVar.f9362j[iF];
            p[] pVarArr = s0Var.f4187q != null ? ((a.C0153a) com.google.android.exoplayer2.util.a.e(aVar.f9346e)).f9352c : null;
            int i8 = bVar.f9353a;
            int i9 = i7;
            this.f4545c[i9] = new d(new g(3, null, new o(iF, i8, bVar.f9355c, -9223372036854775807L, aVar.f9348g, s0Var, 0, pVarArr, i8 == 2 ? 4 : 0, null, null)), bVar.f9353a, s0Var);
            i7 = i9 + 1;
        }
    }

    private static m l(s0 s0Var, l lVar, Uri uri, int i6, long j6, long j7, long j8, int i7, Object obj, f fVar) {
        return new y1.j(lVar, new q2.o(uri), s0Var, i7, obj, j6, j7, j8, -9223372036854775807L, i6, 1, j6, fVar);
    }

    private long m(long j6) {
        d2.a aVar = this.f4548f;
        if (!aVar.f9345d) {
            return -9223372036854775807L;
        }
        a.b bVar = aVar.f9347f[this.f4544b];
        int i6 = bVar.f9363k - 1;
        return (bVar.e(i6) + bVar.c(i6)) - j6;
    }

    @Override // y1.i
    public void a() {
        for (f fVar : this.f4545c) {
            fVar.a();
        }
    }

    @Override // y1.i
    public void b() throws IOException {
        IOException iOException = this.f4550h;
        if (iOException != null) {
            throw iOException;
        }
        this.f4543a.b();
    }

    @Override // y1.i
    public long c(long j6, s1 s1Var) {
        a.b bVar = this.f4548f.f9347f[this.f4544b];
        int iD = bVar.d(j6);
        long jE = bVar.e(iD);
        return s1Var.a(j6, jE, (jE >= j6 || iD >= bVar.f9363k + (-1)) ? jE : bVar.e(iD + 1));
    }

    @Override // com.google.android.exoplayer2.source.smoothstreaming.b
    public void d(j jVar) {
        this.f4547e = jVar;
    }

    @Override // y1.i
    public int e(long j6, List list) {
        return (this.f4550h != null || this.f4547e.length() < 2) ? list.size() : this.f4547e.g(j6, list);
    }

    @Override // y1.i
    public final void f(long j6, long j7, List list, y1.g gVar) {
        int iG;
        long j8 = j7;
        if (this.f4550h != null) {
            return;
        }
        a.b bVar = this.f4548f.f9347f[this.f4544b];
        if (bVar.f9363k == 0) {
            gVar.f14703b = !r4.f9345d;
            return;
        }
        if (list.isEmpty()) {
            iG = bVar.d(j8);
        } else {
            iG = (int) (((m) list.get(list.size() - 1)).g() - ((long) this.f4549g));
            if (iG < 0) {
                this.f4550h = new w1.b();
                return;
            }
        }
        if (iG >= bVar.f9363k) {
            gVar.f14703b = !this.f4548f.f9345d;
            return;
        }
        long j9 = j8 - j6;
        long jM = m(j6);
        int length = this.f4547e.length();
        n[] nVarArr = new n[length];
        for (int i6 = 0; i6 < length; i6++) {
            nVarArr[i6] = new b(bVar, this.f4547e.f(i6), iG);
        }
        this.f4547e.b(j6, j9, jM, list, nVarArr);
        long jE = bVar.e(iG);
        long jC = jE + bVar.c(iG);
        if (!list.isEmpty()) {
            j8 = -9223372036854775807L;
        }
        long j10 = j8;
        int i7 = iG + this.f4549g;
        int iN = this.f4547e.n();
        gVar.f14702a = l(this.f4547e.l(), this.f4546d, bVar.a(this.f4547e.f(iN), iG), i7, jE, jC, j10, this.f4547e.m(), this.f4547e.p(), this.f4545c[iN]);
    }

    @Override // y1.i
    public boolean h(e eVar, boolean z5, Exception exc, long j6) {
        if (z5 && j6 != -9223372036854775807L) {
            j jVar = this.f4547e;
            if (jVar.a(jVar.h(eVar.f14696d), j6)) {
                return true;
            }
        }
        return false;
    }

    @Override // y1.i
    public void i(e eVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0034  */
    @Override // com.google.android.exoplayer2.source.smoothstreaming.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void j(d2.a aVar) {
        a.b[] bVarArr = this.f4548f.f9347f;
        int i6 = this.f4544b;
        a.b bVar = bVarArr[i6];
        int i7 = bVar.f9363k;
        a.b bVar2 = aVar.f9347f[i6];
        if (i7 == 0 || bVar2.f9363k == 0) {
            this.f4549g += i7;
        } else {
            int i8 = i7 - 1;
            long jE = bVar.e(i8) + bVar.c(i8);
            long jE2 = bVar2.e(0);
            if (jE > jE2) {
                this.f4549g += bVar.d(jE2);
            }
        }
        this.f4548f = aVar;
    }

    @Override // y1.i
    public boolean k(long j6, e eVar, List list) {
        if (this.f4550h != null) {
            return false;
        }
        return this.f4547e.i(j6, eVar, list);
    }
}
