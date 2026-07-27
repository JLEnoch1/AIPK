package kotlinx.coroutines.flow;

import defpackage.k34;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.p83;
import defpackage.pn1;
import defpackage.qq0;
import defpackage.t31;
import defpackage.wp1;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
final /* synthetic */ class FlowKt__ErrorsKt {
    public static final <T> ly0<T> a(ly0<? extends T> ly0Var, t31<? super my0<? super T>, ? super Throwable, ? super o40<? super k34>, ? extends Object> t31Var) {
        return new FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1(ly0Var, t31Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object b(ly0<? extends T> ly0Var, my0<? super T> my0Var, o40<? super Throwable> o40Var) throws Throwable {
        FlowKt__ErrorsKt$catchImpl$1 flowKt__ErrorsKt$catchImpl$1;
        Ref$ObjectRef ref$ObjectRef;
        if (o40Var instanceof FlowKt__ErrorsKt$catchImpl$1) {
            flowKt__ErrorsKt$catchImpl$1 = (FlowKt__ErrorsKt$catchImpl$1) o40Var;
            int i = flowKt__ErrorsKt$catchImpl$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                flowKt__ErrorsKt$catchImpl$1.label = i - Integer.MIN_VALUE;
            } else {
                flowKt__ErrorsKt$catchImpl$1 = new FlowKt__ErrorsKt$catchImpl$1(o40Var);
            }
        }
        Object obj = flowKt__ErrorsKt$catchImpl$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = flowKt__ErrorsKt$catchImpl$1.label;
        if (i2 == 0) {
            p83.b(obj);
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            try {
                my0<? super Object> flowKt__ErrorsKt$catchImpl$2 = new FlowKt__ErrorsKt$catchImpl$2<>(my0Var, ref$ObjectRef2);
                flowKt__ErrorsKt$catchImpl$1.L$0 = ref$ObjectRef2;
                flowKt__ErrorsKt$catchImpl$1.label = 1;
                if (ly0Var.collect(flowKt__ErrorsKt$catchImpl$2, flowKt__ErrorsKt$catchImpl$1) == objD) {
                    return objD;
                }
                return null;
            } catch (Throwable th) {
                th = th;
                ref$ObjectRef = ref$ObjectRef2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) flowKt__ErrorsKt$catchImpl$1.L$0;
            try {
                p83.b(obj);
                return null;
            } catch (Throwable th2) {
                th = th2;
            }
        }
        Throwable th3 = (Throwable) ref$ObjectRef.element;
        if (d(th, th3) || c(th, flowKt__ErrorsKt$catchImpl$1.getContext())) {
            throw th;
        }
        if (th3 == null) {
            return th;
        }
        if (th instanceof CancellationException) {
            qq0.a(th3, th);
            throw th3;
        }
        qq0.a(th, th3);
        throw th;
    }

    private static final boolean c(Throwable th, CoroutineContext coroutineContext) {
        wp1 wp1Var = (wp1) coroutineContext.get(wp1.e0);
        if (wp1Var == null || !wp1Var.isCancelled()) {
            return false;
        }
        return d(th, wp1Var.q());
    }

    private static final boolean d(Throwable th, Throwable th2) {
        return th2 != null && pn1.a(th2, th);
    }
}
