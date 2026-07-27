package f1;

import android.net.Uri;
import c1.i;
import c1.j;
import c1.k;
import c1.n;
import c1.o;
import c1.v;
import c1.w;
import c1.x;
import com.google.android.exoplayer2.util.y;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class c implements i {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final o f9975q = new o() { // from class: f1.b
        @Override // c1.o
        public final i[] a() {
            return c.i();
        }

        @Override // c1.o
        public /* synthetic */ i[] b(Uri uri, Map map) {
            return n.a(this, uri, map);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private k f9981f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private long f9984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9985j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9986k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9987l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f9988m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f9989n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private a f9990o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private f f9991p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final y f9976a = new y(4);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f9977b = new y(9);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y f9978c = new y(11);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y f9979d = new y();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d f9980e = new d();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9982g = 1;

    private void e() {
        if (this.f9989n) {
            return;
        }
        this.f9981f.r(new x.b(-9223372036854775807L));
        this.f9989n = true;
    }

    private long f() {
        if (this.f9983h) {
            return this.f9984i + this.f9988m;
        }
        if (this.f9980e.d() == -9223372036854775807L) {
            return 0L;
        }
        return this.f9988m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i[] i() {
        return new i[]{new c()};
    }

    private y j(j jVar) {
        if (this.f9987l > this.f9979d.b()) {
            y yVar = this.f9979d;
            yVar.K(new byte[Math.max(yVar.b() * 2, this.f9987l)], 0);
        } else {
            this.f9979d.M(0);
        }
        this.f9979d.L(this.f9987l);
        jVar.readFully(this.f9979d.c(), 0, this.f9987l);
        return this.f9979d;
    }

    private boolean k(j jVar) {
        if (!jVar.d(this.f9977b.c(), 0, 9, true)) {
            return false;
        }
        this.f9977b.M(0);
        this.f9977b.N(4);
        int iA = this.f9977b.A();
        boolean z5 = (iA & 4) != 0;
        boolean z6 = (iA & 1) != 0;
        if (z5 && this.f9990o == null) {
            this.f9990o = new a(this.f9981f.e(8, 1));
        }
        if (z6 && this.f9991p == null) {
            this.f9991p = new f(this.f9981f.e(9, 2));
        }
        this.f9981f.g();
        this.f9985j = (this.f9977b.k() - 9) + 4;
        this.f9982g = 2;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0071 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean l(j jVar) {
        boolean zA;
        boolean z5;
        e eVar;
        long jF = f();
        int i6 = this.f9986k;
        if (i6 == 8 && this.f9990o != null) {
            e();
            eVar = this.f9990o;
        } else {
            if (i6 != 9 || this.f9991p == null) {
                if (i6 != 18 || this.f9989n) {
                    jVar.h(this.f9987l);
                    zA = false;
                    z5 = false;
                    if (!this.f9983h && zA) {
                        this.f9983h = true;
                        this.f9984i = this.f9980e.d() != -9223372036854775807L ? -this.f9988m : 0L;
                    }
                    this.f9985j = 4;
                    this.f9982g = 2;
                    return z5;
                }
                zA = this.f9980e.a(j(jVar), jF);
                long jD = this.f9980e.d();
                if (jD != -9223372036854775807L) {
                    this.f9981f.r(new v(this.f9980e.e(), this.f9980e.f(), jD));
                    this.f9989n = true;
                }
                z5 = true;
                if (!this.f9983h) {
                    this.f9983h = true;
                    this.f9984i = this.f9980e.d() != -9223372036854775807L ? -this.f9988m : 0L;
                }
                this.f9985j = 4;
                this.f9982g = 2;
                return z5;
            }
            e();
            eVar = this.f9991p;
        }
        zA = eVar.a(j(jVar), jF);
        z5 = true;
        if (!this.f9983h) {
        }
        this.f9985j = 4;
        this.f9982g = 2;
        return z5;
    }

    private boolean m(j jVar) {
        if (!jVar.d(this.f9978c.c(), 0, 11, true)) {
            return false;
        }
        this.f9978c.M(0);
        this.f9986k = this.f9978c.A();
        this.f9987l = this.f9978c.D();
        this.f9988m = this.f9978c.D();
        this.f9988m = (((long) (this.f9978c.A() << 24)) | this.f9988m) * 1000;
        this.f9978c.N(3);
        this.f9982g = 4;
        return true;
    }

    private void n(j jVar) {
        jVar.h(this.f9985j);
        this.f9985j = 0;
        this.f9982g = 3;
    }

    @Override // c1.i
    public void a() {
    }

    @Override // c1.i
    public void c(k kVar) {
        this.f9981f = kVar;
    }

    @Override // c1.i
    public void d(long j6, long j7) {
        if (j6 == 0) {
            this.f9982g = 1;
            this.f9983h = false;
        } else {
            this.f9982g = 3;
        }
        this.f9985j = 0;
    }

    @Override // c1.i
    public int g(j jVar, w wVar) {
        com.google.android.exoplayer2.util.a.i(this.f9981f);
        while (true) {
            int i6 = this.f9982g;
            if (i6 != 1) {
                if (i6 == 2) {
                    n(jVar);
                } else if (i6 != 3) {
                    if (i6 != 4) {
                        throw new IllegalStateException();
                    }
                    if (l(jVar)) {
                        return 0;
                    }
                } else if (!m(jVar)) {
                    return -1;
                }
            } else if (!k(jVar)) {
                return -1;
            }
        }
    }

    @Override // c1.i
    public boolean h(j jVar) {
        jVar.n(this.f9976a.c(), 0, 3);
        this.f9976a.M(0);
        if (this.f9976a.D() != 4607062) {
            return false;
        }
        jVar.n(this.f9976a.c(), 0, 2);
        this.f9976a.M(0);
        if ((this.f9976a.G() & 250) != 0) {
            return false;
        }
        jVar.n(this.f9976a.c(), 0, 4);
        this.f9976a.M(0);
        int iK = this.f9976a.k();
        jVar.g();
        jVar.o(iK);
        jVar.n(this.f9976a.c(), 0, 4);
        this.f9976a.M(0);
        return this.f9976a.k() == 0;
    }
}
