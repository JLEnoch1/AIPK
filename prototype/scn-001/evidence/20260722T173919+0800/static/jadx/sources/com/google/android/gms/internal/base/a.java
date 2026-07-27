package com.google.android.gms.internal.base;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;

/* JADX INFO: loaded from: classes3.dex */
final class a {
    @ChecksSdkIntAtLeast(api = 33)
    static boolean a() {
        return Build.VERSION.SDK_INT >= 33;
    }
}
