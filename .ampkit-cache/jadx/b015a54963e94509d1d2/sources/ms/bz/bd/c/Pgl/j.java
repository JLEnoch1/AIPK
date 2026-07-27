package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.content.pm.Signature;
import ms.bz.bd.c.Pgl.pbly;

/* JADX INFO: loaded from: classes5.dex */
final class j extends pbly.pgla {
    j() {
    }

    @Override // ms.bz.bd.c.Pgl.pbly.pgla
    public final Object b(long j, String str, Object obj) throws Throwable {
        Context contextC = pblv.a().c();
        Signature[] signatureArr = contextC.getPackageManager().getPackageInfo(contextC.getPackageName(), 64).signatures;
        if (signatureArr == null || signatureArr.length <= 0) {
            return null;
        }
        return signatureArr[0].toByteArray();
    }
}
