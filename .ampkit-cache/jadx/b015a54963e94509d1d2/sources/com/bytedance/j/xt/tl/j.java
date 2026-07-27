package com.bytedance.j.xt.tl;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.os.Debug;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class j {
    private static Field cw = null;
    private static String j = null;
    private static Field r = null;
    private static boolean up = false;
    private static Class<?> xt;

    @Nullable
    private static Class<?> ae(Context context) {
        if (xt == null && !up) {
            try {
                xt = Class.forName(context.getPackageName() + ".BuildConfig");
            } catch (ClassNotFoundException unused) {
            }
            up = true;
        }
        return xt;
    }

    public static boolean cw(Context context) {
        return false;
    }

    private static long j(int i) {
        if (i < 0) {
            return 0L;
        }
        return ((long) i) * 1024;
    }

    public static boolean j(Context context) {
        List<ActivityManager.RunningTaskInfo> runningTasks;
        ComponentName componentName;
        if (context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        try {
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null && (runningTasks = activityManager.getRunningTasks(1)) != null && !runningTasks.isEmpty() && (componentName = runningTasks.get(0).topActivity) != null) {
                if (packageName.equals(componentName.getPackageName())) {
                    return true;
                }
            }
        } catch (Throwable unused) {
        }
        return false;
    }

    public static int m(Context context) {
        Class<?> clsAe = ae(context);
        if (r == null && clsAe != null) {
            try {
                r = clsAe.getDeclaredField("VERSION_CODE");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = r;
        if (field == null) {
            return -1;
        }
        try {
            return ((Integer) field.get(null)).intValue();
        } catch (Throwable unused2) {
            return -1;
        }
    }

    @Nullable
    public static String r(Context context) {
        String str = j;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            j = vl.j(context);
        } catch (Throwable unused) {
        }
        String str2 = j;
        return str2 == null ? "" : str2;
    }

    @NonNull
    public static String up(Context context) {
        Class<?> clsAe = ae(context);
        if (cw == null && clsAe != null) {
            try {
                cw = clsAe.getDeclaredField("VERSION_NAME");
            } catch (NoSuchFieldException unused) {
            }
        }
        Field field = cw;
        if (field == null) {
            return "";
        }
        try {
            return (String) field.get(null);
        } catch (Throwable unused2) {
            return "";
        }
    }

    public static boolean xt(Context context) {
        String strR = r(context);
        if (strR != null && strR.contains(Constants.COLON_SEPARATOR)) {
            return false;
        }
        if (strR == null || !strR.equals(context.getPackageName())) {
            return strR != null && strR.equals(context.getApplicationInfo().processName);
        }
        return true;
    }

    private static void xt(@NonNull JSONObject jSONObject, ActivityManager activityManager) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        jSONObject2.put("availMem", memoryInfo.availMem);
        jSONObject2.put("lowMemory", memoryInfo.lowMemory);
        jSONObject2.put("threshold", memoryInfo.threshold);
        jSONObject2.put("totalMem", ae.j(memoryInfo));
        jSONObject.put("sys_memory_info", jSONObject2);
    }

    @Nullable
    public static ActivityManager.ProcessErrorStateInfo j(Context context, int i) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        for (int i2 = 0; i2 < i; i2++) {
            SystemClock.sleep(200L);
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = activityManager.getProcessesInErrorState();
            if (processesInErrorState != null) {
                for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                    if (processErrorStateInfo.condition == 2) {
                        return processErrorStateInfo;
                    }
                }
            }
        }
        return null;
    }

    public static void j(@NonNull Context context, @NonNull JSONObject jSONObject) {
        try {
            j(jSONObject);
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            if (activityManager != null) {
                xt(jSONObject, activityManager);
            }
            j(jSONObject, activityManager);
        } catch (Throwable unused) {
        }
    }

    private static void j(@NonNull JSONObject jSONObject, ActivityManager activityManager) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("native_heap_size", Debug.getNativeHeapSize());
        jSONObject2.put("native_heap_alloc_size", Debug.getNativeHeapAllocatedSize());
        jSONObject2.put("native_heap_free_size", Debug.getNativeHeapFreeSize());
        Runtime runtime = Runtime.getRuntime();
        jSONObject2.put("max_memory", runtime.maxMemory());
        jSONObject2.put("free_memory", runtime.freeMemory());
        jSONObject2.put("total_memory", runtime.totalMemory());
        if (activityManager != null) {
            jSONObject2.put("memory_class", activityManager.getMemoryClass());
            jSONObject2.put("large_memory_class", activityManager.getLargeMemoryClass());
        }
        jSONObject.put("app_memory_info", jSONObject2);
    }

    private static void j(@NonNull JSONObject jSONObject) throws JSONException {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("dalvikPrivateDirty", j(memoryInfo.dalvikPrivateDirty));
        jSONObject2.put("dalvikPss", j(memoryInfo.dalvikPss));
        jSONObject2.put("dalvikSharedDirty", j(memoryInfo.dalvikSharedDirty));
        jSONObject2.put("nativePrivateDirty", j(memoryInfo.nativePrivateDirty));
        jSONObject2.put("nativePss", j(memoryInfo.nativePss));
        jSONObject2.put("nativeSharedDirty", j(memoryInfo.nativeSharedDirty));
        jSONObject2.put("otherPrivateDirty", j(memoryInfo.otherPrivateDirty));
        jSONObject2.put("otherPss", j(memoryInfo.otherPss));
        jSONObject2.put("otherSharedDirty", memoryInfo.otherSharedDirty);
        jSONObject2.put("totalPrivateClean", xt.j(memoryInfo));
        jSONObject2.put("totalPrivateDirty", memoryInfo.getTotalPrivateDirty());
        jSONObject2.put("totalPss", j(memoryInfo.getTotalPss()));
        jSONObject2.put("totalSharedClean", xt.xt(memoryInfo));
        jSONObject2.put("totalSharedDirty", j(memoryInfo.getTotalSharedDirty()));
        jSONObject2.put("totalSwappablePss", j(xt.cw(memoryInfo)));
        jSONObject.put("memory_info", jSONObject2);
    }
}
