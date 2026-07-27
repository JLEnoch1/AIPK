package freemarker.ext.beans;

import freemarker.template.Version;

/* JADX INFO: loaded from: classes5.dex */
public abstract class g implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Version f21222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private o f21223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f21224c;
    private boolean d;
    private int e;
    private freemarker.template.h f;
    private boolean g;
    private boolean h;

    protected g(Version version, boolean z) {
        this.f21224c = false;
        this.e = 0;
        this.f = null;
        this.g = false;
        this.h = false;
        freemarker.template.n.a(version);
        version = z ? version : f.G(version);
        this.f21222a = version;
        this.d = version.intValue() < freemarker.template.n.j;
        this.f21223b = new o(version);
    }

    protected Object a(boolean z) {
        try {
            g gVar = (g) super.clone();
            if (z) {
                gVar.f21223b = (o) this.f21223b.clone();
            }
            return gVar;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Failed to clone BeansWrapperConfiguration", e);
        }
    }

    o b() {
        return this.f21223b;
    }

    public int c() {
        return this.e;
    }

    public Version d() {
        return this.f21222a;
    }

    public b0 e() {
        return this.f21223b.d();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        g gVar = (g) obj;
        return this.f21222a.equals(gVar.f21222a) && this.f21224c == gVar.f21224c && this.d == gVar.d && this.e == gVar.e && this.f == gVar.f && this.g == gVar.g && this.h == gVar.h && this.f21223b.equals(gVar.f21223b);
    }

    public freemarker.template.h f() {
        return this.f;
    }

    public boolean g() {
        return this.d;
    }

    public boolean h() {
        return this.h;
    }

    public int hashCode() {
        int iHashCode = (((((((this.f21222a.hashCode() + 31) * 31) + (this.f21224c ? 1231 : 1237)) * 31) + (this.d ? 1231 : 1237)) * 31) + this.e) * 31;
        freemarker.template.h hVar = this.f;
        return ((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + (this.g ? 1231 : 1237)) * 31) + (this.h ? 1231 : 1237)) * 31) + this.f21223b.hashCode();
    }

    public boolean i() {
        return this.f21224c;
    }

    public boolean k() {
        return this.g;
    }

    public void l(b0 b0Var) {
        this.f21223b.i(b0Var);
    }

    protected g(Version version) {
        this(version, false);
    }
}
