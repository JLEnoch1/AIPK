package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ma5 implements w95 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f24146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected int f24147b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected boolean f24148c;
    protected boolean d;
    protected boolean e;
    protected int f;
    protected JSONObject g;
    protected boolean i;
    protected Object o;
    protected Object p;
    protected boolean h = true;
    protected boolean j = true;
    protected boolean k = true;
    protected boolean l = true;
    protected boolean m = true;
    protected ph5 n = null;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ma5 f24149a = new ma5();

        public a a(boolean z) {
            this.f24149a.j = z;
            return this;
        }

        public a b(int i) {
            this.f24149a.f = i;
            return this;
        }

        @Deprecated
        public a c(boolean z) {
            return this;
        }

        public a d(boolean z) {
            this.f24149a.l = z;
            return this;
        }

        public a e(int i) {
            this.f24149a.f24146a = i;
            return this;
        }

        public a f(Object obj) {
            this.f24149a.p = obj;
            return this;
        }

        public a g(JSONObject jSONObject) {
            this.f24149a.g = jSONObject;
            return this;
        }

        public a h(boolean z) {
            this.f24149a.f24148c = z;
            return this;
        }

        public ma5 i() {
            return this.f24149a;
        }

        public a j(boolean z) {
            this.f24149a.i = z;
            return this;
        }

        public a k(boolean z) {
            this.f24149a.m = z;
            return this;
        }

        public a l(boolean z) {
            this.f24149a.e = z;
            return this;
        }

        public a m(boolean z) {
            this.f24149a.k = z;
            return this;
        }

        public a n(boolean z) {
            this.f24149a.h = z;
            return this;
        }

        public a o(int i) {
            this.f24149a.f24147b = i;
            return this;
        }

        public a p(boolean z) {
            this.f24149a.d = z;
            return this;
        }
    }

    public void a(boolean z) {
        this.i = z;
    }

    @Override // defpackage.w95
    public Object ae() {
        return this.o;
    }

    @Override // defpackage.w95
    public boolean av() {
        return this.l;
    }

    @Override // defpackage.w95
    public boolean az() {
        return this.k;
    }

    public boolean b() {
        return this.m;
    }

    public void c(Object obj) {
        this.p = obj;
    }

    @Override // defpackage.w95
    public boolean cw() {
        return this.f24148c;
    }

    public void d(JSONObject jSONObject) {
        this.g = jSONObject;
    }

    public void e(ph5 ph5Var) {
        this.n = ph5Var;
    }

    public void f(boolean z) {
        this.m = z;
    }

    @Override // defpackage.w95
    public int g() {
        return this.f;
    }

    public ph5 h() {
        return this.n;
    }

    @Override // defpackage.w95
    public int j() {
        return this.f24146a;
    }

    @Override // defpackage.w95
    public boolean jy() {
        return this.i;
    }

    @Override // defpackage.w95
    public int m() {
        return 1;
    }

    @Override // defpackage.w95
    public JSONObject oq() {
        return this.g;
    }

    @Override // defpackage.w95
    public Object qv() {
        return this.p;
    }

    @Override // defpackage.w95
    public boolean r() {
        return this.d;
    }

    @Override // defpackage.w95
    public boolean tl() {
        return this.e;
    }

    @Override // defpackage.w95
    public boolean up() {
        return false;
    }

    @Override // defpackage.w95
    public boolean vl() {
        return this.h;
    }

    @Override // defpackage.w95
    public boolean ws() {
        return this.j;
    }

    @Override // defpackage.w95
    public int xt() {
        return this.f24147b;
    }

    @Override // defpackage.w95
    public void j(int i) {
        this.f24147b = i;
    }

    @Override // defpackage.w95
    public void xt(int i) {
        this.f24146a = i;
    }

    @Override // defpackage.w95
    public void j(boolean z) {
        this.h = z;
    }

    @Override // defpackage.w95
    public void xt(boolean z) {
        this.j = z;
    }
}
