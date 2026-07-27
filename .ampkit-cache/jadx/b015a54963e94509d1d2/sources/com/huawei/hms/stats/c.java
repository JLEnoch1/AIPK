package com.huawei.hms.stats;

import com.huawei.hms.support.log.HMSLog;

/* JADX INFO: loaded from: classes4.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f12503a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f12504b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f12505c = false;

    public static boolean a() {
        synchronized (f12503a) {
            if (!f12504b) {
                try {
                    Class.forName("com.huawei.hianalytics.process.HiAnalyticsInstance");
                } catch (ClassNotFoundException unused) {
                    HMSLog.i("HianalyticsExist", "In isHianalyticsExist, Failed to find class HiAnalyticsConfig.");
                }
                f12504b = true;
                HMSLog.i("HianalyticsExist", "hianalytics exist: " + f12505c);
            }
        }
        return f12505c;
    }
}
