package kotlinx.coroutines.debug.internal;

import defpackage.e31;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.debug.internal.b;

/* JADX INFO: loaded from: classes5.dex */
final class DebugProbesImpl$dumpCoroutinesSynchronized$1$2 extends Lambda implements e31<b.a<?>, Boolean> {
    public static final DebugProbesImpl$dumpCoroutinesSynchronized$1$2 INSTANCE = new DebugProbesImpl$dumpCoroutinesSynchronized$1$2();

    DebugProbesImpl$dumpCoroutinesSynchronized$1$2() {
        super(1);
    }

    @Override // defpackage.e31
    public final Boolean invoke(b.a<?> aVar) {
        return Boolean.valueOf(!b.f23548a.e(aVar));
    }
}
