package w1;

import android.net.Uri;
import java.io.EOFException;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
final class c implements j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c1.o f14201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private c1.i f14202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private c1.j f14203c;

    public c(c1.o oVar) {
        this.f14201a = oVar;
    }

    @Override // w1.j0
    public void a() {
        c1.i iVar = this.f14202b;
        if (iVar != null) {
            iVar.a();
            this.f14202b = null;
        }
        this.f14203c = null;
    }

    @Override // w1.j0
    public int b(c1.w wVar) {
        return ((c1.i) com.google.android.exoplayer2.util.a.e(this.f14202b)).g((c1.j) com.google.android.exoplayer2.util.a.e(this.f14203c), wVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    @Override // w1.j0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(q2.h hVar, Uri uri, Map map, long j6, long j7, c1.k kVar) throws z0 {
        c1.f fVar = new c1.f(hVar, j6, j7);
        this.f14203c = fVar;
        if (this.f14202b != null) {
            return;
        }
        c1.i[] iVarArrB = this.f14201a.b(uri, map);
        if (iVarArrB.length == 1) {
            this.f14202b = iVarArrB[0];
        } else {
            int length = iVarArrB.length;
            int i6 = 0;
            while (true) {
                if (i6 >= length) {
                    break;
                }
                c1.i iVar = iVarArrB[i6];
                try {
                } catch (EOFException unused) {
                    if (this.f14202b != null || fVar.p() == j6) {
                    }
                } catch (Throwable th) {
                    com.google.android.exoplayer2.util.a.g(this.f14202b != null || fVar.p() == j6);
                    fVar.g();
                    throw th;
                }
                if (iVar.h(fVar)) {
                    this.f14202b = iVar;
                    com.google.android.exoplayer2.util.a.g(true);
                    fVar.g();
                    break;
                } else {
                    boolean z5 = this.f14202b != null || fVar.p() == j6;
                    com.google.android.exoplayer2.util.a.g(z5);
                    fVar.g();
                    i6++;
                }
                com.google.android.exoplayer2.util.a.g(z5);
                fVar.g();
                i6++;
            }
            if (this.f14202b == null) {
                String strK = com.google.android.exoplayer2.util.s0.K(iVarArrB);
                StringBuilder sb = new StringBuilder(String.valueOf(strK).length() + 58);
                sb.append("None of the available extractors (");
                sb.append(strK);
                sb.append(") could read the stream.");
                throw new z0(sb.toString(), (Uri) com.google.android.exoplayer2.util.a.e(uri));
            }
        }
        this.f14202b.c(kVar);
    }

    @Override // w1.j0
    public void d(long j6, long j7) {
        ((c1.i) com.google.android.exoplayer2.util.a.e(this.f14202b)).d(j6, j7);
    }

    @Override // w1.j0
    public long e() {
        c1.j jVar = this.f14203c;
        if (jVar != null) {
            return jVar.p();
        }
        return -1L;
    }

    @Override // w1.j0
    public void f() {
        c1.i iVar = this.f14202b;
        if (iVar instanceof h1.f) {
            ((h1.f) iVar).k();
        }
    }
}
