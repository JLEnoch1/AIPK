package com.umeng.commonsdk.internal.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18698a = "BatteryUtils";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f18699b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Context f18700c;
    private BroadcastReceiver d;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final c f18702a = new c();

        private a() {
        }
    }

    public static c a(Context context) {
        if (f18700c == null && context != null) {
            f18700c = context.getApplicationContext();
        }
        return a.f18702a;
    }

    public synchronized void b() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_CHANGED");
            f18700c.registerReceiver(this.d, intentFilter);
            f18699b = true;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f18700c, th);
        }
    }

    public synchronized void c() {
        try {
            f18700c.unregisterReceiver(this.d);
            f18699b = false;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(f18700c, th);
        }
    }

    private c() {
        this.d = new BroadcastReceiver() { // from class: com.umeng.commonsdk.internal.utils.c.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                try {
                    if (intent.getAction().equals("android.intent.action.BATTERY_CHANGED")) {
                        UMRTLog.i(UMRTLog.RTLOG_TAG, "ACTION_BATTERY_CHANGED：battery info cc.");
                        int i = 0;
                        int intExtra = intent.getIntExtra(MapBundleKey.MapObjKey.OBJ_LEVEL, 0);
                        int intExtra2 = intent.getIntExtra("voltage", 0);
                        int intExtra3 = intent.getIntExtra("temperature", 0);
                        int intExtra4 = intent.getIntExtra("status", 0);
                        int i2 = -1;
                        if (intExtra4 != 1) {
                            if (intExtra4 == 2) {
                                i2 = 1;
                            } else if (intExtra4 == 4) {
                                i2 = 0;
                            } else if (intExtra4 == 5) {
                                i2 = 2;
                            }
                        }
                        int intExtra5 = intent.getIntExtra("plugged", 0);
                        if (intExtra5 == 1) {
                            i = 1;
                        } else if (intExtra5 == 2) {
                            i = 2;
                        }
                        b bVar = new b();
                        bVar.f18695a = intExtra;
                        bVar.f18696b = intExtra2;
                        bVar.d = i2;
                        bVar.f18697c = intExtra3;
                        bVar.e = i;
                        bVar.f = System.currentTimeMillis();
                        UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.h, com.umeng.commonsdk.internal.b.a(c.f18700c).a(), bVar);
                        c.this.c();
                    }
                } catch (Throwable th) {
                    UMCrashManager.reportCrash(c.f18700c, th);
                }
            }
        };
    }

    public synchronized boolean a() {
        return f18699b;
    }
}
