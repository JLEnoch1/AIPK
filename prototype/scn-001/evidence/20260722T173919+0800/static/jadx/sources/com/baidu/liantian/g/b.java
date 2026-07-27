package com.baidu.liantian.g;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.core.app.NotificationCompat;
import com.baidu.liantian.LiantianService;
import com.baidu.liantian.ac.U;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: loaded from: classes.dex */
public final class b {
    public static void a(Context context, int i, boolean z) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            Intent intent = new Intent("com.baidu.action.Liantian.VIEW");
            intent.setClass(context, LiantianService.class);
            intent.setPackage(context.getPackageName());
            intent.addCategory("com.baidu.category.liantian");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.putExtra("from_plugin_package", context.getPackageName());
            intent.putExtra("target_class", U.class.getCanonicalName());
            intent.putExtra("target_method", "handleWork");
            intent.putExtra(RemoteMessageConst.FROM, 2);
            PendingIntent service = PendingIntent.getService(context, 1001, intent, 134217728);
            long jCurrentTimeMillis = System.currentTimeMillis() + (i != 0 ? i != 1 ? i != 2 ? TTAdConstant.AD_MAX_EVENT_TIME : Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL : 180000L : 30000L);
            System.currentTimeMillis();
            com.baidu.liantian.b.a();
            try {
                alarmManager.cancel(service);
            } catch (Throwable th) {
                th.getMessage();
                com.baidu.liantian.b.c();
            }
            if (z) {
                return;
            }
            try {
                alarmManager.set(0, jCurrentTimeMillis, service);
            } catch (Throwable th2) {
                th2.getMessage();
                com.baidu.liantian.b.c();
            }
        } catch (Throwable unused) {
            e.a();
        }
    }
}
