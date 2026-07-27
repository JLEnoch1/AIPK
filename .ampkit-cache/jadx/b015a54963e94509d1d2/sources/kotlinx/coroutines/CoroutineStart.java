package kotlinx.coroutines;

import defpackage.e31;
import defpackage.h34;
import defpackage.o40;
import defpackage.pu;
import defpackage.r40;
import defpackage.s31;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: loaded from: classes5.dex */
public enum CoroutineStart {
    DEFAULT,
    LAZY,
    ATOMIC,
    UNDISPATCHED;

    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f23507a;

        static {
            int[] iArr = new int[CoroutineStart.values().length];
            iArr[CoroutineStart.DEFAULT.ordinal()] = 1;
            iArr[CoroutineStart.ATOMIC.ordinal()] = 2;
            iArr[CoroutineStart.UNDISPATCHED.ordinal()] = 3;
            iArr[CoroutineStart.LAZY.ordinal()] = 4;
            f23507a = iArr;
        }
    }

    public static /* synthetic */ void isLazy$annotations() {
    }

    public final <T> void invoke(e31<? super o40<? super T>, ? extends Object> e31Var, o40<? super T> o40Var) throws Throwable {
        int i = a.f23507a[ordinal()];
        if (i == 1) {
            pu.c(e31Var, o40Var);
            return;
        }
        if (i == 2) {
            r40.a(e31Var, o40Var);
        } else if (i == 3) {
            h34.a(e31Var, o40Var);
        } else if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }

    public final boolean isLazy() {
        return this == LAZY;
    }

    public final <R, T> void invoke(s31<? super R, ? super o40<? super T>, ? extends Object> s31Var, R r, o40<? super T> o40Var) throws Throwable {
        int i = a.f23507a[ordinal()];
        if (i == 1) {
            pu.e(s31Var, r, o40Var, null, 4, null);
            return;
        }
        if (i == 2) {
            r40.b(s31Var, r, o40Var);
        } else if (i == 3) {
            h34.b(s31Var, r, o40Var);
        } else if (i != 4) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
