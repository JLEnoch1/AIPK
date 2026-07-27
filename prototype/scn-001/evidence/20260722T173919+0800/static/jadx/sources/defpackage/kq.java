package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class kq {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0036  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> T a(kotlin.coroutines.CoroutineContext r4, defpackage.s31<? super defpackage.e50, ? super defpackage.o40<? super T>, ? extends java.lang.Object> r5) throws java.lang.InterruptedException {
        /*
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            q40$b r1 = defpackage.q40.b0
            kotlin.coroutines.CoroutineContext$a r1 = r4.get(r1)
            q40 r1 = (defpackage.q40) r1
            if (r1 != 0) goto L1f
            rw3 r1 = defpackage.rw3.f26019a
            rp0 r1 = r1.b()
            wa1 r2 = defpackage.wa1.f27337a
            kotlin.coroutines.CoroutineContext r4 = r4.plus(r1)
            kotlin.coroutines.CoroutineContext r4 = kotlinx.coroutines.CoroutineContextKt.d(r2, r4)
            goto L42
        L1f:
            boolean r2 = r1 instanceof defpackage.rp0
            r3 = 0
            if (r2 == 0) goto L27
            rp0 r1 = (defpackage.rp0) r1
            goto L28
        L27:
            r1 = r3
        L28:
            if (r1 == 0) goto L36
            boolean r2 = r1.p0()
            if (r2 == 0) goto L31
            r3 = r1
        L31:
            if (r3 != 0) goto L34
            goto L36
        L34:
            r1 = r3
            goto L3c
        L36:
            rw3 r1 = defpackage.rw3.f26019a
            rp0 r1 = r1.a()
        L3c:
            wa1 r2 = defpackage.wa1.f27337a
            kotlin.coroutines.CoroutineContext r4 = kotlinx.coroutines.CoroutineContextKt.d(r2, r4)
        L42:
            lp r2 = new lp
            r2.<init>(r4, r0, r1)
            kotlinx.coroutines.CoroutineStart r4 = kotlinx.coroutines.CoroutineStart.DEFAULT
            r2.I0(r4, r2, r5)
            java.lang.Object r4 = r2.J0()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kq.a(kotlin.coroutines.CoroutineContext, s31):java.lang.Object");
    }

    public static /* synthetic */ Object b(CoroutineContext coroutineContext, s31 s31Var, int i, Object obj) throws InterruptedException {
        if ((i & 1) != 0) {
            coroutineContext = EmptyCoroutineContext.INSTANCE;
        }
        return jq.c(coroutineContext, s31Var);
    }
}
