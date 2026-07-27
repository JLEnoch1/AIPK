package e1;

import android.net.Uri;
import c1.a0;
import c1.i;
import c1.j;
import c1.k;
import c1.n;
import c1.o;
import c1.p;
import c1.q;
import c1.r;
import c1.s;
import c1.w;
import c1.x;
import com.google.android.exoplayer2.f1;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.y;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d implements i {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final o f9618o = new o() { // from class: e1.c
        @Override // c1.o
        public final i[] a() {
            return d.k();
        }

        @Override // c1.o
        public /* synthetic */ i[] b(Uri uri, Map map) {
            return n.a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f9619a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f9620b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f9621c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final p.a f9622d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private k f9623e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private a0 f9624f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9625g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private n1.a f9626h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private s f9627i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9628j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9629k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private b f9630l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9631m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f9632n;

    public d() {
        this(0);
    }

    private long e(y yVar, boolean z5) {
        boolean zD;
        com.google.android.exoplayer2.util.a.e(this.f9627i);
        int iD = yVar.d();
        while (true) {
            if (iD > yVar.e() - 16) {
                if (!z5) {
                    yVar.M(iD);
                    return -1L;
                }
                while (iD <= yVar.e() - this.f9628j) {
                    yVar.M(iD);
                    try {
                        zD = p.d(yVar, this.f9627i, this.f9629k, this.f9622d);
                    } catch (IndexOutOfBoundsException unused) {
                        zD = false;
                    }
                    if (!(yVar.d() <= yVar.e() ? zD : false)) {
                        iD++;
                    }
                }
                yVar.M(yVar.e());
                return -1L;
            }
            yVar.M(iD);
            if (p.d(yVar, this.f9627i, this.f9629k, this.f9622d)) {
                break;
            }
            iD++;
        }
        yVar.M(iD);
        return this.f9622d.f3349a;
    }

    private void f(j jVar) {
        this.f9629k = q.b(jVar);
        ((k) s0.j(this.f9623e)).r(i(jVar.p(), jVar.a()));
        this.f9625g = 5;
    }

    private x i(long j6, long j7) {
        com.google.android.exoplayer2.util.a.e(this.f9627i);
        s sVar = this.f9627i;
        if (sVar.f3363k != null) {
            return new r(sVar, j6);
        }
        if (j7 == -1 || sVar.f3362j <= 0) {
            return new x.b(sVar.g());
        }
        b bVar = new b(sVar, this.f9629k, j6, j7);
        this.f9630l = bVar;
        return bVar.b();
    }

    private void j(j jVar) {
        byte[] bArr = this.f9619a;
        jVar.n(bArr, 0, bArr.length);
        jVar.g();
        this.f9625g = 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i[] k() {
        return new i[]{new d()};
    }

    private void l() {
        ((a0) s0.j(this.f9624f)).d((this.f9632n * 1000000) / ((long) ((s) s0.j(this.f9627i)).f3357e), 1, this.f9631m, 0, null);
    }

    private int m(j jVar, w wVar) {
        boolean z5;
        com.google.android.exoplayer2.util.a.e(this.f9624f);
        com.google.android.exoplayer2.util.a.e(this.f9627i);
        b bVar = this.f9630l;
        if (bVar != null && bVar.d()) {
            return this.f9630l.c(jVar, wVar);
        }
        if (this.f9632n == -1) {
            this.f9632n = p.i(jVar, this.f9627i);
            return 0;
        }
        int iE = this.f9620b.e();
        if (iE < 32768) {
            int i6 = jVar.read(this.f9620b.c(), iE, 32768 - iE);
            z5 = i6 == -1;
            if (!z5) {
                this.f9620b.L(iE + i6);
            } else if (this.f9620b.a() == 0) {
                l();
                return -1;
            }
        } else {
            z5 = false;
        }
        int iD = this.f9620b.d();
        int i7 = this.f9631m;
        int i8 = this.f9628j;
        if (i7 < i8) {
            y yVar = this.f9620b;
            yVar.N(Math.min(i8 - i7, yVar.a()));
        }
        long jE = e(this.f9620b, z5);
        int iD2 = this.f9620b.d() - iD;
        this.f9620b.M(iD);
        this.f9624f.a(this.f9620b, iD2);
        this.f9631m += iD2;
        if (jE != -1) {
            l();
            this.f9631m = 0;
            this.f9632n = jE;
        }
        if (this.f9620b.a() < 16) {
            System.arraycopy(this.f9620b.c(), this.f9620b.d(), this.f9620b.c(), 0, this.f9620b.a());
            y yVar2 = this.f9620b;
            yVar2.I(yVar2.a());
        }
        return 0;
    }

    private void n(j jVar) {
        this.f9626h = q.d(jVar, !this.f9621c);
        this.f9625g = 1;
    }

    private void o(j jVar) {
        q.a aVar = new q.a(this.f9627i);
        boolean zE = false;
        while (!zE) {
            zE = q.e(jVar, aVar);
            this.f9627i = (s) s0.j(aVar.f3350a);
        }
        com.google.android.exoplayer2.util.a.e(this.f9627i);
        this.f9628j = Math.max(this.f9627i.f3355c, 6);
        ((a0) s0.j(this.f9624f)).e(this.f9627i.h(this.f9619a, this.f9626h));
        this.f9625g = 4;
    }

    private void p(j jVar) throws f1 {
        q.j(jVar);
        this.f9625g = 3;
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(k kVar) {
        this.f9623e = kVar;
        this.f9624f = kVar.e(0, 1);
        kVar.g();
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        if (j6 == 0) {
            this.f9625g = 0;
        } else {
            b bVar = this.f9630l;
            if (bVar != null) {
                bVar.h(j7);
            }
        }
        this.f9632n = j7 != 0 ? -1L : 0L;
        this.f9631m = 0;
        this.f9620b.I(0);
    }

    @Override // c1.i
    public int g(j jVar, w wVar) throws f1 {
        int i6 = this.f9625g;
        if (i6 == 0) {
            n(jVar);
            return 0;
        }
        if (i6 == 1) {
            j(jVar);
            return 0;
        }
        if (i6 == 2) {
            p(jVar);
            return 0;
        }
        if (i6 == 3) {
            o(jVar);
            return 0;
        }
        if (i6 == 4) {
            f(jVar);
            return 0;
        }
        if (i6 == 5) {
            return m(jVar, wVar);
        }
        throw new IllegalStateException();
    }

    @Override // c1.i
    public boolean h(j jVar) {
        q.c(jVar, false);
        return q.a(jVar);
    }

    public d(int i6) {
        this.f9619a = new byte[42];
        this.f9620b = new y(new byte[32768], 0);
        this.f9621c = (i6 & 1) != 0;
        this.f9622d = new p.a();
        this.f9625g = 0;
    }
}
