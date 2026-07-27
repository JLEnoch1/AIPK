package com.netease.nimlib.mixpush.mi;

import android.content.Context;
import com.xiaomi.mipush.sdk.MiPushClient;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* JADX INFO: loaded from: classes4.dex */
public class c implements com.netease.nimlib.mixpush.c.b {
    @Override // com.netease.nimlib.mixpush.c.b
    public boolean clearNotification(Context context) {
        com.netease.nimlib.log.b.l("clear mi push notification");
        try {
            MiPushClient.clearNotification(context);
            return true;
        } catch (Throwable unused) {
            com.netease.nimlib.log.b.l("not found MiPushClient class");
            return false;
        }
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void onNotificationClick(Context context, Object obj) {
        com.netease.nimlib.log.b.l("mi push on notification click");
        com.netease.nimlib.mixpush.c.d.a(context, ((MiPushMessage) obj).getExtra(), d.a());
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void onToken(String str) {
        com.netease.nimlib.log.b.l("mi push on token:" + str);
        a.c().b();
        com.netease.nimlib.mixpush.c.d.a(5, str);
    }

    @Override // com.netease.nimlib.mixpush.c.b
    public void register(Context context, String str, String str2, String str3) {
        com.netease.nimlib.log.b.l("register mi push");
        a.c().a();
        MiPushClient.registerPush(context, str, str2);
    }
}
