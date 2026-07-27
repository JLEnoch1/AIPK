package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.py0;
import defpackage.s31;
import kotlinx.coroutines.flow.internal.AbortFlowException;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__LimitKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object b(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var, o40<? super k34> o40Var) {
        FlowKt__LimitKt$collectWhile$1 flowKt__LimitKt$collectWhile$1;
        my0<? super Object> my0Var;
        if (o40Var instanceof FlowKt__LimitKt$collectWhile$1) {
            flowKt__LimitKt$collectWhile$1 = (FlowKt__LimitKt$collectWhile$1) o40Var;
            int i = flowKt__LimitKt$collectWhile$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$collectWhile$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$collectWhile$1 = new FlowKt__LimitKt$collectWhile$1(o40Var);
            }
        }
        Object obj = flowKt__LimitKt$collectWhile$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__LimitKt$collectWhile$1.label;
        if (i2 == 0) {
            p83.b(obj);
            my0<? super Object> flowKt__LimitKt$collectWhile$collector$1 = new FlowKt__LimitKt$collectWhile$collector$1<>(s31Var);
            try {
                flowKt__LimitKt$collectWhile$1.L$0 = flowKt__LimitKt$collectWhile$collector$1;
                flowKt__LimitKt$collectWhile$1.label = 1;
                if (ly0Var.collect(flowKt__LimitKt$collectWhile$collector$1, flowKt__LimitKt$collectWhile$1) == objD) {
                    return objD;
                }
            } catch (AbortFlowException e) {
                e = e;
                my0Var = flowKt__LimitKt$collectWhile$collector$1;
                py0.a(e, my0Var);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            my0Var = (FlowKt__LimitKt$collectWhile$collector$1) flowKt__LimitKt$collectWhile$1.L$0;
            try {
                p83.b(obj);
            } catch (AbortFlowException e2) {
                e = e2;
                py0.a(e, my0Var);
            }
        }
        return k34.f23233a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object c(my0<? super T> my0Var, T t, o40<? super k34> o40Var) {
        FlowKt__LimitKt$emitAbort$1 flowKt__LimitKt$emitAbort$1;
        if (o40Var instanceof FlowKt__LimitKt$emitAbort$1) {
            flowKt__LimitKt$emitAbort$1 = (FlowKt__LimitKt$emitAbort$1) o40Var;
            int i = flowKt__LimitKt$emitAbort$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__LimitKt$emitAbort$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__LimitKt$emitAbort$1 = new FlowKt__LimitKt$emitAbort$1(o40Var);
            }
        }
        Object obj = flowKt__LimitKt$emitAbort$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__LimitKt$emitAbort$1.label;
        if (i2 == 0) {
            p83.b(obj);
            flowKt__LimitKt$emitAbort$1.L$0 = my0Var;
            flowKt__LimitKt$emitAbort$1.label = 1;
            if (my0Var.emit(t, flowKt__LimitKt$emitAbort$1) == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            my0Var = (my0) flowKt__LimitKt$emitAbort$1.L$0;
            p83.b(obj);
        }
        throw new AbortFlowException(my0Var);
    }

    public static final <T> ly0<T> d(ly0<? extends T> ly0Var, int i) {
        if (i > 0) {
            return new FlowKt__LimitKt$take$$inlined$unsafeFlow$1(ly0Var, i);
        }
        throw new IllegalArgumentException(("Requested element count " + i + " should be positive").toString());
    }
}
