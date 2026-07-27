package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: loaded from: classes5.dex */
public abstract class s<T> extends iq1 implements o40<T>, e50 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f26047b;

    public s(CoroutineContext coroutineContext, boolean z, boolean z2) {
        super(z2);
        if (z) {
            d0((wp1) coroutineContext.get(wp1.e0));
        }
        this.f26047b = coroutineContext.plus(this);
    }

    protected void F0(Object obj) {
        C(obj);
    }

    protected void G0(Throwable th, boolean z) {
    }

    protected void H0(T t) {
    }

    public final <R> void I0(CoroutineStart coroutineStart, R r, s31<? super R, ? super o40<? super T>, ? extends Object> s31Var) {
        coroutineStart.invoke(s31Var, r, this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.iq1
    public String N() {
        return n90.a(this) + " was cancelled";
    }

    @Override // defpackage.iq1
    public final void c0(Throwable th) {
        b50.a(this.f26047b, th);
    }

    @Override // defpackage.o40
    public final CoroutineContext getContext() {
        return this.f26047b;
    }

    @Override // defpackage.e50
    public CoroutineContext getCoroutineContext() {
        return this.f26047b;
    }

    @Override // defpackage.iq1, defpackage.wp1
    public boolean isActive() {
        return super.isActive();
    }

    @Override // defpackage.iq1
    public String k0() {
        String strB = CoroutineContextKt.b(this.f26047b);
        if (strB == null) {
            return super.k0();
        }
        return '\"' + strB + "\":" + super.k0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.iq1
    protected final void p0(Object obj) {
        if (!(obj instanceof m00)) {
            H0(obj);
        } else {
            m00 m00Var = (m00) obj;
            G0(m00Var.f24064a, m00Var.a());
        }
    }

    @Override // defpackage.o40
    public final void resumeWith(Object obj) {
        Object objI0 = i0(p00.d(obj, null, 1, null));
        if (objI0 == jq1.f23145b) {
            return;
        }
        F0(objI0);
    }
}
