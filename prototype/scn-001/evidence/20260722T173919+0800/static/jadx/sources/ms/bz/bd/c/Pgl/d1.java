package ms.bz.bd.c.Pgl;

import android.content.Context;
import android.os.Process;

/* JADX INFO: loaded from: classes5.dex */
public final class d1 {
    public static boolean a(String... strArr) {
        try {
            Context contextC = pblv.a().c();
            for (String str : strArr) {
                if (contextC.checkPermission(str, Process.myPid(), Process.myUid()) != 0) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }
}
