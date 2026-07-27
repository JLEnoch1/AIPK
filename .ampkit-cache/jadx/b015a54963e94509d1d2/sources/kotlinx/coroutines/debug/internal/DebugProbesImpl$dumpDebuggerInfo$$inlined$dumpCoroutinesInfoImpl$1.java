package kotlinx.coroutines.debug.internal;

import defpackage.e31;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.debug.internal.b;

/* JADX INFO: loaded from: classes5.dex */
public final class DebugProbesImpl$dumpDebuggerInfo$$inlined$dumpCoroutinesInfoImpl$1 extends Lambda implements e31<b.a<?>, DebuggerInfo> {
    public DebugProbesImpl$dumpDebuggerInfo$$inlined$dumpCoroutinesInfoImpl$1() {
        super(1);
    }

    @Override // defpackage.e31
    public final DebuggerInfo invoke(b.a<?> aVar) {
        CoroutineContext context;
        if (b.f23548a.e(aVar) || (context = aVar.f23552b.getContext()) == null) {
            return null;
        }
        return new DebuggerInfo(aVar.f23552b, context);
    }
}
