package kotlinx.coroutines.flow.internal;

import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.s31;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: loaded from: classes5.dex */
final class UndispatchedContextCollector<T> implements my0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineContext f23628a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f23629b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final s31<T, o40<? super k34>, Object> f23630c;

    public UndispatchedContextCollector(my0<? super T> my0Var, CoroutineContext coroutineContext) {
        this.f23628a = coroutineContext;
        this.f23629b = ThreadContextKt.b(coroutineContext);
        this.f23630c = new UndispatchedContextCollector$emitRef$1(my0Var, null);
    }

    @Override // defpackage.my0
    public Object emit(T t, o40<? super k34> o40Var) {
        Object objB = a.b(this.f23628a, t, this.f23629b, this.f23630c, o40Var);
        return objB == kotlin.coroutines.intrinsics.b.d() ? objB : k34.f23233a;
    }
}
