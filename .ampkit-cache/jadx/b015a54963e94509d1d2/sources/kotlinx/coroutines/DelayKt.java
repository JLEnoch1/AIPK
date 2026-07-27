package kotlinx.coroutines;

import androidx.core.location.LocationRequestCompat;
import defpackage.k34;
import defpackage.lh0;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.p83;
import defpackage.q40;
import defpackage.re0;
import defpackage.rm0;
import defpackage.z33;
import kotlin.KotlinNothingValueException;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: loaded from: classes5.dex */
public final class DelayKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(o40<?> o40Var) {
        DelayKt$awaitCancellation$1 delayKt$awaitCancellation$1;
        if (o40Var instanceof DelayKt$awaitCancellation$1) {
            delayKt$awaitCancellation$1 = (DelayKt$awaitCancellation$1) o40Var;
            int i = delayKt$awaitCancellation$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                delayKt$awaitCancellation$1.label = i - Integer.MIN_VALUE;
            } else {
                delayKt$awaitCancellation$1 = new DelayKt$awaitCancellation$1(o40Var);
            }
        }
        Object obj = delayKt$awaitCancellation$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = delayKt$awaitCancellation$1.label;
        if (i2 == 0) {
            p83.b(obj);
            delayKt$awaitCancellation$1.label = 1;
            mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(delayKt$awaitCancellation$1), 1);
            muVar.A();
            Object objX = muVar.x();
            if (objX == kotlin.coroutines.intrinsics.b.d()) {
                m90.c(delayKt$awaitCancellation$1);
            }
            if (objX == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p83.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    public static final Object b(long j, o40<? super k34> o40Var) {
        if (j <= 0) {
            return k34.f23233a;
        }
        mu muVar = new mu(IntrinsicsKt__IntrinsicsJvmKt.c(o40Var), 1);
        muVar.A();
        if (j < LocationRequestCompat.PASSIVE_INTERVAL) {
            c(muVar.getContext()).h(j, muVar);
        }
        Object objX = muVar.x();
        if (objX == kotlin.coroutines.intrinsics.b.d()) {
            m90.c(o40Var);
        }
        return objX == kotlin.coroutines.intrinsics.b.d() ? objX : k34.f23233a;
    }

    public static final lh0 c(CoroutineContext coroutineContext) {
        CoroutineContext.a aVar = coroutineContext.get(q40.b0);
        lh0 lh0Var = aVar instanceof lh0 ? (lh0) aVar : null;
        return lh0Var == null ? re0.a() : lh0Var;
    }

    public static final long d(long j) {
        if (rm0.e(j, rm0.f25952b.a()) > 0) {
            return z33.c(rm0.l(j), 1L);
        }
        return 0L;
    }
}
