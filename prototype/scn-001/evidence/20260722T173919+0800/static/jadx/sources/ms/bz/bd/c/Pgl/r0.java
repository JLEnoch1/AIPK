package ms.bz.bd.c.Pgl;

import ms.bz.bd.c.Pgl.pbly;

/* JADX INFO: loaded from: classes5.dex */
final class r0 extends pbly.pgla {
    r0() {
    }

    @Override // ms.bz.bd.c.Pgl.pbly.pgla
    public final Object b(long j, String str, Object obj) throws Throwable {
        boolean zC;
        try {
            zC = v0.c(pblv.a().c(), str, obj.toString());
        } catch (Throwable unused) {
            com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "2a2451", new byte[]{36, 98, 71});
            zC = false;
        }
        if (zC) {
            return (String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "7c0a5b", new byte[]{9, 74});
        }
        return null;
    }
}
