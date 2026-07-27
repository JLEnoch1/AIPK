package ms.bz.bd.c.Pgl;

import com.facebook.stetho.dumpapp.Framer;
import java.lang.reflect.Method;
import ms.bz.bd.c.Pgl.pbly;

/* JADX INFO: loaded from: classes5.dex */
final class y extends pbly.pgla {
    y() {
    }

    @Override // ms.bz.bd.c.Pgl.pbly.pgla
    protected final Object b(long j, String str, Object obj) throws Throwable {
        try {
            Method method = Class.forName((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "15d6b4", new byte[]{35, 56, 26, 12, Framer.STDIN_REQUEST_FRAME_PREFIX, 58, 38, 17, Framer.STDOUT_FRAME_PREFIX, 103, 46, 52, 18, 12, 80, 44, 48, 7, 48, 101, 110, 36, 18, 76, 78, 44, 32, 90, 56, 106, 110, 26, 36, 96})).getMethod((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "1d1a48", new byte[]{Framer.ENTER_FRAME_PREFIX}), new Class[0]);
            if (method != null) {
                return (Long) method.invoke(null, new Object[0]);
            }
        } catch (Throwable unused) {
        }
        return null;
    }
}
