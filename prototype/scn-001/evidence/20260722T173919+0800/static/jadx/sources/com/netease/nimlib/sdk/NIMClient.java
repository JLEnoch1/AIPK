package com.netease.nimlib.sdk;

import android.content.Context;
import android.util.Log;
import com.netease.nimlib.c;
import com.netease.nimlib.e;
import com.netease.nimlib.i.a.a.a;
import com.netease.nimlib.j;
import com.netease.nimlib.l;
import com.netease.nimlib.sdk.auth.LoginInfo;
import com.netease.nimlib.sdk.msg.model.CaptureDeviceInfoConfig;
import com.netease.nimlib.sdk.util.NIMUtil;
import com.netease.nimlib.sdk.util.api.RequestResult;

/* JADX INFO: loaded from: classes4.dex */
public class NIMClient {
    public static final String TAG = "NIMClient";

    public static void config(Context context, LoginInfo loginInfo, SDKOptions sDKOptions) {
        Log.i(TAG, "NIMClient config");
        c.a(context, loginInfo, sDKOptions);
        if (NIMUtil.isMainProcessPure(context) > 0) {
            j.a(2);
        }
    }

    public static String getAppKey() {
        try {
            String strD = c.d();
            return strD == null ? "" : strD;
        } catch (Exception unused) {
            return "";
        }
    }

    public static String getCurrentAccount() {
        String strB = e.b();
        return strB == null ? "" : strB;
    }

    public static ModeCode getMode() {
        return l.e();
    }

    public static String getSDKVersion() {
        return "10.2.6-beta";
    }

    public static String getSdkStorageDirPath() {
        return com.netease.nimlib.o.b.c.a();
    }

    public static <T> T getService(Class<T> cls) {
        return (T) e.a(cls);
    }

    public static StatusCode getStatus() {
        return l.c();
    }

    public static void init(Context context, LoginInfo loginInfo, SDKOptions sDKOptions) {
        Log.i(TAG, "NIMClient init");
        c.a(context, loginInfo, sDKOptions);
        if (NIMUtil.isMainProcess(context)) {
            c.a();
        }
    }

    public static void initDelay(Context context, LoginInfo loginInfo, SDKOptions sDKOptions) {
        Log.i(TAG, "NIMClient initDelay");
        if (NIMUtil.isMainProcess(context)) {
            c.a(context, loginInfo, sDKOptions, true, true);
            c.a();
        }
    }

    public static void initSDK() {
        Log.i(TAG, "NIMClient initSDK");
        c.a();
    }

    public static void initV2(Context context, SDKOptions sDKOptions) {
        Log.i(TAG, "NIMClient initDelay");
        c.a(context, null, sDKOptions, false, true, true);
        c.a();
    }

    public static <T> RequestResult<T> syncRequest(InvocationFuture<T> invocationFuture, long j) {
        return a.a(invocationFuture, j);
    }

    public static void toggleNotification(boolean z) {
        e.b(z);
    }

    public static void toggleRevokeMessageNotification(boolean z) {
        e.c(z);
    }

    public static void updateCaptureDeviceInfoOption(CaptureDeviceInfoConfig captureDeviceInfoConfig) {
        e.a(captureDeviceInfoConfig);
    }

    public static void updateStatusBarNotificationConfig(StatusBarNotificationConfig statusBarNotificationConfig) {
        e.a(statusBarNotificationConfig);
    }

    public static void updateStrings(NimStrings nimStrings) {
        e.a(nimStrings);
    }

    public static void updateTokenSceneConfig(NosTokenSceneConfig nosTokenSceneConfig) {
        e.a(nosTokenSceneConfig);
    }

    public static <T> RequestResult<T> syncRequest(InvocationFuture<T> invocationFuture) {
        return a.a(invocationFuture, 30000L);
    }
}
