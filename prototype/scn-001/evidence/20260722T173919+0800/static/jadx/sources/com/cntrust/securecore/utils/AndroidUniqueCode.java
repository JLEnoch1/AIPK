package com.cntrust.securecore.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.ko4;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.io.UnsupportedEncodingException;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public class AndroidUniqueCode {
    public static final String PREFS_DEVICE_ID = "device_id";
    public static final String PREFS_FILE = "device_id.xml";
    public static volatile UUID uuid;
    public String TAG = "AndroidUniqueCode";

    public AndroidUniqueCode(Context context) {
        if (uuid == null) {
            synchronized (AndroidUniqueCode.class) {
                if (uuid == null) {
                    SharedPreferences sharedPreferences = context.getSharedPreferences(PREFS_FILE, 0);
                    String string = sharedPreferences.getString("device_id", null);
                    if (string != null) {
                        uuid = UUID.fromString(string);
                    } else {
                        String string2 = Settings.Secure.getString(context.getContentResolver(), "android_id");
                        try {
                            if ("9774d56d682e549c".equals(string2)) {
                                String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
                                Log.i(this.TAG, "AndroidUniqueCode: " + deviceId);
                                uuid = deviceId != null ? UUID.nameUUIDFromBytes(deviceId.getBytes("utf8")) : UUID.randomUUID();
                            } else {
                                uuid = UUID.nameUUIDFromBytes(string2.getBytes("utf8"));
                            }
                            sharedPreferences.edit().putString("device_id", uuid.toString()).commit();
                        } catch (UnsupportedEncodingException e) {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
        }
    }

    public String getCPUSerialID() {
        LineNumberReader lineNumberReader;
        int i;
        String line;
        try {
            lineNumberReader = new LineNumberReader(new InputStreamReader(Runtime.getRuntime().exec("cat/proc/cpuinfo").getInputStream()));
        } catch (IOException e) {
            e.printStackTrace();
        }
        for (i = 1; i < 100 && (line = lineNumberReader.readLine()) != null; i++) {
            if (line.indexOf("Serial") > -1) {
                return line.substring(line.indexOf(Constants.COLON_SEPARATOR) + 1, line.length()).trim();
            }
            return "0000000000000000";
        }
        return "0000000000000000";
    }

    public UUID getDeviceUuid() {
        return uuid;
    }

    public String getImei(Context context) {
        if (context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", context.getPackageName()) != 0) {
            return null;
        }
        String deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
        Log.e("Imei", deviceId);
        return deviceId;
    }

    public String getSerialID() {
        StringBuilder sbA = ko4.a("35");
        sbA.append(Build.BOARD.length() % 10);
        sbA.append(Build.BRAND.length() % 10);
        sbA.append(Build.CPU_ABI.length() % 10);
        sbA.append(Build.DEVICE.length() % 10);
        sbA.append(Build.MANUFACTURER.length() % 10);
        sbA.append(Build.MODEL.length() % 10);
        sbA.append(Build.PRODUCT.length() % 10);
        String string = sbA.toString();
        try {
            return new UUID(string.hashCode(), Build.class.getField("SERIAL").get(null).toString().hashCode()).toString();
        } catch (Exception unused) {
            return new UUID(string.hashCode(), -905839116).toString();
        }
    }
}
