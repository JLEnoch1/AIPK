package defpackage;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ll5 implements al5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f23947a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f23948b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f23949c;
    protected String d;
    protected String e;
    protected String f;
    protected String g;
    protected String h;
    protected int i;
    protected boolean j = true;
    protected boolean k = false;
    protected String l;
    protected transient Object m;
    protected JSONObject n;
    protected JSONObject o;

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        ll5 f23950a = new ll5();

        public a a(String str) {
            this.f23950a.g = str;
            return this;
        }

        public a b(String str) {
            this.f23950a.f23949c = str;
            return this;
        }

        public a c(boolean z) {
            this.f23950a.k = z;
            return this;
        }

        public a d(String str) {
            this.f23950a.h = str;
            return this;
        }

        public a e(int i) {
            this.f23950a.i = i;
            return this;
        }

        public a f(Object obj) {
            this.f23950a.m = obj;
            return this;
        }

        public a g(String str) {
            this.f23950a.f23947a = str;
            return this;
        }

        public a h(JSONObject jSONObject) {
            this.f23950a.n = jSONObject;
            return this;
        }

        public a i(boolean z) {
            this.f23950a.j = z;
            return this;
        }

        public ll5 j() {
            return this.f23950a;
        }

        public a k(String str) {
            this.f23950a.f = str;
            return this;
        }

        public a l(String str) {
            this.f23950a.l = str;
            return this;
        }

        public a m(String str) {
            this.f23950a.d = str;
            return this;
        }

        @Deprecated
        public a n(String str) {
            return this;
        }

        public a o(String str) {
            this.f23950a.e = str;
            return this;
        }

        public a p(String str) {
            this.f23950a.f23948b = str;
            return this;
        }

        public a q(JSONObject jSONObject) {
            this.f23950a.o = jSONObject;
            return this;
        }

        @Deprecated
        public a r(boolean z) {
            return this;
        }
    }

    public void a(String str) {
        this.f23948b = str;
    }

    @Override // defpackage.al5
    public String ae() {
        return this.f;
    }

    @Override // defpackage.al5
    public JSONObject az() {
        return this.o;
    }

    public void b(Object obj) {
        this.m = obj;
    }

    public void c(JSONObject jSONObject) {
        this.n = jSONObject;
    }

    @Override // defpackage.al5
    public String cw() {
        return this.f23948b;
    }

    public void d(String str) {
        this.f23947a = str;
    }

    public void e(JSONObject jSONObject) {
        this.o = jSONObject;
    }

    @Override // defpackage.al5
    public String g() {
        return this.h;
    }

    @Override // defpackage.al5
    public String j() {
        return this.l;
    }

    @Override // defpackage.al5
    public boolean jy() {
        return this.k;
    }

    @Override // defpackage.al5
    public String m() {
        return this.e;
    }

    @Override // defpackage.al5
    public Object oq() {
        return this.m;
    }

    @Override // defpackage.al5
    public int qv() {
        return this.i;
    }

    @Override // defpackage.al5
    public String r() {
        return this.f23949c;
    }

    @Override // defpackage.al5
    public String tl() {
        return this.g;
    }

    @Override // defpackage.al5
    public String up() {
        return this.d;
    }

    @Override // defpackage.al5
    public boolean vl() {
        return this.j;
    }

    @Override // defpackage.al5
    public JSONObject ws() {
        return this.n;
    }

    @Override // defpackage.al5
    public String xt() {
        return this.f23947a;
    }

    @Override // defpackage.al5
    public void j(int i) {
        this.i = i;
    }

    @Override // defpackage.al5
    public void j(String str) {
        this.l = str;
    }
}
