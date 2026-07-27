package ms.bz.bd.c.Pgl;

import ms.bz.bd.c.Pgl.pbly;

/* JADX INFO: loaded from: classes5.dex */
final class e extends pbly.pgla {
    e() {
    }

    @Override // ms.bz.bd.c.Pgl.pbly.pgla
    public final Object b(long j, String str, Object obj) throws Throwable {
        int iB;
        l1 l1VarC = l1.c(pblv.a().c());
        l1VarC.getClass();
        try {
            synchronized (l1VarC) {
                iB = l1VarC.b();
            }
        } catch (Exception unused) {
            iB = -1;
        }
        return "" + iB;
    }
}
