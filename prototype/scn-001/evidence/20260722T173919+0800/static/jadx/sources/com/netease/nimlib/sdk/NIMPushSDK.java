package com.netease.nimlib.sdk;

import com.netease.nimlib.sdk.mixpush.MixPushService;
import com.netease.nimlib.sdk.mixpush.MixPushServiceObserve;
import com.netease.nimlib.sdk.mixpush.QChatPushService;

/* JADX INFO: loaded from: classes4.dex */
public final class NIMPushSDK {
    private NIMPushSDK() {
    }

    public static MixPushService getMixPushService() {
        return (MixPushService) NIMClient.getService(MixPushService.class);
    }

    public static MixPushServiceObserve getMixPushServiceObserve() {
        return (MixPushServiceObserve) NIMClient.getService(MixPushServiceObserve.class);
    }

    public static QChatPushService getQChatPushService() {
        return (QChatPushService) NIMClient.getService(QChatPushService.class);
    }

    public static void main(String[] strArr) {
        System.out.println("Hello, NIM Android SDK!");
    }
}
