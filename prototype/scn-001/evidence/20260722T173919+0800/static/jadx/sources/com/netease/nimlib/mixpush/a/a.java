package com.netease.nimlib.mixpush.a;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.text.TextUtils;
import com.netease.nimlib.sdk.mixpush.MeiZuPushReceiver;
import com.netease.nimlib.sdk.mixpush.MiPushMessageReceiver;
import com.netease.nimlib.sdk.mixpush.VivoPushMessageReceiver;

/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static BroadcastReceiver f15417a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static boolean f15418b = false;

    public static MiPushMessageReceiver a(Context context) {
        a(context, 5, MiPushMessageReceiver.class);
        BroadcastReceiver broadcastReceiver = f15417a;
        if (broadcastReceiver instanceof MiPushMessageReceiver) {
            return (MiPushMessageReceiver) broadcastReceiver;
        }
        return null;
    }

    public static MeiZuPushReceiver b(Context context) {
        a(context, 7, MeiZuPushReceiver.class);
        BroadcastReceiver broadcastReceiver = f15417a;
        if (broadcastReceiver instanceof MeiZuPushReceiver) {
            return (MeiZuPushReceiver) broadcastReceiver;
        }
        return null;
    }

    public static VivoPushMessageReceiver c(Context context) {
        a(context, 9, VivoPushMessageReceiver.class);
        BroadcastReceiver broadcastReceiver = f15417a;
        if (broadcastReceiver instanceof VivoPushMessageReceiver) {
            return (VivoPushMessageReceiver) broadcastReceiver;
        }
        return null;
    }

    private static <T extends BroadcastReceiver> void a(Context context, int i, Class<T> cls) {
        if (f15418b) {
            return;
        }
        f15418b = true;
        String str = i != 5 ? i != 6 ? i != 7 ? i != 9 ? null : "com.vivo.pushclient.action.RECEIVE" : "com.meizu.flyme.push.intent.MESSAGE" : "com.huawei.android.push.intent.REGISTRATION" : "com.xiaomi.mipush.RECEIVE_MESSAGE";
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f15417a = new b().a(context, str, cls);
    }
}
