package defpackage;

import java.lang.ref.SoftReference;

/* JADX INFO: loaded from: classes5.dex */
public class nz4<P, R> implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private P f24688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private R f24689b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f24690c;
    private SoftReference<a<P, R>> d;
    private nz4<?, P> e;
    private nz4<R, ?> f;

    public interface a<PARAM, RESULT> {
        RESULT j(PARAM param);
    }

    private nz4(int i, a<P, R> aVar, P p) {
        this.f24690c = i;
        this.d = new SoftReference<>(aVar);
        this.f24688a = p;
    }

    public static <P, R> nz4<P, R> c(a<P, R> aVar, P p) {
        return new nz4<>(2, aVar, p);
    }

    private R e() {
        return this.f24689b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <NR> nz4<R, NR> a(int i, a<R, NR> aVar) {
        nz4 nz4Var = (nz4<R, ?>) new nz4(i, aVar, null);
        this.f = nz4Var;
        nz4Var.e = this;
        return nz4Var;
    }

    public <NR> nz4<R, NR> b(a<R, NR> aVar) {
        return a(0, aVar);
    }

    public void d() {
        nz4<?, P> nz4Var = this.e;
        if (nz4Var != null) {
            nz4Var.d();
        } else {
            run();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        nz4<?, P> nz4Var;
        if (this.f24690c == 0 && !wa5.J()) {
            b65.c().s().post(this);
            return;
        }
        if (this.f24690c == 1 && wa5.J()) {
            mc5.c().d(this);
            return;
        }
        if (this.f24690c == 2 && wa5.J()) {
            mc5.c().k(this);
            return;
        }
        if (this.f24688a == null && (nz4Var = this.e) != null) {
            this.f24688a = nz4Var.e();
        }
        a<P, R> aVar = this.d.get();
        if (aVar == null) {
            return;
        }
        this.f24689b = aVar.j(this.f24688a);
        nz4<R, ?> nz4Var2 = this.f;
        if (nz4Var2 != null) {
            nz4Var2.run();
        }
    }
}
