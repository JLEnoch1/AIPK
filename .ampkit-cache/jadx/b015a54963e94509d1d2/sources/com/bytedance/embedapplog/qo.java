package com.bytedance.embedapplog;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.Nullable;
import com.huawei.hms.common.PackageConstants;

/* JADX INFO: loaded from: classes2.dex */
final class qo {

    static class j implements Runnable {
        private final String cw = Log.getStackTraceString(new RuntimeException("origin stacktrace"));
        private final Runnable j;
        private final String xt;

        j(Runnable runnable, String str) {
            this.j = runnable;
            this.xt = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.j.run();
            } catch (Exception e) {
                uc.cw("Thread:" + this.xt + " exception\n" + this.cw, e);
            }
        }
    }

    static boolean j(Context context, String str) {
        return context.getPackageManager().getPackageInfo(str, 128) != null;
    }

    static boolean j(Context context) {
        PackageManager packageManager = context.getPackageManager();
        try {
            if (packageManager.getPackageInfo("com.huawei.hwid", 0) == null && packageManager.getPackageInfo("com.huawei.hwid.tv", 0) == null) {
                if (packageManager.getPackageInfo(PackageConstants.SERVICES_PACKAGE_ALL_SCENE, 0) == null) {
                    return false;
                }
            }
            return true;
        } catch (PackageManager.NameNotFoundException | Exception unused) {
            return false;
        }
    }

    static void j(@Nullable String str, Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            str = "TrackerDr";
        }
        new com.bytedance.sdk.component.oq.r.cw(new j(runnable, str), str).start();
    }
}
