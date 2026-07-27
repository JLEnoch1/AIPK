package ms.bz.bd.c.Pgl;

import com.facebook.stetho.dumpapp.Framer;
import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes5.dex */
public final class pbli {
    public static boolean a() {
        return b((String) com.volcengine.mobsecBiz.matrix.pgla.a(16777217, 0, 0L, "b84a93", new byte[]{112, 53, 74, 91, 4, 61, 117, 28, 97, 48, 125, 57, 66, 91, 0, 54, 96, 20, 114, 62, 97, Framer.STDOUT_FRAME_PREFIX, 9, 22, 9, 54, 100, 87, 118, 53, Framer.EXIT_FRAME_PREFIX, 55, 72, 27, ei.m, 48, 110, 11, 43, 1, 116, 54, 116, Framer.STDOUT_FRAME_PREFIX, Framer.STDIN_FRAME_PREFIX, 9, 110, 23, 108, 37, 124, 40, 114, 1, ei.m, 40, 114}));
    }

    private static boolean b(String... strArr) {
        boolean z;
        boolean z2 = true;
        for (String str : strArr) {
            try {
                Class.forName(str);
                z = true;
            } catch (Throwable unused) {
                z = false;
            }
            z2 &= z;
            if (!z2) {
                break;
            }
        }
        return z2;
    }
}
