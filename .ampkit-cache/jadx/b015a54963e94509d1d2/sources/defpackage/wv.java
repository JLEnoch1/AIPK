package defpackage;

import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.b;
import kotlinx.coroutines.JobCancellationException;
import kotlinx.coroutines.channels.ChannelIterator;

/* JADX INFO: loaded from: classes5.dex */
public class wv<E> extends s<k34> implements vv<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final vv<E> f27562c;

    public wv(CoroutineContext coroutineContext, vv<E> vvVar, boolean z, boolean z2) {
        super(coroutineContext, z, z2);
        this.f27562c = vvVar;
    }

    public final vv<E> J0() {
        return this;
    }

    @Override // defpackage.iq1
    public void K(Throwable th) {
        CancellationException cancellationExceptionY0 = iq1.y0(this, th, null, 1, null);
        this.f27562c.b(cancellationExceptionY0);
        G(cancellationExceptionY0);
    }

    protected final vv<E> K0() {
        return this.f27562c;
    }

    @Override // defpackage.qe3
    public void a(e31<? super Throwable, k34> e31Var) {
        this.f27562c.a(e31Var);
    }

    @Override // defpackage.iq1, defpackage.wp1
    public final void b(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new JobCancellationException(N(), null, this);
        }
        K(cancellationException);
    }

    @Override // defpackage.qe3
    public Object f(E e) {
        return this.f27562c.f(e);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public he3<E> i() {
        return this.f27562c.i();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public ChannelIterator<E> iterator() {
        return this.f27562c.iterator();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public he3<bw<E>> j() {
        return this.f27562c.j();
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public Object k() {
        return this.f27562c.k();
    }

    @Override // defpackage.qe3
    public Object m(E e, o40<? super k34> o40Var) {
        return this.f27562c.m(e, o40Var);
    }

    @Override // defpackage.qe3
    public boolean n(Throwable th) {
        return this.f27562c.n(th);
    }

    @Override // kotlinx.coroutines.channels.ReceiveChannel
    public Object t(o40<? super bw<? extends E>> o40Var) {
        Object objT = this.f27562c.t(o40Var);
        b.d();
        return objT;
    }

    @Override // defpackage.qe3
    public boolean u() {
        return this.f27562c.u();
    }
}
