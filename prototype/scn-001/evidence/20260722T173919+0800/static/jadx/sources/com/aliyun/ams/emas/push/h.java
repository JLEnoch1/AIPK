package com.aliyun.ams.emas.push;

import android.content.Context;
import com.alibaba.sdk.android.logger.ILog;
import com.aliyun.ams.emas.push.notification.CPushMessage;
import com.taobao.accs.utl.AccsLogger;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public class h {
    public static final ILog importantLogger = AccsLogger.getLogger("[MPS]");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f3649a = "com.alibaba.sdk.android.push.NOTIFY_ACTION";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Class<?> f3650b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static f f3651c = null;
    private static IReportPushArrive d = null;
    private static int e = 0;
    private static int f = 0;
    private static Random g = null;

    public static void a(Context context) {
        f3651c = new f(context.getApplicationContext());
    }

    public static boolean b() {
        return f3651c.a();
    }

    public static int c() {
        if (f == 0) {
            if (g == null) {
                g = new Random(System.currentTimeMillis());
            }
            int iNextInt = g.nextInt(1000000);
            f = iNextInt;
            if (iNextInt < 0) {
                f = iNextInt * (-1);
            }
        }
        int i = f;
        f = i + 1;
        return i;
    }

    public static int d() {
        if (e == 0) {
            if (g == null) {
                g = new Random(System.currentTimeMillis());
            }
            int iNextInt = g.nextInt(1000000);
            e = iNextInt;
            if (iNextInt < 0) {
                e = iNextInt * (-1);
            }
        }
        int i = e;
        e = i + 1;
        return i;
    }

    public static void a(IReportPushArrive iReportPushArrive) {
        d = iReportPushArrive;
    }

    public static void b(CPushMessage cPushMessage) {
        f3651c.b(cPushMessage);
    }

    public static void a(Class<?> cls) {
        f3650b = cls;
    }

    public static Class<?> a() {
        return f3650b;
    }

    public static void a(boolean z) {
        f3651c.a(z);
    }

    public static void a(int i, int i2, int i3, int i4, CommonCallback commonCallback) {
        f3651c.a(i, i2, i3, i4, commonCallback);
    }

    public static void a(Context context, String str, int i) {
        IReportPushArrive iReportPushArrive = d;
        if (iReportPushArrive != null) {
            iReportPushArrive.reportPushArrive(context, str, i);
        }
    }

    public static void a(CPushMessage cPushMessage) {
        f3651c.a(cPushMessage);
    }
}
