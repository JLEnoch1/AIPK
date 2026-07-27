package defpackage;

import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.huawei.hms.common.PackageConstants;
import com.ss.android.socialbase.downloader.xt.up;
import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* JADX INFO: loaded from: classes5.dex */
public class f95 {

    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            oi5.q();
            f95.a();
        }
    }

    private static class b implements InvocationHandler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Object f20738a;

        /* synthetic */ b(Object obj, a aVar) {
            this(obj);
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                if ("startActivity".contains(method.getName())) {
                    f95.e(objArr);
                }
            } catch (Throwable unused) {
            }
            return method.invoke(this.f20738a, objArr);
        }

        private b(Object obj) {
            this.f20738a = obj;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void a() {
        try {
            Field declaredField = Build.VERSION.SDK_INT < 26 ? Class.forName("android.app.ActivityManagerNative").getDeclaredField("gDefault") : Class.forName("android.app.ActivityManager").getDeclaredField("IActivityManagerSingleton");
            declaredField.setAccessible(true);
            a aVar = null;
            Object obj = declaredField.get(null);
            Field declaredField2 = Class.forName("android.util.Singleton").getDeclaredField("mInstance");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (obj2 == null) {
                return;
            }
            declaredField2.set(obj, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{Class.forName("android.app.IActivityManager")}, new b(obj2, aVar)));
        } catch (Throwable unused) {
        }
    }

    public static int b(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return 5;
        }
        return zy4.a(str, new File(str2));
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return zy4.f(new File(str));
    }

    public static void d() {
        if (ij5.f().optInt("hook", 0) != 1) {
            return;
        }
        mc5.c().e(new a(), ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT);
    }

    public static void e(Object[] objArr) {
        if (ij5.f().optInt("hook", 0) == 1 && (objArr[1] instanceof String)) {
            Object obj = objArr[2];
            if (obj instanceof Intent) {
                Intent intent = (Intent) obj;
                if ("android.intent.action.VIEW".equals(intent.getAction()) && up.j.equals(intent.getType())) {
                    if (oi5.p()) {
                        String strOptString = ij5.f().optString("hook_vivo_arg", "com.android.settings");
                        if ("null".equals(strOptString)) {
                            return;
                        }
                        objArr[1] = strOptString;
                        return;
                    }
                    if (!oi5.r()) {
                        if (oi5.h()) {
                            String strOptString2 = ij5.f().optString("hook_huawei_arg1", PackageConstants.SERVICES_PACKAGE_APPMARKET);
                            if (!"null".equals(strOptString2)) {
                                objArr[1] = strOptString2;
                            }
                            intent.putExtra("caller_package", ij5.f().optString("hook_huawei_arg2", PackageConstants.SERVICES_PACKAGE_APPMARKET));
                            return;
                        }
                        return;
                    }
                    String strOptString3 = ij5.f().optString("hook_kllk_arg1", "com." + up.cw + ".market");
                    if (!"null".equals(strOptString3)) {
                        objArr[1] = strOptString3;
                    }
                    String strOptString4 = ij5.f().optString("hook_kllk_arg2", "com.android.browser");
                    String strOptString5 = ij5.f().optString("hook_kllk_arg3", "m.store." + up.cw + "mobile.com");
                    intent.putExtra(up.cw + "_extra_pkg_name", strOptString4);
                    intent.putExtra("refererHost", strOptString5);
                    if (ij5.f().optInt("hook_kllk_arg4", 0) == 1) {
                        Intent intent2 = new Intent();
                        intent2.putExtra(up.cw + "_extra_pkg_name", strOptString4);
                        intent2.putExtra("refererHost", strOptString5);
                        intent.putExtra("android.intent.extra.INTENT", intent2);
                    }
                }
            }
        }
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            ApplicationInfo applicationInfo = ij5.getContext().getPackageManager().getApplicationInfo(str, 0);
            if (applicationInfo != null) {
                return applicationInfo.sourceDir;
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
