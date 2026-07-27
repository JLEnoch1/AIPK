package kotlinx.coroutines.flow;

import defpackage.fp3;
import defpackage.l41;
import defpackage.ly0;
import defpackage.my0;
import defpackage.o40;
import defpackage.wp1;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.channels.BufferOverflow;

/* JADX INFO: loaded from: classes5.dex */
final class n<T> implements fp3<T>, ly0, l41<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final wp1 f23635a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ fp3<T> f23636b;

    /* JADX WARN: Multi-variable type inference failed */
    public n(fp3<? extends T> fp3Var, wp1 wp1Var) {
        this.f23635a = wp1Var;
        this.f23636b = fp3Var;
    }

    @Override // defpackage.l41
    public ly0<T> b(CoroutineContext coroutineContext, int i, BufferOverflow bufferOverflow) {
        return s.d(this, coroutineContext, i, bufferOverflow);
    }

    @Override // defpackage.vi3, defpackage.ly0
    public Object collect(my0<? super T> my0Var, o40<?> o40Var) {
        return this.f23636b.collect(my0Var, o40Var);
    }
}
