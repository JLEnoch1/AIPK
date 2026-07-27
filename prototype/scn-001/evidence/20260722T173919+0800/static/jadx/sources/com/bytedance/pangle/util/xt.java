package com.bytedance.pangle.util;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private static String j;

    public static String j(Context context) {
        if (j == null) {
            String[] strArrJ = cw.j(new File(context.getApplicationInfo().sourceDir));
            String str = strArrJ[0];
            j = str;
            if (TextUtils.isEmpty(str)) {
                ZeusLogger.w(ZeusLogger.TAG_INIT, "getHostIdentity failed. Reason: " + strArrJ[2]);
            }
        }
        return j;
    }

    public static boolean j() {
        try {
            return (Zeus.getAppApplication().getApplicationInfo().flags & 2) != 0;
        } catch (Exception unused) {
            return false;
        }
    }
}
