package kotlinx.coroutines.sync;

import defpackage.c31;
import defpackage.cl1;
import defpackage.dd2;
import defpackage.o40;
import defpackage.p83;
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
    */
    public static final <T> Object f(dd2 dd2Var, Object obj, c31<? extends T> c31Var, o40<? super T> o40Var) {
        MutexKt$withLock$1 mutexKt$withLock$1;
        if (o40Var instanceof MutexKt$withLock$1) {
            mutexKt$withLock$1 = (MutexKt$withLock$1) o40Var;
            int i = mutexKt$withLock$1.label;
            if ((i & Integer.MIN_VALUE) != 0) {
                mutexKt$withLock$1.label = i - Integer.MIN_VALUE;
            } else {
                mutexKt$withLock$1 = new MutexKt$withLock$1(o40Var);
            }
        }
        Object obj2 = mutexKt$withLock$1.result;
        Object objD = kotlin.coroutines.intrinsics.b.d();
        int i2 = mutexKt$withLock$1.label;
        if (i2 == 0) {
            p83.b(obj2);
            mutexKt$withLock$1.L$0 = dd2Var;
            mutexKt$withLock$1.L$1 = obj;
            mutexKt$withLock$1.L$2 = c31Var;
            mutexKt$withLock$1.label = 1;
            if (dd2Var.a(obj, mutexKt$withLock$1) == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c31Var = (c31) mutexKt$withLock$1.L$2;
            obj = mutexKt$withLock$1.L$1;
            dd2Var = (dd2) mutexKt$withLock$1.L$0;
            p83.b(obj2);
        }
        try {
            return c31Var.invoke();
        } finally {
            cl1.b(1);
            dd2Var.b(obj);
            cl1.a(1);
        }
    }
}
