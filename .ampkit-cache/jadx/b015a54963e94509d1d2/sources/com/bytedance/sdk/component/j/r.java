package com.bytedance.sdk.component.j;

import com.bytedance.component.sdk.annotation.CallSuper;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r<P, R> extends com.bytedance.sdk.component.j.xt<P, R> {
    private m cw;
    private boolean j = true;
    private j xt;

    interface j {
        void j(Object obj);

        void j(Throwable th);
    }

    public interface xt {
        r j();
    }

    private boolean ae() {
        if (this.j) {
            return true;
        }
        g.j(new IllegalStateException("Jsb async call already finished: " + j() + ", hashcode: " + hashCode()));
        return false;
    }

    protected final void cw() {
        j((Throwable) null);
    }

    @Override // com.bytedance.sdk.component.j.xt
    public /* bridge */ /* synthetic */ String j() {
        return super.j();
    }

    protected abstract void j(P p, m mVar) throws Exception;

    void m() {
        r();
        up();
    }

    protected abstract void r();

    @CallSuper
    protected void up() {
        this.j = false;
        this.cw = null;
    }

    protected final void j(R r) {
        if (ae()) {
            this.xt.j(r);
            up();
        }
    }

    protected final void j(Throwable th) {
        if (ae()) {
            this.xt.j(th);
            up();
        }
    }

    void j(P p, m mVar, j jVar) throws Exception {
        this.cw = mVar;
        this.xt = jVar;
        j(p, mVar);
    }
}
