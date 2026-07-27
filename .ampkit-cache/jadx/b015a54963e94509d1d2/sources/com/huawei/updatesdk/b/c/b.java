package com.huawei.updatesdk.b.c;

import android.app.UiModeManager;
import android.content.Context;
import android.os.Build;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Map<Integer, Class<? extends c>> f12808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static c f12809b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f12810c;

    static {
        HashMap map = new HashMap();
        f12808a = map;
        f12810c = -1;
        map.put(3, a.class);
        map.put(1, e.class);
        map.put(2, f.class);
        map.put(0, d.class);
    }

    private static int a(Context context) {
        if (c(context)) {
            return 1;
        }
        if (d(context)) {
            return 2;
        }
        return b(context) ? 3 : 0;
    }

    public static c a() {
        c cVar = f12809b;
        if (cVar != null) {
            return cVar;
        }
        Context contextA = com.huawei.updatesdk.a.b.a.a.c().a();
        if (f12810c < 0) {
            f12810c = a(contextA);
        }
        com.huawei.updatesdk.a.a.a.b("DeviceImplFactory", "deviceType: " + f12810c);
        Class<? extends c> cls = f12808a.get(Integer.valueOf(f12810c));
        if (cls == null) {
            d dVar = new d();
            f12809b = dVar;
            return dVar;
        }
        try {
            f12809b = cls.newInstance();
        } catch (Throwable unused) {
            f12809b = new d();
            com.huawei.updatesdk.a.a.a.a("DeviceImplFactory", "createDeviceInfo error and create default phone deviceinfo");
        }
        return f12809b;
    }

    private static boolean b(Context context) {
        if (Build.VERSION.SDK_INT >= 23) {
            return context.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
        }
        return false;
    }

    private static boolean c(Context context) {
        UiModeManager uiModeManager = (UiModeManager) context.getSystemService("uimode");
        com.huawei.updatesdk.a.a.a.b("DeviceImplFactory", "UI mode: " + uiModeManager.getCurrentModeType());
        return uiModeManager.getCurrentModeType() == 4;
    }

    private static boolean d(Context context) {
        return context.getPackageManager().hasSystemFeature("android.hardware.type.watch");
    }
}
