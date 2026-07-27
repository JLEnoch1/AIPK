package com.baidu.liantian.g;

import android.content.Context;
import android.os.Process;

/* JADX INFO: loaded from: classes.dex */
public final class s {
    public static boolean a(Context context, String[] strArr) {
        for (int i = 0; i <= 0; i++) {
            try {
                if (context.checkPermission(strArr[0], Process.myPid(), Process.myUid()) == -1) {
                    return false;
                }
            } catch (Throwable unused) {
                e.a();
                return false;
            }
        }
        return true;
    }
}
