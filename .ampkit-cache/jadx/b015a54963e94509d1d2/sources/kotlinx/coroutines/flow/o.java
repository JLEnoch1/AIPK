package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.s31;

/* JADX INFO: loaded from: classes5.dex */
final class o<T> extends AbstractFlow<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final s31<my0<? super T>, o40<? super k34>, Object> f23637a;

    /* JADX WARN: Multi-variable type inference failed */
    public o(s31<? super my0<? super T>, ? super o40<? super k34>, ? extends Object> s31Var) {
        this.f23637a = s31Var;
    }

    @Override // kotlinx.coroutines.flow.AbstractFlow
    public Object c(my0<? super T> my0Var, o40<? super k34> o40Var) {
        Object objInvoke = this.f23637a.invoke(my0Var, o40Var);
        return objInvoke == kotlin.coroutines.intrinsics.b.d() ? objInvoke : k34.f23233a;
    }
}
