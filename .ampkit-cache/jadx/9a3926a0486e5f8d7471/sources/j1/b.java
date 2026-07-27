package j1;

import c1.p;
import c1.q;
import c1.r;
import c1.s;
import c1.x;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import j1.i;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class b extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private s f11369n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f11370o;

    private static final class a implements g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private s f11371a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private s.a f11372b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f11373c = -1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f11374d = -1;

        public a(s sVar, s.a aVar) {
            this.f11371a = sVar;
            this.f11372b = aVar;
        }

        @Override // j1.g
        public x a() {
            com.google.android.exoplayer2.util.a.g(this.f11373c != -1);
            return new r(this.f11371a, this.f11373c);
        }

        @Override // j1.g
        public long b(c1.j jVar) {
            long j6 = this.f11374d;
            if (j6 < 0) {
                return -1L;
            }
            long j7 = -(j6 + 2);
            this.f11374d = -1L;
            return j7;
        }

        @Override // j1.g
        public void c(long j6) {
            long[] jArr = this.f11372b.f3365a;
            this.f11374d = jArr[s0.i(jArr, j6, true, true)];
        }

        public void d(long j6) {
            this.f11373c = j6;
        }
    }

    b() {
    }

    private int l(y yVar) {
        int i6 = (yVar.c()[2] & 255) >> 4;
        if (i6 == 6 || i6 == 7) {
            yVar.N(4);
            yVar.H();
        }
        int iJ = p.j(yVar, i6);
        yVar.M(0);
        return iJ;
    }

    private static boolean m(byte[] bArr) {
        return bArr[0] == -1;
    }

    public static boolean n(y yVar) {
        return yVar.a() >= 5 && yVar.A() == 127 && yVar.C() == 1179402563;
    }

    @Override // j1.i
    protected long e(y yVar) {
        if (m(yVar.c())) {
            return l(yVar);
        }
        return -1L;
    }

    @Override // j1.i
    protected boolean h(y yVar, long j6, i.b bVar) {
        byte[] bArrC = yVar.c();
        s sVar = this.f11369n;
        if (sVar == null) {
            s sVar2 = new s(bArrC, 17);
            this.f11369n = sVar2;
            bVar.f11410a = sVar2.h(Arrays.copyOfRange(bArrC, 9, yVar.e()), null);
            return true;
        }
        if ((bArrC[0] & 127) == 3) {
            s.a aVarH = q.h(yVar);
            s sVarC = sVar.c(aVarH);
            this.f11369n = sVarC;
            this.f11370o = new a(sVarC, aVarH);
            return true;
        }
        if (!m(bArrC)) {
            return true;
        }
        a aVar = this.f11370o;
        if (aVar != null) {
            aVar.d(j6);
            bVar.f11411b = this.f11370o;
        }
        return false;
    }

    @Override // j1.i
    protected void j(boolean z5) {
        super.j(z5);
        if (z5) {
            this.f11369n = null;
            this.f11370o = null;
        }
    }
}
