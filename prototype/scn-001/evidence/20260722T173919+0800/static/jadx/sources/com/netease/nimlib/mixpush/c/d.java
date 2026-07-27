package com.netease.nimlib.mixpush.c;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.netease.nimlib.mixpush.j;
import com.netease.nimlib.mixpush.m;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.StatusBarNotificationConfig;
import com.netease.nimlib.sdk.mixpush.MixPushMessageHandler;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f15429a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f15430b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f15431c;
    private static m d;

    public static b a(int i) {
        if (f15430b != i || f15429a == null) {
            f15429a = c.a(i);
            f15430b = i;
        }
        return f15429a;
    }

    private static ComponentName b(Context context) {
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        ComponentName component = launchIntentForPackage == null ? null : launchIntentForPackage.getComponent();
        SDKOptions sDKOptionsG = com.netease.nimlib.c.g();
        if (sDKOptionsG == null) {
            return component;
        }
        StatusBarNotificationConfig statusBarNotificationConfig = sDKOptionsG.statusBarNotificationConfig;
        Class<? extends Activity> cls = statusBarNotificationConfig != null ? statusBarNotificationConfig.notificationEntrance : null;
        return cls != null ? new ComponentName(context, cls) : component;
    }

    public static void a(Context context, int i) {
        try {
            com.netease.nimlib.mixpush.b.b bVarB = com.netease.nimlib.mixpush.b.b(i);
            if (bVarB == null) {
                com.netease.nimlib.log.b.l("register mix push failed, as registration is null, push type = " + i);
                return;
            }
            f15431c++;
            a(i).register(context, bVarB.f15427b, bVarB.f15428c, bVarB.d);
        } catch (Throwable th) {
            com.netease.nimlib.log.b.l("register push exception " + th);
        }
    }

    public static void b(Context context, int i) {
        com.netease.nimlib.log.b.l("clear push notification type = " + i);
        try {
            if (a(i).clearNotification(context)) {
                return;
            }
            MixPushMessageHandler mixPushMessageHandlerB = com.netease.nimlib.mixpush.b.b();
            if (mixPushMessageHandlerB != null ? mixPushMessageHandlerB.cleanMixPushNotifications(i) : false) {
                return;
            }
            ((NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION)).cancelAll();
        } catch (Throwable unused) {
            com.netease.nimlib.log.b.l("clear push notification exception");
        }
    }

    public static void a(Context context) {
        Iterator<Integer> it = e.a(context).iterator();
        while (it.hasNext()) {
            a(context, it.next().intValue());
        }
    }

    public static void a(Context context, int i, m mVar) {
        try {
            com.netease.nimlib.mixpush.b.b bVarB = com.netease.nimlib.mixpush.b.b(i);
            if (bVarB == null) {
                com.netease.nimlib.log.b.l("register mix push failed, as registration is null, push type = " + i);
                if (mVar != null) {
                    mVar.a(null);
                    return;
                }
                return;
            }
            f15431c++;
            d = mVar;
            a(i).register(context, bVarB.f15427b, bVarB.f15428c, bVarB.d);
        } catch (Throwable th) {
            com.netease.nimlib.log.b.l("register push exception " + th);
        }
    }

    public static void a(Context context, m mVar) {
        Iterator<Integer> it = e.a(context).iterator();
        while (it.hasNext()) {
            a(context, it.next().intValue(), mVar);
        }
    }

    public static void a(int i, String str) {
        com.netease.nimlib.log.b.o("MixPushPlatforms pushType = " + i + ",onToken = " + str);
        int i2 = f15431c;
        if (i2 <= 0) {
            return;
        }
        f15431c = i2 - 1;
        if (!com.netease.nimlib.mixpush.e.a(new com.netease.nimlib.mixpush.b.a(i, com.netease.nimlib.mixpush.b.c(i), str))) {
            com.netease.nimlib.mixpush.b.a aVarD = com.netease.nimlib.mixpush.e.d();
            j.a(aVarD);
            m mVar = d;
            if (mVar != null) {
                mVar.a(aVarD);
                d = null;
                return;
            } else {
                com.netease.nimlib.mixpush.c cVarA = com.netease.nimlib.mixpush.e.a();
                if (cVarA != null) {
                    cVarA.a(aVarD);
                    return;
                }
                return;
            }
        }
        com.netease.nimlib.mixpush.b.a aVarD2 = com.netease.nimlib.mixpush.e.d();
        j.a(aVarD2);
        m mVar2 = d;
        if (mVar2 != null) {
            mVar2.a(aVarD2);
            d = null;
        } else {
            com.netease.nimlib.mixpush.e.b(aVarD2);
        }
    }

    public static void a(Context context, Map<String, String> map, Set<String> set) {
        try {
            Map<String, String> mapA = a(map, set);
            if (context == null) {
                return;
            }
            MixPushMessageHandler mixPushMessageHandlerB = com.netease.nimlib.mixpush.b.b();
            if (mixPushMessageHandlerB == null || !mixPushMessageHandlerB.onNotificationClicked(context, mapA)) {
                Intent intent = new Intent();
                intent.setComponent(b(context));
                intent.addFlags(603979776);
                intent.setAction("android.intent.action.VIEW");
                intent.addFlags(268435456);
                if (mapA != null) {
                    for (Map.Entry<String, String> entry : mapA.entrySet()) {
                        intent.putExtra(entry.getKey(), entry.getValue());
                    }
                }
                context.startActivity(intent);
            }
        } catch (Throwable th) {
            com.netease.nimlib.log.b.l("mix push onNotificationClicked exception " + th);
        }
    }

    private static Map<String, String> a(Map<String, String> map, Set<String> set) {
        if (map == null) {
            return null;
        }
        for (String str : set) {
            if (str != null && map.containsKey(str)) {
                map.remove(str);
            }
        }
        return map;
    }
}
