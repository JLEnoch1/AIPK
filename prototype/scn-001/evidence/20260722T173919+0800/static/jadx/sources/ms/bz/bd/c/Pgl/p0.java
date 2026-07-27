package ms.bz.bd.c.Pgl;

import android.content.Context;
import ms.bz.bd.c.Pgl.pbly;

/* JADX INFO: loaded from: classes5.dex */
final class p0 extends pbly.pgla {
    p0() {
    }

    @Override // ms.bz.bd.c.Pgl.pbly.pgla
    public final Object b(long j, String str, Object obj) throws Throwable {
        Context contextC = pblv.a().c();
        return contextC != null ? contextC.getPackageName() : "";
    }
}
