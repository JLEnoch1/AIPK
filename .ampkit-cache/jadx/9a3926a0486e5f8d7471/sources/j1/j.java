package j1;

import c1.c0;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.s0;
import com.google.android.exoplayer2.util.y;
import j1.i;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
final class j extends i {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private a f11412n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f11413o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f11414p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private c0.d f11415q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private c0.b f11416r;

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final c0.d f11417a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final c0.b f11418b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final byte[] f11419c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final c0.c[] f11420d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f11421e;

        public a(c0.d dVar, c0.b bVar, byte[] bArr, c0.c[] cVarArr, int i6) {
            this.f11417a = dVar;
            this.f11418b = bVar;
            this.f11419c = bArr;
            this.f11420d = cVarArr;
            this.f11421e = i6;
        }
    }

    j() {
    }

    static void l(y yVar, long j6) {
        if (yVar.b() < yVar.e() + 4) {
            yVar.J(Arrays.copyOf(yVar.c(), yVar.e() + 4));
        } else {
            yVar.L(yVar.e() + 4);
        }
        byte[] bArrC = yVar.c();
        bArrC[yVar.e() - 4] = (byte) (j6 & 255);
        bArrC[yVar.e() - 3] = (byte) ((j6 >>> 8) & 255);
        bArrC[yVar.e() - 2] = (byte) ((j6 >>> 16) & 255);
        bArrC[yVar.e() - 1] = (byte) ((j6 >>> 24) & 255);
    }

    private static int m(byte b6, a aVar) {
        return !aVar.f11420d[n(b6, aVar.f11421e, 1)].f3300a ? aVar.f11417a.f3310g : aVar.f11417a.f3311h;
    }

    static int n(byte b6, int i6, int i7) {
        return (b6 >> i7) & (255 >>> (8 - i6));
    }

    public static boolean p(y yVar) {
        try {
            return c0.l(1, yVar, true);
        } catch (f1 unused) {
            return false;
        }
    }

    @Override // j1.i
    protected void d(long j6) {
        super.d(j6);
        this.f11414p = j6 != 0;
        c0.d dVar = this.f11415q;
        this.f11413o = dVar != null ? dVar.f3310g : 0;
    }

    @Override // j1.i
    protected long e(y yVar) {
        if ((yVar.c()[0] & 1) == 1) {
            return -1L;
        }
        int iM = m(yVar.c()[0], this.f11412n);
        long j6 = this.f11414p ? (this.f11413o + iM) / 4 : 0;
        l(yVar, j6);
        this.f11414p = true;
        this.f11413o = iM;
        return j6;
    }

    @Override // j1.i
    protected boolean h(y yVar, long j6, i.b bVar) throws f1 {
        if (this.f11412n != null) {
            return false;
        }
        a aVarO = o(yVar);
        this.f11412n = aVarO;
        if (aVarO == null) {
            return true;
        }
        c0.d dVar = aVarO.f11417a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(dVar.f3313j);
        arrayList.add(this.f11412n.f11419c);
        bVar.f11410a = new s0.b().e0("audio/vorbis").G(dVar.f3308e).Z(dVar.f3307d).H(dVar.f3305b).f0(dVar.f3306c).T(arrayList).E();
        return true;
    }

    @Override // j1.i
    protected void j(boolean z5) {
        super.j(z5);
        if (z5) {
            this.f11412n = null;
            this.f11415q = null;
            this.f11416r = null;
        }
        this.f11413o = 0;
        this.f11414p = false;
    }

    a o(y yVar) throws f1 {
        if (this.f11415q == null) {
            this.f11415q = c0.j(yVar);
            return null;
        }
        if (this.f11416r == null) {
            this.f11416r = c0.h(yVar);
            return null;
        }
        byte[] bArr = new byte[yVar.e()];
        System.arraycopy(yVar.c(), 0, bArr, 0, yVar.e());
        return new a(this.f11415q, this.f11416r, bArr, c0.k(yVar, this.f11415q.f3305b), c0.a(r5.length - 1));
    }
}
