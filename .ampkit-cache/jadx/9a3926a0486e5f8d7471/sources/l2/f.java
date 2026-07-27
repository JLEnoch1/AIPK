package l2;

import android.text.Layout;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f12025a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12026b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f12027c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f12028d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12029e;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private float f12035k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private String f12036l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private Layout.Alignment f12039o;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f12030f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f12031g = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f12032h = -1;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12033i = -1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12034j = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f12037m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f12038n = -1;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12040p = -1;

    private f o(f fVar, boolean z5) {
        int i6;
        Layout.Alignment alignment;
        String str;
        if (fVar != null) {
            if (!this.f12027c && fVar.f12027c) {
                t(fVar.f12026b);
            }
            if (this.f12032h == -1) {
                this.f12032h = fVar.f12032h;
            }
            if (this.f12033i == -1) {
                this.f12033i = fVar.f12033i;
            }
            if (this.f12025a == null && (str = fVar.f12025a) != null) {
                this.f12025a = str;
            }
            if (this.f12030f == -1) {
                this.f12030f = fVar.f12030f;
            }
            if (this.f12031g == -1) {
                this.f12031g = fVar.f12031g;
            }
            if (this.f12038n == -1) {
                this.f12038n = fVar.f12038n;
            }
            if (this.f12039o == null && (alignment = fVar.f12039o) != null) {
                this.f12039o = alignment;
            }
            if (this.f12040p == -1) {
                this.f12040p = fVar.f12040p;
            }
            if (this.f12034j == -1) {
                this.f12034j = fVar.f12034j;
                this.f12035k = fVar.f12035k;
            }
            if (z5 && !this.f12029e && fVar.f12029e) {
                r(fVar.f12028d);
            }
            if (z5 && this.f12037m == -1 && (i6 = fVar.f12037m) != -1) {
                this.f12037m = i6;
            }
        }
        return this;
    }

    public f A(int i6) {
        this.f12038n = i6;
        return this;
    }

    public f B(int i6) {
        this.f12037m = i6;
        return this;
    }

    public f C(Layout.Alignment alignment) {
        this.f12039o = alignment;
        return this;
    }

    public f D(boolean z5) {
        this.f12040p = z5 ? 1 : 0;
        return this;
    }

    public f E(boolean z5) {
        this.f12031g = z5 ? 1 : 0;
        return this;
    }

    public f a(f fVar) {
        return o(fVar, true);
    }

    public int b() {
        if (this.f12029e) {
            return this.f12028d;
        }
        throw new IllegalStateException("Background color has not been defined.");
    }

    public int c() {
        if (this.f12027c) {
            return this.f12026b;
        }
        throw new IllegalStateException("Font color has not been defined.");
    }

    public String d() {
        return this.f12025a;
    }

    public float e() {
        return this.f12035k;
    }

    public int f() {
        return this.f12034j;
    }

    public String g() {
        return this.f12036l;
    }

    public int h() {
        return this.f12038n;
    }

    public int i() {
        return this.f12037m;
    }

    public int j() {
        int i6 = this.f12032h;
        if (i6 == -1 && this.f12033i == -1) {
            return -1;
        }
        return (i6 == 1 ? 1 : 0) | (this.f12033i == 1 ? 2 : 0);
    }

    public Layout.Alignment k() {
        return this.f12039o;
    }

    public boolean l() {
        return this.f12040p == 1;
    }

    public boolean m() {
        return this.f12029e;
    }

    public boolean n() {
        return this.f12027c;
    }

    public boolean p() {
        return this.f12030f == 1;
    }

    public boolean q() {
        return this.f12031g == 1;
    }

    public f r(int i6) {
        this.f12028d = i6;
        this.f12029e = true;
        return this;
    }

    public f s(boolean z5) {
        this.f12032h = z5 ? 1 : 0;
        return this;
    }

    public f t(int i6) {
        this.f12026b = i6;
        this.f12027c = true;
        return this;
    }

    public f u(String str) {
        this.f12025a = str;
        return this;
    }

    public f v(float f6) {
        this.f12035k = f6;
        return this;
    }

    public f w(int i6) {
        this.f12034j = i6;
        return this;
    }

    public f x(String str) {
        this.f12036l = str;
        return this;
    }

    public f y(boolean z5) {
        this.f12033i = z5 ? 1 : 0;
        return this;
    }

    public f z(boolean z5) {
        this.f12030f = z5 ? 1 : 0;
        return this;
    }
}
