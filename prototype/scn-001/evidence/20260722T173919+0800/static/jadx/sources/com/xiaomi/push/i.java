package com.xiaomi.push;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.baidu.mapapi.http.HttpClient;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f19618a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f19619b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f19620c = "";
    private static String d;
    private static String e;
    private static final String f = String.valueOf((char) 2);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final String[] f760a = {HttpClient.ENDFLAG, "a-", "u-", "v-", "o-", "g-"};
    private static String g = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile boolean f759a = false;

    private static double a(double d2) {
        int i = 1;
        while (true) {
            double d3 = i;
            if (d3 >= d2) {
                return d3;
            }
            i <<= 1;
        }
    }

    private static float a(int i) {
        float f2 = ((((((i + 102400) / 524288) + 1) * 512) * 1024) / 1024.0f) / 1024.0f;
        double d2 = f2;
        return d2 > 0.5d ? (float) Math.ceil(d2) : f2;
    }

    @TargetApi(17)
    public static int a() {
        Object objA = bh.a("android.os.UserHandle", "myUserId", new Object[0]);
        if (objA == null) {
            return -1;
        }
        return ((Integer) Integer.class.cast(objA)).intValue();
    }

    private static int a(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        int length = str.length();
        int iCharAt = 0;
        for (int i = 0; i < length; i++) {
            iCharAt = (iCharAt * 31) + str.charAt(i);
        }
        return iCharAt;
    }

    private static long a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return statFs.getBlockSizeLong() * statFs.getBlockCountLong();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static String m573a() {
        return a(b()) + "GB";
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m574a(int i) {
        if (i > 0) {
            String[] strArr = f760a;
            if (i < strArr.length) {
                return strArr[i];
            }
        }
        return f760a[0];
    }

    public static String a(Context context) {
        try {
            return j.a(context).a();
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m148a("failure to get gaid:" + e2.getMessage());
            return null;
        }
    }

    public static String a(Context context, boolean z) throws Throwable {
        if (d == null) {
            String strE = e(context);
            String strF = !l.d() ? z ? f(context) : o(context) : "";
            String strD = d(context);
            int i = 1;
            if (!(Build.VERSION.SDK_INT < 26) && b(strF) && b(strD)) {
                String strMo227a = ax.a(context).mo227a();
                if (TextUtils.isEmpty(strMo227a)) {
                    String strN = n(context);
                    if (TextUtils.isEmpty(strN)) {
                        String strMo229b = ax.a(context).mo229b();
                        if (TextUtils.isEmpty(strMo229b)) {
                            i = 5;
                        } else {
                            i = 4;
                            strE = strMo229b;
                        }
                    } else {
                        strE = strN;
                        i = 3;
                    }
                } else {
                    strE = strMo227a + strE;
                    i = 2;
                }
            } else {
                strE = strF + strE + strD;
            }
            com.xiaomi.channel.commonutils.logger.b.b("devid rule select:" + i);
            if (i == 3) {
                d = strE;
            } else {
                d = m574a(i) + bm.b(strE);
            }
            b(context, d);
        }
        return d;
    }

    public static void a(Context context, String str) {
        com.xiaomi.channel.commonutils.logger.b.c("update vdevid = " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        g = str;
        u uVarA = null;
        try {
            try {
                if (m580c(context)) {
                    File file = new File(Environment.getExternalStorageDirectory(), "/.vdevdir/");
                    if (file.exists() && file.isFile()) {
                        file.delete();
                    }
                    File file2 = new File(file, ".vdevid");
                    uVarA = u.a(context, file2);
                    y.m780a(file2);
                    y.a(file2, g);
                }
                y.a(new File(context.getFilesDir(), ".vdevid"), g);
                if (uVarA == null) {
                    return;
                }
            } catch (IOException unused) {
                com.xiaomi.channel.commonutils.logger.b.m148a("update vdevid failure.");
                if (uVarA == null) {
                    return;
                }
            }
            uVarA.a();
        } catch (Throwable th) {
            if (uVarA != null) {
                uVarA.a();
            }
            throw th;
        }
    }

    public static void a(Context context, Map<String, String> map) {
        if (map == null || context == null) {
            return;
        }
        String strN = n(context);
        if (TextUtils.isEmpty(strN)) {
            return;
        }
        map.put("local_virt_devid", strN);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m575a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        return intExtra == 2 || intExtra == 5;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m576a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        int i = 0;
        while (true) {
            String[] strArr = f760a;
            if (i >= strArr.length) {
                return false;
            }
            if (str.startsWith(strArr[i])) {
                return true;
            }
            i++;
        }
    }

    public static int b() throws Throwable {
        BufferedReader bufferedReader;
        Throwable th;
        String[] strArrSplit;
        int i = 0;
        if (new File("/proc/meminfo").exists()) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                } catch (IOException unused) {
                }
                try {
                    String line = bufferedReader.readLine();
                    if (!TextUtils.isEmpty(line) && (strArrSplit = line.split("\\s+")) != null && strArrSplit.length >= 2 && TextUtils.isDigitsOnly(strArrSplit[1])) {
                        i = Integer.parseInt(strArrSplit[1]);
                    }
                    bufferedReader.close();
                } catch (Exception unused2) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                    return i;
                } catch (Throwable th2) {
                    th = th2;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused3) {
                        }
                    }
                    throw th;
                }
            } catch (Exception unused4) {
            } catch (Throwable th3) {
                bufferedReader = null;
                th = th3;
            }
        }
        return i;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static String m577b() {
        return a(((a(Environment.getDataDirectory()) / 1024.0d) / 1024.0d) / 1024.0d) + "GB";
    }

    public static String b(Context context) throws Throwable {
        u uVarA = null;
        if (!m580c(context)) {
            return null;
        }
        if (!TextUtils.isEmpty(g)) {
            return g;
        }
        String strA = y.a(new File(context.getFilesDir(), ".vdevid"));
        g = strA;
        if (!TextUtils.isEmpty(strA)) {
            return g;
        }
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevid");
                uVarA = u.a(context, file);
                g = "";
                String strA2 = y.a(file);
                if (strA2 != null) {
                    g = strA2;
                }
                String str = g;
                if (uVarA != null) {
                    uVarA.a();
                }
                return str;
            } catch (IOException unused) {
                com.xiaomi.channel.commonutils.logger.b.m148a("getVDevID failure.");
                if (uVarA != null) {
                    uVarA.a();
                }
                return g;
            }
        } catch (Throwable th) {
            if (uVarA != null) {
                uVarA.a();
            }
            throw th;
        }
    }

    private static void b(Context context, String str) {
        com.xiaomi.channel.commonutils.logger.b.c("write lvdd = " + str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        u uVarA = null;
        try {
            try {
                if (m580c(context)) {
                    File file = new File(Environment.getExternalStorageDirectory(), "/.vdevdir/");
                    if (file.exists() && file.isFile()) {
                        file.delete();
                    }
                    File file2 = new File(file, ".vdevidlocal");
                    if (file2.exists() && file2.isFile()) {
                        com.xiaomi.channel.commonutils.logger.b.b("vdr exists, not rewrite.");
                        return;
                    }
                    uVarA = u.a(context, file2);
                    y.m780a(file2);
                    y.a(file2, d + f + a(d));
                    com.xiaomi.channel.commonutils.logger.b.b("lvdd write succ.");
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m148a("not support write lvdd.");
                }
                if (uVarA == null) {
                    return;
                }
            } catch (IOException unused) {
                com.xiaomi.channel.commonutils.logger.b.m148a("write lvdd failure.");
                if (0 == 0) {
                    return;
                }
            }
            uVarA.a();
        } catch (Throwable th) {
            if (0 != 0) {
                uVarA.a();
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m578b(Context context) {
        PowerManager powerManager = (PowerManager) context.getSystemService("power");
        return powerManager == null || powerManager.isScreenOn();
    }

    private static boolean b(String str) {
        if (str == null) {
            return true;
        }
        String strTrim = str.trim();
        return strTrim.length() == 0 || strTrim.equalsIgnoreCase("null") || strTrim.equalsIgnoreCase("unknown");
    }

    private static int c() {
        return Build.VERSION.SDK_INT < 29 ? 10 : 0;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public static String m579c() {
        return b() + "KB";
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String c(android.content.Context r6) throws java.lang.Throwable {
        /*
            boolean r0 = m580c(r6)
            r1 = 0
            if (r0 == 0) goto Lb4
            boolean r0 = com.xiaomi.push.i.f759a
            if (r0 == 0) goto Ld
            goto Lb4
        Ld:
            r0 = 1
            com.xiaomi.push.i.f759a = r0
            java.io.File r0 = new java.io.File
            java.io.File r2 = r6.getFilesDir()
            java.lang.String r3 = ".vdevid"
            r0.<init>(r2, r3)
            java.lang.String r0 = com.xiaomi.push.y.a(r0)
            java.io.File r2 = new java.io.File     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.io.File r4 = android.os.Environment.getExternalStorageDirectory()     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.lang.String r5 = "/.vdevdir/"
            r2.<init>(r4, r5)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            r4.<init>(r2, r3)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            com.xiaomi.push.u r2 = com.xiaomi.push.u.a(r6, r4)     // Catch: java.lang.Throwable -> L3d java.io.IOException -> L3f
            java.lang.String r3 = com.xiaomi.push.y.a(r4)     // Catch: java.io.IOException -> L40 java.lang.Throwable -> Lac
            if (r2 == 0) goto L4b
            r2.a()
            goto L4b
        L3d:
            r6 = move-exception
            goto Lae
        L3f:
            r2 = r1
        L40:
            java.lang.String r3 = "check id failure."
            com.xiaomi.channel.commonutils.logger.b.m148a(r3)     // Catch: java.lang.Throwable -> Lac
            if (r2 == 0) goto L4a
            r2.a()
        L4a:
            r3 = r1
        L4b:
            boolean r2 = android.text.TextUtils.isEmpty(r0)
            if (r2 != 0) goto La4
            com.xiaomi.push.i.g = r0
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L6e
            int r2 = r3.length()
            r4 = 128(0x80, float:1.8E-43)
            if (r2 <= r4) goto L62
            goto L6e
        L62:
            boolean r6 = android.text.TextUtils.equals(r0, r3)
            if (r6 != 0) goto L85
            java.lang.String r6 = "vid changed, need sync"
            com.xiaomi.channel.commonutils.logger.b.m148a(r6)
            return r3
        L6e:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r4 = "recover vid :"
            r2.append(r4)
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.xiaomi.channel.commonutils.logger.b.m148a(r2)
            a(r6, r0)
        L85:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r0 = "vdevid = "
            r6.append(r0)
            java.lang.String r0 = com.xiaomi.push.i.g
            r6.append(r0)
            java.lang.String r0 = " "
            r6.append(r0)
            r6.append(r3)
            java.lang.String r6 = r6.toString()
            com.xiaomi.channel.commonutils.logger.b.c(r6)
            return r1
        La4:
            java.lang.String r6 = "empty local vid"
            com.xiaomi.channel.commonutils.logger.b.m148a(r6)
            java.lang.String r6 = "F*"
            return r6
        Lac:
            r6 = move-exception
            r1 = r2
        Lae:
            if (r1 == 0) goto Lb3
            r1.a()
        Lb3:
            throw r6
        Lb4:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.i.c(android.content.Context):java.lang.String");
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private static boolean m580c(Context context) {
        int i = Build.VERSION.SDK_INT;
        if ((i >= 29 && context.getApplicationInfo().targetSdkVersion >= 29) || !m.a(context, "android.permission.WRITE_EXTERNAL_STORAGE") || l.m674a()) {
            return false;
        }
        boolean z = i >= 26;
        return !z ? t.m778a(context) : z;
    }

    private static boolean c(String str) {
        return !TextUtils.isEmpty(str) && str.length() <= 15 && str.length() >= 14 && bm.m262b(str) && !bm.c(str);
    }

    public static String d() {
        return (a(Environment.getDataDirectory()) / 1024) + "KB";
    }

    public static String d(Context context) {
        if (!m581d(context)) {
            return null;
        }
        int i = Build.VERSION.SDK_INT;
        if (i < 26) {
            return Build.SERIAL;
        }
        if (i >= 26) {
            return (String) bh.a("android.os.Build", "getSerial", (Object[]) null);
        }
        return null;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    private static boolean m581d(Context context) {
        String packageName = context.getPackageName();
        return context.getPackageManager().checkPermission("android.permission.READ_PHONE_STATE", packageName) == 0 || context.getPackageManager().checkPermission("android.permission.READ_PRIVILEGED_PHONE_STATE", packageName) == 0;
    }

    public static String e(Context context) {
        String str = f19619b;
        if (str != null) {
            return str;
        }
        try {
            f19619b = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m148a("failure to get androidId: " + th);
        }
        return f19619b;
    }

    public static String f(Context context) {
        int iC = c();
        String strG = g(context);
        while (strG == null) {
            int i = iC - 1;
            if (iC <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strG = g(context);
            iC = i;
        }
        return strG;
    }

    public static String g(Context context) {
        String deviceId;
        Object objA;
        Object objA2;
        Object objA3;
        if (l.d()) {
            return "";
        }
        String str = f19618a;
        if (str != null) {
            return str;
        }
        try {
            if (m581d(context)) {
                deviceId = (!l.m674a() || (objA2 = bh.a("miui.telephony.TelephonyManager", "getDefault", new Object[0])) == null || (objA3 = bh.a(objA2, "getMiuiDeviceId", new Object[0])) == null || !(objA3 instanceof String)) ? null : (String) String.class.cast(objA3);
                if (deviceId == null) {
                    TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                    if (Build.VERSION.SDK_INT < 26) {
                        deviceId = telephonyManager.getDeviceId();
                    } else {
                        if (1 == telephonyManager.getPhoneType()) {
                            objA = bh.a((Object) telephonyManager, "getImei", (Object[]) null);
                        } else if (2 == telephonyManager.getPhoneType()) {
                            objA = bh.a((Object) telephonyManager, "getMeid", (Object[]) null);
                        }
                        deviceId = (String) objA;
                    }
                }
            } else {
                deviceId = null;
            }
            if (!c(deviceId)) {
                return "";
            }
            f19618a = deviceId;
            return deviceId;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.m148a("failure to get id:" + th);
            return null;
        }
    }

    public static String h(Context context) {
        int iC = c();
        String strJ = j(context);
        while (strJ == null) {
            int i = iC - 1;
            if (iC <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strJ = j(context);
            iC = i;
        }
        return strJ;
    }

    public static String i(Context context) {
        Object objA;
        if (l.d() || Build.VERSION.SDK_INT < 22) {
            return "";
        }
        if (!TextUtils.isEmpty(f19620c)) {
            return f19620c;
        }
        g(context);
        if (TextUtils.isEmpty(f19618a)) {
            return "";
        }
        try {
            if (m581d(context)) {
                TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                Integer num = (Integer) bh.a((Object) telephonyManager, "getPhoneCount", new Object[0]);
                if (num != null && num.intValue() > 1) {
                    String str = null;
                    for (int i = 0; i < num.intValue(); i++) {
                        if (Build.VERSION.SDK_INT < 26) {
                            objA = bh.a((Object) telephonyManager, "getDeviceId", Integer.valueOf(i));
                        } else if (1 == telephonyManager.getPhoneType()) {
                            objA = bh.a((Object) telephonyManager, "getImei", Integer.valueOf(i));
                        } else {
                            if (2 == telephonyManager.getPhoneType()) {
                                objA = bh.a((Object) telephonyManager, "getMeid", Integer.valueOf(i));
                            }
                            if (TextUtils.isEmpty(str) && !TextUtils.equals(f19618a, str) && c(str)) {
                                f19620c += str + Constants.ACCEPT_TIME_SEPARATOR_SP;
                            }
                        }
                        str = (String) objA;
                        if (TextUtils.isEmpty(str)) {
                        }
                    }
                    int length = f19620c.length();
                    if (length > 0) {
                        f19620c = f19620c.substring(0, length - 1);
                    }
                    return f19620c;
                }
            }
            return "";
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m148a("failure to get ids: " + e2);
            return "";
        }
    }

    public static String j(Context context) {
        i(context);
        String str = "";
        if (TextUtils.isEmpty(f19620c)) {
            return "";
        }
        for (String str2 : f19620c.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
            if (c(str2)) {
                str = str + bm.a(str2) + Constants.ACCEPT_TIME_SEPARATOR_SP;
            }
        }
        int length = str.length();
        return length > 0 ? str.substring(0, length - 1) : str;
    }

    public static synchronized String k(Context context) {
        String str = e;
        if (str != null) {
            return str;
        }
        String strB = bm.b(e(context) + d(context));
        e = strB;
        return strB;
    }

    public static synchronized String l(Context context) {
        return bm.b(e(context) + ((String) null));
    }

    public static String m(Context context) {
        return ((TelephonyManager) context.getSystemService("phone")).getSimOperatorName();
    }

    private static String n(Context context) throws Throwable {
        String str;
        u uVar = null;
        str = null;
        str = null;
        str = null;
        str = null;
        String str2 = null;
        uVar = null;
        u uVar2 = null;
        if (!m580c(context)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("not support read lvdd.");
            return null;
        }
        try {
            try {
                File file = new File(new File(Environment.getExternalStorageDirectory(), "/.vdevdir/"), ".vdevidlocal");
                if (file.exists() && file.isFile()) {
                    u uVarA = u.a(context, file);
                    try {
                        try {
                            String strA = y.a(file);
                            if (!TextUtils.isEmpty(strA)) {
                                String[] strArrSplit = strA.split(f);
                                if (strArrSplit.length == 2) {
                                    String str3 = strArrSplit[0];
                                    try {
                                        if (a(str3) == Integer.parseInt(strArrSplit[1])) {
                                            str2 = str3;
                                        }
                                    } catch (Exception unused) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                y.m780a(file);
                                com.xiaomi.channel.commonutils.logger.b.b("lvdd content invalid, remove it.");
                            }
                            String str4 = str2;
                            uVar = uVarA;
                            str = str4;
                        } catch (IOException unused2) {
                            String str5 = str2;
                            uVar = uVarA;
                            str = str5;
                            com.xiaomi.channel.commonutils.logger.b.m148a("get lvdd failure.");
                            if (uVar != null) {
                            }
                            return str;
                        }
                    } catch (Throwable th) {
                        th = th;
                        uVar2 = uVarA;
                        if (uVar2 != null) {
                            uVar2.a();
                        }
                        throw th;
                    }
                } else {
                    com.xiaomi.channel.commonutils.logger.b.b("lvdf not exists");
                    str = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException unused3) {
            str = null;
        }
        if (uVar != null) {
            uVar.a();
        }
        return str;
    }

    private static String o(Context context) {
        int iC = c();
        String strG = g(context);
        while (TextUtils.isEmpty(strG)) {
            int i = iC - 1;
            if (iC <= 0) {
                break;
            }
            try {
                Thread.sleep(500L);
            } catch (InterruptedException unused) {
            }
            strG = g(context);
            iC = i;
        }
        return strG;
    }
}
