package com.baidu.liantian.g;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.XmlResourceParser;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Message;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import anetwork.channel.util.RequestConstant;
import com.baidu.android.common.util.DeviceId;
import com.baidu.liantian.LiantianProvider;
import com.baidu.liantian.LiantianReceiver;
import com.baidu.liantian.LiantianService;
import com.baidu.liantian.ac.F;
import com.baidu.liantian.core.ApkInfo;
import com.baidu.liantian.rp.Report;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.qq.e.comm.managers.setting.GlobalSetting;
import com.umeng.analytics.pro.bt;
import com.umeng.commonsdk.framework.UMModuleRegister;
import com.umeng.umcrash.custommapping.UAPMCustomMapping;
import com.xiaomi.mipush.sdk.Constants;
import io.flutter.plugins.connectivity.ConnectivityBroadcastReceiver;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.security.PublicKey;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Properties;
import java.util.TimeZone;
import org.android.agoo.common.AgooConstants;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f3946a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f3947b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f3948c = null;
    public static int d = 0;
    public static String e = "1000001";
    public static String f = "0a2ff98dd00fdca15fcdbc895fc09e6b";
    public static LiantianReceiver g = null;
    public static HashMap<Integer, ApkInfo> h = null;
    public static JSONObject i = null;
    public static long j = 0;
    private static String k = "";
    private static String l = "";
    private static int m = -1;
    private static int n = -1;
    private static int o = -1;

    public static void a() {
        com.baidu.liantian.b.d();
    }

    public static String b(Context context) {
        try {
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
        }
        if (TextUtils.isEmpty(k) && n != 1) {
            try {
                ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider(context.getPackageName() + ".liantian.ac.provider", 0);
                if (providerInfoResolveContentProvider != null && !providerInfoResolveContentProvider.multiprocess) {
                    k = providerInfoResolveContentProvider.processName;
                }
            } catch (Throwable unused2) {
                com.baidu.liantian.b.d();
            }
            n = 1;
            return k;
        }
        return k;
    }

    public static boolean c(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return a(new File(str));
    }

    public static void d(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            File file = new File(str);
            if (file.exists()) {
                File[] fileArrListFiles = file.listFiles();
                if (fileArrListFiles != null && fileArrListFiles.length > 0) {
                    for (File file2 : fileArrListFiles) {
                        if (file2.isDirectory()) {
                            d(file2.getAbsolutePath());
                        } else {
                            file2.delete();
                            file2.getAbsolutePath();
                            com.baidu.liantian.b.a();
                        }
                    }
                }
                file.delete();
                file.getAbsolutePath();
                com.baidu.liantian.b.a();
            }
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
        }
    }

    public static boolean e(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && 1 == activeNetworkInfo.getType();
    }

    public static boolean f(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return false;
            }
            return activeNetworkInfo.isConnected();
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return false;
        }
    }

    private static String g(String str) {
        try {
            int length = str.length();
            int i2 = 0;
            while (i2 < length && (str.charAt(i2) <= ' ' || str.charAt(i2) == 160)) {
                i2++;
            }
            return i2 > 0 ? str.substring(i2) : str;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return "";
        }
    }

    private static Map<String, Integer> h(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> itKeys = jSONObject.keys();
            HashMap map = new HashMap();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, (Integer) jSONObject.get(next));
            }
            return map;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return null;
        }
    }

    public static boolean i(Context context) {
        try {
            if (o < 0 && context != null) {
                try {
                    Field field = Class.forName(context.getPackageName() + ".BuildConfig").getField("DEBUG");
                    field.setAccessible(true);
                    o = field.getBoolean(null) ? 1 : 0;
                } catch (Throwable unused) {
                    if (context.getApplicationInfo() != null) {
                        if ((context.getApplicationInfo().flags & 2) != 0) {
                            o = 1;
                        } else {
                            o = 0;
                        }
                    }
                }
            }
        } catch (Throwable unused2) {
            com.baidu.liantian.b.d();
        }
        return o == 1;
    }

    public static void j(Context context) throws UnsupportedOperationException {
        if (!i(context) || "com.baidu.input".equals(context.getPackageName())) {
            return;
        }
        StringBuilder sb = new StringBuilder("SDK Self Check: ");
        int length = sb.length();
        try {
            System.loadLibrary("liantian");
        } catch (Throwable unused) {
            sb.append("LoadLibrary Error,");
        }
        try {
            F.class.getDeclaredMethod("getInstance", new Class[0]);
        } catch (Exception unused2) {
            sb.append("Proguard Error,");
        }
        try {
            boolean z = context.getPackageManager().resolveContentProvider(context.getPackageName() + ".liantian.ac.provider", 0).multiprocess;
        } catch (Throwable unused3) {
            sb.append("Provider Error,");
        }
        if (!a(context, false)) {
            sb.append("Service or Receiver Error.");
        }
        if (sb.length() > length) {
            throw new UnsupportedOperationException(sb.toString());
        }
    }

    public static int k(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null && activeNetworkInfo.getState() == NetworkInfo.State.CONNECTED) {
                if (activeNetworkInfo.getType() == 1) {
                    return 4;
                }
                if (activeNetworkInfo.getType() != 0) {
                    return -2;
                }
                switch (activeNetworkInfo.getSubtype()) {
                    case 1:
                    case 2:
                        return 1;
                    case 3:
                        return 2;
                    case 4:
                        return 1;
                    case 5:
                    case 6:
                        return 2;
                    case 7:
                        return 1;
                    case 8:
                    case 9:
                    case 10:
                        return 2;
                    case 11:
                        return 1;
                    case 12:
                        return 2;
                    case 13:
                        return 3;
                    case 14:
                    case 15:
                        return 2;
                    default:
                        return 5;
                }
            }
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
        }
        return -1;
    }

    public static JSONObject l(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            String str = Build.BOARD;
            if (str == null) {
                str = "";
            }
            jSONObject.put("0", str);
            String str2 = Build.DEVICE;
            if (str2 == null) {
                str2 = "";
            }
            jSONObject.put("1", str2);
            String strB = h.b();
            if (strB == null) {
                strB = "";
            }
            jSONObject.put("2", strB);
            String str3 = Build.HOST;
            if (str3 == null) {
                str3 = "";
            }
            jSONObject.put("3", str3);
            String strA = h.a();
            if (strA == null) {
                strA = "";
            }
            jSONObject.put("4", strA);
            String str4 = Build.PRODUCT;
            if (str4 == null) {
                str4 = "";
            }
            jSONObject.put("5", str4);
            String str5 = Build.VERSION.CODENAME;
            if (str5 == null) {
                str5 = "";
            }
            jSONObject.put(GlobalSetting.NATIVE_UNIFIED_AD, str5);
            String str6 = Build.VERSION.INCREMENTAL;
            if (str6 == null) {
                str6 = "";
            }
            jSONObject.put(GlobalSetting.UNIFIED_BANNER_AD, str6);
            jSONObject.put("8", h.b(context));
            String strC = h.c();
            if (strC == null) {
                strC = "";
            }
            jSONObject.put("9", strC);
            String strD = h.d();
            if (strD == null) {
                strD = "";
            }
            jSONObject.put(AgooConstants.ACK_REMOVE_PACKAGE, strD);
            jSONObject.put(AgooConstants.ACK_BODY_NULL, h.h(context));
            String strE = h.e();
            if (strE == null) {
                strE = "";
            }
            jSONObject.put(AgooConstants.ACK_PACK_NULL, strE);
            jSONObject.put(AgooConstants.ACK_FLAG_NULL, h.c(context));
            jSONObject.put(AgooConstants.ACK_PACK_NOBIND, "");
            jSONObject.put("17", h.i(context));
            jSONObject.put("18", h.j(context));
            jSONObject.put("20", Build.VERSION.SDK_INT);
            TimeZone timeZone = TimeZone.getDefault();
            if (timeZone != null) {
                jSONObject.put(AgooConstants.REPORT_MESSAGE_NULL, timeZone.getID());
            } else {
                jSONObject.put(AgooConstants.REPORT_MESSAGE_NULL, "-1");
            }
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
        }
        return jSONObject;
    }

    public static int m(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            activeNetworkInfo = null;
        }
        if (activeNetworkInfo == null) {
            return 0;
        }
        if (1 == activeNetworkInfo.getType()) {
            return 2;
        }
        activeNetworkInfo.getType();
        return 1;
    }

    public static void n(Context context) {
        try {
            LiantianReceiver liantianReceiver = new LiantianReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.baidu.action.Liantian.VIEW");
            intentFilter.addCategory("com.baidu.category.liantian");
            intentFilter.addCategory("android.intent.category.DEFAULT");
            context.registerReceiver(liantianReceiver, intentFilter, context.getPackageName() + ".permission.liantian.RECEIVE", null);
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
        }
    }

    public static JSONObject o(Context context) {
        PackageInfo packageInfo;
        int i2;
        String[] strArr;
        String[] strArrSplit;
        try {
            String str = b() + "p/5/aio";
            com.baidu.liantian.b.a();
            JSONObject jSONObject = new JSONObject();
            JSONArray jSONArrayR = r(context);
            if (jSONArrayR != null) {
                jSONObject.put("0", jSONArrayR);
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", Build.MODEL);
            jSONObject2.put("1", h.b(context));
            jSONObject2.put("3", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject2.put("4", "3.4.0.0");
            String packageName = context.getPackageName();
            PackageManager packageManager = context.getPackageManager();
            try {
                packageInfo = packageManager.getPackageInfo(packageName, 64);
            } catch (Throwable unused) {
                com.baidu.liantian.b.d();
                packageInfo = null;
            }
            if (packageInfo == null) {
                d = 6;
                return null;
            }
            jSONObject2.put("5", g(packageInfo.applicationInfo.loadLabel(packageManager).toString()));
            jSONObject2.put(GlobalSetting.NATIVE_UNIFIED_AD, packageName);
            PublicKey publicKeyA = a(packageInfo, packageInfo.applicationInfo.sourceDir);
            if (publicKeyA != null) {
                byte[] encoded = publicKeyA.getEncoded();
                if (encoded != null) {
                    a(context, encoded);
                    jSONObject2.put(GlobalSetting.UNIFIED_BANNER_AD, q.a(Base64.encodeToString(encoded, 0).replace("\n", "").replace("\r", "")));
                } else {
                    jSONObject2.put(GlobalSetting.UNIFIED_BANNER_AD, "");
                }
            }
            jSONObject2.put("8", packageInfo.versionName);
            jSONObject2.put("9", String.valueOf(new com.baidu.liantian.e(context).f3934a.getInt("opi", 0)));
            jSONObject.put("1", jSONObject2);
            String string = jSONObject.toString();
            com.baidu.liantian.b.a();
            String strA = i.a(context, str, string, true, true);
            com.baidu.liantian.b.a();
            if (TextUtils.isEmpty(strA)) {
                return null;
            }
            JSONObject jSONObject3 = new JSONObject(strA);
            try {
                com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
                if (TextUtils.isEmpty(f3947b) || TextUtils.isEmpty(f3948c)) {
                    String strB = new com.baidu.liantian.e(context).b();
                    if (TextUtils.isEmpty(strB)) {
                        strArr = new String[0];
                    } else {
                        strArrSplit = strB.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        if (strArrSplit != null && strArrSplit.length == 2) {
                            f3947b = strArrSplit[0];
                            f3948c = strArrSplit[1];
                        }
                        strArr = new String[0];
                    }
                    strArrSplit = strArr;
                } else {
                    strArrSplit = new String[]{f3947b, f3948c};
                }
                if (eVar.f3934a.getInt("appinv_ky", 1) == 1 && (strArrSplit.length != 2 || TextUtils.isEmpty(strArrSplit[0]) || TextUtils.isEmpty(strArrSplit[1]))) {
                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("2");
                    Objects.toString(jSONObjectOptJSONObject);
                    com.baidu.liantian.b.a();
                    if (jSONObjectOptJSONObject != null) {
                        String strOptString = jSONObjectOptJSONObject.optString("0");
                        String strOptString2 = jSONObjectOptJSONObject.optString("1");
                        if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2)) {
                            com.baidu.liantian.core.c cVarA = com.baidu.liantian.core.c.a(context);
                            try {
                                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && (!e.equals(strOptString) || !f.equals(strOptString2))) {
                                    f3947b = strOptString;
                                    f3948c = strOptString2;
                                    com.baidu.liantian.e eVar2 = cVarA.f3894a;
                                    eVar2.f3936c.putString("svi_n", strOptString + Constants.ACCEPT_TIME_SEPARATOR_SERVER + strOptString2);
                                    eVar2.f3936c.commit();
                                }
                            } catch (Throwable unused2) {
                                com.baidu.liantian.b.d();
                            }
                        }
                    }
                }
            } catch (Throwable unused3) {
                com.baidu.liantian.b.d();
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("3");
                Objects.toString(jSONObjectOptJSONObject2);
                com.baidu.liantian.b.a();
                JSONObject jSONObject4 = jSONObjectOptJSONObject2.getJSONObject(bt.aD);
                com.baidu.liantian.e eVar3 = new com.baidu.liantian.e(context);
                int iOptInt = jSONObject4.optInt("n");
                if (iOptInt > 0) {
                    eVar3.f.putInt("re_net_ty", iOptInt);
                    eVar3.f.commit();
                }
                int iOptInt2 = jSONObject4.optInt(bt.aA);
                if (iOptInt2 > 0) {
                    eVar3.f.putInt("re_net_hr", iOptInt2);
                    eVar3.f.commit();
                }
                int iOptInt3 = jSONObject4.optInt("i2");
                if (iOptInt3 > 0) {
                    eVar3.f.putInt("re_net_hr_bc", iOptInt3);
                    eVar3.f.commit();
                }
                int iOptInt4 = jSONObject4.optInt("w");
                if (iOptInt4 > 0) {
                    eVar3.f.putInt("re_net_wt", iOptInt4);
                    eVar3.f.commit();
                }
                if (jSONObject4.optInt(UAPMCustomMapping.STRING_PARAM_1) > 0) {
                    eVar3.f.putInt("re_net_one_lt", jSONObject4.optInt(UAPMCustomMapping.STRING_PARAM_1));
                    eVar3.f.commit();
                }
                int iOptInt5 = jSONObject4.optInt(UAPMCustomMapping.STRING_PARAM_2);
                if (iOptInt5 > 0) {
                    eVar3.f.putInt("re_net_dy_lt", iOptInt5);
                    eVar3.f.commit();
                }
                int iOptInt6 = jSONObject4.optInt("t");
                if (iOptInt6 > 0) {
                    eVar3.f.putInt("re_net_over", iOptInt6);
                    eVar3.f.commit();
                }
                int iOptInt7 = jSONObject4.optInt("l1");
                if (iOptInt7 > 0) {
                    eVar3.f.putInt("up_nu_co", iOptInt7);
                    eVar3.f.commit();
                }
                int iOptInt8 = jSONObject4.optInt("l2");
                if (iOptInt8 > 0) {
                    eVar3.f.putInt("up_nu_li", iOptInt8);
                    eVar3.f.commit();
                }
            } catch (Throwable unused4) {
                com.baidu.liantian.b.d();
            }
            try {
                com.baidu.liantian.e eVar4 = new com.baidu.liantian.e(context);
                try {
                    String strOptString3 = jSONObject3.optString("0");
                    if (!TextUtils.isEmpty(strOptString3)) {
                        eVar4.d.putString("gli", new String(Base64.encode(a.a("30212102dicudiab".getBytes(), strOptString3.getBytes("UTF-8")), 10), "UTF-8"));
                        eVar4.d.commit();
                    }
                } catch (Throwable unused5) {
                    com.baidu.liantian.b.d();
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject3.optJSONObject("4");
                Objects.toString(jSONObjectOptJSONObject3);
                com.baidu.liantian.b.a();
                if (jSONObjectOptJSONObject3 != null) {
                    int iOptInt9 = jSONObjectOptJSONObject3.optInt("app");
                    Integer.toString(iOptInt9);
                    com.baidu.liantian.b.a();
                    eVar4.f3936c.putInt("appinv_t", iOptInt9);
                    eVar4.f3936c.commit();
                    int iOptInt10 = jSONObjectOptJSONObject3.optInt("js");
                    Integer.toString(iOptInt10);
                    com.baidu.liantian.b.a();
                    eVar4.f3936c.putInt("appinv_js", iOptInt10);
                    eVar4.f3936c.commit();
                    int iOptInt11 = jSONObjectOptJSONObject3.optInt(bt.at, 1);
                    Integer.toString(iOptInt11);
                    com.baidu.liantian.b.a();
                    eVar4.f3936c.putInt("appinv_ky", iOptInt11);
                    eVar4.f3936c.commit();
                    int iOptInt12 = jSONObjectOptJSONObject3.optInt("pi", 360);
                    Integer.toString(iOptInt12);
                    com.baidu.liantian.b.a();
                    eVar4.f3936c.putInt("appplg_te", iOptInt12);
                    eVar4.f3936c.commit();
                    int iOptInt13 = jSONObjectOptJSONObject3.optInt("ti", 1);
                    if (iOptInt13 > 0) {
                        int iRound = (int) Math.round(24.0d / ((double) iOptInt13));
                        if (iRound > 0) {
                            eVar4.e(iRound);
                        } else {
                            eVar4.e(24);
                        }
                    }
                    int iOptInt14 = jSONObjectOptJSONObject3.optInt("alm", 24);
                    if (iOptInt14 > 0) {
                        eVar4.d(iOptInt14);
                    } else {
                        eVar4.d(24);
                    }
                    if (jSONObjectOptJSONObject3.optInt("0", 0) > 0) {
                        eVar4.b(true);
                    } else {
                        eVar4.b(false);
                    }
                    if (jSONObjectOptJSONObject3.optInt("1", -1) == 1) {
                        i2 = 0;
                        eVar4.f3934a.getBoolean("se_fg_s", false);
                        eVar4.a(true);
                    } else {
                        i2 = 0;
                        eVar4.a(false);
                    }
                    eVar4.f3936c.putInt("appinv_sai", jSONObjectOptJSONObject3.optInt("ai", i2));
                    eVar4.f3936c.commit();
                }
            } catch (Throwable unused6) {
                com.baidu.liantian.b.d();
            }
            return jSONObject3;
        } catch (Throwable unused7) {
            com.baidu.liantian.b.d();
            return null;
        }
    }

    public static String p(Context context) {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 0)) == null) {
                return "";
            }
            Field declaredField = ApplicationInfo.class.getDeclaredField("primaryCpuAbi");
            declaredField.setAccessible(true);
            return (String) declaredField.get(applicationInfo);
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return "";
        }
    }

    private static String q(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 16384).versionName;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return "1.0.0";
        }
    }

    private static synchronized JSONArray r(Context context) {
        try {
            com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
            if (eVar.t()) {
                return null;
            }
            String strB = b(context, "liantian_local.cfg", AgooConstants.MESSAGE_LOCAL);
            if (TextUtils.isEmpty(strB)) {
                return null;
            }
            JSONArray jSONArray = new JSONArray(strB);
            HashMap<Integer, ApkInfo> map = h;
            if (map == null) {
                h = new HashMap<>();
            } else {
                map.clear();
            }
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i2);
                String strOptString = jSONObjectOptJSONObject.optString("pkgname");
                String strOptString2 = jSONObjectOptJSONObject.optString("version");
                int iOptInt = jSONObjectOptJSONObject.optInt("id");
                if (iOptInt > 0) {
                    arrayList.add(Integer.valueOf(iOptInt));
                }
                String strOptString3 = jSONObjectOptJSONObject.optString(FileAttachment.KEY_MD5);
                if (!TextUtils.isEmpty(strOptString) && !TextUtils.isEmpty(strOptString2) && !TextUtils.isEmpty(strOptString3) && iOptInt > 0) {
                    String lowerCase = strOptString3.toLowerCase();
                    ApkInfo apkInfo = new ApkInfo();
                    apkInfo.packageName = strOptString;
                    apkInfo.versionName = strOptString2;
                    apkInfo.key = iOptInt;
                    apkInfo.apkMD5 = lowerCase;
                    h.put(Integer.valueOf(iOptInt), apkInfo);
                }
            }
            eVar.a(arrayList);
            if (h.size() <= 0) {
                eVar.s();
                return null;
            }
            JSONArray jSONArray2 = new JSONArray();
            for (ApkInfo apkInfo2 : h.values()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(com.umeng.analytics.pro.f.S, apkInfo2.packageName);
                jSONObject.put("m", apkInfo2.apkMD5);
                jSONObject.put("l", apkInfo2.key);
                jSONObject.put("v", apkInfo2.versionName);
                jSONArray2.put(jSONObject);
            }
            return jSONArray2;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return null;
        }
    }

    private static PublicKey a(PackageInfo packageInfo, String str) {
        PublicKey publicKeyA;
        Signature signature;
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length <= 0 || (signature = signatureArr[0]) == null) {
            publicKeyA = null;
        } else {
            try {
                publicKeyA = d.a(signature);
            } catch (Throwable unused) {
                com.baidu.liantian.b.d();
                publicKeyA = null;
            }
        }
        return publicKeyA == null ? d.a(str) : publicKeyA;
    }

    private static boolean c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !new File(str2).exists()) {
            return false;
        }
        try {
            Runtime.getRuntime().exec("chmod " + str + " " + str2 + "\n").waitFor();
            return true;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return false;
        }
    }

    public static void e(String str) {
        Map mapH;
        try {
            Context context = com.baidu.liantian.core.c.f3892b;
            if (context == null) {
                return;
            }
            com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
            String string = eVar.f3934a.getString("ses_ic", "");
            if (TextUtils.isEmpty(string)) {
                mapH = new HashMap();
                mapH.put(str, 1);
            } else {
                mapH = h(string);
                if (mapH != null && mapH.size() > 0) {
                    if (mapH.get(str) != null) {
                        mapH.put(str, Integer.valueOf(((Integer) mapH.get(str)).intValue() + 1));
                    } else {
                        mapH.put(str, 1);
                    }
                }
            }
            if (mapH == null || mapH.size() <= 0) {
                return;
            }
            eVar.f3936c.putString("ses_ic", new JSONObject(mapH).toString());
            eVar.f3936c.commit();
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
        }
    }

    public static String f(String str) {
        try {
            String str2 = new String(a.a("30212102dicudiab".getBytes(), Base64.decode(str, 10), true), "UTF-8");
            return !TextUtils.isEmpty(str2) ? str2 : "";
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return "";
        }
    }

    public static String a(Class<?> cls) {
        try {
            if (cls.getCanonicalName().equals(Integer.TYPE.getCanonicalName())) {
                return Integer.class.getCanonicalName();
            }
            if (cls.getCanonicalName().equals(Boolean.TYPE.getCanonicalName())) {
                return Boolean.class.getCanonicalName();
            }
            if (cls.getCanonicalName().equals(Character.TYPE.getCanonicalName())) {
                return Character.class.getCanonicalName();
            }
            if (cls.getCanonicalName().equals(Byte.TYPE.getCanonicalName())) {
                return Byte.class.getCanonicalName();
            }
            if (cls.getCanonicalName().equals(Short.TYPE.getCanonicalName())) {
                return Short.class.getCanonicalName();
            }
            if (cls.getCanonicalName().equals(Long.TYPE.getCanonicalName())) {
                return Long.class.getCanonicalName();
            }
            if (cls.getCanonicalName().equals(Float.TYPE.getCanonicalName())) {
                return Float.class.getCanonicalName();
            }
            if (cls.getCanonicalName().equals(Double.TYPE.getCanonicalName())) {
                return Double.class.getCanonicalName();
            }
            return null;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return null;
        }
    }

    public static String[] g(Context context) {
        String[] strArrSplit;
        String[] strArrSplit2;
        String str = f3947b;
        String str2 = f3948c;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            com.baidu.liantian.b.a();
            return new String[]{str, str2};
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String strB = new com.baidu.liantian.e(context).b();
            if (!TextUtils.isEmpty(strB) && (strArrSplit = strB.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) != null && strArrSplit.length == 2) {
                com.baidu.liantian.b.a();
                return strArrSplit;
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            String string = new com.baidu.liantian.e(context).f3934a.getString("svi", "");
            if (!TextUtils.isEmpty(string) && (strArrSplit2 = string.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) != null && strArrSplit2.length == 2) {
                com.baidu.liantian.b.a();
                return strArrSplit2;
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            com.baidu.liantian.b.a();
            str = e;
            str2 = f;
        }
        return new String[]{str, str2};
    }

    public static void c(Context context) {
        try {
            Report report = Report.getInstance(context);
            JSONObject jSONObject = new JSONObject();
            com.baidu.liantian.a.a aVarA = com.baidu.liantian.a.a.a(context);
            Map<Integer, String> mapB = aVarA.b();
            jSONObject.put("0", mapB.keySet());
            jSONObject.put("1", mapB.values());
            jSONObject.toString();
            com.baidu.liantian.b.a();
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("1003003", jSONObject);
            jSONObject2.put("0", jSONObject3);
            Map<Integer, String> mapC = aVarA.c();
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = mapC.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            jSONArray.put("com.baidu.liantian");
            jSONArray.toString();
            com.baidu.liantian.b.a();
            jSONObject2.put("2", jSONArray);
            report.w(jSONObject2.toString());
        } catch (Throwable th) {
            th.getMessage();
            com.baidu.liantian.b.c();
        }
    }

    public static void h(Context context) {
        com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jCurrentTimeMillis2 = eVar.f3934a.getLong("se_ae_fd", 0L);
        if (jCurrentTimeMillis2 == 0) {
            jCurrentTimeMillis2 = System.currentTimeMillis();
            eVar.h();
        }
        if (jCurrentTimeMillis - jCurrentTimeMillis2 > 86400000) {
            HashMap map = new HashMap();
            map.put("0", Integer.valueOf(eVar.k() + 1));
            eVar.c(0);
            eVar.h();
            a(context, "1003119", map);
            return;
        }
        eVar.c(eVar.k() + 1);
    }

    public static boolean b(String str) {
        try {
            if (TextUtils.isEmpty(l)) {
                l = b(Process.myPid());
            }
            return !str.equals(l);
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return false;
        }
    }

    private static String i(String str) {
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(str);
        } catch (Throwable unused) {
            fileInputStream = null;
        }
        try {
            String strA = a(fileInputStream);
            try {
                fileInputStream.close();
            } catch (Throwable unused2) {
            }
            return strA;
        } catch (Throwable unused3) {
            try {
                com.baidu.liantian.b.d();
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable unused4) {
                    }
                }
                return null;
            } catch (Throwable th) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable unused5) {
                    }
                }
                throw th;
            }
        }
    }

    public static void d(Context context) {
        com.baidu.liantian.b.a();
        if (TextUtils.isEmpty("3.4.0.0")) {
            return;
        }
        Report report = Report.getInstance(context);
        try {
            c(context);
            report.i("liantian", "com.baidu.liantian", "3.4.0.0", "1003003", "1003002");
        } catch (Throwable th) {
            th.getMessage();
            com.baidu.liantian.b.c();
        }
    }

    public static String b() {
        try {
            return new String(F.getInstance().ad(Base64.decode(p.f3970a, 0), "30212102dicudiab".getBytes()));
        } catch (Throwable unused) {
            return "";
        }
    }

    private static String b(Context context, String str, String str2) {
        String property = "";
        try {
            Properties properties = new Properties();
            InputStream inputStreamOpen = null;
            try {
                try {
                    inputStreamOpen = context.getAssets().open(str);
                    properties.load(inputStreamOpen);
                    property = properties.getProperty(str2);
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e2) {
                            e = e2;
                            e.getMessage();
                            com.baidu.liantian.b.c();
                        }
                    }
                } catch (IOException e3) {
                    e3.getMessage();
                    com.baidu.liantian.b.c();
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                        } catch (IOException e4) {
                            e = e4;
                            e.getMessage();
                            com.baidu.liantian.b.c();
                        }
                    }
                }
            } finally {
            }
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
        }
        return property;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0056, code lost:
    
        r1.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean d() {
        /*
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 22
            if (r0 <= r1) goto Lb
            boolean r0 = defpackage.b35.a()
            return r0
        Lb:
            r0 = 0
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L78
            java.lang.String r2 = "/proc/"
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L78
            int r2 = android.os.Process.myPid()     // Catch: java.lang.Throwable -> L78
            r1.append(r2)     // Catch: java.lang.Throwable -> L78
            java.lang.String r2 = "/maps"
            r1.append(r2)     // Catch: java.lang.Throwable -> L78
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L78
            java.lang.String r2 = "/system/lib64/libc.so"
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L78
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L78
            boolean r1 = r3.exists()     // Catch: java.lang.Throwable -> L78
            if (r1 == 0) goto L77
            boolean r1 = r3.isDirectory()     // Catch: java.lang.Throwable -> L78
            if (r1 == 0) goto L37
            goto L77
        L37:
            java.io.BufferedReader r1 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L5e
            java.io.FileReader r4 = new java.io.FileReader     // Catch: java.lang.Throwable -> L5e
            r4.<init>(r3)     // Catch: java.lang.Throwable -> L5e
            r1.<init>(r4)     // Catch: java.lang.Throwable -> L5e
        L41:
            java.lang.String r3 = r1.readLine()     // Catch: java.lang.Throwable -> L5f
            if (r3 == 0) goto L56
            boolean r3 = r3.contains(r2)     // Catch: java.lang.Throwable -> L5f
            if (r3 == 0) goto L41
            r1.close()     // Catch: java.io.IOException -> L51 java.lang.Throwable -> L78
            goto L54
        L51:
            com.baidu.liantian.b.d()     // Catch: java.lang.Throwable -> L78
        L54:
            r0 = 1
            return r0
        L56:
            r1.close()     // Catch: java.io.IOException -> L5a java.lang.Throwable -> L78
            goto L7b
        L5a:
            com.baidu.liantian.b.d()     // Catch: java.lang.Throwable -> L78
            goto L7b
        L5e:
            r1 = 0
        L5f:
            com.baidu.liantian.b.d()     // Catch: java.lang.Throwable -> L6c
            if (r1 == 0) goto L7b
            r1.close()     // Catch: java.io.IOException -> L68 java.lang.Throwable -> L78
            goto L7b
        L68:
            com.baidu.liantian.b.d()     // Catch: java.lang.Throwable -> L78
            goto L7b
        L6c:
            r2 = move-exception
            if (r1 == 0) goto L76
            r1.close()     // Catch: java.io.IOException -> L73 java.lang.Throwable -> L78
            goto L76
        L73:
            com.baidu.liantian.b.d()     // Catch: java.lang.Throwable -> L78
        L76:
            throw r2     // Catch: java.lang.Throwable -> L78
        L77:
            return r0
        L78:
            com.baidu.liantian.b.d()
        L7b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.liantian.g.e.d():boolean");
    }

    public static Class<?> a(String str) {
        try {
            if (str.contains(Integer.class.getCanonicalName())) {
                return Integer.TYPE;
            }
            if (str.contains(Boolean.class.getCanonicalName())) {
                return Boolean.TYPE;
            }
            if (str.contains(Character.class.getCanonicalName())) {
                return Character.TYPE;
            }
            if (str.contains(Byte.class.getCanonicalName())) {
                return Byte.TYPE;
            }
            if (str.contains(Short.class.getCanonicalName())) {
                return Short.TYPE;
            }
            if (str.contains(Long.class.getCanonicalName())) {
                return Long.TYPE;
            }
            if (str.contains(Float.class.getCanonicalName())) {
                return Float.TYPE;
            }
            if (str.contains(Double.class.getCanonicalName())) {
                return Double.TYPE;
            }
            return null;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return null;
        }
    }

    public static String c() {
        Calendar calendar = Calendar.getInstance();
        int i2 = calendar.get(1);
        int i3 = calendar.get(2);
        int i4 = calendar.get(5);
        StringBuilder sb = new StringBuilder();
        sb.append(i2);
        sb.append(i3);
        sb.append(i4);
        return sb.toString();
    }

    public static boolean b(String str, String str2) {
        return (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(str2)) ? false : true;
    }

    private static String b(int i2) {
        String strI;
        try {
            strI = i(String.format("/proc/%d/cmdline", Integer.valueOf(i2)));
            try {
                if (!TextUtils.isEmpty(strI)) {
                    return strI.trim();
                }
            } catch (Throwable unused) {
                com.baidu.liantian.b.d();
            }
        } catch (Throwable unused2) {
            strI = null;
        }
        return strI;
    }

    public static void b(Context context, String str) {
        String strValueOf = "";
        com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("0");
                if (jSONObjectOptJSONObject != null) {
                    String strValueOf2 = "";
                    while (jSONObjectOptJSONObject.keys().hasNext()) {
                        strValueOf2 = String.valueOf(jSONObjectOptJSONObject.keys().next());
                        if (!TextUtils.isEmpty(strValueOf2)) {
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(strValueOf2)) {
                        String strOptString = jSONObjectOptJSONObject.optString(strValueOf2);
                        eVar.f.putString("al_da" + strValueOf2, strOptString);
                        eVar.f.commit();
                    }
                }
            } catch (Throwable unused) {
                com.baidu.liantian.b.d();
            }
            try {
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("1");
                if (jSONObjectOptJSONObject2 != null) {
                    while (jSONObjectOptJSONObject2.keys().hasNext()) {
                        strValueOf = String.valueOf(jSONObjectOptJSONObject2.keys().next());
                        if (!TextUtils.isEmpty(strValueOf)) {
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(strValueOf)) {
                        String strOptString2 = jSONObjectOptJSONObject2.optString(strValueOf);
                        eVar.f.putString("in_da" + strValueOf, strOptString2);
                        eVar.f.commit();
                    }
                }
            } catch (Throwable unused2) {
                com.baidu.liantian.b.d();
            }
            try {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("2");
                if (jSONArrayOptJSONArray != null) {
                    jSONArrayOptJSONArray.toString();
                    com.baidu.liantian.b.a();
                    eVar.f.putString("li_pk_s", jSONArrayOptJSONArray.toString());
                    eVar.f.commit();
                }
            } catch (Throwable unused3) {
                com.baidu.liantian.b.d();
            }
        } catch (Throwable unused4) {
            com.baidu.liantian.b.d();
        }
    }

    public static int a(Context context) {
        try {
            String strB = b(context);
            if (TextUtils.isEmpty(l)) {
                l = b(Process.myPid());
            }
            return !TextUtils.isEmpty(strB) ? strB.equals(l) ? 1 : 2 : context.getPackageName().equals(l) ? 1 : 2;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return 0;
        }
    }

    public static synchronized boolean a(Context context, boolean z) {
        boolean zA;
        try {
            int i2 = m;
            if (i2 != -1) {
                return i2 == 1;
            }
            String strB = b(context);
            if (TextUtils.isEmpty(strB)) {
                zA = a(context, context.getPackageName(), true, z);
            } else {
                zA = a(context, strB, false, z);
            }
            if (zA) {
                m = 1;
            } else {
                m = 0;
            }
            return zA;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return false;
        }
    }

    private static boolean a(Context context, String str, boolean z, boolean z2) {
        ResolveInfo resolveInfoResolveService;
        boolean z3 = false;
        try {
            Intent intent = new Intent();
            intent.setComponent(new ComponentName(context.getPackageName(), LiantianService.class.getCanonicalName()));
            resolveInfoResolveService = context.getPackageManager().resolveService(intent, 0);
            if (resolveInfoResolveService != null) {
                try {
                    if (str.equals(resolveInfoResolveService.serviceInfo.processName)) {
                        z3 = true;
                    }
                } catch (Throwable unused) {
                    com.baidu.liantian.b.d();
                }
            }
        } catch (Throwable unused2) {
            resolveInfoResolveService = null;
        }
        if (resolveInfoResolveService == null) {
            try {
                if (str.equals(a(context, str, "service"))) {
                    z3 = true;
                }
            } catch (Throwable unused3) {
                com.baidu.liantian.b.d();
            }
        }
        if (TextUtils.isEmpty(l)) {
            l = b(Process.myPid());
        }
        if (z2 && l.equals(str) && (!z3 || z)) {
            HashMap map = new HashMap();
            if (!z3) {
                map.put("0", Integer.toString(2));
            } else if (!z3) {
                map.put("0", Integer.toString(1));
            }
            if (z) {
                map.put("1", "0");
            }
            a(context, "1003140", map);
        }
        return z3;
    }

    public static void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        a(new File(str), new File(str2));
    }

    private static String a(Context context, String str, String str2) {
        int next;
        String attributeValue;
        String str3;
        String canonicalName;
        try {
            XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.createPackageContext(context.getPackageName(), 3).getAssets().openXmlResourceParser("AndroidManifest.xml");
            if (xmlResourceParserOpenXmlResourceParser != null) {
                while (true) {
                    next = xmlResourceParserOpenXmlResourceParser.next();
                    if (next == 2 || next == 1) {
                        break;
                    }
                    com.baidu.liantian.b.a();
                }
                if (next == 2 && xmlResourceParserOpenXmlResourceParser.getName().equals("manifest") && (attributeValue = xmlResourceParserOpenXmlResourceParser.getAttributeValue(null, "package")) != null && attributeValue.length() != 0) {
                    int length = attributeValue.length();
                    int i2 = 0;
                    boolean z = false;
                    boolean z2 = true;
                    while (true) {
                        if (i2 < length) {
                            char cCharAt = attributeValue.charAt(i2);
                            if ((cCharAt >= 'a' && cCharAt <= 'z') || (cCharAt >= 'A' && cCharAt <= 'Z')) {
                                z2 = false;
                            } else if (z2 || ((cCharAt < '0' || cCharAt > '9') && cCharAt != '_')) {
                                if (cCharAt != '.') {
                                    str3 = "bad character '" + cCharAt + "'";
                                    break;
                                }
                                z = true;
                                z2 = true;
                            }
                            i2++;
                        } else {
                            str3 = z ? null : "must have at least one '.' separator";
                        }
                    }
                    if (str3 != null && !"android".equals(attributeValue)) {
                        return null;
                    }
                    if (str2.equals(com.umeng.analytics.pro.f.M)) {
                        canonicalName = LiantianProvider.class.getCanonicalName();
                    } else if (str2.equals("service")) {
                        canonicalName = LiantianService.class.getCanonicalName();
                    } else {
                        canonicalName = str2.equals("receiver") ? LiantianReceiver.class.getCanonicalName() : null;
                    }
                    com.baidu.liantian.b.a();
                    while (true) {
                        int next2 = xmlResourceParserOpenXmlResourceParser.next();
                        if (next2 == 1) {
                            break;
                        }
                        if (next2 == 2) {
                            String name = xmlResourceParserOpenXmlResourceParser.getName();
                            if (com.umeng.analytics.pro.f.M.equals(name)) {
                                try {
                                    if (xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name").equals(canonicalName)) {
                                        String attributeValue2 = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "multiprocess");
                                        if (!TextUtils.isEmpty(attributeValue2) && RequestConstant.TRUE.equals(attributeValue2.toLowerCase())) {
                                            return null;
                                        }
                                        String attributeValue3 = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "authorities");
                                        if (TextUtils.isEmpty(attributeValue3) || !str.equals(attributeValue3)) {
                                            return null;
                                        }
                                        String attributeValue4 = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", UMModuleRegister.PROCESS);
                                        if (!TextUtils.isEmpty(attributeValue4)) {
                                            if (!attributeValue4.startsWith(Constants.COLON_SEPARATOR)) {
                                                return attributeValue4;
                                            }
                                            return context.getPackageName() + attributeValue4;
                                        }
                                        return context.getPackageName();
                                    }
                                } catch (Throwable unused) {
                                    com.baidu.liantian.b.d();
                                }
                            } else if ("service".equals(name)) {
                                try {
                                    String attributeValue5 = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                                    if (!TextUtils.isEmpty(attributeValue5) && attributeValue5.equals(canonicalName)) {
                                        String attributeValue6 = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", UMModuleRegister.PROCESS);
                                        if (!TextUtils.isEmpty(attributeValue6)) {
                                            if (!attributeValue6.startsWith(Constants.COLON_SEPARATOR)) {
                                                return attributeValue6;
                                            }
                                            return context.getPackageName() + attributeValue6;
                                        }
                                        return context.getPackageName();
                                    }
                                } catch (Throwable unused2) {
                                    com.baidu.liantian.b.d();
                                }
                            } else if ("receiver".equals(name)) {
                                try {
                                    String attributeValue7 = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                                    if (!TextUtils.isEmpty(attributeValue7) && attributeValue7.equals(canonicalName)) {
                                        String attributeValue8 = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", UMModuleRegister.PROCESS);
                                        if (!TextUtils.isEmpty(attributeValue8)) {
                                            if (!attributeValue8.startsWith(Constants.COLON_SEPARATOR)) {
                                                return attributeValue8;
                                            }
                                            return context.getPackageName() + attributeValue8;
                                        }
                                        return context.getPackageName();
                                    }
                                } catch (Throwable unused3) {
                                    com.baidu.liantian.b.d();
                                }
                            } else {
                                continue;
                            }
                        }
                    }
                }
                return null;
            }
        } catch (Throwable unused4) {
            com.baidu.liantian.b.d();
        }
        return null;
    }

    public static void a(File file, File file2) {
        FileOutputStream fileOutputStream;
        if (file == null || file2 == null || !a(file)) {
            return;
        }
        if (file2.exists()) {
            file2.delete();
        }
        FileInputStream fileInputStream = null;
        try {
            try {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    fileOutputStream = new FileOutputStream(file2);
                } catch (Throwable unused) {
                    fileOutputStream = null;
                }
                try {
                    byte[] bArr = new byte[8192];
                    while (true) {
                        int i2 = fileInputStream2.read(bArr);
                        if (i2 == -1) {
                            break;
                        } else {
                            fileOutputStream.write(bArr, 0, i2);
                        }
                    }
                    fileOutputStream.flush();
                    file.getAbsolutePath();
                    file2.getAbsolutePath();
                    com.baidu.liantian.b.a();
                    try {
                        fileInputStream2.close();
                    } catch (Throwable th) {
                        th.getMessage();
                        com.baidu.liantian.b.c();
                    }
                    fileOutputStream.close();
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStream2;
                    try {
                        com.baidu.liantian.b.d();
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th2) {
                                th2.getMessage();
                                com.baidu.liantian.b.c();
                            }
                        }
                        if (fileOutputStream != null) {
                            fileOutputStream.close();
                        }
                    } finally {
                    }
                }
            } catch (Throwable unused3) {
                fileOutputStream = null;
            }
        } catch (Throwable th3) {
            th3.getMessage();
            com.baidu.liantian.b.c();
        }
    }

    public static boolean a(File file) {
        return file != null && file.exists() && file.isFile() && file.canRead() && file.length() > 0;
    }

    public static Object a(Object obj, String str, Class<?>[] clsArr, Object... objArr) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        Method method;
        if (obj != null && !TextUtils.isEmpty(str)) {
            if (clsArr != null && objArr != null && clsArr.length != objArr.length) {
                com.baidu.liantian.b.a();
                throw new NoSuchMethodException("paramTypes or args fail");
            }
            Method[] declaredMethods = obj.getClass().getDeclaredMethods();
            int length = declaredMethods.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    method = null;
                    break;
                }
                method = declaredMethods[i2];
                if (a(method, str, clsArr)) {
                    break;
                }
                i2++;
            }
            if (method != null) {
                return method.invoke(obj, objArr);
            }
            com.baidu.liantian.b.a();
            throw new NoSuchMethodException("cannot find method in target methodName=" + str);
        }
        com.baidu.liantian.b.a();
        throw new NoSuchMethodException("object=" + obj + ", methodName=" + str);
    }

    private static boolean a(Method method, String str, Class<?>[] clsArr) {
        if (!str.equals(method.getName())) {
            return false;
        }
        com.baidu.liantian.b.a();
        Class<?>[] parameterTypes = method.getParameterTypes();
        if ((parameterTypes != null && parameterTypes.length != 0) || (clsArr != null && clsArr.length != 0)) {
            if ((clsArr == null || clsArr.length == 0) && parameterTypes != null && parameterTypes.length > 0) {
                com.baidu.liantian.b.a();
                return false;
            }
            if ((parameterTypes == null || parameterTypes.length == 0) && clsArr != null && clsArr.length > 0) {
                com.baidu.liantian.b.a();
                return false;
            }
            if (parameterTypes == null || clsArr == null) {
                return false;
            }
            if (parameterTypes.length != clsArr.length) {
                com.baidu.liantian.b.a();
                return false;
            }
            for (int i2 = 0; i2 < parameterTypes.length; i2++) {
                if (parameterTypes[i2] != clsArr[i2]) {
                    com.baidu.liantian.b.a();
                    return false;
                }
            }
            com.baidu.liantian.b.a();
            return true;
        }
        com.baidu.liantian.b.a();
        return true;
    }

    public static void a(String str, boolean z) {
        c("771", str);
        com.baidu.liantian.b.a();
        if (z) {
            c("771", new File(str).getParentFile().getAbsolutePath());
            com.baidu.liantian.b.a();
        }
    }

    public static void a(Context context, String str, Map<String, Object> map) {
        String str2;
        if (TextUtils.isEmpty(str) || !com.baidu.liantian.core.c.f3893c) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "");
            jSONObject2.put("2", "");
            String[] strArrG = g(context);
            if (strArrG != null && strArrG.length == 2 && !TextUtils.isEmpty(strArrG[0]) && !TextUtils.isEmpty(strArrG[1])) {
                str2 = strArrG[0];
            } else {
                str2 = e;
            }
            jSONObject2.put("3", str2);
            jSONObject2.put("4", 0);
            jSONObject2.put("5", 0);
            jSONObject2.put(GlobalSetting.NATIVE_UNIFIED_AD, 1);
            jSONObject2.put(GlobalSetting.UNIFIED_BANNER_AD, 0);
            jSONObject2.put("8", "liantian");
            jSONObject2.put("9", "3.4.0.0");
            jSONObject2.put(AgooConstants.ACK_REMOVE_PACKAGE, str);
            jSONObject.put("Common_section", jSONObject2);
            if (map.size() > 0) {
                jSONObject.put("Module_section", new JSONObject(map));
            } else {
                jSONObject.put("Module_section", new JSONObject());
            }
            Report report = Report.getInstance(context);
            String string = jSONObject.toString();
            com.baidu.liantian.b.a();
            report.s(string);
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
        }
    }

    public static boolean a(Context context, int i2) {
        if (i2 != 1 || e(context)) {
            return true;
        }
        IntentFilter intentFilter = new IntentFilter(ConnectivityBroadcastReceiver.CONNECTIVITY_ACTION);
        if (g == null) {
            g = new LiantianReceiver().a();
        }
        a(context, g, intentFilter);
        f3946a = true;
        return false;
    }

    private static void a(Context context, byte[] bArr) {
        try {
            String[] strArrG = g(context);
            if (strArrG == null || strArrG.length != 2) {
                return;
            }
            if (TextUtils.isEmpty(strArrG[0]) || TextUtils.isEmpty(strArrG[1]) || !"200080".equals(strArrG[0]) || !context.getPackageName().equals("com.baidu.BaiduMap") || bArr == null) {
                return;
            }
            for (int i2 = 0; i2 < bArr.length; i2++) {
                bArr[i2] = (byte) (bArr[i2] ^ 246);
            }
        } catch (Throwable unused) {
        }
    }

    public static JSONObject a(Context context, com.baidu.liantian.b.a aVar, String str, boolean z) {
        return a(context, aVar.f3877a, aVar.f3879c, z ? aVar.d : aVar.e, str);
    }

    private static String a(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                if (z) {
                    z = false;
                } else {
                    sb.append('\n');
                }
                sb.append(line);
            } else {
                return sb.toString();
            }
        }
    }

    public static JSONObject a(Context context, JSONObject jSONObject) {
        JSONObject jSONObject2;
        long jOptLong;
        String strOptString;
        String strOptString2;
        String strOptString3;
        String strOptString4;
        String strOptString5;
        String str;
        String string;
        JSONObject jSONObject3 = new JSONObject();
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            jSONObject2 = jSONObject.getJSONObject("Common_section");
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            jSONObject2 = null;
        }
        String cuid = "";
        if (jSONObject2 != null) {
            strOptString = jSONObject2.optString(AgooConstants.ACK_REMOVE_PACKAGE);
            jOptLong = jSONObject2.optLong("0");
            strOptString2 = jSONObject2.optString("1");
            strOptString4 = jSONObject2.optString("3");
            strOptString5 = jSONObject2.optString("8");
            strOptString3 = jSONObject2.optString("9");
        } else {
            jOptLong = jCurrentTimeMillis;
            strOptString = "";
            strOptString2 = strOptString;
            strOptString3 = strOptString2;
            strOptString4 = strOptString3;
            strOptString5 = strOptString4;
        }
        try {
            str = "UTF-8";
        } catch (Throwable unused2) {
            str = "UTF-8";
        }
        try {
            string = context.getApplicationInfo().loadLabel(context.getPackageManager()).toString();
        } catch (Throwable unused3) {
            try {
                com.baidu.liantian.b.d();
                string = "";
            } catch (Throwable unused4) {
                com.baidu.liantian.b.d();
            }
        }
        jSONObject3.put("1", string);
        jSONObject3.put("2", context.getPackageName());
        jSONObject3.put("3", q(context));
        jSONObject3.put("4", h.b(context));
        jSONObject3.put("5", strOptString);
        jSONObject3.put(GlobalSetting.NATIVE_UNIFIED_AD, jOptLong);
        jSONObject3.put(GlobalSetting.UNIFIED_BANNER_AD, strOptString2);
        jSONObject3.put("8", strOptString4);
        jSONObject3.put("9", strOptString5);
        jSONObject3.put(AgooConstants.ACK_REMOVE_PACKAGE, strOptString3);
        com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
        jSONObject3.put(AgooConstants.ACK_BODY_NULL, eVar.e.getString("re_a_cv", ""));
        jSONObject3.put(AgooConstants.ACK_PACK_NULL, eVar.e.getString("re_a_lc", ""));
        jSONObject3.put(AgooConstants.ACK_FLAG_NULL, 1);
        if (k(context) == 4) {
            jSONObject3.put(AgooConstants.ACK_PACK_NOBIND, 1);
        } else {
            jSONObject3.put(AgooConstants.ACK_PACK_NOBIND, 2);
        }
        jSONObject3.put("20", h.d(context));
        jSONObject3.put(AgooConstants.REPORT_MESSAGE_NULL, h.g(context));
        jSONObject3.put(AgooConstants.REPORT_ENCRYPT_FAIL, h.c(context));
        String strN = eVar.n();
        if (TextUtils.isEmpty(strN)) {
            strN = eVar.f3935b.getString("xygls", "");
            if (TextUtils.isEmpty(strN)) {
                try {
                    strN = m.a(context);
                } catch (Throwable unused5) {
                    strN = "";
                }
                try {
                    if (TextUtils.isEmpty(strN)) {
                        strN = "";
                    }
                } catch (Throwable unused6) {
                    com.baidu.liantian.b.d();
                }
            }
            if (TextUtils.isEmpty(strN)) {
                eVar.d.putString("xyglsn", "");
                eVar.d.commit();
            } else {
                try {
                    String str2 = str;
                    eVar.d.putString("xyglsn", new String(Base64.encode(a.a("MzAyMTIxMDJkaWN1ZGlhYg==".getBytes(), strN.getBytes(str2)), 10), str2));
                    eVar.d.commit();
                } catch (Throwable unused7) {
                    com.baidu.liantian.b.d();
                }
            }
        }
        jSONObject3.put("32", strN);
        jSONObject3.put("25", com.baidu.liantian.rp.a.a(context));
        jSONObject3.put("26", com.baidu.liantian.rp.a.b(context));
        jSONObject3.put("28", r.a(context));
        String strC = u.a(context).c();
        if (TextUtils.isEmpty(strC)) {
            jSONObject3.put("30", "");
        } else {
            jSONObject3.put("30", strC);
        }
        try {
            cuid = DeviceId.getCUID(context);
        } catch (Throwable unused8) {
            com.baidu.liantian.b.d();
        }
        jSONObject3.put(AgooConstants.REPORT_DUPLICATE_FAIL, cuid);
        Object obj = jSONObject.get("Module_section");
        if (obj instanceof JSONArray) {
            jSONObject3.put("module_section", obj);
        } else {
            jSONObject3.put("module_section", new JSONArray().put(obj));
        }
        return jSONObject3;
    }

    public static void a(Context context, String str, String str2, String str3, String str4, String str5) {
        com.baidu.liantian.b.a aVar;
        g.a(context).a();
        g gVarA = g.a(context);
        Message message = new Message();
        message.what = 8;
        gVarA.f3951a.a(message);
        com.baidu.liantian.b.a aVar2 = new com.baidu.liantian.b.a();
        aVar2.f3877a = str;
        aVar2.f3878b = str2;
        aVar2.f3879c = str3;
        aVar2.d = str4;
        aVar2.e = str5;
        if (TextUtils.isEmpty(str4) || TextUtils.isEmpty(str5)) {
            return;
        }
        com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
        List<com.baidu.liantian.b.a> listX = eVar.x();
        if (listX == null || !listX.contains(aVar2)) {
            eVar.a(aVar2);
            String str6 = aVar2.e;
            if (!eVar.e.getBoolean("re_net_ins_" + str6, false)) {
                g gVarA2 = g.a(context);
                Message message2 = new Message();
                message2.what = 3;
                message2.obj = aVar2;
                gVarA2.f3951a.a(message2);
            }
            g.a(context).b();
            g.a(context).c();
            return;
        }
        int iIndexOf = listX.indexOf(aVar2);
        if (iIndexOf != -1 && (aVar = listX.get(iIndexOf)) != null) {
            eVar.f.putString("re_con", eVar.e.getString("re_con", "").replace(com.baidu.liantian.b.a.a(aVar), com.baidu.liantian.b.a.a(aVar2)));
            eVar.f.commit();
        }
        g.a(context).b();
    }

    public static void a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
            System.currentTimeMillis();
            eVar.e.getInt("re_net_ty", 2);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("Common_section");
            long jOptLong = jSONObjectOptJSONObject.optLong("0");
            String strOptString = jSONObjectOptJSONObject.optString(AgooConstants.ACK_REMOVE_PACKAGE);
            int iOptInt = jSONObjectOptJSONObject.optInt("5");
            int iOptInt2 = jSONObjectOptJSONObject.optInt(GlobalSetting.NATIVE_UNIFIED_AD);
            int iOptInt3 = jSONObjectOptJSONObject.optInt(GlobalSetting.UNIFIED_BANNER_AD);
            int iOptInt4 = jSONObjectOptJSONObject.optInt(AgooConstants.ACK_BODY_NULL);
            if (iOptInt2 == 0) {
                iOptInt2 = 1;
            }
            com.baidu.liantian.d.a aVar = new com.baidu.liantian.d.a();
            aVar.d = str;
            aVar.f3929b = strOptString;
            aVar.g = iOptInt;
            aVar.f3930c = 3;
            aVar.e = jOptLong;
            aVar.f = iOptInt2;
            aVar.h = iOptInt3;
            aVar.i = iOptInt4;
            aVar.j = "";
            g gVarA = g.a(context);
            Message message = new Message();
            message.what = 1;
            message.obj = aVar;
            gVarA.f3951a.a(message);
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
        }
    }

    public static JSONObject a(Context context, String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "0");
            jSONObject2.put("2", "0");
            String[] strArrG = g(context);
            if (strArrG != null && strArrG.length == 2) {
                jSONObject2.put("3", strArrG[0]);
            } else {
                jSONObject2.put("3", e);
            }
            jSONObject2.put("4", 0);
            jSONObject2.put("5", 0);
            jSONObject2.put(GlobalSetting.NATIVE_UNIFIED_AD, 1);
            jSONObject2.put(GlobalSetting.UNIFIED_BANNER_AD, 0);
            jSONObject2.put("8", str);
            jSONObject2.put("9", str2);
            jSONObject2.put(AgooConstants.ACK_REMOVE_PACKAGE, str3);
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(str4)) {
                try {
                    jSONObject3 = new JSONObject(str4);
                } catch (Throwable unused) {
                    com.baidu.liantian.b.d();
                }
            }
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONObject3);
        } catch (Throwable unused2) {
            com.baidu.liantian.b.d();
        }
        return jSONObject;
    }

    public static void a(Context context, long j2) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
        Intent intent = new Intent("com.b.r.p");
        intent.setPackage(context.getPackageName());
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 101, intent, 134217728);
        try {
            alarmManager.cancel(broadcast);
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
        }
        try {
            alarmManager.set(0, System.currentTimeMillis() + j2, broadcast);
        } catch (Throwable unused2) {
            com.baidu.liantian.b.d();
        }
    }

    public static String a(byte[] bArr) {
        String str = "";
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                hexString = "0" + hexString;
            }
            str = str + hexString.toUpperCase();
        }
        return str;
    }

    public static boolean a(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        try {
            context.registerReceiver(broadcastReceiver, intentFilter, context.getPackageName() + ".permission.liantian.RECEIVE", null);
            return true;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return false;
        }
    }

    public static boolean a(int i2) {
        ApkInfo apkInfoA;
        com.baidu.liantian.core.f fVarA;
        try {
            com.baidu.liantian.a.a aVar = com.baidu.liantian.a.a.d;
            if (aVar == null || (apkInfoA = aVar.a(i2)) == null || apkInfoA.initStatus != 1 || (fVarA = com.baidu.liantian.core.f.a()) == null) {
                return false;
            }
            return fVarA.d(apkInfoA.packageName) != null;
        } catch (Throwable unused) {
            com.baidu.liantian.b.d();
            return false;
        }
    }
}
