package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.rp;
import defpackage.s31;
import kotlin.jvm.internal.Ref$IntRef;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__CountKt {

    static final class a<T> implements my0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Ref$IntRef f23563a;

        a(Ref$IntRef ref$IntRef) {
            this.f23563a = ref$IntRef;
        }

        @Override // defpackage.my0
        public final Object emit(T t, o40<? super k34> o40Var) {
            this.f23563a.element++;
            return k34.f23233a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object a(ly0<? extends T> ly0Var, o40<? super Integer> o40Var) {
        FlowKt__CountKt$count$1 flowKt__CountKt$count$1;
        Ref$IntRef ref$IntRef;
        if (o40Var instanceof FlowKt__CountKt$count$1) {
            flowKt__CountKt$count$1 = (FlowKt__CountKt$count$1) o40Var;
            int i = flowKt__CountKt$count$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__CountKt$count$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__CountKt$count$1 = new FlowKt__CountKt$count$1(o40Var);
            }
        }
        Object obj = flowKt__CountKt$count$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__CountKt$count$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            my0<? super Object> aVar = new a<>(ref$IntRef2);
            flowKt__CountKt$count$1.L$0 = ref$IntRef2;
            flowKt__CountKt$count$1.label = 1;
            if (ly0Var.collect(aVar, flowKt__CountKt$count$1) == objD) {
                return objD;
            }
            ref$IntRef = ref$IntRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$IntRef = (Ref$IntRef) flowKt__CountKt$count$1.L$0;
            p83.b(obj);
        }
        return rp.b(ref$IntRef.element);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object b(ly0<? extends T> ly0Var, s31<? super T, ? super o40<? super Boolean>, ? extends Object> s31Var, o40<? super Integer> o40Var) {
        FlowKt__CountKt$count$3 flowKt__CountKt$count$3;
        Ref$IntRef ref$IntRef;
        if (o40Var instanceof FlowKt__CountKt$count$3) {
            flowKt__CountKt$count$3 = (FlowKt__CountKt$count$3) o40Var;
            int i = flowKt__CountKt$count$3.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__CountKt$count$3.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__CountKt$count$3 = new FlowKt__CountKt$count$3(o40Var);
            }
        }
        Object obj = flowKt__CountKt$count$3.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__CountKt$count$3.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$IntRef ref$IntRef2 = new Ref$IntRef();
            my0<? super Object> flowKt__CountKt$count$4 = new FlowKt__CountKt$count$4<>(s31Var, ref$IntRef2);
            flowKt__CountKt$count$3.L$0 = ref$IntRef2;
            flowKt__CountKt$count$3.label = 1;
            if (ly0Var.collect(flowKt__CountKt$count$4, flowKt__CountKt$count$3) == objD) {
                return objD;
            }
            ref$IntRef = ref$IntRef2;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$IntRef = (Ref$IntRef) flowKt__CountKt$count$3.L$0;
            p83.b(obj);
        }
        return rp.b(ref$IntRef.element);
    }
}
