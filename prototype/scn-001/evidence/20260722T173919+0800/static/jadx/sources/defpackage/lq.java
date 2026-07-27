package defpackage;

import defpackage.q40;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.b;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.f;
import kotlinx.coroutines.internal.ThreadContextKt;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class lq {
    public static final wp1 a(e50 e50Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, s31<? super e50, ? super o40<? super k34>, ? extends Object> s31Var) {
        CoroutineContext coroutineContextD = CoroutineContextKt.d(e50Var, coroutineContext);
        s cu1Var = coroutineStart.isLazy() ? new cu1(coroutineContextD, s31Var) : new vo3(coroutineContextD, true);
        cu1Var.I0(coroutineStart, cu1Var, s31Var);
        return cu1Var;
    }

    public static /* synthetic */ wp1 b(e50 e50Var, CoroutineContext coroutineContext, CoroutineStart coroutineStart, s31 s31Var, int i, Object obj) {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            coroutineStart = CoroutineStart.DEFAULT;
        }
        return jq.a(e50Var, coroutineContext, coroutineStart, s31Var);
    }

    public static final <T> Object c(CoroutineContext coroutineContext, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var, o40<? super T> o40Var) throws Throwable {
        Object objK0;
        CoroutineContext context = o40Var.getContext();
        CoroutineContext coroutineContextE = CoroutineContextKt.e(context, coroutineContext);
        eq1.h(coroutineContextE);
        if (coroutineContextE == context) {
            yc3 yc3Var = new yc3(coroutineContextE, o40Var);
            objK0 = h34.e(yc3Var, yc3Var, s31Var);
        } else {
            q40.b bVar = q40.b0;
            if (pn1.a(coroutineContextE.get(bVar), context.get(bVar))) {
                f fVar = new f(coroutineContextE, o40Var);
                Object objC = ThreadContextKt.c(coroutineContextE, null);
                try {
                    Object objE = h34.e(fVar, fVar, s31Var);
                    ThreadContextKt.a(coroutineContextE, objC);
                    objK0 = objE;
                } catch (Throwable th) {
                    ThreadContextKt.a(coroutineContextE, objC);
                    throw th;
                }
            } else {
                fj0 fj0Var = new fj0(coroutineContextE, o40Var);
                pu.e(s31Var, fj0Var, fj0Var, null, 4, null);
                objK0 = fj0Var.K0();
            }
        }
        if (objK0 == b.d()) {
            m90.c(o40Var);
        }
        return objK0;
    }
}
