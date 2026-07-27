package com.beizi.fusion.tool;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes2.dex */
public class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Handler f7442a = new Handler(Looper.getMainLooper());

    public static void a(Runnable runnable, long j) {
        f7442a.postDelayed(runnable, j);
    }
}
