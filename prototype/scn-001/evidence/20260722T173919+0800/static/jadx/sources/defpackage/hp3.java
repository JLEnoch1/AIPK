package defpackage;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class hp3<T> extends ip3<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w20<T> f21960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f13 f21961c;
    private final String d;
    private final String e;

    public hp3(w20<T> w20Var, f13 f13Var, String str, String str2) {
        this.f21960b = w20Var;
        this.f21961c = f13Var;
        this.d = str;
        this.e = str2;
        f13Var.b(str2, str);
    }

    @Override // defpackage.ip3
    protected void d() {
        f13 f13Var = this.f21961c;
        String str = this.e;
        f13Var.g(str, this.d, f13Var.d(str) ? g() : null);
        this.f21960b.a();
    }

    @Override // defpackage.ip3
    protected void e(Exception exc) {
        f13 f13Var = this.f21961c;
        String str = this.e;
        f13Var.f(str, this.d, exc, f13Var.d(str) ? h(exc) : null);
        this.f21960b.onFailure(exc);
    }

    @Override // defpackage.ip3
    protected void f(T t) {
        f13 f13Var = this.f21961c;
        String str = this.e;
        f13Var.e(str, this.d, f13Var.d(str) ? i(t) : null);
        this.f21960b.b(t, 1);
    }

    protected Map<String, String> g() {
        return null;
    }

    protected Map<String, String> h(Exception exc) {
        return null;
    }

    protected Map<String, String> i(T t) {
        return null;
    }
}
