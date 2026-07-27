package cn.sharesdk.framework;

import android.text.TextUtils;
import cn.sharesdk.framework.utils.SSDKLog;
import com.mob.MobSDK;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f2654a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f2655b;

    public static boolean a() {
        String appkey = MobSDK.getAppkey();
        if (f2654a || TextUtils.isEmpty(appkey)) {
            return false;
        }
        if (!TextUtils.isEmpty(f2655b)) {
            SSDKLog.b().d("CheckAppKeyDetermine whether successAppKey is equal to mobsdk.getappkey", new Object[0]);
            return appkey.equals(f2655b);
        }
        SSDKLog.b().d("CheckAppKeyAsynchronously verify the appkey", new Object[0]);
        new Thread() { // from class: cn.sharesdk.framework.a.1
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    b.a().b();
                } catch (Throwable th) {
                    SSDKLog.b().d("CheckAppKeyAsyn verify the appkey catch " + th, new Object[0]);
                }
            }
        }.start();
        return true;
    }
}
