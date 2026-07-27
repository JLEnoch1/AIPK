package com.alibaba.sdk.android.push.huawei;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.sdk.android.push.impl.HuaweiMsgParseImpl;
import com.alibaba.sdk.android.push.register.ThirdPushManager;
import com.huawei.hms.aaid.HmsInstanceId;
import com.huawei.hms.push.HmsMessaging;
import com.huawei.hms.support.common.ActivityMgr;
import com.taobao.accs.utl.ALog;

/* JADX INFO: loaded from: classes.dex */
public class AppActivityLifecycleCallback implements Application.ActivityLifecycleCallbacks {
    private Application app;
    private String appId;

    public AppActivityLifecycleCallback(String str, Application application) {
        this.appId = str;
        this.app = application;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NonNull Activity activity, @Nullable Bundle bundle) {
        Application application = this.app;
        if (application != null) {
            application.unregisterActivityLifecycleCallbacks(this);
        }
        new Thread(new Runnable() { // from class: com.alibaba.sdk.android.push.huawei.AppActivityLifecycleCallback.1
            @Override // java.lang.Runnable
            public void run() {
                HmsInstanceId hmsInstanceId;
                try {
                    ALog.i("MPS:HuaWeiRegister", "register begin isChannel:" + HuaWeiRegister.isChannelRegister, new Object[0]);
                    ThirdPushManager.registerImpl(new HuaweiMsgParseImpl());
                    Activity currentActivity = ActivityMgr.INST.getCurrentActivity();
                    if (currentActivity != null && (hmsInstanceId = HmsInstanceId.getInstance(currentActivity)) != null) {
                        String token = hmsInstanceId.getToken(AppActivityLifecycleCallback.this.appId, HmsMessaging.DEFAULT_TOKEN_SCOPE);
                        if (TextUtils.isEmpty(token)) {
                            Log.e("HuaWeiRegister", "获取token为空");
                        } else {
                            Log.e("HuaWeiRegister", "token上报:" + token);
                            ThirdPushManager.reportToken(AppActivityLifecycleCallback.this.app, ThirdPushManager.ThirdPushReportKeyword.HUAWEI.thirdTokenKeyword, token, "5.3.0.304");
                        }
                    }
                } catch (Exception e) {
                    Log.e("HuaWeiRegister", "获取token为空" + e.toString());
                    e.printStackTrace();
                }
            }
        }).start();
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(@NonNull Activity activity, @NonNull Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(@NonNull Activity activity) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(@NonNull Activity activity) {
    }
}
