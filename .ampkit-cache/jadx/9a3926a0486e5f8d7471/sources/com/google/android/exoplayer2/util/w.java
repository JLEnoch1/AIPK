package com.google.android.exoplayer2.util;

import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static void a(Context context, String str, int i6, int i7, int i8) {
        if (s0.f4801a >= 26) {
            NotificationManager notificationManager = (NotificationManager) a.e((NotificationManager) context.getSystemService("notification"));
            v.a();
            NotificationChannel notificationChannelA = u.a(str, context.getString(i6), i8);
            if (i7 != 0) {
                notificationChannelA.setDescription(context.getString(i7));
            }
            notificationManager.createNotificationChannel(notificationChannelA);
        }
    }
}
