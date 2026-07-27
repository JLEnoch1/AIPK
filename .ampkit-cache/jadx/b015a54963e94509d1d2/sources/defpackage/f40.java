package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public final class f40 implements e50 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CoroutineContext f20694a;

    public f40(CoroutineContext coroutineContext) {
        this.f20694a = coroutineContext;
    }

    @Override // defpackage.e50
    public CoroutineContext getCoroutineContext() {
        return this.f20694a;
    }

    public String toString() {
        return "CoroutineScope(coroutineContext=" + getCoroutineContext() + ')';
    }
}
