package com.netease.nimlib.l;

import android.annotation.TargetApi;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.media.AudioAttributes;
import android.net.Uri;
import android.text.TextUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.o.aa;
import com.netease.nimlib.o.w;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.msg.NotificationChannelProvider;

/* JADX INFO: loaded from: classes4.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f15356a = "Instant messages channel";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f15357b = "Instant messages notification";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f15358c = "No disturbing instant messages channel";
    private static String d = "No disturbing instant messages notification";
    private static String e = "Just ring  channel";
    private static String f = "Just ring instant messages notification";
    private static String g = "Just vibrate  channel";
    private static String h = "Just vibrate instant messages notification";

    public static String a(Context context) {
        if (aa.b(context)) {
            return "nim_message_channel_001";
        }
        return null;
    }

    public static String b(Context context) {
        if (aa.b(context)) {
            return "nim_message_channel_003";
        }
        return null;
    }

    public static String c(Context context) {
        if (aa.b(context)) {
            return "nim_message_channel_004";
        }
        return null;
    }

    public static String d(Context context) {
        if (aa.b(context)) {
            return "nim_message_channel_002";
        }
        return null;
    }

    public static void e(Context context) {
        if (aa.b(context)) {
            f(context);
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
            if (notificationManager != null) {
                if (notificationManager.getNotificationChannel("nim_message_channel_001") == null) {
                    notificationManager.createNotificationChannel(a());
                }
                if (notificationManager.getNotificationChannel("nim_message_channel_003") == null) {
                    notificationManager.createNotificationChannel(b());
                }
                if (notificationManager.getNotificationChannel("nim_message_channel_004") == null) {
                    notificationManager.createNotificationChannel(c());
                }
                if (notificationManager.getNotificationChannel("nim_message_channel_002") == null) {
                    notificationManager.createNotificationChannel(d());
                }
            }
        }
    }

    private static void f(Context context) {
        String language = context.getResources().getConfiguration().locale.getLanguage();
        if (language != null && language.endsWith("zh")) {
            f15356a = "消息通知";
            f15357b = "消息通知";
            f15358c = "免打扰消息通知";
            d = "免打扰消息通知";
            e = "仅响铃消息通知";
            f = "仅响铃消息通知";
            g = "仅震动消息通知";
            h = "仅震动消息通知";
        }
        com.netease.nimlib.log.c.b.a.N("language setting = " + language);
    }

    public static String a(Context context, boolean z, boolean z2, boolean z3, boolean z4) {
        NotificationChannelProvider notificationChannelProvider;
        if (!aa.b(context) || (notificationChannelProvider = com.netease.nimlib.c.f().notificationChannelProvider) == null) {
            return null;
        }
        com.netease.nimlib.log.c.b.a.N("before get custom channel id");
        String channelId = notificationChannelProvider.getChannelId(z, z2, z3, z4);
        com.netease.nimlib.log.c.b.a.N("get custom channel id: " + channelId);
        return w.a(channelId);
    }

    @TargetApi(26)
    private static NotificationChannel b() {
        NotificationChannel notificationChannel = new NotificationChannel("nim_message_channel_003", e, 3);
        notificationChannel.setDescription(f);
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig != null) {
            notificationChannel.enableVibration(false);
            if (!TextUtils.isEmpty(statusBarNotificationConfig.notificationSound)) {
                AudioAttributes.Builder builder = new AudioAttributes.Builder();
                builder.setUsage(8);
                notificationChannel.setSound(Uri.parse(statusBarNotificationConfig.notificationSound), builder.build());
            }
            if (statusBarNotificationConfig.ledARGB != -1) {
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(statusBarNotificationConfig.ledARGB);
            }
            notificationChannel.setShowBadge(statusBarNotificationConfig.showBadge);
        }
        com.netease.nimlib.log.c.b.a.N("create NIM message notification channel, id=nim_message_channel_003");
        return notificationChannel;
    }

    @TargetApi(26)
    private static NotificationChannel c() {
        NotificationChannel notificationChannel = new NotificationChannel("nim_message_channel_004", g, 3);
        notificationChannel.setDescription(h);
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig != null) {
            notificationChannel.enableVibration(true);
            notificationChannel.setSound(null, null);
            if (statusBarNotificationConfig.ledARGB != -1) {
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(statusBarNotificationConfig.ledARGB);
            }
            notificationChannel.setShowBadge(statusBarNotificationConfig.showBadge);
        }
        com.netease.nimlib.log.c.b.a.N("create NIM message notification channel, id=nim_message_channel_004");
        return notificationChannel;
    }

    @TargetApi(26)
    private static NotificationChannel d() {
        NotificationChannel notificationChannel = new NotificationChannel("nim_message_channel_002", f15358c, 2);
        notificationChannel.setDescription(d);
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig != null) {
            notificationChannel.enableVibration(false);
            notificationChannel.setSound(null, null);
            if (statusBarNotificationConfig.ledARGB != -1) {
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(statusBarNotificationConfig.ledARGB);
            }
            notificationChannel.setShowBadge(statusBarNotificationConfig.showBadge);
        }
        com.netease.nimlib.log.c.b.a.N("create NIM no disturbing message notification channel, id=nim_message_channel_002");
        return notificationChannel;
    }

    @TargetApi(26)
    private static NotificationChannel a() {
        NotificationChannel notificationChannel = new NotificationChannel("nim_message_channel_001", f15356a, 3);
        notificationChannel.setDescription(f15357b);
        StatusBarNotificationConfig statusBarNotificationConfig = com.netease.nimlib.c.f().statusBarNotificationConfig;
        if (statusBarNotificationConfig != null) {
            notificationChannel.enableVibration(true);
            if (!TextUtils.isEmpty(statusBarNotificationConfig.notificationSound)) {
                AudioAttributes.Builder builder = new AudioAttributes.Builder();
                builder.setUsage(8);
                notificationChannel.setSound(Uri.parse(statusBarNotificationConfig.notificationSound), builder.build());
            }
            if (statusBarNotificationConfig.ledARGB != -1) {
                notificationChannel.enableLights(true);
                notificationChannel.setLightColor(statusBarNotificationConfig.ledARGB);
            }
            notificationChannel.setShowBadge(statusBarNotificationConfig.showBadge);
        }
        com.netease.nimlib.log.c.b.a.N("create NIM message notification channel, id=nim_message_channel_001");
        return notificationChannel;
    }
}
