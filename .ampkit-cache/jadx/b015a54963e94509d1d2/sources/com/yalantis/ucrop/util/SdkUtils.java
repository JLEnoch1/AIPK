package com.yalantis.ucrop.util;

import android.os.Build;

/* JADX INFO: loaded from: classes5.dex */
public class SdkUtils {
    public static boolean isQ() {
        return Build.VERSION.SDK_INT >= 29;
    }
}
