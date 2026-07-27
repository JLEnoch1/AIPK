package com.bytedance.msdk.up.j;

import android.annotation.SuppressLint;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public class m extends ae {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile m j;

    private m(Context context) {
        super(context);
    }

    public static m j(Context context) {
        if (j == null) {
            synchronized (m.class) {
                if (j == null) {
                    j = new m(context);
                }
            }
        }
        return j;
    }
}
