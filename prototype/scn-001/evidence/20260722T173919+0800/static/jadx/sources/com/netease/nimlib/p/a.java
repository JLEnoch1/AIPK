package com.netease.nimlib.p;

import android.os.Build;
import androidx.annotation.NonNull;
import com.netease.nimlib.c;
import com.netease.nimlib.sdk.msg.model.CaptureDeviceInfoConfig;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    @NonNull
    public static String a() {
        CaptureDeviceInfoConfig captureDeviceInfoConfig = c.f().captureDeviceInfoConfig;
        if (captureDeviceInfoConfig == null || captureDeviceInfoConfig.isCaptureManufacturer()) {
            return Build.MANUFACTURER;
        }
        com.netease.nimlib.log.c.b.a.d("Device", "cancel getting manufacturer, denied by config");
        return "";
    }

    @NonNull
    public static String b() {
        CaptureDeviceInfoConfig captureDeviceInfoConfig = c.f().captureDeviceInfoConfig;
        if (captureDeviceInfoConfig == null || captureDeviceInfoConfig.isCaptureModel()) {
            return Build.MODEL;
        }
        com.netease.nimlib.log.c.b.a.d("Device", "cancel getting model, denied by config");
        return "";
    }

    @NonNull
    public static String c() {
        CaptureDeviceInfoConfig captureDeviceInfoConfig = c.f().captureDeviceInfoConfig;
        if (captureDeviceInfoConfig == null || captureDeviceInfoConfig.isCaptureBrand()) {
            return Build.BRAND;
        }
        com.netease.nimlib.log.c.b.a.d("Device", "cancel getting brand, denied by config");
        return "";
    }
}
