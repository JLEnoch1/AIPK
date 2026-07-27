package e5;

/* JADX INFO: loaded from: classes.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private f5.d f9828a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private f5.c f9829b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f9830c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f5.e f9831d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f9832e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9833f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private f5.a f9834g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private f5.b f9835h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f9836i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f9837j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f9838k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f9839l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private long f9840m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private long f9841n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f9842o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f9843p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f9844q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f9845r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a f9846s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f9847t;

    public enum a {
        INCLUDE_LINK_ONLY,
        INCLUDE_LINKED_FILE_ONLY,
        INCLUDE_LINK_AND_LINKED_FILE
    }

    public q() {
        this.f9828a = f5.d.DEFLATE;
        this.f9829b = f5.c.NORMAL;
        this.f9830c = false;
        this.f9831d = f5.e.NONE;
        this.f9832e = true;
        this.f9833f = true;
        this.f9834g = f5.a.KEY_STRENGTH_256;
        this.f9835h = f5.b.TWO;
        this.f9836i = true;
        this.f9840m = System.currentTimeMillis();
        this.f9841n = -1L;
        this.f9842o = true;
        this.f9843p = true;
        this.f9846s = a.INCLUDE_LINKED_FILE_ONLY;
    }

    public void A(long j6) {
        this.f9841n = j6;
    }

    public void B(String str) {
        this.f9839l = str;
    }

    public void C(long j6) {
        if (j6 <= 0) {
            return;
        }
        this.f9840m = j6;
    }

    public void D(boolean z5) {
        this.f9842o = z5;
    }

    public f5.a a() {
        return this.f9834g;
    }

    public f5.b b() {
        return this.f9835h;
    }

    public f5.c c() {
        return this.f9829b;
    }

    public Object clone() {
        return super.clone();
    }

    public f5.d d() {
        return this.f9828a;
    }

    public String e() {
        return this.f9838k;
    }

    public f5.e f() {
        return this.f9831d;
    }

    public long g() {
        return this.f9837j;
    }

    public long h() {
        return this.f9841n;
    }

    public g i() {
        return null;
    }

    public String j() {
        return this.f9845r;
    }

    public String k() {
        return this.f9839l;
    }

    public long l() {
        return this.f9840m;
    }

    public String m() {
        return this.f9844q;
    }

    public a n() {
        return this.f9846s;
    }

    public boolean o() {
        return this.f9830c;
    }

    public boolean p() {
        return this.f9836i;
    }

    public boolean q() {
        return this.f9843p;
    }

    public boolean r() {
        return this.f9832e;
    }

    public boolean s() {
        return this.f9833f;
    }

    public boolean t() {
        return this.f9847t;
    }

    public boolean u() {
        return this.f9842o;
    }

    public void v(f5.c cVar) {
        this.f9829b = cVar;
    }

    public void w(f5.d dVar) {
        this.f9828a = dVar;
    }

    public void x(boolean z5) {
        this.f9830c = z5;
    }

    public void y(f5.e eVar) {
        this.f9831d = eVar;
    }

    public void z(long j6) {
        this.f9837j = j6;
    }

    public q(q qVar) {
        this.f9828a = f5.d.DEFLATE;
        this.f9829b = f5.c.NORMAL;
        this.f9830c = false;
        this.f9831d = f5.e.NONE;
        this.f9832e = true;
        this.f9833f = true;
        this.f9834g = f5.a.KEY_STRENGTH_256;
        this.f9835h = f5.b.TWO;
        this.f9836i = true;
        this.f9840m = System.currentTimeMillis();
        this.f9841n = -1L;
        this.f9842o = true;
        this.f9843p = true;
        this.f9846s = a.INCLUDE_LINKED_FILE_ONLY;
        this.f9828a = qVar.d();
        this.f9829b = qVar.c();
        this.f9830c = qVar.o();
        this.f9831d = qVar.f();
        this.f9832e = qVar.r();
        this.f9833f = qVar.s();
        this.f9834g = qVar.a();
        this.f9835h = qVar.b();
        this.f9836i = qVar.p();
        this.f9837j = qVar.g();
        this.f9838k = qVar.e();
        this.f9839l = qVar.k();
        this.f9840m = qVar.l();
        this.f9841n = qVar.h();
        this.f9842o = qVar.u();
        this.f9843p = qVar.q();
        this.f9844q = qVar.m();
        this.f9845r = qVar.j();
        this.f9846s = qVar.n();
        qVar.i();
        this.f9847t = qVar.t();
    }
}
