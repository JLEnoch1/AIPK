package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineStart;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kq {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> T a(CoroutineContext coroutineContext, s31<? super e50, ? super o40<? super T>, ? extends Object> s31Var) throws InterruptedException {
        rp0 rp0VarA;
        CoroutineContext coroutineContextD;
        Thread threadCurrentThread = Thread.currentThread();
        q40 q40Var = (q40) coroutineContext.get(q40.b0);
        if (q40Var == null) {
            rp0VarA = rw3.f26019a.b();
            coroutineContextD = CoroutineContextKt.d(wa1.f27337a, coroutineContext.plus(rp0VarA));
        } else {
            rp0 rp0Var = q40Var instanceof rp0 ? (rp0) q40Var : null;
            if (rp0Var == null) {
                rp0VarA = rw3.f26019a.a();
                coroutineContextD = CoroutineContextKt.d(wa1.f27337a, coroutineContext);
            } else {
                rp0 rp0Var2 = rp0Var.p0() ? rp0Var : null;
                if (rp0Var2 != null) {
                    rp0VarA = rp0Var2;
                }
                coroutineContextD = CoroutineContextKt.d(wa1.f27337a, coroutineContext);
            }
        }
        lp lpVar = new lp(coroutineContextD, threadCurrentThread, rp0VarA);
        lpVar.I0(CoroutineStart.DEFAULT, lpVar, s31Var);
        return (T) lpVar.J0();
    }

    public static /* synthetic */ Object b(CoroutineContext coroutineContext, s31 s31Var, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return jq.c(coroutineContext, s31Var);
    }
}
