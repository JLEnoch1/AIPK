package com.bytedance.sdk.component.utils;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class av {
    public static void j(Object obj, String str) {
        if (obj == null) {
            xt(str);
        }
    }

    private static void xt(String str) {
        throw new IllegalArgumentException(str);
    }

    public static void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            xt(str2);
        }
    }

    public static void j(boolean z, String str) {
        if (z) {
            return;
        }
        xt(str);
    }

    public static void j(String str) {
        xt(str);
    }
}
