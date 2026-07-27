package ms.bz.bd.c.Pgl;

import android.telephony.TelephonyManager;
import com.facebook.stetho.dumpapp.Framer;
import ms.bz.bd.c.Pgl.pbly;

/* JADX INFO: loaded from: classes5.dex */
final class k extends pbly.pgla {
    k() {
    }

    @Override // ms.bz.bd.c.Pgl.pbly.pgla
    public final Object b(long j, String str, Object obj) throws Throwable {
        Boolean bool = Boolean.FALSE;
        TelephonyManager telephonyManager = (TelephonyManager) pblv.a().c().getApplicationContext().getSystemService((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "082ff5", new byte[]{Framer.STDOUT_FRAME_PREFIX, Framer.STDERR_FRAME_PREFIX, 78, 28, 92}));
        return (telephonyManager == null || telephonyManager.getSimState() != 5) ? bool : Boolean.TRUE;
    }
}
