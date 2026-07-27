package com.bytedance.msdk.core.vl;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;
import androidx.annotation.RequiresApi;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static final String j = "xt";

    private static boolean cw(Context context, String str) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    public static boolean j(Context context, String str) {
        return xt(context, str);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @RequiresApi(api = 19)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static boolean xt(Context context, String str) {
        byte b2;
        int iCheckOp;
        String str2 = j;
        com.bytedance.msdk.j.up.cw.r(str2, "checkPermissinKITKATNew，permission：".concat(String.valueOf(str)));
        boolean z = true;
        try {
            int iHashCode = str.hashCode();
            if (iHashCode == -1888586689) {
                if (str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                    b2 = 1;
                }
                if (b2 != 0) {
                }
                iCheckOp = ((AppOpsManager) context.getSystemService("appops")).checkOp(lowerCase, Binder.getCallingUid(), context.getPackageName());
                com.bytedance.msdk.j.up.cw.r(str2, "checkPermissinKITKATNew，locationOp,permission：" + iCheckOp + Constants.ACCEPT_TIME_SEPARATOR_SP + lowerCase);
                if (iCheckOp == 0) {
                }
            } else if (iHashCode != -63024214) {
                b2 = (iHashCode == -5573545 && str.equals("android.permission.READ_PHONE_STATE")) ? (byte) 2 : (byte) -1;
                String lowerCase = b2 != 0 ? b2 != 1 ? b2 != 2 ? str.replaceFirst("android.permission.", "android:").toLowerCase() : "android:read_phone_state" : "android:fine_location" : "android:coarse_location";
                iCheckOp = ((AppOpsManager) context.getSystemService("appops")).checkOp(lowerCase, Binder.getCallingUid(), context.getPackageName());
                com.bytedance.msdk.j.up.cw.r(str2, "checkPermissinKITKATNew，locationOp,permission：" + iCheckOp + Constants.ACCEPT_TIME_SEPARATOR_SP + lowerCase);
                if (iCheckOp == 0) {
                    return true;
                }
                try {
                    com.bytedance.msdk.j.up.cw.r(str2, "checkPermissinKITKATNew，false,permission：".concat(String.valueOf(lowerCase)));
                    return false;
                } catch (Exception e) {
                    e = e;
                    z = false;
                }
            } else {
                if (str.equals("android.permission.ACCESS_COARSE_LOCATION")) {
                    b2 = 0;
                }
                if (b2 != 0) {
                }
                iCheckOp = ((AppOpsManager) context.getSystemService("appops")).checkOp(lowerCase, Binder.getCallingUid(), context.getPackageName());
                com.bytedance.msdk.j.up.cw.r(str2, "checkPermissinKITKATNew，locationOp,permission：" + iCheckOp + Constants.ACCEPT_TIME_SEPARATOR_SP + lowerCase);
                if (iCheckOp == 0) {
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        com.bytedance.msdk.j.up.cw.r(j, "权限检查出错时默认返回有权限，异常代码：".concat(String.valueOf(e)));
        return z;
    }
}
