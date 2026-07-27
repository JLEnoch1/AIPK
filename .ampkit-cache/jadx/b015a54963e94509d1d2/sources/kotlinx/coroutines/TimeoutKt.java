package kotlinx.coroutines;

import defpackage.e50;
import defpackage.eq1;
import defpackage.h34;
import defpackage.m90;
import defpackage.o40;
import defpackage.p83;
import defpackage.s31;
import defpackage.wp1;
import kotlin.jvm.internal.Ref$ObjectRef;

/* JADX INFO: loaded from: classes5.dex */
public final class TimeoutKt {
    public static final TimeoutCancellationException a(long j, wp1 wp1Var) {
        return new TimeoutCancellationException("Timed out waiting for " + j + " ms", wp1Var);
    }

    private static final <U, T extends U> Object b(d<U, ? super T> dVar, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var) {
        eq1.f(dVar, DelayKt.c(dVar.f28376c.getContext()).m(dVar.d, dVar, dVar.getContext()));
        return h34.f(dVar, dVar, s31Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, kotlinx.coroutines.d] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object c(long j, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) {
        TimeoutKt$withTimeoutOrNull$1 timeoutKt$withTimeoutOrNull$1;
        Ref$ObjectRef ref$ObjectRef;
        if (o40Var instanceof TimeoutKt$withTimeoutOrNull$1) {
            timeoutKt$withTimeoutOrNull$1 = (TimeoutKt$withTimeoutOrNull$1) o40Var;
            int i = timeoutKt$withTimeoutOrNull$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                timeoutKt$withTimeoutOrNull$1.label = i - Integer.MIN_VALUE;
            } else {
                timeoutKt$withTimeoutOrNull$1 = new TimeoutKt$withTimeoutOrNull$1(o40Var);
            }
        }
        Object obj = timeoutKt$withTimeoutOrNull$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = timeoutKt$withTimeoutOrNull$1.label;
        if (i2 == 0) {
            p83.b(obj);
            if (j <= 0) {
                return null;
            }
            Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
            try {
                timeoutKt$withTimeoutOrNull$1.L$0 = s31Var;
                timeoutKt$withTimeoutOrNull$1.L$1 = ref$ObjectRef2;
                timeoutKt$withTimeoutOrNull$1.J$0 = j;
                timeoutKt$withTimeoutOrNull$1.label = 1;
                ?? r2 = (T) new d(j, timeoutKt$withTimeoutOrNull$1);
                ref$ObjectRef2.element = r2;
                Object objB = b(r2, s31Var);
                if (objB == kotlin.coroutines.intrinsics.b.d()) {
                    m90.c(timeoutKt$withTimeoutOrNull$1);
                }
                return objB == objD ? objD : objB;
            } catch (TimeoutCancellationException e) {
                e = e;
                ref$ObjectRef = ref$ObjectRef2;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ref$ObjectRef = (Ref$ObjectRef) timeoutKt$withTimeoutOrNull$1.L$1;
            try {
                p83.b(obj);
                return obj;
            } catch (TimeoutCancellationException e2) {
                e = e2;
            }
        }
        if (e.coroutine == ref$ObjectRef.element) {
            return null;
        }
        throw e;
    }
}
