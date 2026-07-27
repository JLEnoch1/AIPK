package com.qq.e.ads.cfg;

import com.qq.e.comm.util.GDTLogger;

/* JADX INFO: loaded from: classes4.dex */
public class MultiProcessFlag {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f17618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f17619b;

    public static boolean isMultiProcess() {
        return f17618a;
    }

    public static void setMultiProcess(boolean z) {
        if (f17619b) {
            GDTLogger.w("MultiProcessFlag已经设置过，再次设置无效");
        } else {
            f17619b = true;
            f17618a = z;
        }
    }
}
