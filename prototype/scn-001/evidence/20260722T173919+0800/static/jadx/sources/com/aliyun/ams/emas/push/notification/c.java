package com.aliyun.ams.emas.push.notification;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.media.RingtoneManager;
import android.os.Build;
import android.text.TextUtils;
import com.taobao.accs.utl.ALog;
import java.util.Random;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class c extends e {
    private static Random f;

    private static String e(String str) {
        try {
            Class<?>[] clsArr = {String.class};
            Object[] objArr = {str};
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return (String) cls.getDeclaredMethod("get", clsArr).invoke(cls, objArr);
        } catch (Throwable unused) {
            return "";
        }
    }

    private static boolean f() {
        try {
            String strE = e("ro.vivo.os.build.display.id");
            if (!Build.MANUFACTURER.equalsIgnoreCase(AgooConstants.MESSAGE_SYSTEM_SOURCE_VIVO) && !strE.startsWith("Funtouch")) {
                String strE2 = e("ro.iqoo.os.build.display.id");
                if (strE2 == null) {
                    return false;
                }
                if (TextUtils.isEmpty(strE2.trim())) {
                    return false;
                }
            }
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.aliyun.ams.emas.push.notification.e
    public Notification a(Context context) {
        int i;
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.icon;
        } catch (PackageManager.NameNotFoundException e) {
            ALog.e("BasicNotificationBuilder", "Get system icon error, package name not found, ", e, new Object[0]);
            i = R.drawable.stat_notify_chat;
        }
        Bitmap bitmapA = a(context.getResources().getDrawable(i));
        int i2 = Build.VERSION.SDK_INT;
        Notification.Builder builder = new Notification.Builder(context);
        builder.setContentTitle(a()).setContentText(b()).setSmallIcon(i).setVibrate(new long[]{100, 250, 100, 250, 100, 250}).setSound(RingtoneManager.getDefaultUri(2)).setPriority(c()).setAutoCancel(true).setLargeIcon(bitmapA).setWhen(System.currentTimeMillis()).setTicker("");
        if (!TextUtils.isEmpty(e())) {
            builder.setGroup(e());
        }
        builder.setShowWhen(true);
        if (i2 >= 26 && !TextUtils.isEmpty(d())) {
            builder.setChannelId(d());
        }
        if (f()) {
            builder.setGroupSummary(true);
            if (f == null) {
                f = new Random(System.currentTimeMillis());
            }
            builder.setGroup("group" + f.nextInt());
        } else {
            builder.setGroupSummary(false);
            builder.setGroup("group");
        }
        return builder.build();
    }

    private Bitmap a(Drawable drawable) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }
}
