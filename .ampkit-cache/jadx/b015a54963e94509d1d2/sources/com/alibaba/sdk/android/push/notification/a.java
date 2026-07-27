package com.alibaba.sdk.android.push.notification;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.alibaba.sdk.android.ams.common.logger.AmsLogger;
import com.alibaba.sdk.android.push.util.DownloadUtil;
import java.lang.reflect.Field;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class a extends c {
    private static final AmsLogger o = AmsLogger.getLogger("MPS:BasicNotificationBuilder");

    private Bitmap a(Drawable drawable) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0216  */
    @Override // com.alibaba.sdk.android.push.notification.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Notification a(Context context, PushData pushData, NotificationConfigure notificationConfigure) {
        int i;
        int i2;
        StringBuilder sb;
        String string;
        Notification.Style style;
        Bitmap bitmapDownloadImage = !TextUtils.isEmpty(this.f) ? DownloadUtil.downloadImage(context, this.f, "image") : null;
        Bitmap bitmapDownloadImage2 = !TextUtils.isEmpty(this.j) ? DownloadUtil.downloadImage(context, this.j, "big_picture") : null;
        if (bitmapDownloadImage == null) {
            if (com.alibaba.sdk.android.push.common.global.b.b() != null) {
                bitmapDownloadImage = com.alibaba.sdk.android.push.common.global.b.b();
            } else {
                int identifier = context.getResources().getIdentifier(CustomNotificationBuilder.NOTIFICATION_LARGE_ICON_FILE, "drawable", context.getPackageName());
                if (identifier != 0) {
                    bitmapDownloadImage = a(context.getResources().getDrawable(identifier));
                }
            }
        }
        int iC = com.alibaba.sdk.android.push.common.global.b.c() != 0 ? com.alibaba.sdk.android.push.common.global.b.c() : context.getResources().getIdentifier(CustomNotificationBuilder.NOTIFICATION_SMALL_ICON_FILE, "drawable", context.getPackageName());
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.icon;
        } catch (PackageManager.NameNotFoundException e) {
            o.e("Get system icon error, package name not found, ", e);
            i = R.drawable.stat_notify_chat;
        }
        if (iC == 0) {
            iC = i;
        }
        String strE = e();
        String strF = f();
        Notification.Builder builder = new Notification.Builder(context);
        builder.setContentTitle(a()).setContentText(b()).setSmallIcon(iC).setPriority(c()).setWhen(System.currentTimeMillis()).setTicker("");
        if (bitmapDownloadImage != null) {
            builder.setLargeIcon(bitmapDownloadImage);
        }
        if (!TextUtils.isEmpty(strE)) {
            builder.setGroup(strE);
        } else if (!TextUtils.isEmpty(strF)) {
            builder.setGroup(strF);
        }
        int i3 = this.g;
        if (i3 != 1) {
            if (i3 == 2) {
                Notification.BigPictureStyle bigPictureStyleBigPicture = new Notification.BigPictureStyle().bigPicture(bitmapDownloadImage2);
                if (!TextUtils.isEmpty(this.h)) {
                    bigPictureStyleBigPicture.setBigContentTitle(this.h);
                }
                if (bitmapDownloadImage != null) {
                    bigPictureStyleBigPicture.bigLargeIcon(bitmapDownloadImage);
                }
                builder.setStyle(bigPictureStyleBigPicture);
            } else if (i3 == 3) {
                Notification.InboxStyle inboxStyle = new Notification.InboxStyle();
                try {
                    JSONArray jSONArray = new JSONArray(this.k);
                    for (int i4 = 0; i4 < jSONArray.length(); i4++) {
                        inboxStyle.addLine(jSONArray.getString(i4));
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                }
                style = inboxStyle;
                if (!TextUtils.isEmpty(this.h)) {
                    inboxStyle.setBigContentTitle(this.h);
                    style = inboxStyle;
                }
            }
            if (!TextUtils.isEmpty(this.e)) {
                if (this.e.startsWith("android.resource://")) {
                    string = this.e;
                } else {
                    if (this.e.startsWith("/raw/")) {
                        sb = new StringBuilder();
                        sb.append("android.resource://");
                        sb.append(context.getPackageName());
                    } else {
                        sb = new StringBuilder();
                        sb.append("android.resource://");
                        sb.append(context.getPackageName());
                        sb.append("/raw/");
                    }
                    sb.append(this.e);
                    string = sb.toString();
                }
                builder.setSound(Uri.parse(string));
            }
            i2 = Build.VERSION.SDK_INT;
            builder.setShowWhen(true);
            if (i2 >= 26 && !TextUtils.isEmpty(d())) {
                builder.setChannelId(d());
            }
            if (!TextUtils.isEmpty(g())) {
                String strG = g();
                o.d("category is: " + strG);
                for (Field field : Notification.class.getDeclaredFields()) {
                    if (field.getName().equals(strG)) {
                        try {
                            builder.setCategory((String) field.get(null));
                        } catch (IllegalAccessException unused) {
                            o.e("set category error: " + strG);
                        }
                    }
                }
            }
            if (notificationConfigure != null) {
                notificationConfigure.configBuilder(builder, pushData);
            }
            return builder.build();
        }
        Notification.BigTextStyle bigTextStyleBigText = new Notification.BigTextStyle().bigText(this.i);
        style = bigTextStyleBigText;
        if (!TextUtils.isEmpty(this.h)) {
            bigTextStyleBigText.setBigContentTitle(this.h);
            style = bigTextStyleBigText;
        }
        builder.setStyle(style);
        if (!TextUtils.isEmpty(this.e)) {
        }
        i2 = Build.VERSION.SDK_INT;
        builder.setShowWhen(true);
        if (i2 >= 26) {
            builder.setChannelId(d());
        }
        if (!TextUtils.isEmpty(g())) {
        }
        if (notificationConfigure != null) {
        }
        return builder.build();
    }

    @Override // com.alibaba.sdk.android.push.notification.c
    public Notification b(Context context, PushData pushData, NotificationConfigure notificationConfigure) {
        int i;
        String strE = e();
        String strF = f();
        if (TextUtils.isEmpty(strE) && TextUtils.isEmpty(strF)) {
            o.d("body group and emas group all empty");
            return null;
        }
        int iC = com.alibaba.sdk.android.push.common.global.b.c() != 0 ? com.alibaba.sdk.android.push.common.global.b.c() : context.getResources().getIdentifier(CustomNotificationBuilder.NOTIFICATION_SMALL_ICON_FILE, "drawable", context.getPackageName());
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.icon;
        } catch (PackageManager.NameNotFoundException e) {
            o.e("Get system icon error, package name not found, ", e);
            i = R.drawable.stat_notify_chat;
        }
        if (iC == 0) {
            iC = i;
        }
        Notification.Builder builder = new Notification.Builder(context);
        builder.setSmallIcon(iC);
        if (!TextUtils.isEmpty(g())) {
            String strG = g();
            for (Field field : Notification.class.getDeclaredFields()) {
                if (field.getName().equals(strG)) {
                    try {
                        builder.setCategory((String) field.get(null));
                    } catch (IllegalAccessException unused) {
                        o.e("set category error: " + strG);
                    }
                }
            }
        }
        if (!TextUtils.isEmpty(strE)) {
            builder.setGroup(strE);
        } else if (!TextUtils.isEmpty(strF)) {
            builder.setGroup(strF);
        }
        builder.setGroupSummary(true);
        Notification.InboxStyle inboxStyle = new Notification.InboxStyle();
        if (!TextUtils.isEmpty(this.k)) {
            try {
                JSONArray jSONArray = new JSONArray(this.k);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    inboxStyle.addLine(jSONArray.getString(i2));
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        builder.setStyle(inboxStyle);
        if (Build.VERSION.SDK_INT >= 26 && !TextUtils.isEmpty(d())) {
            builder.setChannelId(d());
        }
        return builder.build();
    }
}
