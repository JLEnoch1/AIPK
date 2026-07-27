package com.bytedance.sdk.openadsdk.core;

import android.os.Build;
import android.os.Bundle;
import com.bytedance.sdk.openadsdk.TTAdSdk;
import defpackage.ua5;
import java.lang.reflect.InvocationTargetException;
import java.util.function.Function;

/* JADX INFO: loaded from: classes3.dex */
public class AdSdkInitializerHolder {
    private static String MEDIATION_CLASS_NAME = "com.bytedance.sdk.gromore.init.DispatchAdSdkInitializerHolder";
    private static String PACKAGE_NAME = "com.byted.pangle";
    private static volatile Object mDispatchAdSdkInitializer;
    private static volatile cw mInitializer;

    private static Object getDispatchAdSdkInitializer(Bundle bundle, cw cwVar) {
        try {
            return Class.forName(MEDIATION_CLASS_NAME).getDeclaredMethod("getInstance", Bundle.class, cw.class).invoke(null, bundle, cwVar);
        } catch (ClassNotFoundException | IllegalAccessException | NoSuchMethodException | InvocationTargetException unused) {
            return null;
        }
    }

    public static Object getNewInstance(Bundle bundle) {
        if (Build.VERSION.SDK_INT < 24) {
            return null;
        }
        if (mInitializer == null) {
            synchronized (AdSdkInitializerHolder.class) {
                if (mInitializer == null) {
                    mInitializer = new cw(bundle);
                    mDispatchAdSdkInitializer = getDispatchAdSdkInitializer(bundle, mInitializer);
                }
            }
        }
        int sdkVersion = bundle.getInt("api_sdk_version", 0);
        if (sdkVersion == 0) {
            sdkVersion = getSdkVersion();
            com.bytedance.sdk.component.utils.vl.j("wzj,通过反射取apiSdkVersion值=".concat(String.valueOf(sdkVersion)));
            if (sdkVersion == 0) {
                return null;
            }
        }
        ua5.a().b(sdkVersion);
        return sdkVersion < 6803 ? mDispatchAdSdkInitializer != null ? new com.bytedance.sdk.openadsdk.i.xt.xt.xt((Function) mDispatchAdSdkInitializer) : new com.bytedance.sdk.openadsdk.i.xt.xt.j(mInitializer) : mDispatchAdSdkInitializer != null ? mDispatchAdSdkInitializer : mInitializer;
    }

    private static int getSdkVersion() {
        try {
            String str = TTAdSdk.BRANCH;
            return TTAdSdk.class.getField("SDK_VERSION_CODE").getInt(null);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            return 0;
        }
    }

    public static boolean hasDispatchAdSdkInitializer() {
        return mDispatchAdSdkInitializer != null;
    }

    public static boolean isSdkInitSuccess() {
        if (mInitializer != null) {
            return mInitializer.j();
        }
        return false;
    }
}
