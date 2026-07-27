package kotlinx.coroutines.channels;

import defpackage.b50;
import defpackage.g13;
import defpackage.k34;
import defpackage.qe3;
import defpackage.vv;
import defpackage.wv;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
final class c<E> extends wv<E> implements g13<E> {
    public c(CoroutineContext coroutineContext, vv<E> vvVar) {
        super(coroutineContext, vvVar, true, true);
    }

    @Override // defpackage.s
    protected void G0(Throwable th, boolean z) {
        if (K0().n(th) || z) {
            return;
        }
        b50.a(getContext(), th);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.s
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public void H0(k34 k34Var) {
        qe3.a.a(K0(), null, 1, null);
    }

    @Override // defpackage.g13
    public /* bridge */ /* synthetic */ qe3 getChannel() {
        return J0();
    }

    @Override // defpackage.s, defpackage.iq1, defpackage.wp1
    public boolean isActive() {
        return super.isActive();
    }
}
