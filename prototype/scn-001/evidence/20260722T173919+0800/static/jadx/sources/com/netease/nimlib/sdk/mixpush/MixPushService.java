package com.netease.nimlib.sdk.mixpush;

import android.content.Intent;
import com.netease.nimlib.apt.annotation.NIMService;
import com.netease.nimlib.sdk.InvocationFuture;
import com.netease.nimlib.sdk.settings.model.NoDisturbConfig;

/* JADX INFO: loaded from: classes4.dex */
@NIMService("第三方推送服务")
public interface MixPushService {
    InvocationFuture<Void> enable(boolean z);

    NoDisturbConfig getPushNoDisturbConfig();

    boolean isEnable();

    boolean isFCMIntent(Intent intent);

    boolean isPushNoDisturbConfigExist();

    boolean isPushShowNoDetail();

    String parseFCMPayload(Intent intent);

    InvocationFuture<Void> registerPush(boolean z);

    InvocationFuture<Void> setPushNoDisturbConfig(boolean z, String str, String str2);

    InvocationFuture<Void> setPushShowNoDetail(boolean z);
}
