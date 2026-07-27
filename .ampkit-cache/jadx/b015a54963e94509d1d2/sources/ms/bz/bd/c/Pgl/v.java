package ms.bz.bd.c.Pgl;

import java.util.Arrays;
import ms.bz.bd.c.Pgl.pbly;

/* JADX INFO: loaded from: classes5.dex */
final class v extends pbly.pgla {
    v() {
    }

    @Override // ms.bz.bd.c.Pgl.pbly.pgla
    protected final Object b(long j, String str, Object obj) throws Throwable {
        Throwable thB = p1.a().b();
        return thB != null ? Arrays.toString(thB.getStackTrace()) : "";
    }
}
