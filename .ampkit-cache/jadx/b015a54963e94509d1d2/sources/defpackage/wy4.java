package defpackage;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.core.content.FileProvider;
import com.bytedance.sdk.component.utils.vl;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.az.m;
import com.ss.android.socialbase.downloader.az.oq;
import com.ss.android.socialbase.downloader.downloader.ae;
import com.ss.android.socialbase.downloader.jy.j;
import com.ss.android.socialbase.downloader.notification.xt;
import com.ss.android.socialbase.downloader.r.h;
import com.ss.android.socialbase.downloader.r.tj;
import java.io.File;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class wy4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f27589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static NotificationChannel f27590b;

    static class a implements ee5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f27591a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27592b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f27593c;

        a(Context context, int i, boolean z) {
            this.f27591a = context;
            this.f27592b = i;
            this.f27593c = z;
        }

        @Override // defpackage.ee5
        public void j() {
            int unused = wy4.f27589a = wy4.G(this.f27591a, this.f27592b, this.f27593c);
        }
    }

    static class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f27594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f27595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f27596c;
        final /* synthetic */ cw d;
        final /* synthetic */ File e;

        b(Context context, int i, boolean z, cw cwVar, File file) {
            this.f27594a = context;
            this.f27595b = i;
            this.f27596c = z;
            this.d = cwVar;
            this.e = file;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ss.android.socialbase.appdownloader.a.L().Q();
            int i = wy4.i(this.f27594a, this.f27595b, this.f27596c, this.d, this.e);
            if (i == 1 && com.ss.android.socialbase.appdownloader.a.L().R() != null) {
                com.ss.android.socialbase.appdownloader.a.L().R().j(this.d, null);
            }
            wy4.O(this.d, this.f27596c, i);
        }
    }

    public static boolean A(Context context, cw cwVar, PackageInfo packageInfo) {
        if (packageInfo == null || packageInfo.packageName.equals(cwVar.la())) {
            return false;
        }
        mi5 mi5VarD = com.ss.android.socialbase.appdownloader.a.L().d();
        if (mi5VarD != null) {
            mi5VarD.b(cwVar.ae(), 8, cwVar.la(), packageInfo.packageName, "");
            if (mi5VarD.j()) {
                return true;
            }
        }
        h hVarG = ae.xt(context).g(cwVar.ae());
        if (hVarG == null) {
            return false;
        }
        hVarG.j(8, cwVar, packageInfo.packageName, "");
        qf5 qf5VarX = com.ss.android.socialbase.appdownloader.a.L().X();
        return (qf5VarX instanceof da5) && ((da5) qf5VarX).a();
    }

    public static boolean B(Context context, cw cwVar, PackageInfo packageInfo, boolean z) {
        PackageInfo packageInfo2;
        if (packageInfo == null) {
            return false;
        }
        String str = packageInfo.packageName;
        int i = packageInfo.versionCode;
        if (cwVar != null) {
            cwVar.tl(i);
        }
        try {
            packageInfo2 = context.getPackageManager().getPackageInfo(str, e());
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo2 = null;
        }
        if (packageInfo2 == null) {
            return false;
        }
        int i2 = packageInfo2.versionCode;
        return z ? i < i2 : (cwVar == null || j.j(cwVar.ae()).j("install_with_same_version_code", 0) != 1) ? i <= i2 : i < i2;
    }

    public static boolean C(Context context, cw cwVar, String str) {
        if (context == null) {
            return false;
        }
        try {
            File file = new File(cwVar.qv(), cwVar.tl());
            PackageInfo packageInfo = null;
            if (file.exists()) {
                vl.r("AppDownloadUtils", "isPackageNameEqualsWithApk fileName:" + cwVar.tl() + " apkFileSize：" + file.length() + " fileUrl：" + cwVar.oq());
                PackageInfo packageInfoM = m(cwVar, file);
                if (packageInfoM == null || !packageInfoM.packageName.equals(str)) {
                    return false;
                }
                int i = packageInfoM.versionCode;
                try {
                    packageInfo = context.getPackageManager().getPackageInfo(str, e());
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (packageInfo == null || i != packageInfo.versionCode) {
                    return false;
                }
            } else {
                if (!j.j(cwVar.ae()).j("install_callback_error")) {
                    return false;
                }
                String strJ = m.j(cwVar.vm().get("extra_apk_package_name"), (String) null);
                int iJ = m.j(cwVar.vm().get("extra_apk_version_code"), 0);
                if (strJ == null || TextUtils.isEmpty(strJ) || !strJ.equals(str)) {
                    return false;
                }
                try {
                    packageInfo = context.getPackageManager().getPackageInfo(str, e());
                } catch (PackageManager.NameNotFoundException unused2) {
                }
                if (packageInfo == null || iJ != packageInfo.versionCode) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            vl.j(e);
            return false;
        }
    }

    public static boolean D(Context context, cw cwVar, boolean z) {
        PackageInfo packageInfo;
        if (cwVar == null) {
            return false;
        }
        String strLa = cwVar.la();
        int iOv = cwVar.ov();
        if (iOv <= 0 && z) {
            return c(context, cwVar);
        }
        try {
            packageInfo = context.getPackageManager().getPackageInfo(strLa, e());
        } catch (PackageManager.NameNotFoundException unused) {
            packageInfo = null;
        }
        if (packageInfo == null) {
            return false;
        }
        return j.j(cwVar.ae()).j("install_with_same_version_code", 0) == 1 ? iOv < packageInfo.versionCode : iOv <= packageInfo.versionCode;
    }

    public static boolean E(cw cwVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (TextUtils.isEmpty(cwVar.la()) || !str.equals(cwVar.la())) {
            return !TextUtils.isEmpty(cwVar.tl()) && C(com.ss.android.socialbase.downloader.downloader.cw.nd(), cwVar, str);
        }
        return true;
    }

    public static boolean F(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
        } catch (JSONException e) {
            vl.j(e);
        }
        return new JSONObject(str).optBoolean("bind_app", false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int G(Context context, int i, boolean z) {
        if (j.j(i).xt("notification_opt_2") == 1) {
            xt.j().m(i);
        }
        u(com.ss.android.socialbase.appdownloader.b.f().n());
        return j.j(i).j("install_queue_enable", 0) == 1 ? com.ss.android.socialbase.appdownloader.b.f().c(context, i, z) : J(context, i, z);
    }

    private static JSONObject H(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int J(Context context, int i, boolean z) {
        cw cwVarTl = ae.xt(context).tl(i);
        if (cwVarTl != null && "application/vnd.android.package-archive".equals(cwVarTl.xw()) && !TextUtils.isEmpty(cwVarTl.qv()) && !TextUtils.isEmpty(cwVarTl.tl())) {
            File file = new File(cwVarTl.qv(), cwVarTl.tl());
            if (file.exists()) {
                com.ss.android.socialbase.downloader.downloader.cw.xt(new b(context, i, z, cwVarTl, file));
                return 1;
            }
        }
        O(cwVarTl, z, 2);
        return 2;
    }

    public static int K(Context context, cw cwVar) {
        if (context != null && cwVar != null && !TextUtils.isEmpty(cwVar.qv()) && !TextUtils.isEmpty(cwVar.tl())) {
            int iOv = cwVar.ov();
            if (iOv > 0) {
                return iOv;
            }
            try {
                PackageInfo packageInfoL = l(context, cwVar, cwVar.qv(), cwVar.tl());
                if (packageInfoL != null) {
                    int i = packageInfoL.versionCode;
                    cwVar.tl(i);
                    return i;
                }
            } catch (Throwable unused) {
            }
        }
        return 0;
    }

    public static String L() {
        return m.up();
    }

    public static String M(long j) {
        long[] jArr = {1099511627776L, 1073741824, 1048576, 1024, 1};
        String[] strArr = {"TB", "GB", "MB", "KB", "B"};
        if (j < 1) {
            return "0 " + strArr[4];
        }
        for (int i = 0; i < 5; i++) {
            long j2 = jArr[i];
            if (j >= j2) {
                return p(j, j2, strArr[i]);
            }
        }
        return null;
    }

    @TargetApi(26)
    public static String N(@NonNull Context context) {
        try {
            if (f27590b == null) {
                NotificationChannel notificationChannel = new NotificationChannel("111111", "channel_appdownloader", 3);
                f27590b = notificationChannel;
                notificationChannel.setSound(null, null);
                f27590b.setShowBadge(false);
                ((NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION)).createNotificationChannel(f27590b);
            }
        } catch (Throwable th) {
            vl.j(th);
        }
        return "111111";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void O(cw cwVar, boolean z, int i) {
        if (cwVar == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("by_user", z ? 1 : 2);
            jSONObject.put("view_result", i);
            jSONObject.put("real_package_name", cwVar.gq());
        } catch (Exception e) {
            vl.j(e);
        }
        com.ss.android.socialbase.downloader.downloader.cw.ol().j(cwVar.ae(), "install_view_result", jSONObject);
    }

    public static boolean P(Context context, cw cwVar, PackageInfo packageInfo) {
        return B(context, cwVar, packageInfo, false);
    }

    public static boolean Q(String str) {
        JSONObject jSONObject;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            vl.j(e);
        }
        if (!jSONObject.optBoolean("bind_app", false)) {
            if (jSONObject.optBoolean("auto_install_with_notification", true)) {
                return false;
            }
        }
        return true;
    }

    public static List<String> b() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add("application/vnd.android.package-archive");
        arrayList.add("application/ttpatch");
        return arrayList;
    }

    public static boolean c(Context context, cw cwVar) {
        if (context == null || cwVar == null || TextUtils.isEmpty(cwVar.qv()) || TextUtils.isEmpty(cwVar.tl())) {
            return false;
        }
        return P(context, cwVar, l(context, cwVar, cwVar.qv(), cwVar.tl()));
    }

    public static boolean d(String str) {
        return !TextUtils.isEmpty(str) && str.equals("application/vnd.android.package-archive");
    }

    public static int e() {
        return com.ss.android.socialbase.appdownloader.a.L().a() ? 16384 : 0;
    }

    public static int f(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == -2) {
            return 2;
        }
        if (i == 1) {
            return 4;
        }
        if (com.ss.android.socialbase.downloader.xt.m.xt(i) || i == 11) {
            return 1;
        }
        return com.ss.android.socialbase.downloader.xt.m.j(i) ? 3 : 0;
    }

    public static int g(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static int h(Context context, int i, boolean z) {
        df5 df5VarO = com.ss.android.socialbase.appdownloader.a.L().O();
        if (df5VarO == null) {
            return G(context, i, z);
        }
        cw cwVarTl = ae.xt(context).tl(i);
        f27589a = 1;
        df5VarO.a(cwVarTl, new a(context, i, z));
        return f27589a;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x004b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int i(Context context, int i, boolean z, cw cwVar, File file) {
        PackageInfo packageInfoM;
        Intent intentK;
        Process processExec;
        if (file.getPath().startsWith(Environment.getDataDirectory().getAbsolutePath())) {
            try {
                processExec = Runtime.getRuntime().exec("chmod 555 " + file.getAbsolutePath());
                try {
                    processExec.waitFor();
                } catch (Throwable th) {
                    th = th;
                    try {
                        vl.j(th);
                        packageInfoM = m(cwVar, file);
                        if (packageInfoM == null) {
                        }
                        if (com.ss.android.socialbase.appdownloader.a.L().M() != null) {
                        }
                        if (!A(context, cwVar, packageInfoM)) {
                        }
                    } finally {
                        if (processExec != null) {
                            processExec.destroy();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                processExec = null;
            }
        }
        try {
            packageInfoM = m(cwVar, file);
            if (packageInfoM == null) {
                try {
                    cwVar.xt(packageInfoM.packageName);
                    th = null;
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                th = null;
            }
        } catch (Throwable th4) {
            th = th4;
            packageInfoM = null;
        }
        if (com.ss.android.socialbase.appdownloader.a.L().M() != null) {
            if (packageInfoM == null) {
                com.ss.android.socialbase.downloader.up.j jVar = new com.ss.android.socialbase.downloader.up.j(2001, th);
                com.ss.android.socialbase.appdownloader.a.L().M().j(cwVar, jVar, jVar.j());
            } else {
                com.ss.android.socialbase.appdownloader.a.L().M().j(cwVar, null, 11);
            }
        }
        if (!A(context, cwVar, packageInfoM)) {
            return 2;
        }
        if (packageInfoM != null && j.j(cwVar.ae()).j("install_callback_error")) {
            cwVar.vm().put("extra_apk_package_name", packageInfoM.packageName);
            cwVar.vm().put("extra_apk_version_code", Integer.valueOf(packageInfoM.versionCode));
        }
        int[] iArr = new int[1];
        if (P(context, cwVar, packageInfoM)) {
            intentK = context.getPackageManager().getLaunchIntentForPackage(packageInfoM.packageName);
        } else {
            if (!z && y(context, i, file)) {
                cwVar.vm().put("extra_silent_install_succeed", Boolean.TRUE);
                return 1;
            }
            intentK = k(context, cwVar, file, z, iArr);
        }
        if (intentK == null) {
            return iArr[0] == 1 ? 2 : 0;
        }
        intentK.addFlags(268435456);
        if (cwVar.q() > 0 && j.j(cwVar.ae()).j("app_install_return_result", 0) == 1) {
            intentK.putExtra("android.intent.extra.RETURN_RESULT", true);
        }
        if (iArr[0] == 0 && uk5.t(context, cwVar, intentK, z)) {
            return 1;
        }
        return j(context, intentK);
    }

    public static int j(Context context, Intent intent) {
        try {
            if (com.ss.android.socialbase.appdownloader.a.L().g() != null) {
                if (com.ss.android.socialbase.appdownloader.a.L().g().j(intent)) {
                    return 1;
                }
            }
        } catch (Throwable unused) {
        }
        try {
            context.startActivity(intent);
            return 1;
        } catch (Throwable unused2) {
            return 0;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v6 */
    private static Intent k(Context context, cw cwVar, @NonNull File file, boolean z, int[] iArr) {
        Uri uriN = n(cwVar.ae(), ae.xt(context).vl(cwVar.ae()), context, com.ss.android.socialbase.appdownloader.a.L().P(), file);
        if (uriN == null) {
            return null;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        if (Build.VERSION.SDK_INT >= 24) {
            intent.addFlags(1);
        }
        intent.setDataAndType(uriN, "application/vnd.android.package-archive");
        mi5 mi5VarD = com.ss.android.socialbase.appdownloader.a.L().d();
        boolean zJ = mi5VarD != null ? mi5VarD.j(cwVar.ae(), z) : false;
        h hVarG = ae.xt(context).g(cwVar.ae());
        ?? J = zJ;
        if (hVarG != null) {
            J = hVarG.j(z);
        }
        iArr[0] = J;
        if (J != 0) {
            return null;
        }
        return intent;
    }

    public static PackageInfo l(Context context, cw cwVar, String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        File file = new File(str, str2);
        if (!file.exists()) {
            return null;
        }
        vl.r("AppDownloadUtils", "isApkInstalled apkFileSize：fileName:" + file.getPath() + " apkFileSize" + file.length());
        return m(cwVar, file);
    }

    public static PackageInfo m(cw cwVar, File file) {
        if (cwVar == null) {
            return pi5.a(com.ss.android.socialbase.downloader.downloader.cw.nd(), file, e());
        }
        PackageInfo packageInfoIj = cwVar.ij();
        if (packageInfoIj != null) {
            return packageInfoIj;
        }
        PackageInfo packageInfoA = pi5.a(com.ss.android.socialbase.downloader.downloader.cw.nd(), file, e());
        cwVar.j(packageInfoA);
        return packageInfoA;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0021 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Uri n(int i, tj tjVar, Context context, String str, File file) {
        Uri uriFromFile;
        if (tjVar == null) {
            tq4 tq4VarI = com.ss.android.socialbase.appdownloader.a.L().I();
            if (tq4VarI != null) {
                uriFromFile = tq4VarI.j(i, str, file.getAbsolutePath());
            }
            uriFromFile = null;
            if (uriFromFile == null) {
                try {
                    uriFromFile = (Build.VERSION.SDK_INT < 24 || TextUtils.isEmpty(str)) ? Uri.fromFile(file) : FileProvider.getUriForFile(context, str, file);
                } catch (Throwable th) {
                    vl.j(th);
                }
            }
            return uriFromFile;
        }
        uriFromFile = tjVar.j(str, file.getAbsolutePath());
        if (uriFromFile == null) {
        }
        return uriFromFile;
    }

    public static String o(long j) {
        return r(j, true);
    }

    private static String p(long j, long j2, String str) {
        double d = j;
        if (j2 > 1) {
            d /= j2;
        }
        if ("MB".equals(str)) {
            return new DecimalFormat("#").format(d) + str;
        }
        return new DecimalFormat("#.##").format(d) + str;
    }

    private static String q(long j, long j2, String str, boolean z) {
        double d = j;
        if (j2 > 1) {
            d /= j2;
        }
        if (z || "GB".equals(str) || "TB".equals(str)) {
            return new DecimalFormat("#.##").format(d) + " " + str;
        }
        return new DecimalFormat("#").format(d) + " " + str;
    }

    public static String r(long j, boolean z) {
        long[] jArr = {1099511627776L, 1073741824, 1048576, 1024, 1};
        String[] strArr = {"TB", "GB", "MB", "KB", "B"};
        if (j < 1) {
            return "0 " + strArr[4];
        }
        for (int i = 0; i < 5; i++) {
            long j2 = jArr[i];
            if (j >= j2) {
                return q(j, j2, strArr[i], z);
            }
        }
        return null;
    }

    public static String s(String str, j jVar) {
        JSONObject jSONObjectR;
        String str2;
        if (jVar == null || (jSONObjectR = jVar.r("download_dir")) == null) {
            return "";
        }
        String strOptString = jSONObjectR.optString("dir_name");
        if (!TextUtils.isEmpty(strOptString) && strOptString.startsWith(HXBridgeUtil.SPLIT_MARK)) {
            strOptString = strOptString.substring(1);
        }
        if (TextUtils.isEmpty(strOptString)) {
            return strOptString;
        }
        if (strOptString.contains("%s")) {
            try {
                str2 = String.format(strOptString, str);
            } catch (Throwable unused) {
            }
        } else {
            str2 = strOptString + str;
        }
        strOptString = str2;
        return strOptString.length() > 255 ? strOptString.substring(strOptString.length() - 255) : strOptString;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String t(String str, String str2, String str3, boolean z) {
        String lastPathSegment = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        Uri uri = Uri.parse(str);
        if (!z) {
            if (!TextUtils.isEmpty(uri.getLastPathSegment()) && !uri.getLastPathSegment().contains("..")) {
                lastPathSegment = uri.getLastPathSegment();
            }
            if (!TextUtils.isEmpty(lastPathSegment)) {
                str2 = lastPathSegment;
            } else if (TextUtils.isEmpty(str2)) {
            }
        } else if (TextUtils.isEmpty(str2)) {
            str2 = (TextUtils.isEmpty(uri.getLastPathSegment()) || uri.getLastPathSegment().contains("..")) ? "default.apk" : uri.getLastPathSegment();
        }
        if (!d(str3) || str2.endsWith(".apk")) {
            return str2;
        }
        return str2 + ".apk";
    }

    public static void u(Activity activity) {
        if (activity != null) {
            try {
                if (activity.isFinishing()) {
                    return;
                }
                activity.finish();
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    public static void w(cw cwVar, boolean z, boolean z2) {
        com.ss.android.socialbase.appdownloader.a.L().h(new sc5(com.ss.android.socialbase.downloader.downloader.cw.nd(), cwVar.oq()).J(cwVar.g()).P0(cwVar.tl()).n(cwVar.qv()).M(cwVar.yl()).R0(cwVar.qe()).o(cwVar.x() || z2).B0(cwVar.h()).W(cwVar.xw()).K(cwVar.uf()).C0(true).O0(cwVar.c()).m(cwVar.gx()).Q0(cwVar.ja()).n0(cwVar.by()).A0(cwVar.fs()).X(z).p0(cwVar.d()).b(cwVar.la()).w0(cwVar.rn()).D(cwVar.wq()).v(cwVar.az()).f0(cwVar.ln()).G0(cwVar.xp()).I(cwVar.w()).K0(cwVar.ri()).O(cwVar.y()).c(cwVar.wi()).u(cwVar.tk()).L(H(cwVar.hl())).k0(cwVar.et()).V(cwVar.mp()).f(cwVar.px()));
    }

    public static boolean x(Context context) {
        TypedArray typedArrayObtainStyledAttributes;
        int color;
        if (context == null) {
            return false;
        }
        try {
            color = context.getResources().getColor(li5.w());
            typedArrayObtainStyledAttributes = context.obtainStyledAttributes(li5.r(), new int[]{li5.d(), li5.o()});
        } catch (Throwable unused) {
            typedArrayObtainStyledAttributes = null;
        }
        try {
            if (color == typedArrayObtainStyledAttributes.getColor(0, 0)) {
                try {
                    typedArrayObtainStyledAttributes.recycle();
                } catch (Throwable unused2) {
                }
                return true;
            }
        } catch (Throwable unused3) {
            if (typedArrayObtainStyledAttributes != null) {
            }
            return false;
        }
        try {
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable unused4) {
        }
        return false;
    }

    public static boolean y(Context context, int i, File file) {
        if (j.j(i).j("back_miui_silent_install", 1) == 1) {
            return false;
        }
        if ((oi5.j() || oi5.u()) && oq.j(context, "com.miui.securitycore", "com.miui.enterprise.service.EntInstallService")) {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName("com.miui.securitycore", "com.miui.enterprise.service.EntInstallService"));
            Bundle bundle = new Bundle();
            bundle.putInt("userId", 0);
            bundle.putInt(AgooConstants.MESSAGE_FLAG, 256);
            bundle.putString("apkPath", file.getPath());
            bundle.putString("installerPkg", "com.miui.securitycore");
            intent.putExtras(bundle);
            try {
                context.startService(intent);
                return true;
            } catch (Exception e) {
                vl.j(e);
            }
        }
        return false;
    }

    public static boolean z(Context context, cw cwVar) {
        return D(context, cwVar, true);
    }
}
