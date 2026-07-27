package com.baidu.liantian.g;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.webkit.ProxyConfig;
import com.baidu.mapapi.http.HttpClient;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.litepal_n.crud.LitePalSupport;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f3952a = {"On7h9W1_KIkIa50wk9Fnl1friw1cdOsubmr_O-Hrgss=", "73Ry_SRX9WDHPoeAkGWfJbuntGR7RQ3rde1s6KyyCoo=", "iQirV45vitYDQfzxgr68ylBY1DWLBKje2Pl428sE27Q=", "czwe2zUrt14MfnaeH474T5prOCIik3agOnBud_KwFa0=", "JzLix2JtXzSSsVkQFD0Cnf37028Rco5rGb7_-t_C8Qk=", "lUApGLCwwTIqYrpC4ZaqkVItjc8DeoJ5fB_pxizrjnc=", "6PzPHS4JINi0q8yUj180JTMbpq1Q44DuQggknxVmVPA=", "fCbyLrInjq1BOByP4wH4mUGBidquiIKIy6zcJCBuKtk=", "qEeaB7chq_oSIUyWhq_EwETFQIu3w3myIFyGD80p_u8=", "UNzyljxPfmKANfePasqvdfmpLS4aJ1v0S1Aj2BGl75o="};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f3953b = "";

    public static void a(Context context) {
        try {
            com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
            String strM = eVar.m();
            if (TextUtils.isEmpty(strM)) {
                return;
            }
            String strF = e.f(strM);
            if (TextUtils.isEmpty(strF) || strF.equals(eVar.l())) {
                return;
            }
            eVar.a(strF);
        } catch (Throwable unused) {
            e.a();
        }
    }

    public static synchronized String b(Context context) {
        try {
            if (!TextUtils.isEmpty(f3953b)) {
                return f3953b;
            }
            String strK = k(context);
            if (!TextUtils.isEmpty(strK)) {
                f3953b = strK;
                return strK;
            }
            com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
            String strM = eVar.m();
            if (!TextUtils.isEmpty(strM)) {
                try {
                    String strF = e.f(strM);
                    if (!TextUtils.isEmpty(strF)) {
                        f3953b = strF;
                        return strF;
                    }
                } catch (Throwable unused) {
                    e.a();
                }
            }
            String strL = eVar.l();
            if (!TextUtils.isEmpty(strL)) {
                eVar.b(new String(Base64.encode(a.a("30212102dicudiab".getBytes(), strL.getBytes("UTF-8")), 10), "UTF-8"));
                f3953b = strL;
                return strL;
            }
            String strL2 = l(context);
            String strE = e(context);
            if (TextUtils.isEmpty(strE)) {
                strE = "0";
            }
            String str = strL2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + new StringBuffer(strE).reverse().toString();
            String str2 = new String(Base64.encode(a.a("30212102dicudiab".getBytes(), str.getBytes("UTF-8")), 10), "UTF-8");
            String strL3 = eVar.l();
            if (!TextUtils.isEmpty(strL3)) {
                f3953b = strL3;
                return strL3;
            }
            eVar.a(str);
            eVar.b(str2);
            f3953b = str;
            return str;
        } catch (Throwable unused2) {
            e.a();
            return "";
        }
    }

    public static String c(Context context) {
        try {
            com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
            String string = eVar.f3935b.getString("sgud", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            if (Build.VERSION.SDK_INT > 25) {
                return "";
            }
            String strE = e(context);
            String strF = f(context);
            if (TextUtils.isEmpty(strE) && TextUtils.isEmpty(strF)) {
                return "";
            }
            byte[] bytes = (strE + Constants.COLON_SEPARATOR + strF).getBytes();
            for (int i = 0; i < bytes.length; i++) {
                bytes[i] = (byte) (bytes[i] ^ 246);
            }
            String strA = q.a(bytes);
            if (TextUtils.isEmpty(strA)) {
                return "";
            }
            eVar.d.putString("sgud", strA);
            eVar.d.commit();
            return strA;
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    public static String d(Context context) {
        String string;
        try {
            String strF = f(context);
            try {
                string = Settings.System.getString(context.getContentResolver(), e.f("ARQJ8IArCy4jLSUJ6i4PbDdNue2ww1CwfUTDQn8F4ug="));
                try {
                    if (TextUtils.isEmpty(string)) {
                        string = e(context);
                    }
                } catch (Throwable unused) {
                    e.a();
                }
            } catch (Throwable unused2) {
                string = "";
            }
            String string2 = Settings.System.getString(context.getContentResolver(), e.f("FLI7RPHK558lhmIMdK5V18TV2libLOeHJlQPRa8lKBaxRs4pujQo1mXKtiCUFVkg"));
            if (TextUtils.isEmpty(string2)) {
                string2 = Settings.System.getString(context.getContentResolver(), a((e.f("q6R8gqLUgHDSsH6dbL27xN7Qr9sa0MxMqXTV66AWUUE=") + string + strF).getBytes(), true));
            }
            if (string2 == null) {
                return "";
            }
            String strE = e(context);
            if (TextUtils.isEmpty(strE)) {
                strE = "0";
            }
            return string2 + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + new StringBuffer(strE).reverse().toString();
        } catch (Throwable unused3) {
            return "";
        }
    }

    public static String e(Context context) {
        try {
            if ("com.baidu.input_huawei".equals(context.getPackageName())) {
                return "";
            }
            com.baidu.liantian.e eVar = new com.baidu.liantian.e(context);
            if (eVar.f3934a.getInt("appinv_sai", 0) != 0 && eVar.f3935b.getBoolean("s_a_pl", false)) {
                return com.baidu.liantian.h.a.a(context);
            }
            return "";
        } catch (Throwable unused) {
            e.a();
            return "";
        }
    }

    public static String f(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        return TextUtils.isEmpty(string) ? "" : string;
    }

    public static String g(Context context) {
        try {
            try {
                String string = Settings.System.getString(context.getContentResolver(), e.f("ARQJ8IArCy4jLSUJ6i4PbDdNue2ww1CwfUTDQn8F4ug="));
                if (TextUtils.isEmpty(string)) {
                    string = e(context);
                }
                String strE = e(context);
                if (TextUtils.isEmpty(strE)) {
                    strE = "0";
                }
                String string2 = new StringBuffer(strE).reverse().toString();
                String strA = a(string);
                if (TextUtils.isEmpty(strA)) {
                    return "";
                }
                return strA + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + string2;
            } catch (Throwable unused) {
                e.a();
            }
        } catch (Exception unused2) {
        }
        return "";
    }

    public static String h(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
                return displayMetrics.widthPixels + ProxyConfig.MATCH_ALL_SCHEMES + displayMetrics.heightPixels;
            }
            return displayMetrics.heightPixels + ProxyConfig.MATCH_ALL_SCHEMES + displayMetrics.widthPixels;
        } catch (Exception unused) {
            e.a();
            return "";
        }
    }

    public static String i(Context context) {
        String str = "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            String simOperatorName = telephonyManager.getSimOperatorName();
            try {
                return TextUtils.isEmpty(simOperatorName) ? "" : simOperatorName;
            } catch (Throwable unused) {
                str = simOperatorName;
            }
        } catch (Throwable unused2) {
        }
        e.a();
        return str;
    }

    public static String j(Context context) {
        String str = "";
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            String networkOperator = telephonyManager.getNetworkOperator();
            try {
                return TextUtils.isEmpty(networkOperator) ? "" : networkOperator;
            } catch (Throwable unused) {
                str = networkOperator;
            }
        } catch (Throwable unused2) {
        }
        e.a();
        return str;
    }

    private static String k(Context context) {
        ProviderInfo[] providerInfoArr;
        String str;
        Bundle bundleCall;
        try {
            try {
                providerInfoArr = context.getPackageManager().getPackageInfo(context.getPackageName(), 8).providers;
            } catch (Throwable unused) {
                e.a();
                providerInfoArr = null;
            }
        } catch (Throwable unused2) {
            e.a();
        }
        if (providerInfoArr != null && providerInfoArr.length > 0) {
            ContentResolver contentResolver = context.getContentResolver();
            for (String str2 : f3952a) {
                try {
                    str = new String(a.a("30212102dicudiab".getBytes(), Base64.decode(str2, 10), true), "UTF-8");
                } catch (Throwable unused3) {
                    e.a();
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    if ("liantian".equals(str)) {
                        return null;
                    }
                    try {
                        String str3 = "content://" + context.getPackageName() + "." + str + ".ac.provider";
                        for (ProviderInfo providerInfo : providerInfoArr) {
                            if (str3.contains(providerInfo.authority) && (bundleCall = contentResolver.call(Uri.parse(str3), "getRemoteZid", (String) null, (Bundle) null)) != null) {
                                String string = bundleCall.getString("_zid");
                                if (!TextUtils.isEmpty(string)) {
                                    return string;
                                }
                            }
                        }
                    } catch (Throwable unused4) {
                        e.a();
                    }
                }
            }
            return "";
        }
        return "";
    }

    private static String l(Context context) {
        String strE;
        String strF = "";
        try {
            strE = e(context);
        } catch (Throwable unused) {
            strE = "";
        }
        try {
            strF = f(context);
        } catch (Throwable unused2) {
            e.a();
        }
        return a((strE + strF + UUID.randomUUID().toString()).getBytes(), true);
    }

    public static String e() {
        return Build.VERSION.RELEASE;
    }

    public static String a(byte[] bArr, boolean z) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            messageDigest.reset();
            messageDigest.update(bArr);
            byte[] bArrDigest = messageDigest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (z) {
                    hexString = hexString.toUpperCase();
                }
                if (hexString.length() == 1) {
                    sb.append("0");
                }
                sb.append(hexString);
                sb.append("");
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException unused) {
            e.a();
            return null;
        }
    }

    public static String c() {
        return Build.MANUFACTURER;
    }

    public static String d() {
        return Build.MODEL;
    }

    private static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File(Environment.getExternalStorageDirectory(), e.f("u_lhldj5Nkwulw6YvIU2wr_ieZRcYQnQZ7zSlbUYnYY=") + HXBridgeUtil.SPLIT_MARK + e.f("u2fjUEpcZJL7IE6RlBqIRmFJW_FjZrNApjdMKDgt7FM="))));
            StringBuilder sb = new StringBuilder();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
                sb.append(HttpClient.NEWLINE);
            }
            bufferedReader.close();
            String[] strArrSplit = new String(a.a("30212102dicudiab", "30212102dicudiab", Base64.decode(sb.toString().getBytes(), 0))).split(ContainerUtils.KEY_VALUE_DELIMITER);
            return (strArrSplit != null && strArrSplit.length == 2 && str.equals(strArrSplit[0])) ? strArrSplit[1] : "";
        } catch (Exception unused) {
            e.a();
            return "";
        }
    }

    public static String b() {
        return Build.HARDWARE;
    }

    public static String a() {
        return Build.DISPLAY;
    }
}
