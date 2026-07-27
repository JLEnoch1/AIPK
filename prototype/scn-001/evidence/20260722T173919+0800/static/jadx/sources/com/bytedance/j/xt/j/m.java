package com.bytedance.j.xt.j;

import android.content.Context;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class m {
    private static volatile m j;
    private final cw xt;

    private m(@NonNull Context context) {
        this.xt = new cw(context);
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

    public void j() {
        this.xt.j();
    }
}
