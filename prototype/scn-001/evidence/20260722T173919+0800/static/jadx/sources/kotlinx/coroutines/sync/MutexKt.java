package kotlinx.coroutines.sync;

import defpackage.sr3;

/* JADX INFO: loaded from: classes5.dex */
public final class MutexKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final sr3 f23679a = new sr3("LOCK_FAIL");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final sr3 f23680b = new sr3("UNLOCK_FAIL");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final sr3 f23681c;
    private static final sr3 d;
    private static final b e;
    private static final b f;

    static {
        sr3 sr3Var = new sr3("LOCKED");
        f23681c = sr3Var;
        sr3 sr3Var2 = new sr3("UNLOCKED");
        d = sr3Var2;
        e = new b(sr3Var);
        f = new b(sr3Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T> java.lang.Object f(defpackage.dd2 r4, java.lang.Object r5, defpackage.c31<? extends T> r6, defpackage.o40<? super T> r7) {
        /*
            boolean r0 = r7 instanceof kotlinx.coroutines.sync.MutexKt$withLock$1
            if (r0 == 0) goto L13
            r0 = r7
            kotlinx.coroutines.sync.MutexKt$withLock$1 r0 = (kotlinx.coroutines.sync.MutexKt$withLock$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            kotlinx.coroutines.sync.MutexKt$withLock$1 r0 = new kotlinx.coroutines.sync.MutexKt$withLock$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r4 = r0.L$2
            r6 = r4
            c31 r6 = (defpackage.c31) r6
            java.lang.Object r5 = r0.L$1
            java.lang.Object r4 = r0.L$0
            dd2 r4 = (defpackage.dd2) r4
            defpackage.p83.b(r7)
            goto L4e
        L34:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L3c:
            defpackage.p83.b(r7)
            r0.L$0 = r4
            r0.L$1 = r5
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r7 = r4.a(r5, r0)
            if (r7 != r1) goto L4e
            return r1
        L4e:
            java.lang.Object r6 = r6.invoke()     // Catch: java.lang.Throwable -> L5c
            defpackage.cl1.b(r3)
            r4.b(r5)
            defpackage.cl1.a(r3)
            return r6
        L5c:
            r6 = move-exception
            defpackage.cl1.b(r3)
            r4.b(r5)
            defpackage.cl1.a(r3)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.MutexKt.f(dd2, java.lang.Object, c31, o40):java.lang.Object");
    }
}
