package com.bytedance.msdk.tl;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ch {
    public static void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            j(str2);
        }
    }

    private static void j(String str) {
        throw new IllegalArgumentException(str);
    }
}
