package com.baidu.liantian.g;

import android.annotation.SuppressLint;
import android.net.TrafficStats;

/* JADX INFO: loaded from: classes.dex */
public final class x {
    @SuppressLint({"NewApi"})
    public static void a() {
        try {
            TrafficStats.setThreadStatsTag(155648);
        } catch (Throwable unused) {
            e.a();
        }
    }

    @SuppressLint({"NewApi"})
    public static void b() {
        try {
            TrafficStats.clearThreadStatsTag();
        } catch (Throwable unused) {
            e.a();
        }
    }
}
