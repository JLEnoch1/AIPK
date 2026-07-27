package com.netease.nimlib.o;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes4.dex */
public class s {
    public static boolean a(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                return context.getPackageManager().checkPermission(str, context.getApplicationInfo().packageName) == 0;
            } catch (Exception e) {
                e.printStackTrace();
                com.netease.nimlib.log.c.b.a.d("PermissionUtil", String.format("checkPermission %s Exception", str), e);
            }
        }
        return false;
    }
}
