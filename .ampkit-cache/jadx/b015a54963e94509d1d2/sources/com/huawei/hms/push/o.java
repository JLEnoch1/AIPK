package com.huawei.hms.push;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.android.HwBuildEx;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.ResourceLoaderUtil;
import org.android.agoo.message.MessageService;

/* JADX INFO: loaded from: classes4.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f12479a;

    public static synchronized void a(Context context, k kVar) {
        int iHashCode;
        int iHashCode2;
        int i;
        int iHashCode3;
        if (context == null || kVar == null) {
            return;
        }
        HMSLog.d("PushSelfShowLog", "showNotification, the msg id = " + kVar.p());
        if (f12479a == 0) {
            f12479a = (context.getPackageName() + System.currentTimeMillis()).hashCode();
        }
        if (TextUtils.isEmpty(kVar.l())) {
            String strQ = kVar.q();
            if (!TextUtils.isEmpty(strQ)) {
                int iHashCode4 = strQ.hashCode();
                kVar.a(iHashCode4);
                HMSLog.d("PushSelfShowLog", "notification msgTag = " + iHashCode4);
            }
            if (kVar.s() != -1) {
                iHashCode = kVar.s();
                iHashCode2 = (kVar.k() + System.currentTimeMillis()).hashCode();
                i = iHashCode2 + 1;
                iHashCode3 = (kVar.s() + kVar.k() + context.getPackageName()).hashCode();
            } else {
                iHashCode = f12479a + 1;
                iHashCode2 = iHashCode + 1;
                i = iHashCode2 + 1;
                iHashCode3 = i + 1;
                f12479a = iHashCode3;
            }
        } else {
            iHashCode = (kVar.l() + kVar.k()).hashCode();
            iHashCode2 = f12479a + 1;
            i = iHashCode2 + 1;
            f12479a = i;
            iHashCode3 = (kVar.l() + kVar.k() + context.getPackageName()).hashCode();
        }
        HMSLog.d("PushSelfShowLog", "notifyId:" + iHashCode + ",openNotifyId:" + iHashCode2 + ",delNotifyId:" + i + ",alarmNotifyId:" + iHashCode3);
        int[] iArr = new int[4];
        iArr[0] = iHashCode;
        iArr[1] = iHashCode2;
        iArr[2] = i;
        if (kVar.f() <= 0) {
            iHashCode3 = 0;
        }
        iArr[3] = iHashCode3;
        Notification notificationA = q.a() ? a(context, kVar, iArr) : null;
        NotificationManager notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
        if (notificationManager != null && notificationA != null) {
            if (Build.VERSION.SDK_INT >= 26) {
                notificationManager.createNotificationChannel(new NotificationChannel("HwPushChannelID", context.getString(ResourceLoaderUtil.getStringId("hms_push_channel")), 3));
            }
            notificationManager.notify(iHashCode, notificationA);
            d(context, kVar, iArr);
            e.a(context, kVar.p(), kVar.b(), MessageService.MSG_DB_COMPLETE);
        }
    }

    public static PendingIntent b(Context context, k kVar, int[] iArr) {
        Intent intentA = a(context, kVar, iArr, "2", 268435456);
        return Build.VERSION.SDK_INT >= 23 ? PendingIntent.getBroadcast(context, iArr[2], intentA, TTAdConstant.KEY_CLICK_AREA) : PendingIntent.getBroadcast(context, iArr[2], intentA, 134217728);
    }

    public static PendingIntent c(Context context, k kVar, int[] iArr) {
        Intent intentA = a(context, kVar, iArr, "1", 268435456);
        return Build.VERSION.SDK_INT >= 23 ? PendingIntent.getBroadcast(context, iArr[1], intentA, TTAdConstant.KEY_CLICK_AREA) : PendingIntent.getBroadcast(context, iArr[1], intentA, 134217728);
    }

    public static void d(Context context, k kVar, int[] iArr) {
        HMSLog.i("PushSelfShowLog", "setAutoClear time is: " + kVar.f());
        if (kVar.f() <= 0) {
            return;
        }
        a(context, a(context, kVar, iArr, "-1", 32), kVar.f(), iArr[3]);
    }

    @SuppressLint({"NewApi"})
    public static void b(Context context, Notification.Builder builder, k kVar) {
        if ("com.huawei.android.pushagent".equals(context.getPackageName())) {
            Bundle bundle = new Bundle();
            String strK = kVar.k();
            if (TextUtils.isEmpty(strK)) {
                return;
            }
            bundle.putString("hw_origin_sender_package_name", strK);
            builder.setExtras(bundle);
        }
    }

    public static void c(k kVar, Notification.Builder builder) {
        builder.setTicker(kVar.x());
    }

    public static void b(k kVar, Notification.Builder builder) {
        String strT = kVar.t();
        if (TextUtils.isEmpty(strT)) {
            return;
        }
        builder.setSubText(strT);
    }

    public static void b(Context context, k kVar, Notification.Builder builder) {
        String strU;
        if (TextUtils.isEmpty(kVar.u())) {
            strU = context.getResources().getString(context.getApplicationInfo().labelRes);
        } else {
            strU = kVar.u();
        }
        String strJ = kVar.j();
        builder.setContentTitle(strU);
        builder.setContentText(strJ);
    }

    public static Intent a(Context context, k kVar, int[] iArr, String str, int i) {
        Intent intent = new Intent("com.huawei.intent.action.PUSH_DELAY_NOTIFY");
        intent.putExtra("selfshow_info", kVar.o()).putExtra("selfshow_token", kVar.y()).putExtra("selfshow_event_id", str).putExtra("selfshow_notify_id", iArr[0]).putExtra("selfshow_auto_clear_id", iArr[3]).setPackage(context.getPackageName()).setFlags(i);
        return intent;
    }

    public static Notification a(Context context, k kVar, int[] iArr) {
        Notification.Builder builder = new Notification.Builder(context);
        if (m.a(kVar) == n.STYLE_BIGTEXT) {
            m.a(builder, kVar.g(), kVar);
        }
        l.a(context, builder, kVar);
        b(kVar, builder);
        b(context, kVar, builder);
        a(context, kVar, builder);
        a(builder);
        a(kVar, builder);
        c(kVar, builder);
        builder.setContentIntent(c(context, kVar, iArr));
        builder.setDeleteIntent(b(context, kVar, iArr));
        if (Build.VERSION.SDK_INT >= 26) {
            builder.setChannelId("HwPushChannelID");
        }
        b(context, builder, kVar);
        a(context, builder, kVar);
        return builder.build();
    }

    @SuppressLint({"NewApi"})
    public static void a(Context context, Notification.Builder builder, k kVar) {
        if (HwBuildEx.VERSION.EMUI_SDK_INT < 11 || !q.a(context)) {
            return;
        }
        Bundle bundle = new Bundle();
        String strK = kVar.k();
        HMSLog.i("PushSelfShowLog", "the package name of notification is:" + strK);
        if (!TextUtils.isEmpty(strK)) {
            String strA = q.a(context, strK);
            HMSLog.i("PushSelfShowLog", "the app name is:" + strA);
            if (strA != null) {
                bundle.putCharSequence("android.extraAppName", strA);
            }
        }
        builder.setExtras(bundle);
    }

    public static void a(Context context, Intent intent, long j, int i) {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append("enter setDelayAlarm(intent:");
            sb.append(intent.toURI());
            sb.append(" interval:");
            sb.append(j);
            sb.append("ms, context:");
            sb.append(context);
            HMSLog.d("PushSelfShowLog", sb.toString());
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            if (alarmManager != null) {
                alarmManager.set(0, System.currentTimeMillis() + j, PendingIntent.getBroadcast(context, i, intent, 134217728));
            }
        } catch (Exception e) {
            HMSLog.w("PushSelfShowLog", "set DelayAlarm error." + e.toString());
        }
    }

    public static void a(Context context, k kVar, Notification.Builder builder) {
        Bitmap bitmapA = l.a(context, kVar);
        if (bitmapA != null) {
            builder.setLargeIcon(bitmapA);
        }
    }

    public static void a(Notification.Builder builder) {
        builder.setShowWhen(true);
        builder.setWhen(System.currentTimeMillis());
    }

    public static void a(k kVar, Notification.Builder builder) {
        builder.setAutoCancel(kVar.e() == 1);
        builder.setOngoing(false);
    }
}
