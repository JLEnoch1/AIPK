package defpackage;

import com.facebook.datasource.AbstractDataSource;
import javax.annotation.Nullable;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public abstract class c0<T> extends AbstractDataSource<T> {
    private final hi3 g;
    private final s63 h;

    class a extends pk<T> {
        a() {
        }

        @Override // defpackage.pk
        protected void f() {
            c0.this.u();
        }

        @Override // defpackage.pk
        protected void g(Throwable th) {
            c0.this.v(th);
        }

        @Override // defpackage.pk
        protected void h(@Nullable T t, int i) {
            c0.this.w(t, i);
        }

        @Override // defpackage.pk
        protected void i(float f) {
            c0.this.m(f);
        }
    }

    protected c0(b13<T> b13Var, hi3 hi3Var, s63 s63Var) {
        if (z21.d()) {
            z21.a("AbstractProducerToDataSourceAdapter()");
        }
        this.g = hi3Var;
        this.h = s63Var;
        if (z21.d()) {
            z21.a("AbstractProducerToDataSourceAdapter()->onRequestStart");
        }
        s63Var.a(hi3Var.c(), hi3Var.a(), hi3Var.getId(), hi3Var.d());
        if (z21.d()) {
            z21.b();
        }
        if (z21.d()) {
            z21.a("AbstractProducerToDataSourceAdapter()->produceResult");
        }
        b13Var.a(t(), hi3Var);
        if (z21.d()) {
            z21.b();
        }
        if (z21.d()) {
            z21.b();
        }
    }

    private w20<T> t() {
        return new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void u() {
        kz2.i(g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(Throwable th) {
        if (super.k(th)) {
            this.h.i(this.g.c(), this.g.getId(), th, this.g.d());
        }
    }

    @Override // com.facebook.datasource.AbstractDataSource, defpackage.y70
    public boolean close() {
        if (!super.close()) {
            return false;
        }
        if (super.isFinished()) {
            return true;
        }
        this.h.k(this.g.getId());
        this.g.l();
        return true;
    }

    protected void w(@Nullable T t, int i) {
        boolean zD = pk.d(i);
        if (super.setResult(t, zD) && zD) {
            this.h.c(this.g.c(), this.g.getId(), this.g.d());
        }
    }
}
