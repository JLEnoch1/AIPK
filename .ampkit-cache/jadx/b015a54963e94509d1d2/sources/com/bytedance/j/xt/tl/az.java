package com.bytedance.j.xt.tl;

import android.content.Context;
import android.os.Environment;
import android.os.StatFs;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class az {
    private static long cw() {
        try {
            return j(Environment.getRootDirectory());
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static JSONObject j(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("inner_app_used", xt(context));
            jSONObject.put("inner_free", xt());
            jSONObject.put("inner_total", cw());
            jSONObject.put("sdcard_app_used", cw(context));
            jSONObject.put("sdcard_free", r());
            jSONObject.put("sdcard_total", up());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static long r() {
        try {
            if (j()) {
                return Environment.getExternalStorageDirectory().getFreeSpace();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static long up() {
        try {
            if (j()) {
                return Environment.getExternalStorageDirectory().getTotalSpace();
            }
            return 0L;
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static long xt(Context context) {
        try {
            return cw(com.bytedance.sdk.openadsdk.api.plugin.xt.j(context).getParentFile());
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static long cw(Context context) {
        File fileJ;
        try {
            if (!j() || (fileJ = com.bytedance.sdk.openadsdk.api.plugin.xt.j(context, null)) == null) {
                return 0L;
            }
            return cw(fileJ.getParentFile());
        } catch (Exception unused) {
            return 0L;
        }
    }

    private static long xt() {
        try {
            return xt(Environment.getRootDirectory());
        } catch (Exception unused) {
            return 0L;
        }
    }

    public static long xt(File file) {
        try {
            return new StatFs(file.getPath()).getFreeBytes();
        } catch (Throwable unused) {
            return 0L;
        }
    }

    public static long cw(File file) {
        long length;
        File[] fileArrListFiles = file.listFiles();
        long j = 0;
        if (fileArrListFiles == null) {
            return 0L;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.isDirectory()) {
                length = cw(file2);
            } else {
                length = file2.length();
            }
            j += length;
        }
        return j;
    }

    public static boolean j() {
        return "mounted".equals(Environment.getExternalStorageState());
    }

    public static long j(File file) {
        try {
            return new StatFs(file.getPath()).getTotalBytes();
        } catch (Throwable unused) {
            return 0L;
        }
    }
}
