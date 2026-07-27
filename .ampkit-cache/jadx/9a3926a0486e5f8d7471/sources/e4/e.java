package e4;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b f9738a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final View f9739b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9740c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private float f9741d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f9742e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f9743f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f9744g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f9745h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f9746i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f9747j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f9748k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f9749l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f9750m;

    public e(b bVar, View view) {
        this.f9738a = bVar;
        this.f9739b = view;
    }

    public int a() {
        return this.f9742e;
    }

    public int b() {
        return this.f9746i;
    }

    public int c() {
        return this.f9740c;
    }

    public int d() {
        return this.f9738a.f() == 0 ? this.f9740c : this.f9744g;
    }

    public int e() {
        return this.f9738a.f() == 0 ? this.f9744g : this.f9740c;
    }

    public int f() {
        return this.f9738a.f() == 0 ? this.f9745h : this.f9746i;
    }

    public int g() {
        int i6;
        int i7;
        if (this.f9738a.f() == 0) {
            i6 = this.f9747j;
            i7 = this.f9749l;
        } else {
            i6 = this.f9748k;
            i7 = this.f9750m;
        }
        return i6 + i7;
    }

    public int h() {
        int i6;
        int i7;
        if (this.f9738a.f() == 0) {
            i6 = this.f9748k;
            i7 = this.f9750m;
        } else {
            i6 = this.f9747j;
            i7 = this.f9749l;
        }
        return i6 + i7;
    }

    public int i() {
        return this.f9738a.f() == 0 ? this.f9746i : this.f9745h;
    }

    public View j() {
        return this.f9739b;
    }

    public float k() {
        return this.f9741d;
    }

    public int l() {
        return this.f9745h;
    }

    public boolean m() {
        return this.f9742e != 0;
    }

    public boolean n() {
        return this.f9743f;
    }

    public void o(int i6) {
        this.f9742e = i6;
    }

    public void p(int i6) {
        this.f9746i = i6;
    }

    public void q(int i6) {
        this.f9740c = i6;
    }

    public void r(int i6) {
        this.f9744g = i6;
    }

    public void s(int i6) {
        if (this.f9738a.f() == 0) {
            this.f9745h = i6;
        } else {
            this.f9746i = i6;
        }
    }

    public void t(int i6, int i7, int i8, int i9) {
        this.f9747j = i6;
        this.f9748k = i7;
        this.f9749l = i8;
        this.f9750m = i9;
    }

    public void u(boolean z5) {
        this.f9743f = z5;
    }

    public void v(int i6) {
        if (this.f9738a.f() == 0) {
            this.f9746i = i6;
        } else {
            this.f9745h = i6;
        }
    }

    public void w(float f6) {
        this.f9741d = f6;
    }

    public void x(int i6) {
        this.f9745h = i6;
    }

    public boolean y() {
        return this.f9741d >= 0.0f;
    }
}
