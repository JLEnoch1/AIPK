package com.alibaba.sdk.android.push.register;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.Log;
import com.alibaba.sdk.android.push.impl.OppoMsgParseImpl;
import com.alibaba.sdk.android.push.register.ThirdPushManager;
import com.alibaba.sdk.android.push.utils.SysUtils;
import defpackage.id1;
import defpackage.xe1;

/* JADX INFO: loaded from: classes.dex */
public class OppoRegister {
    public static final String TAG = "MPS:OPush";
    private static final String TOKEN = "OPPO_TOKEN";

    @SuppressLint({"StaticFieldLeak"})
    private static Context mContext;

    public static boolean register(Context context, String str, String str2) {
        Context applicationContext;
        Log.e(TAG, "oppo register");
        try {
            applicationContext = context.getApplicationContext();
            mContext = applicationContext;
        } catch (Throwable th) {
            Log.e(TAG, "register error " + th.toString() + " " + new Object[0]);
        }
        if (!SysUtils.isMainProcess(applicationContext)) {
            Log.i(TAG, "not in main process, return" + new Object[0] + "");
            return false;
        }
        Context context2 = mContext;
        id1.a(context2, (context2.getApplicationInfo().flags & 2) != 0);
        id1.a(mContext, true);
        if (!id1.b()) {
            Log.i(TAG, "not support oppo push " + new Object[0]);
            return false;
        }
        Log.e(TAG, "当前设备支持" + str + " " + str2);
        ThirdPushManager.registerImpl(new OppoMsgParseImpl());
        StringBuilder sb = new StringBuilder();
        sb.append("register oppo begin ");
        sb.append(new Object[0].toString());
        Log.i(TAG, sb.toString());
        id1.c(mContext, str, str2, new xe1() { // from class: com.alibaba.sdk.android.push.register.OppoRegister.1
            @Override // defpackage.xe1
            public void onGetNotificationStatus(int i, int i2) {
                Log.e(OppoRegister.TAG, "onGetNotificationStatus code=" + i + " status=" + i2 + " " + new Object[0]);
            }

            @Override // defpackage.xe1
            public void onGetPushStatus(int i, int i2) {
                Log.e(OppoRegister.TAG, "onGetPushStatus code=" + i + " status=" + i2 + " " + new Object[0]);
            }

            @Override // defpackage.xe1
            public void onRegister(int i, String str3) {
                Log.e(OppoRegister.TAG, "onRegister code=" + i + " regid=" + str3 + new Object[0]);
                if (i == 0) {
                    ThirdPushManager.reportToken(OppoRegister.mContext, ThirdPushManager.ThirdPushReportKeyword.OPPO.thirdTokenKeyword, str3, "2.1.0");
                } else {
                    ThirdPushManager.reportToken(OppoRegister.mContext, ThirdPushManager.ThirdPushReportKeyword.OPPO.thirdTokenKeyword, "", "2.1.0");
                }
            }

            @Override // defpackage.xe1
            public void onSetPushTime(int i, String str3) {
                Log.e(OppoRegister.TAG, "onSetPushTime code=" + i + " pushTime is " + str3 + " " + new Object[0]);
            }

            @Override // defpackage.xe1
            public void onUnRegister(int i) {
                Log.e(OppoRegister.TAG, "onUnRegister code=" + i + new Object[0]);
            }
        });
        Log.e(TAG, "register调用完毕");
        return true;
    }
}
