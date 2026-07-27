package com.beizi.ad.lance.a;

import android.content.Context;
import androidx.core.content.ContextCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class o {
    public static boolean a(Context context) {
        return ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") == 0 && ContextCompat.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") == 0;
    }
}
