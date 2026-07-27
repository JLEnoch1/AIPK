package com.bytedance.sdk.openadsdk.az;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Environment;
import android.util.Base64;
import androidx.annotation.RequiresApi;
import com.bytedance.sdk.component.utils.vl;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    public static int ae = 1;
    protected static int cw = 1;
    public static int g = 4;
    protected static String j = "images";
    public static int m = 0;
    public static int oq = 8;
    public static int qv = 16;
    protected static int r = 30;
    public static int tl = 2;
    protected static long up = 15360;
    public static int vl = 32;
    protected static String xt;

    protected static boolean j(Context context, String str) {
        try {
            String[] strArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions;
            if (strArr.length > 0) {
                for (String str2 : strArr) {
                    if (str.equals(str2)) {
                        return true;
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        return false;
    }

    protected static Bitmap xt(String str) {
        byte[] bArrDecode = Base64.decode(str, 2);
        return BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
    }

    @RequiresApi(api = 23)
    public static boolean xt(Context context, String str) {
        return context.checkSelfPermission(str) == 0;
    }

    protected static File j() {
        try {
            File file = new File(Environment.getExternalStorageDirectory(), Environment.DIRECTORY_DCIM + File.separator + j);
            if (!file.exists()) {
                file.mkdirs();
            }
            File file2 = new File(file, "JPG_Playable_Photo.jpg");
            if (!file2.exists()) {
                file2.createNewFile();
            }
            xt = file2.getAbsolutePath();
            return file2;
        } catch (IOException unused) {
            return null;
        }
    }

    protected static File j(String str) {
        try {
            File file = new File(Environment.getExternalStorageDirectory(), Environment.DIRECTORY_DCIM + File.separator + "Camera");
            if (!file.exists()) {
                file.mkdirs();
            }
            Calendar calendar = Calendar.getInstance();
            File file2 = new File(file, (calendar.get(12) + HXBridgeUtil.UNDERLINE_STR + calendar.get(13) + HXBridgeUtil.UNDERLINE_STR + calendar.get(14)) + HXBridgeUtil.UNDERLINE_STR + str);
            if (!file2.exists()) {
                file2.createNewFile();
            }
            return file2;
        } catch (IOException unused) {
            return null;
        }
    }

    protected static File j(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            File fileJ = j(str);
            if (fileJ != null && fileJ.exists()) {
                byte[] bArrDecode = Base64.decode(str2, 2);
                fileOutputStream = new FileOutputStream(fileJ);
                try {
                    fileOutputStream.write(bArrDecode, 0, bArrDecode.length);
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    try {
                        fileOutputStream.close();
                    } catch (IOException e) {
                        vl.j(e);
                    }
                    return fileJ;
                } catch (IOException unused) {
                    if (fileOutputStream != null) {
                        try {
                            fileOutputStream.close();
                        } catch (IOException e2) {
                            vl.j(e2);
                        }
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream2 = fileOutputStream;
                    if (fileOutputStream2 != null) {
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e3) {
                            vl.j(e3);
                        }
                    }
                    throw th;
                }
            }
            return null;
        } catch (IOException unused2) {
            fileOutputStream = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static boolean j(Context context, int i) {
        boolean zJ;
        boolean zJ2;
        if (m == 0) {
            if (Build.VERSION.SDK_INT >= 33) {
                zJ = j(context, "android.permission.READ_MEDIA_IMAGES");
                zJ2 = true;
            } else {
                zJ = j(context, "android.permission.READ_EXTERNAL_STORAGE");
                zJ2 = j(context, "android.permission.WRITE_EXTERNAL_STORAGE");
            }
            boolean zJ3 = j(context, "android.permission.CAMERA");
            boolean zJ4 = j(context, "android.permission.RECORD_AUDIO");
            PackageManager packageManager = context.getPackageManager();
            if (zJ && zJ2) {
                m |= ae;
            }
            if (zJ3 && packageManager.hasSystemFeature("android.hardware.camera")) {
                m |= tl;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.gyroscope")) {
                m |= g;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.accelerometer")) {
                m |= oq;
            }
            if (packageManager.hasSystemFeature("android.hardware.sensor.compass")) {
                m |= qv;
            }
            if (zJ4 && packageManager.hasSystemFeature("android.hardware.microphone")) {
                m |= vl;
            }
        }
        return (m & i) != 0;
    }

    @RequiresApi(api = 23)
    public static boolean j(Context context) {
        boolean z;
        boolean z2;
        if (Build.VERSION.SDK_INT >= 33) {
            z = context.checkSelfPermission("android.permission.READ_MEDIA_IMAGES") == 0;
        } else {
            z = context.checkSelfPermission("android.permission.READ_EXTERNAL_STORAGE") == 0;
            if (context.checkSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                z2 = false;
            }
            return !z2 && z;
        }
        z2 = true;
        if (z2) {
        }
    }
}
