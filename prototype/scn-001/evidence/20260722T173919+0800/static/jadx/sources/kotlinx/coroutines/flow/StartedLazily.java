package kotlinx.coroutines.flow;

import defpackage.fp3;
import defpackage.ly0;

/* JADX INFO: loaded from: classes5.dex */
final class StartedLazily implements p {
    @Override // kotlinx.coroutines.flow.p
    public ly0<SharingCommand> a(fp3<Integer> fp3Var) {
        return c.u(new StartedLazily$command$1(fp3Var, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
