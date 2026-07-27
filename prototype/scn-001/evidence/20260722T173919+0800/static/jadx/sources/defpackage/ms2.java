package defpackage;

import android.content.Context;
import android.os.Process;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class ms2 {
    public static boolean a(Context context, String str) {
        tl2.c(context, "The application context is required.");
        return context.checkPermission(str, Process.myPid(), Process.myUid()) == 0;
    }
}
