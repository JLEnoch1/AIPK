package com.qq.e.comm.managers.plugin;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile String f17719a;

    public static synchronized String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = f17719a;
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        boolean zEndsWith = str2.endsWith(HXBridgeUtil.UNDERLINE_STR);
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(zEndsWith ? "" : HXBridgeUtil.UNDERLINE_STR);
        sb.append(d.a(str2));
        return sb.toString();
    }

    public static synchronized String a(Context context) {
        if (!TextUtils.isEmpty(f17719a)) {
            return f17719a;
        }
        if (Build.VERSION.SDK_INT >= 28) {
            f17719a = Application.getProcessName();
            return f17719a;
        }
        int iMyPid = Process.myPid();
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses != null) {
            Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
            while (it.hasNext()) {
                try {
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == iMyPid) {
                        f17719a = next.processName;
                        return f17719a;
                    }
                    continue;
                } catch (Exception unused) {
                }
            }
        }
        return null;
    }
}
