package com.bytedance.sdk.component.ae;

import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private static volatile Context j;

    public static Context getContext() {
        return j;
    }

    public static void j(Context context) {
        if (j == null && context != null) {
            j = context.getApplicationContext();
        }
    }
}
