package l1;

import android.net.Uri;
import android.util.SparseArray;
import c1.x;
import java.util.Map;
import l1.i0;
import okio.internal._BufferKt;

/* JADX INFO: loaded from: classes.dex */
public final class a0 implements c1.i {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final c1.o f11624l = new c1.o() { // from class: l1.z
        @Override // c1.o
        public final c1.i[] a() {
            return a0.e();
        }

        @Override // c1.o
        public /* synthetic */ c1.i[] b(Uri uri, Map map) {
            return c1.n.a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.k0 f11625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SparseArray f11626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.util.y f11627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y f11628d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11629e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f11630f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f11631g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private long f11632h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private x f11633i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private c1.k f11634j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f11635k;

    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final m f11636a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.k0 f11637b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final com.google.android.exoplayer2.util.x f11638c = new com.google.android.exoplayer2.util.x(new byte[64]);

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f11639d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f11640e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f11641f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private int f11642g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private long f11643h;

        public a(m mVar, com.google.android.exoplayer2.util.k0 k0Var) {
            this.f11636a = mVar;
            this.f11637b = k0Var;
        }

        private void b() {
            this.f11638c.r(8);
            this.f11639d = this.f11638c.g();
            this.f11640e = this.f11638c.g();
            this.f11638c.r(6);
            this.f11642g = this.f11638c.h(8);
        }

        private void c() {
            this.f11643h = 0L;
            if (this.f11639d) {
                this.f11638c.r(4);
                long jH = ((long) this.f11638c.h(3)) << 30;
                this.f11638c.r(1);
                long jH2 = jH | ((long) (this.f11638c.h(15) << 15));
                this.f11638c.r(1);
                long jH3 = jH2 | ((long) this.f11638c.h(15));
                this.f11638c.r(1);
                if (!this.f11641f && this.f11640e) {
                    this.f11638c.r(4);
                    long jH4 = ((long) this.f11638c.h(3)) << 30;
                    this.f11638c.r(1);
                    long jH5 = jH4 | ((long) (this.f11638c.h(15) << 15));
                    this.f11638c.r(1);
                    long jH6 = jH5 | ((long) this.f11638c.h(15));
                    this.f11638c.r(1);
                    this.f11637b.b(jH6);
                    this.f11641f = true;
                }
                this.f11643h = this.f11637b.b(jH3);
            }
        }

        public void a(com.google.android.exoplayer2.util.y yVar) {
            yVar.i(this.f11638c.f4816a, 0, 3);
            this.f11638c.p(0);
            b();
            yVar.i(this.f11638c.f4816a, 0, this.f11642g);
            this.f11638c.p(0);
            c();
            this.f11636a.e(this.f11643h, 4);
            this.f11636a.c(yVar);
            this.f11636a.d();
        }

        public void d() {
            this.f11641f = false;
            this.f11636a.a();
        }
    }

    public a0() {
        this(new com.google.android.exoplayer2.util.k0(0L));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ c1.i[] e() {
        return new c1.i[]{new a0()};
    }

    private void f(long j6) {
        c1.k kVar;
        c1.x bVar;
        if (this.f11635k) {
            return;
        }
        this.f11635k = true;
        if (this.f11628d.c() != -9223372036854775807L) {
            x xVar = new x(this.f11628d.d(), this.f11628d.c(), j6);
            this.f11633i = xVar;
            kVar = this.f11634j;
            bVar = xVar.b();
        } else {
            kVar = this.f11634j;
            bVar = new x.b(this.f11628d.c());
        }
        kVar.r(bVar);
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(c1.k kVar) {
        this.f11634j = kVar;
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        if ((this.f11625a.e() == -9223372036854775807L) || (this.f11625a.c() != 0 && this.f11625a.c() != j7)) {
            this.f11625a.g();
            this.f11625a.h(j7);
        }
        x xVar = this.f11633i;
        if (xVar != null) {
            xVar.h(j7);
        }
        for (int i6 = 0; i6 < this.f11626b.size(); i6++) {
            ((a) this.f11626b.valueAt(i6)).d();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00f8  */
    @Override // c1.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public int g(c1.j jVar, c1.w wVar) {
        m nVar;
        int iG;
        com.google.android.exoplayer2.util.a.i(this.f11634j);
        long jA = jVar.a();
        if ((jA != -1) && !this.f11628d.e()) {
            return this.f11628d.g(jVar, wVar);
        }
        f(jA);
        x xVar = this.f11633i;
        if (xVar != null && xVar.d()) {
            return this.f11633i.c(jVar, wVar);
        }
        jVar.g();
        long jM = jA != -1 ? jA - jVar.m() : -1L;
        if ((jM != -1 && jM < 4) || !jVar.l(this.f11627c.c(), 0, 4, true)) {
            return -1;
        }
        this.f11627c.M(0);
        int iK = this.f11627c.k();
        if (iK == 441) {
            return -1;
        }
        if (iK == 442) {
            jVar.n(this.f11627c.c(), 0, 10);
            this.f11627c.M(9);
            iG = (this.f11627c.A() & 7) + 14;
        } else {
            if (iK != 443) {
                if (((iK & (-256)) >> 8) != 1) {
                    jVar.h(1);
                    return 0;
                }
                int i6 = iK & 255;
                a aVar = (a) this.f11626b.get(i6);
                if (!this.f11629e) {
                    if (aVar == null) {
                        if (i6 == 189) {
                            nVar = new c();
                        } else if ((i6 & 224) == 192) {
                            nVar = new t();
                        } else if ((i6 & 240) == 224) {
                            nVar = new n();
                            this.f11631g = true;
                            this.f11632h = jVar.p();
                            if (nVar != null) {
                                nVar.f(this.f11634j, new i0.d(i6, 256));
                                aVar = new a(nVar, this.f11625a);
                                this.f11626b.put(i6, aVar);
                            }
                        } else {
                            nVar = null;
                            if (nVar != null) {
                            }
                        }
                        this.f11630f = true;
                        this.f11632h = jVar.p();
                        if (nVar != null) {
                        }
                    }
                    if (jVar.p() > ((this.f11630f && this.f11631g) ? this.f11632h + 8192 : 1048576L)) {
                        this.f11629e = true;
                        this.f11634j.g();
                    }
                }
                jVar.n(this.f11627c.c(), 0, 2);
                this.f11627c.M(0);
                int iG2 = this.f11627c.G() + 6;
                if (aVar == null) {
                    jVar.h(iG2);
                } else {
                    this.f11627c.I(iG2);
                    jVar.readFully(this.f11627c.c(), 0, iG2);
                    this.f11627c.M(6);
                    aVar.a(this.f11627c);
                    com.google.android.exoplayer2.util.y yVar = this.f11627c;
                    yVar.L(yVar.b());
                }
                return 0;
            }
            jVar.n(this.f11627c.c(), 0, 2);
            this.f11627c.M(0);
            iG = this.f11627c.G() + 6;
        }
        jVar.h(iG);
        return 0;
    }

    @Override // c1.i
    public boolean h(c1.j jVar) {
        byte[] bArr = new byte[14];
        jVar.n(bArr, 0, 14);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        jVar.o(bArr[13] & 7);
        jVar.n(bArr, 0, 3);
        return 1 == ((((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8)) | (bArr[2] & 255));
    }

    public a0(com.google.android.exoplayer2.util.k0 k0Var) {
        this.f11625a = k0Var;
        this.f11627c = new com.google.android.exoplayer2.util.y(_BufferKt.SEGMENTING_THRESHOLD);
        this.f11626b = new SparseArray();
        this.f11628d = new y();
    }
}
