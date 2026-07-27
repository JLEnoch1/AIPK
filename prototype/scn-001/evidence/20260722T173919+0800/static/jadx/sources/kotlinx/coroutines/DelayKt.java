package kotlinx.coroutines;

import androidx.core.location.LocationRequestCompat;
import defpackage.k34;
import defpackage.lh0;
import defpackage.m90;
import defpackage.mu;
import defpackage.o40;
import defpackage.q40;
import defpackage.re0;
import defpackage.rm0;
import defpackage.z33;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: loaded from: classes5.dex */
public final class DelayKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object a(defpackage.o40<?> r4) {
        /*
            boolean r0 = r4 instanceof kotlinx.coroutines.DelayKt$awaitCancellation$1
            if (r0 == 0) goto L13
            r0 = r4
            kotlinx.coroutines.DelayKt$awaitCancellation$1 r0 = (kotlinx.coroutines.DelayKt$awaitCancellation$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.DelayKt$awaitCancellation$1 r0 = new kotlinx.coroutines.DelayKt$awaitCancellation$1
            r0.<init>(r4)
        L18:
            java.lang.Object r4 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 == r3) goto L2d
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L2d:
            defpackage.p83.b(r4)
            goto L52
        L31:
            defpackage.p83.b(r4)
            r0.label = r3
            mu r4 = new mu
            o40 r2 = kotlin.coroutines.intrinsics.a.c(r0)
            r4.<init>(r2, r3)
            r4.A()
            java.lang.Object r4 = r4.x()
            java.lang.Object r2 = kotlin.coroutines.intrinsics.a.d()
            if (r4 != r2) goto L4f
            defpackage.m90.c(r0)
        L4f:
            if (r4 != r1) goto L52
            return r1
        L52:
            kotlin.KotlinNothingValueException r4 = new kotlin.KotlinNothingValueException
            r4.<init>()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.DelayKt.a(o40):java.lang.Object");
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
