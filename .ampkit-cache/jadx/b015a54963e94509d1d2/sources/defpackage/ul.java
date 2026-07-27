package defpackage;

import com.google.zxing.NotFoundException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ul {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m02 f26834a;

    protected ul(m02 m02Var) {
        this.f26834a = m02Var;
    }

    public abstract ul a(m02 m02Var);

    public abstract qm b() throws NotFoundException;

    public abstract om c(int i, om omVar) throws NotFoundException;

    public final int d() {
        return this.f26834a.b();
    }

    public final m02 e() {
        return this.f26834a;
    }

    public final int f() {
        return this.f26834a.e();
    }
}
