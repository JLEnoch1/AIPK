package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import kotlinx.coroutines.flow.internal.SafeCollector;

/* JADX INFO: loaded from: classes5.dex */
public final class SubscribedFlowCollector<T> implements my0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final my0<T> f23612a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s31<my0<? super T>, o40<? super k34>, Object> f23613b;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [kotlinx.coroutines.flow.internal.SafeCollector] */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(o40<? super k34> o40Var) {
        SubscribedFlowCollector$onSubscription$1 subscribedFlowCollector$onSubscription$1;
        SafeCollector safeCollector;
        SubscribedFlowCollector<T> subscribedFlowCollector;
        if (o40Var instanceof SubscribedFlowCollector$onSubscription$1) {
            subscribedFlowCollector$onSubscription$1 = (SubscribedFlowCollector$onSubscription$1) o40Var;
            int i = subscribedFlowCollector$onSubscription$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                subscribedFlowCollector$onSubscription$1.label = i - Integer.MIN_VALUE;
            } else {
                subscribedFlowCollector$onSubscription$1 = new SubscribedFlowCollector$onSubscription$1(this, o40Var);
            }
        }
        Object obj = subscribedFlowCollector$onSubscription$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        ?? r2 = subscribedFlowCollector$onSubscription$1.label;
        try {
            if (r2 == 0) {
                p83.b(obj);
                safeCollector = new SafeCollector(this.f23612a, subscribedFlowCollector$onSubscription$1.getContext());
                s31<my0<? super T>, o40<? super k34>, Object> s31Var = this.f23613b;
                subscribedFlowCollector$onSubscription$1.L$0 = this;
                subscribedFlowCollector$onSubscription$1.L$1 = safeCollector;
                subscribedFlowCollector$onSubscription$1.label = 1;
                if (s31Var.invoke(safeCollector, subscribedFlowCollector$onSubscription$1) == objD) {
                    return objD;
                }
                subscribedFlowCollector = this;
            } else {
                if (r2 != 1) {
                    if (r2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p83.b(obj);
                    return k34.f23233a;
                }
                safeCollector = (SafeCollector) subscribedFlowCollector$onSubscription$1.L$1;
                subscribedFlowCollector = (SubscribedFlowCollector) subscribedFlowCollector$onSubscription$1.L$0;
                p83.b(obj);
            }
            safeCollector.releaseIntercepted();
            my0<T> my0Var = subscribedFlowCollector.f23612a;
            r2 = my0Var instanceof SubscribedFlowCollector;
            if (r2 == 0) {
                return k34.f23233a;
            }
            subscribedFlowCollector$onSubscription$1.L$0 = null;
            subscribedFlowCollector$onSubscription$1.L$1 = null;
            subscribedFlowCollector$onSubscription$1.label = 2;
            if (((SubscribedFlowCollector) my0Var).b(subscribedFlowCollector$onSubscription$1) == objD) {
                return objD;
            }
            return k34.f23233a;
        } catch (Throwable th) {
            r2.releaseIntercepted();
            throw th;
        }
    }

    @Override // defpackage.my0
    public Object emit(T t, o40<? super k34> o40Var) {
        return this.f23612a.emit(t, o40Var);
    }
}
