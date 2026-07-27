package defpackage;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Properties;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public final class qo4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static a f25659a;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f25660a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f25661b;

        public String toString() {
            StringBuilder sbA = ko4.a("RomInfo{name=");
            sbA.append(this.f25660a);
            sbA.append(", version=");
            return com.icinfo.fastjson.parser.deserializer.a.a(sbA, this.f25661b, "}");
        }
    }

    public static a a() throws Throwable {
        String str;
        String lowerCase = "unknown";
        a aVar = f25659a;
        if (aVar != null) {
            return aVar;
        }
        f25659a = new a();
        try {
            str = Build.BRAND;
        } catch (Throwable unused) {
        }
        String lowerCase2 = !TextUtils.isEmpty(str) ? str.toLowerCase() : "unknown";
        try {
            String str2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str2)) {
                lowerCase = str2.toLowerCase();
            }
        } catch (Throwable unused2) {
        }
        if (c(lowerCase2, lowerCase, AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI)) {
            f25659a.f25660a = AgooConstants.MESSAGE_SYSTEM_SOURCE_HUAWEI;
            String strB = b("ro.build.version.emui");
            String[] strArrSplit = strB.split(HXBridgeUtil.UNDERLINE_STR);
            if (strArrSplit.length > 1) {
                f25659a.f25661b = strArrSplit[1];
            } else {
                f25659a.f25661b = strB;
            }
            return f25659a;
        }
        if (c(lowerCase2, lowerCase, AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO)) {
            a aVar2 = f25659a;
            aVar2.f25660a = AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO;
            aVar2.f25661b = b("ro.vivo.os.build.display.id");
            return f25659a;
        }
        if (c(lowerCase2, lowerCase, "xiaomi")) {
            a aVar3 = f25659a;
            aVar3.f25660a = "xiaomi";
            aVar3.f25661b = b("ro.build.version.incremental");
            return f25659a;
        }
        if (c(lowerCase2, lowerCase, AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO)) {
            a aVar4 = f25659a;
            aVar4.f25660a = AgooConstants.MESSAGE_SYSTEM_SOURCE_OPPO;
            aVar4.f25661b = b("ro.build.version.opporom");
            return f25659a;
        }
        a aVar5 = f25659a;
        aVar5.f25660a = lowerCase;
        aVar5.f25661b = b("");
        return f25659a;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0060 A[PHI: r1
      0x0060: PHI (r1v12 java.lang.String) = (r1v5 java.lang.String), (r1v7 java.lang.String), (r1v7 java.lang.String) binds: [B:27:0x005e, B:33:0x0085, B:36:0x008c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c8 A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #7 {all -> 0x00cd, blocks: (B:44:0x00c0, B:46:0x00c8), top: B:61:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d4 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00d5 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String b(String str) throws Throwable {
        String str2;
        String property;
        BufferedReader bufferedReader;
        String lowerCase = "";
        if (!TextUtils.isEmpty(str)) {
            BufferedReader bufferedReader2 = null;
            try {
                try {
                    bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                } catch (IOException unused) {
                }
                try {
                    property = bufferedReader.readLine();
                } catch (IOException unused2) {
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        bufferedReader2.close();
                    }
                    property = "";
                    if (TextUtils.isEmpty(property)) {
                    }
                    if (!TextUtils.isEmpty(lowerCase)) {
                        try {
                            str2 = Build.DISPLAY;
                            if (!TextUtils.isEmpty(str2)) {
                            }
                        } catch (Throwable unused3) {
                        }
                    }
                    if (!TextUtils.isEmpty(lowerCase)) {
                    }
                } catch (Throwable th) {
                    th = th;
                    bufferedReader2 = bufferedReader;
                    if (bufferedReader2 != null) {
                        try {
                            bufferedReader2.close();
                        } catch (IOException unused4) {
                        }
                    }
                    throw th;
                }
            } catch (IOException unused5) {
            } catch (Throwable th2) {
                th = th2;
            }
            if (property != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused6) {
                }
                if (TextUtils.isEmpty(property)) {
                    try {
                        Properties properties = new Properties();
                        properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
                        property = properties.getProperty(str, "");
                    } catch (Exception unused7) {
                        property = "";
                    }
                    if (TextUtils.isEmpty(property) && Build.VERSION.SDK_INT < 28) {
                        try {
                            Class<?> cls = Class.forName("android.os.SystemProperties");
                            lowerCase = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
                        } catch (Exception unused8) {
                        }
                    }
                } else {
                    lowerCase = property;
                }
            } else {
                bufferedReader.close();
                property = "";
                if (TextUtils.isEmpty(property)) {
                }
            }
        }
        if (!TextUtils.isEmpty(lowerCase) || lowerCase.equals("unknown")) {
            str2 = Build.DISPLAY;
            if (!TextUtils.isEmpty(str2)) {
                lowerCase = str2.toLowerCase();
            }
        }
        return !TextUtils.isEmpty(lowerCase) ? "unknown" : lowerCase;
    }

    public static boolean c(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }
}
