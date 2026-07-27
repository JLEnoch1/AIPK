package com.bytedance.sdk.openadsdk.l;

import android.os.Environment;

/* JADX INFO: loaded from: classes3.dex */
public class cw {
    public static String j() {
        try {
            return Environment.getExternalStorageState();
        } catch (Throwable unused) {
            return "";
        }
    }
}
