package com.netease.nimlib.sdk.mixpush;

import android.content.Context;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public interface MixPushMessageHandler {
    boolean cleanMixPushNotifications(int i);

    boolean onNotificationClicked(Context context, Map<String, String> map);
}
