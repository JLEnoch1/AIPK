package kotlinx.coroutines.flow;

import defpackage.e31;
import defpackage.fp3;
import defpackage.ly0;
import defpackage.pn1;
import defpackage.s31;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__DistinctKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final e31<Object, Object> f23568a = new e31<Object, Object>() { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$defaultKeySelector$1
        @Override // defpackage.e31
        public final Object invoke(Object obj) {
            return obj;
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final s31<Object, Object, Boolean> f23569b = new s31<Object, Object, Boolean>() { // from class: kotlinx.coroutines.flow.FlowKt__DistinctKt$defaultAreEquivalent$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.s31
        public final Boolean invoke(Object obj, Object obj2) {
            return Boolean.valueOf(pn1.a(obj, obj2));
        }
    };

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> ly0<T> a(ly0<? extends T> ly0Var) {
        return ly0Var instanceof fp3 ? ly0Var : b(ly0Var, f23568a, f23569b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static final <T> ly0<T> b(ly0<? extends T> ly0Var, e31<? super T, ? extends Object> e31Var, s31<Object, Object, Boolean> s31Var) {
        if (ly0Var instanceof DistinctFlowImpl) {
            DistinctFlowImpl distinctFlowImpl = (DistinctFlowImpl) ly0Var;
            if (distinctFlowImpl.f23557b == e31Var && distinctFlowImpl.f23558c == s31Var) {
                return ly0Var;
            }
        }
        return new DistinctFlowImpl(ly0Var, e31Var, s31Var);
    }
}
