package kotlinx.coroutines.flow;

import defpackage.a03;
import defpackage.cd2;
import defpackage.e31;
import defpackage.fp3;
import defpackage.ly0;
import defpackage.sr3;
import defpackage.uk2;
import defpackage.wi3;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes5.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final sr3 f23642a = new sr3("NONE");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final sr3 f23643b = new sr3("PENDING");

    public static final <T> cd2<T> a(T t) {
        if (t == null) {
            t = (T) uk2.f26819a;
        }
        return new StateFlowImpl(t);
    }

    public static final <T> ly0<T> d(fp3<? extends T> fp3Var, CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        boolean z = false;
        if (i >= 0 && i < 2) {
            z = true;
        }
        return ((z || i == -2) && bufferOverflow == BufferOverflow.DROP_OLDEST) ? fp3Var : wi3.c(fp3Var, coroutineContext, i, bufferOverflow);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> void update(cd2<T> cd2Var, e31<? super T, ? extends T> e31Var) {
        a03 a03Var;
        do {
            a03Var = (Object) cd2Var.getValue();
        } while (!cd2Var.compareAndSet(a03Var, e31Var.invoke(a03Var)));
    }
}
