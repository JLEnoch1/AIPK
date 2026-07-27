package defpackage;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import android.text.TextUtils;
import com.litepal_n.crud.LitePalSupport;
import com.umeng.analytics.pro.f;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Iterator;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: loaded from: classes.dex */
public final class t54 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f26395a = new a(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Boolean f26396b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f26397c;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final String a(Context context) {
            pn1.f(context, f.X);
            String strB = cb4.b(context);
            if (TextUtils.isEmpty(strB)) {
                return AnalyticsConstants.SDK_TYPE;
            }
            pn1.c(strB);
            return strB;
        }

        public final String b(Application application) {
            pn1.f(application, "application");
            if (t54.f26397c != null) {
                return t54.f26397c;
            }
            try {
                Object systemService = application.getSystemService("activity");
                pn1.d(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
                for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : ((ActivityManager) systemService).getRunningAppProcesses()) {
                    if (runningAppProcessInfo.pid == Process.myPid()) {
                        t54.f26397c = runningAppProcessInfo.processName;
                        return t54.f26397c;
                    }
                }
                return "";
            } catch (Exception e) {
                e.printStackTrace();
                return "";
            }
        }

        public final String c(Context context) {
            pn1.f(context, f.X);
            try {
                PackageInfo packageInfo = context.getPackageManager().getPackageInfo("com.google.android.webview", 0);
                return packageInfo.versionName + '_' + packageInfo.versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                return "unknown";
            }
        }

        public final boolean d(Application application) {
            pn1.f(application, "application");
            if (t54.f26396b == null) {
                t54.f26396b = Boolean.valueOf(pn1.a(application.getPackageName(), b(application)));
            }
            Boolean bool = t54.f26396b;
            pn1.c(bool);
            return bool.booleanValue();
        }

        public final String e(String str) {
            pn1.f(str, "text");
            try {
                return h(str);
            } catch (Exception e) {
                e.printStackTrace();
                return str;
            }
        }

        public final String f(String str) {
            m12 m12VarFind$default;
            if (str == null || (m12VarFind$default = Regex.find$default(new Regex("\\d{19}"), str, 0, 2, null)) == null) {
                return null;
            }
            return m12VarFind$default.getValue();
        }

        public final int g(String str) {
            pn1.f(str, "version");
            Iterator it = StringsKt__StringsKt.i0(str, new String[]{"."}, false, 0, 6, null).iterator();
            int i = 0;
            while (it.hasNext()) {
                i = (Integer.parseInt((String) it.next()) + i) * 100;
            }
            return i * 10;
        }

        public final String h(String str) throws NoSuchAlgorithmException {
            pn1.f(str, "text");
            MessageDigest messageDigest = MessageDigest.getInstance(LitePalSupport.MD5);
            byte[] bytes = str.getBytes(hw.f22010b);
            pn1.e(bytes, "this as java.lang.String).getBytes(charset)");
            byte[] bArrDigest = messageDigest.digest(bytes);
            StringBuilder sb = new StringBuilder();
            pn1.e(bArrDigest, "digests");
            for (byte b2 : bArrDigest) {
                String hexString = Integer.toHexString(b2 & 255);
                if (hexString.length() < 2) {
                    sb.append(0);
                }
                sb.append(hexString);
            }
            String string = sb.toString();
            pn1.e(string, "stringBuilder.toString()");
            return string;
        }
    }
}
