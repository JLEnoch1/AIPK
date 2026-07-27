package com.baidu.liantian.h;

import android.content.Context;
import android.os.Process;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.baidu.liantian.i.c;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f3981a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f3982b = -1;

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public static synchronized String a(Context context) {
        String strB = "";
        if (!TextUtils.isEmpty(f3981a)) {
            return f3981a;
        }
        c cVar = new c(context);
        String strA = cVar.a();
        if (!TextUtils.isEmpty(strA)) {
            f3981a = strA;
            return strA;
        }
        if (context.checkPermission("android.permission.READ_PHONE_STATE", Process.myPid(), Process.myUid()) == -1) {
            return strA;
        }
        strB = b(context);
        f3981a = strB;
        if (!TextUtils.isEmpty(strB)) {
            cVar.f3984a.putString("dd_v_d", c.a(strB));
            cVar.f3984a.commit();
            cVar.f3984a.putLong("dd_v_d_t", Long.valueOf(System.currentTimeMillis()).longValue());
            cVar.f3984a.commit();
        }
        return strB;
    }

    private static String b(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        } catch (Throwable unused) {
            return "";
        }
    }
}
