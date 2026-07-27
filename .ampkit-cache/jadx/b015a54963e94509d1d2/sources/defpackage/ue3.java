package defpackage;

import kotlin.coroutines.intrinsics.b;

/* JADX INFO: loaded from: classes5.dex */
public final class ue3<T> implements my0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final qe3<T> f26774a;

    /* JADX WARN: Multi-variable type inference failed */
    public ue3(qe3<? super T> qe3Var) {
        this.f26774a = qe3Var;
    }

    @Override // defpackage.my0
    public Object emit(T t, o40<? super k34> o40Var) {
        Object objM = this.f26774a.m(t, o40Var);
        return objM == b.d() ? objM : k34.f23233a;
    }
}
