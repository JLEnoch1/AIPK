package i1;

import com.google.android.exoplayer2.util.y;

/* JADX INFO: loaded from: classes.dex */
final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f11208a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f11209b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f11210c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f11211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f11212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f11213f;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f11220m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public p f11222o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f11224q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f11225r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f11226s;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long[] f11214g = new long[0];

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int[] f11215h = new int[0];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f11216i = new int[0];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f11217j = new int[0];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public long[] f11218k = new long[0];

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean[] f11219l = new boolean[0];

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean[] f11221n = new boolean[0];

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final y f11223p = new y();

    public void a(c1.j jVar) {
        jVar.readFully(this.f11223p.c(), 0, this.f11223p.e());
        this.f11223p.M(0);
        this.f11224q = false;
    }

    public void b(y yVar) {
        yVar.i(this.f11223p.c(), 0, this.f11223p.e());
        this.f11223p.M(0);
        this.f11224q = false;
    }

    public long c(int i6) {
        return this.f11218k[i6] + ((long) this.f11217j[i6]);
    }

    public void d(int i6) {
        this.f11223p.I(i6);
        this.f11220m = true;
        this.f11224q = true;
    }

    public void e(int i6, int i7) {
        this.f11212e = i6;
        this.f11213f = i7;
        if (this.f11215h.length < i6) {
            this.f11214g = new long[i6];
            this.f11215h = new int[i6];
        }
        if (this.f11216i.length < i7) {
            int i8 = (i7 * 125) / 100;
            this.f11216i = new int[i8];
            this.f11217j = new int[i8];
            this.f11218k = new long[i8];
            this.f11219l = new boolean[i8];
            this.f11221n = new boolean[i8];
        }
    }

    public void f() {
        this.f11212e = 0;
        this.f11225r = 0L;
        this.f11226s = false;
        this.f11220m = false;
        this.f11224q = false;
        this.f11222o = null;
    }

    public boolean g(int i6) {
        return this.f11220m && this.f11221n[i6];
    }
}
