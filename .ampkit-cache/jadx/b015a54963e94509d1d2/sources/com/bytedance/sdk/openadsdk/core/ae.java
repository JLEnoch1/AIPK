package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
public class ae extends tl {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile ae j;

    private ae(Context context) {
        super(context);
    }

    public static ae j(Context context) {
        if (j == null) {
            synchronized (ae.class) {
                if (j == null) {
                    j = new ae(context);
                }
            }
        }
        return j;
    }
}
