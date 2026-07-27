package kotlinx.coroutines.flow;

import defpackage.i0;
import defpackage.k34;
import defpackage.m90;
import defpackage.mu;
import defpackage.n0;
import defpackage.o0;
import defpackage.o40;
import defpackage.pn1;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: loaded from: classes5.dex */
final class t extends o0<StateFlowImpl<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ AtomicReferenceFieldUpdater f23644a = AtomicReferenceFieldUpdater.newUpdater(t.class, Object.class, "_state");
    volatile /* synthetic */ Object _state = null;

    @Override // defpackage.o0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(StateFlowImpl<?> stateFlowImpl) {
        if (this._state != null) {
            return false;
        }
        this._state = s.f23642a;
        return true;
    }

    public final Object d(o40<? super k34> o40Var) {
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        if (!i0.a(f23644a, this, s.f23642a, muVar)) {
            Result.a aVar = Result.Companion;
            muVar.resumeWith(Result.m788constructorimpl(k34.f23233a));
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX == kotlin.coroutines.intrinsics.b.d() ? objX : k34.f23233a;
    }

    @Override // defpackage.o0
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public o40<k34>[] b(StateFlowImpl<?> stateFlowImpl) {
        this._state = null;
        return n0.f24452a;
    }

    public final void f() {
        while (true) {
            Object obj = this._state;
            if (obj == null || obj == s.f23643b) {
                return;
            }
            if (obj == s.f23642a) {
                if (i0.a(f23644a, this, obj, s.f23643b)) {
                    return;
                }
            } else if (i0.a(f23644a, this, obj, s.f23642a)) {
                Result.a aVar = Result.Companion;
                ((mu) obj).resumeWith(Result.m788constructorimpl(k34.f23233a));
                return;
            }
        }
    }

    public final boolean g() {
        Object andSet = f23644a.getAndSet(this, s.f23642a);
        pn1.c(andSet);
        return andSet == s.f23643b;
    }
}
