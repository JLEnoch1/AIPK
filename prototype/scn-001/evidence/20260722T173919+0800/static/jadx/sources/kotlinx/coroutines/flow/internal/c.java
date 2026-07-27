package kotlinx.coroutines.flow.internal;

import defpackage.o40;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
final class c implements o40<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f23631a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final CoroutineContext f23632b = EmptyCoroutineContext.INSTANCE;

    private c() {
    }

    @Override // defpackage.o40
    public CoroutineContext getContext() {
        return f23632b;
    }

    @Override // defpackage.o40
    public void resumeWith(Object obj) {
    }
}
