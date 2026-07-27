package com.huawei.updatesdk.a.a.d.h;

import android.car.Car;
import android.car.CarInfoManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Car f12767a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f12768b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f12769c = null;
    private static boolean d = false;

    /* JADX INFO: renamed from: com.huawei.updatesdk.a.a.d.h.a$a, reason: collision with other inner class name */
    static class ServiceConnectionC0482a implements ServiceConnection {
        ServiceConnectionC0482a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                CarInfoManager carInfoManager = (CarInfoManager) a.f12767a.getCarManager("info");
                String unused = a.f12769c = carInfoManager.getManufacturer();
                String unused2 = a.f12768b = carInfoManager.getModel();
                com.huawei.updatesdk.a.a.a.b("CarInfoUtil", "car getManufacturer = " + a.f12769c + "  getModel = " + a.f12768b);
            } catch (Throwable th) {
                com.huawei.updatesdk.a.a.a.a("CarInfoUtil", "Car not connected in onServiceConnected" + th.toString());
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            com.huawei.updatesdk.a.a.a.b("CarInfoUtil", "onServiceDisconnected");
        }
    }

    private static void a(Context context) {
        if (context == null || d) {
            return;
        }
        try {
            d = true;
            Car carCreateCar = Car.createCar(context.getApplicationContext(), new ServiceConnectionC0482a());
            f12767a = carCreateCar;
            if (carCreateCar != null) {
                carCreateCar.connect();
            }
        } catch (Throwable th) {
            com.huawei.updatesdk.a.a.a.a("CarInfoUtil", "Car Service Connect Error" + th.toString());
        }
    }

    public static void b(Context context) {
        a(context);
    }

    public static String d() {
        return f12769c;
    }

    public static String e() {
        return f12768b;
    }
}
