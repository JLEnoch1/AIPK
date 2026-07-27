package defpackage;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.os.Looper;
import android.os.StatFs;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.m.j;
import java.io.File;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class wa5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object[] f27344a = new Object[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object[] f27345b = new Object[73];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final char[] f27346c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    private static String d = null;

    public static boolean A(Signature[] signatureArr, Signature[] signatureArr2) {
        if (signatureArr == signatureArr2) {
            return true;
        }
        if (signatureArr == null || signatureArr2 == null || signatureArr.length != signatureArr2.length) {
            return false;
        }
        for (int i = 0; i < signatureArr.length; i++) {
            Signature signature = signatureArr[i];
            if ((signature == null && signatureArr2[i] != null) || (signature != null && !signature.equals(signatureArr2[i]))) {
                return false;
            }
        }
        return true;
    }

    public static boolean B(Context context, String str) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || str == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null) {
                return false;
            }
            String str2 = packageArchiveInfo.packageName;
            int i = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return i <= packageInfo.versionCode;
        } catch (Exception e) {
            vl.j(e);
            return false;
        }
    }

    public static File C(Context context, String str) {
        File parentFile = context.getExternalFilesDir(null).getParentFile();
        File file = new File((parentFile != null ? parentFile.getParent() : null) + File.separator + str);
        StringBuilder sb = new StringBuilder("getExtDir: file.toString()-->");
        sb.append(file.toString());
        j.xt("ToolUtils", sb.toString());
        return file;
    }

    public static Drawable D(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                PackageManager packageManager = context.getPackageManager();
                return packageManager.getApplicationInfo(str, 0).loadIcon(packageManager);
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return null;
    }

    public static Signature[] E(Context context, String str) {
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 64);
            if (packageInfo != null) {
                return packageInfo.signatures;
            }
            return null;
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    public static boolean F(Context context, String str) {
        if (context == null) {
            context = ij5.getContext();
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return context.getPackageManager().getPackageInfo(str, 0) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public static int G(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                return packageInfo.versionCode;
            }
            return -1;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    public static long H(long j) {
        try {
            return i(Environment.getExternalStorageDirectory(), j);
        } catch (Exception e) {
            vl.j(e);
            return j;
        }
    }

    @NonNull
    public static HashMap<String, String> I(JSONObject jSONObject) {
        HashMap<String, String> map = new HashMap<>();
        if (jSONObject != null) {
            try {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.optString(next));
                }
                return map;
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return map;
    }

    public static boolean J() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    public static boolean K(Context context, Intent intent) {
        if (intent == null) {
            return false;
        }
        if (context == null) {
            context = ij5.getContext();
        }
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
        return listQueryIntentActivities != null && listQueryIntentActivities.size() > 0;
    }

    public static boolean L(String str) {
        return !TextUtils.isEmpty(str) && new File(str).exists();
    }

    public static boolean M(ml5 ml5Var) {
        if (ml5Var == null) {
            return false;
        }
        return m(ml5Var.up(), ml5Var.F0(), ml5Var.t()).b();
    }

    public static Intent a(Context context, String str) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
        if (launchIntentForPackage == null) {
            return null;
        }
        if (!launchIntentForPackage.hasCategory("android.intent.category.LAUNCHER")) {
            launchIntentForPackage.addCategory("android.intent.category.LAUNCHER");
        }
        launchIntentForPackage.setPackage(null);
        launchIntentForPackage.addFlags(2097152);
        launchIntentForPackage.addFlags(268435456);
        return launchIntentForPackage;
    }

    public static String b(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            return packageInfo != null ? packageInfo.versionName : "";
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    public static void c() {
        try {
            if (ij5.E().j(ij5.getContext(), "android.permission.REORDER_TASKS")) {
                ActivityManager activityManager = (ActivityManager) ij5.getContext().getSystemService("activity");
                for (ActivityManager.RunningTaskInfo runningTaskInfo : activityManager.getRunningTasks(20)) {
                    if (ij5.getContext().getPackageName().equals(runningTaskInfo.topActivity.getPackageName())) {
                        activityManager.moveTaskToFront(runningTaskInfo.id, 1);
                        return;
                    }
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
    }

    @WorkerThread
    public static boolean d(String str) {
        Context context = ij5.getContext();
        if (TextUtils.isEmpty(str) || !F(context, str)) {
            return false;
        }
        int i = context.getApplicationInfo().targetSdkVersion;
        if (ij5.f().optInt("get_ext_dir_mode") == 0 && Build.VERSION.SDK_INT >= 29 && ((i == 29 && !Environment.isExternalStorageLegacy()) || i > 29)) {
            return true;
        }
        try {
            File file = (Build.VERSION.SDK_INT < 29 || context.getApplicationInfo().targetSdkVersion < 29 || ij5.f().optInt("get_ext_dir_mode") != 1) ? new File(Environment.getExternalStorageDirectory().getPath(), "android/data/".concat(String.valueOf(str))) : C(context, str);
            if (!file.exists()) {
                return false;
            }
            long jA = zq4.a(file);
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                if (packageInfo.lastUpdateTime < jA) {
                    return true;
                }
            }
            return false;
        } catch (Exception e) {
            vl.j(e);
            return true;
        }
    }

    public static Signature[] e(Context context, String str) {
        try {
            PackageInfo packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(str, 64);
            if (packageArchiveInfo != null) {
                return packageArchiveInfo.signatures;
            }
            return null;
        } catch (Throwable th) {
            vl.j(th);
            return null;
        }
    }

    public static int f(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int g(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                if (str.equals(str2)) {
                    return 0;
                }
                String[] strArrSplit = str.split("\\.");
                String[] strArrSplit2 = str2.split("\\.");
                int iMin = Math.min(strArrSplit.length, strArrSplit2.length);
                int i = 0;
                int i2 = 0;
                while (i < iMin) {
                    i2 = Integer.parseInt(strArrSplit[i]) - Integer.parseInt(strArrSplit2[i]);
                    if (i2 != 0) {
                        break;
                    }
                    i++;
                }
                if (i2 != 0) {
                    return i2 > 0 ? 1 : -1;
                }
                for (int i3 = i; i3 < strArrSplit.length; i3++) {
                    if (Integer.parseInt(strArrSplit[i3]) > 0) {
                        return 1;
                    }
                }
                while (i < strArrSplit2.length) {
                    if (Integer.parseInt(strArrSplit2[i]) > 0) {
                        return -1;
                    }
                    i++;
                }
                return 0;
            }
        } catch (Exception unused) {
        }
        return -2;
    }

    public static long h(File file) {
        if (file == null) {
            return -1L;
        }
        try {
            return new StatFs(file.getAbsolutePath()).getTotalBytes();
        } catch (Throwable th) {
            vl.j(th);
            return -1L;
        }
    }

    public static long i(File file, long j) {
        if (file == null) {
            return j;
        }
        try {
            return m.r(file.getAbsolutePath());
        } catch (Exception e) {
            vl.j(e);
            return j;
        }
    }

    public static long j(JSONObject jSONObject, String str) {
        return cl5.a(jSONObject, str);
    }

    public static PackageInfo k(ml5 ml5Var) {
        cw cwVarTl;
        if (ml5Var == null || (cwVarTl = ae.xt(ij5.getContext()).tl(ml5Var.mi())) == null) {
            return null;
        }
        try {
            return wy4.l(ij5.getContext(), cwVarTl, cwVarTl.qv(), cwVarTl.tl());
        } catch (Throwable unused) {
            return null;
        }
    }

    public static Drawable l(Context context, String str) {
        PackageManager packageManager;
        PackageInfo packageArchiveInfo;
        if (context != null && !TextUtils.isEmpty(str) && (packageArchiveInfo = (packageManager = context.getPackageManager()).getPackageArchiveInfo(str, 0)) != null) {
            ApplicationInfo applicationInfo = packageArchiveInfo.applicationInfo;
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            try {
                return applicationInfo.loadIcon(packageManager);
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return null;
    }

    public static mz4 m(String str, int i, String str2) {
        mz4 mz4Var = new mz4();
        if (TextUtils.isEmpty(str)) {
            return mz4Var;
        }
        try {
            PackageInfo packageInfo = ij5.getContext().getPackageManager().getPackageInfo(str, 0);
            if (packageInfo != null) {
                mz4Var.d(packageInfo.versionCode);
                mz4Var.a(mz4.h);
                ij5.a();
            }
        } catch (Exception e) {
            j.up("ToolUtils", "getInstalledAppInfo:" + e.getMessage());
        }
        return mz4Var;
    }

    @NonNull
    public static <T> T n(T... tArr) {
        if (tArr == null) {
            throw new IllegalArgumentException("args is null");
        }
        for (T t : tArr) {
            if (t != null) {
                return t;
            }
        }
        throw new IllegalArgumentException("args is null");
    }

    public static String o(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        if (j >= 1073741824) {
            return (j / 1073741824) + "G";
        }
        if (j >= 1048576) {
            return (j / 1048576) + "M";
        }
        return decimalFormat.format(j / 1048576.0f) + "M";
    }

    public static String p(String str, int i) {
        return i == 0 ? "" : (TextUtils.isEmpty(str) || str.length() <= i) ? str : str.substring(0, i);
    }

    public static String q(String... strArr) {
        return cl5.b(strArr);
    }

    @NonNull
    public static JSONObject r(JSONObject jSONObject) {
        return cl5.c(jSONObject);
    }

    public static JSONObject s(JSONObject jSONObject, JSONObject jSONObject2) {
        return cl5.d(jSONObject, jSONObject2);
    }

    @NonNull
    public static JSONObject t(JSONObject... jSONObjectArr) {
        return cl5.e(jSONObjectArr);
    }

    public static void u(JSONObject jSONObject, String str, Object obj) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            jSONObject.putOpt(str, obj);
        } catch (JSONException e) {
            vl.j(e);
        }
    }

    public static boolean v() {
        try {
            if (ij5.getContext().getPackageManager().getPackageInfo(ij5.getContext().getPackageName(), 0).applicationInfo.targetSdkVersion >= 33) {
                return Build.VERSION.SDK_INT >= 33;
            }
            return false;
        } catch (PackageManager.NameNotFoundException e) {
            vl.j(e);
            return false;
        }
    }

    public static boolean w(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities != null) {
                if (!listQueryIntentActivities.isEmpty()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    public static boolean x(Context context, String str, String str2) {
        PackageInfo packageArchiveInfo;
        PackageInfo packageInfo;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            File file = new File(str);
            if (!file.exists() || (packageArchiveInfo = context.getPackageManager().getPackageArchiveInfo(file.getAbsolutePath(), 0)) == null || !packageArchiveInfo.packageName.equals(str2)) {
                return false;
            }
            int i = packageArchiveInfo.versionCode;
            try {
                packageInfo = context.getPackageManager().getPackageInfo(str2, 0);
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            if (packageInfo == null) {
                return false;
            }
            return i == packageInfo.versionCode;
        } catch (Exception e) {
            vl.j(e);
            return false;
        }
    }

    public static boolean y(dz4 dz4Var) {
        if (dz4Var == null) {
            return false;
        }
        return m(dz4Var.s(), dz4Var.f(), dz4Var.v()).b();
    }

    public static boolean z(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return new File(str).exists();
    }
}
