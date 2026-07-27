package kotlinx.coroutines.debug.internal;

import defpackage.e31;
import defpackage.h90;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.debug.internal.b;

/* JADX INFO: loaded from: classes5.dex */
public final class DebugProbesImpl$dumpCoroutinesInfo$$inlined$dumpCoroutinesInfoImpl$1 extends Lambda implements e31<b.a<?>, h90> {
    public DebugProbesImpl$dumpCoroutinesInfo$$inlined$dumpCoroutinesInfoImpl$1() {
        super(1);
    }

    @Override // defpackage.e31
    public final h90 invoke(b.a<?> aVar) {
        CoroutineContext context;
        if (b.f23548a.e(aVar) || (context = aVar.f23552b.getContext()) == null) {
            return null;
        }
        return new h90(aVar.f23552b, context);
    }
}
