package kotlinx.coroutines.flow.internal;

import defpackage.g50;
import defpackage.o40;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
final class d<T> implements o40<T>, g50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final o40<T> f23633a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CoroutineContext f23634b;

    /* JADX WARN: Multi-variable type inference failed */
    public d(o40<? super T> o40Var, CoroutineContext coroutineContext) {
        this.f23633a = o40Var;
        this.f23634b = coroutineContext;
    }

    @Override // defpackage.g50
    public g50 getCallerFrame() {
        o40<T> o40Var = this.f23633a;
        if (o40Var instanceof g50) {
            return (g50) o40Var;
        }
        return null;
    }

    @Override // defpackage.o40
    public CoroutineContext getContext() {
        return this.f23634b;
    }

    @Override // defpackage.g50
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // defpackage.o40
    public void resumeWith(Object obj) {
        this.f23633a.resumeWith(obj);
    }
}
