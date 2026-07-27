package kotlinx.coroutines.sync;

import defpackage.c31;
import defpackage.cl1;
import defpackage.ds3;
import defpackage.le3;
import defpackage.o40;
import defpackage.p83;
import defpackage.sr3;

/* JADX INFO: loaded from: classes5.dex */
public final class SemaphoreKt {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f23682a = ds3.d("kotlinx.coroutines.semaphore.maxSpinCycles", 100, 0, 0, 12, null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final sr3 f23683b = new sr3("PERMIT");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final sr3 f23684c = new sr3("TAKEN");
    private static final sr3 d = new sr3("BROKEN");
    private static final sr3 e = new sr3("CANCELLED");
    private static final int f = ds3.d("kotlinx.coroutines.semaphore.segmentSize", 16, 0, 0, 12, null);

    /* JADX INFO: Access modifiers changed from: private */
    public static final d h(long j, d dVar) {
        return new d(j, dVar, 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final <T> Object i(le3 le3Var, c31<? extends T> c31Var, o40<? super T> o40Var) {
        SemaphoreKt$withPermit$1 semaphoreKt$withPermit$1;
        if (o40Var instanceof SemaphoreKt$withPermit$1) {
            semaphoreKt$withPermit$1 = (SemaphoreKt$withPermit$1) o40Var;
            int i = semaphoreKt$withPermit$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                semaphoreKt$withPermit$1.label = i - Integer.MIN_VALUE;
            } else {
                semaphoreKt$withPermit$1 = new SemaphoreKt$withPermit$1(o40Var);
            }
        }
        Object obj = semaphoreKt$withPermit$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = semaphoreKt$withPermit$1.label;
        if (i2 == 0) {
            p83.b(obj);
            semaphoreKt$withPermit$1.L$0 = le3Var;
            semaphoreKt$withPermit$1.L$1 = c31Var;
            semaphoreKt$withPermit$1.label = 1;
            if (le3Var.a(semaphoreKt$withPermit$1) == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c31Var = (c31) semaphoreKt$withPermit$1.L$1;
            le3Var = (le3) semaphoreKt$withPermit$1.L$0;
            p83.b(obj);
        }
        try {
            return c31Var.invoke();
        } finally {
            cl1.b(1);
            le3Var.release();
            cl1.a(1);
        }
    }
}
