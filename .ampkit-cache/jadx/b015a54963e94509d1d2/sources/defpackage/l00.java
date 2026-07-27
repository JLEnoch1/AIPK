package defpackage;

import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public final class l00 implements o40<Object> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final l00 f23770a = new l00();

    private l00() {
    }

    @Override // defpackage.o40
    public CoroutineContext getContext() {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    @Override // defpackage.o40
    public void resumeWith(Object obj) {
        throw new IllegalStateException("This continuation is already complete".toString());
    }

    public String toString() {
        return "This continuation is already complete";
    }
}
