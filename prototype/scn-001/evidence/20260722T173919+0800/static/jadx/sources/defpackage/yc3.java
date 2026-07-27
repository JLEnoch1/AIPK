package defpackage;

import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;

/* JADX INFO: loaded from: classes5.dex */
public class yc3<T> extends s<T> implements g50 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o40<T> f28376c;

    /* JADX WARN: Multi-variable type inference failed */
    public yc3(CoroutineContext coroutineContext, o40<? super T> o40Var) {
        super(coroutineContext, true, true);
        this.f28376c = o40Var;
    }

    @Override // defpackage.iq1
    protected void C(Object obj) {
        ej0.c(IntrinsicsKt__IntrinsicsJvmKt.c(this.f28376c), p00.a(obj, this.f28376c), null, 2, null);
    }

    @Override // defpackage.s
    protected void F0(Object obj) {
        o40<T> o40Var = this.f28376c;
        o40Var.resumeWith(p00.a(obj, o40Var));
    }

    public final wp1 J0() {
        nw nwVarZ = Z();
        if (nwVarZ != null) {
            return nwVarZ.getParent();
        }
        return null;
    }

    @Override // defpackage.iq1
    protected final boolean e0() {
        return true;
    }

    @Override // defpackage.g50
    public final g50 getCallerFrame() {
        o40<T> o40Var = this.f28376c;
        if (o40Var instanceof g50) {
            return (g50) o40Var;
        }
        return null;
    }

    @Override // defpackage.g50
    public final StackTraceElement getStackTraceElement() {
        return null;
    }
}
