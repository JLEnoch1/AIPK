package com.bytedance.sdk.component.utils;

import android.os.Build;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class x {
    private static volatile String j;

    public static String j() {
        if (!TextUtils.isEmpty(j)) {
            return j;
        }
        String str = Build.MODEL;
        j = str;
        return str;
    }
}
