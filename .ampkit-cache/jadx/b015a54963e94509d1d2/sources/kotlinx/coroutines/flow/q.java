package kotlinx.coroutines.flow;

import defpackage.fp3;
import defpackage.ly0;

/* JADX INFO: loaded from: classes5.dex */
final class q implements p {
    @Override // kotlinx.coroutines.flow.p
    public ly0<SharingCommand> a(fp3<Integer> fp3Var) {
        return c.v(SharingCommand.START);
    }

    public String toString() {
        return "SharingStarted.Eagerly";
    }
}
