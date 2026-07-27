package e4;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f9716a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9717b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f9718c = 0.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9719d = 51;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9720e = 0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f9721f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9722g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f9723h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9724i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9725j;

    public b() {
        r(0);
        l(false);
        s(0.0f);
        m(0);
        o(0);
        k(true);
    }

    public int a() {
        return this.f9719d;
    }

    public int b() {
        return this.f9720e;
    }

    public int c() {
        return this.f9716a == 0 ? this.f9724i : this.f9725j;
    }

    public int d() {
        return this.f9716a == 0 ? this.f9721f : this.f9722g;
    }

    public int e() {
        return this.f9716a == 0 ? this.f9722g : this.f9721f;
    }

    public int f() {
        return this.f9716a;
    }

    public int g() {
        return this.f9716a == 0 ? this.f9725j : this.f9724i;
    }

    public float h() {
        return this.f9718c;
    }

    public boolean i() {
        return this.f9723h;
    }

    public boolean j() {
        return this.f9717b;
    }

    public void k(boolean z5) {
        this.f9723h = z5;
    }

    public void l(boolean z5) {
        this.f9717b = z5;
    }

    public void m(int i6) {
        this.f9719d = i6;
    }

    public void n(int i6) {
        this.f9725j = i6;
    }

    public void o(int i6) {
        if (i6 != 1) {
            i6 = 0;
        }
        this.f9720e = i6;
    }

    public void p(int i6) {
        this.f9722g = i6;
    }

    public void q(int i6) {
        this.f9721f = i6;
    }

    public void r(int i6) {
        if (i6 != 1) {
            i6 = 0;
        }
        this.f9716a = i6;
    }

    public void s(float f6) {
        this.f9718c = Math.max(0.0f, f6);
    }

    public void t(int i6) {
        this.f9724i = i6;
    }
}
