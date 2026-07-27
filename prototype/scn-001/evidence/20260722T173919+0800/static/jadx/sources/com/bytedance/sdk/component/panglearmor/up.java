package com.bytedance.sdk.component.panglearmor;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CameraManager;
import android.os.Build;
import android.telephony.TelephonyManager;
import androidx.core.view.PointerIconCompat;

/* JADX INFO: loaded from: classes2.dex */
public class up {
    private static volatile boolean j = false;

    private static void cw(Context context) {
        int i;
        int i2;
        CameraManager cameraManager = (CameraManager) context.getSystemService("camera");
        if (cameraManager != null) {
            try {
                i = 0;
                i2 = 0;
                for (String str : cameraManager.getCameraIdList()) {
                    int iIntValue = ((Integer) cameraManager.getCameraCharacteristics(str).get(CameraCharacteristics.LENS_FACING)).intValue();
                    if (iIntValue == 0) {
                        i++;
                    } else if (iIntValue == 1) {
                        i2++;
                    }
                }
            } catch (Throwable unused) {
                i = -1;
                i2 = -1;
            }
        } else {
            i = -2;
            i2 = -2;
        }
        m.j(1007, new Object[]{Integer.valueOf(Build.VERSION.SDK_INT), Integer.valueOf(i), Integer.valueOf(i2)});
    }

    public static void j(Context context) {
        if (j || context == null) {
            return;
        }
        xt(context);
        cw(context);
        r(context);
        up(context);
        j = true;
    }

    private static void r(Context context) {
        int i;
        Configuration configuration = context.getResources().getConfiguration();
        m.j(PointerIconCompat.TYPE_TEXT, new Object[]{Boolean.valueOf(configuration == null || !((i = configuration.touchscreen) == 1 || i == 0))});
    }

    private static void up(Context context) {
        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
        m.j(PointerIconCompat.TYPE_VERTICAL_TEXT, new Object[]{Integer.valueOf(telephonyManager != null ? telephonyManager.getSimState() : -1)});
    }

    private static void xt(Context context) {
        boolean booleanExtra;
        Intent intentRegisterReceiver;
        double intExtra = -0.1d;
        try {
            intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        } catch (Throwable unused) {
        }
        if (intentRegisterReceiver != null) {
            booleanExtra = intentRegisterReceiver.getBooleanExtra("present", false);
            try {
                intExtra = ((double) intentRegisterReceiver.getIntExtra("temperature", -1)) / 10.0d;
            } catch (Throwable unused2) {
            }
        } else {
            booleanExtra = true;
        }
        m.j(1006, new Object[]{Boolean.valueOf(booleanExtra), Double.valueOf(intExtra)});
    }
}
