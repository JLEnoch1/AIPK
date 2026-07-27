package defpackage;

import android.annotation.SuppressLint;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import androidx.annotation.StringRes;
import com.huawei.hms.push.constant.RemoteMessageConst;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"InlinedApi"})
public final class rk2 {
    public static void a(Context context, String str, @StringRes int i, @StringRes int i2, int i3) {
        if (p54.f25124a >= 26) {
            NotificationManager notificationManager = (NotificationManager) mf.e((NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION));
            NotificationChannel notificationChannel = new NotificationChannel(str, context.getString(i), i3);
            if (i2 != 0) {
                notificationChannel.setDescription(context.getString(i2));
            }
            notificationManager.createNotificationChannel(notificationChannel);
        }
    }
}
