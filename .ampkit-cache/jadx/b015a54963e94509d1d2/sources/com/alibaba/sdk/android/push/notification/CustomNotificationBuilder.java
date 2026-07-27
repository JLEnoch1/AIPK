package com.alibaba.sdk.android.push.notification;

import android.R;
import android.app.Notification;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.alibaba.sdk.android.ams.common.logger.AmsLogger;
import com.alibaba.sdk.android.push.util.DownloadUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OptionalDataException;
import java.io.StreamCorruptedException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
public class CustomNotificationBuilder {
    public static final String NOTIFICATION_ICON_RES_TYPE = "drawable";
    public static final String NOTIFICATION_LARGE_ICON_FILE = "alicloud_notification_largeicon";
    public static final String NOTIFICATION_SMALL_ICON_FILE = "alicloud_notification_smallicon";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static AmsLogger f3596a = AmsLogger.getLogger("MPS:CustomNotificationBuilder");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static CustomNotificationBuilder f3597c = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, Object> f3598b;

    private CustomNotificationBuilder() {
        this.f3598b = null;
        this.f3598b = new HashMap();
    }

    private int a(Context context, b bVar) {
        int i;
        int iF = bVar.f();
        if (iF != 0) {
            return iF;
        }
        int iC = com.alibaba.sdk.android.push.common.global.b.c() != 0 ? com.alibaba.sdk.android.push.common.global.b.c() : context.getResources().getIdentifier(NOTIFICATION_SMALL_ICON_FILE, "drawable", context.getPackageName());
        try {
            i = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).applicationInfo.icon;
        } catch (PackageManager.NameNotFoundException e) {
            f3596a.e("Get system icon error, package name not found, ", e);
            i = R.drawable.stat_notify_chat;
        }
        return iC == 0 ? i : iC;
    }

    private Bitmap a(Drawable drawable) {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016d  */
    /* JADX WARN: Type inference failed for: r0v25, types: [android.app.Notification$Style] */
    /* JADX WARN: Type inference failed for: r0v27, types: [android.app.Notification$BigTextStyle] */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.app.Notification$BigPictureStyle] */
    /* JADX WARN: Type inference failed for: r12v0, types: [android.app.Notification$Builder] */
    /* JADX WARN: Type inference failed for: r20v0, types: [com.alibaba.sdk.android.push.notification.NotificationConfigure] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Notification b(Context context, b bVar, PushData pushData, NotificationConfigure notificationConfigure) {
        ?? BigPicture;
        int i;
        Uri uri;
        f3596a.d("building basic custom notification");
        int iS = bVar.s();
        String strT = bVar.t();
        String strU = bVar.u();
        String strW = bVar.w();
        String strA = bVar.a();
        Bitmap bitmapDownloadImage = !TextUtils.isEmpty(bVar.v()) ? DownloadUtil.downloadImage(context, bVar.v(), "big_picture") : null;
        Bitmap bitmapB = b(context, bVar);
        String strX = bVar.x();
        String strY = bVar.y();
        ?? builder = new Notification.Builder(context);
        builder.setContentTitle(bVar.b()).setContentText(bVar.c()).setSmallIcon(a(context, bVar)).setPriority(bVar.p()).setTicker("").setWhen(System.currentTimeMillis());
        if (bitmapB != null) {
            builder.setLargeIcon(bitmapB);
        }
        if (!TextUtils.isEmpty(strX)) {
            builder.setGroup(strX);
        } else if (!TextUtils.isEmpty(strY)) {
            builder.setGroup(strY);
        }
        if (iS == 1) {
            BigPicture = new Notification.BigTextStyle().bigText(strU);
            if (!TextUtils.isEmpty(strT)) {
                BigPicture.setBigContentTitle(strT);
            }
        } else {
            if (iS != 2) {
                if (iS == 3) {
                    Notification.InboxStyle inboxStyle = new Notification.InboxStyle();
                    try {
                        JSONArray jSONArray = new JSONArray(strW);
                        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                            inboxStyle.addLine(jSONArray.getString(i2));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                    }
                    if (!TextUtils.isEmpty(strT)) {
                        inboxStyle.setBigContentTitle(strT);
                    }
                    builder.setStyle(inboxStyle);
                }
                i = Build.VERSION.SDK_INT;
                builder.setShowWhen(true);
                if (i >= 26 && !TextUtils.isEmpty(bVar.q())) {
                    builder.setChannelId(bVar.q());
                }
                if (!TextUtils.isEmpty(strA)) {
                    if (strA.startsWith("android.resource://")) {
                        uri = Uri.parse(strA);
                    } else {
                        uri = Uri.parse(strA.startsWith("/raw/") ? "android.resource://" + context.getPackageName() + strA : "android.resource://" + context.getPackageName() + "/raw/" + strA);
                    }
                    builder.setSound(uri);
                }
                if (notificationConfigure != 0) {
                    notificationConfigure.configBuilder(builder, pushData);
                }
                if (!TextUtils.isEmpty(bVar.z())) {
                    String strZ = bVar.z();
                    for (Field field : Notification.class.getDeclaredFields()) {
                        if (field.getName().equals(strZ)) {
                            try {
                                builder.setCategory((String) field.get(null));
                            } catch (IllegalAccessException unused) {
                                f3596a.e("set category error: " + strZ);
                            }
                        }
                    }
                }
                return builder.build();
            }
            BigPicture = new Notification.BigPictureStyle().bigPicture(bitmapDownloadImage);
            if (!TextUtils.isEmpty(strT)) {
                BigPicture.setBigContentTitle(strT);
            }
            if (bitmapB != null) {
                BigPicture.bigLargeIcon(bitmapB);
            }
        }
        builder.setStyle(BigPicture);
        i = Build.VERSION.SDK_INT;
        builder.setShowWhen(true);
        if (i >= 26) {
            builder.setChannelId(bVar.q());
        }
        if (!TextUtils.isEmpty(strA)) {
        }
        if (notificationConfigure != 0) {
        }
        if (!TextUtils.isEmpty(bVar.z())) {
        }
        return builder.build();
    }

    private Bitmap b(Context context, b bVar) {
        Bitmap bitmapDownloadImage = !TextUtils.isEmpty(bVar.r()) ? DownloadUtil.downloadImage(context, bVar.r(), "image") : null;
        if (bitmapDownloadImage != null) {
            return bitmapDownloadImage;
        }
        if (com.alibaba.sdk.android.push.common.global.b.b() != null) {
            return com.alibaba.sdk.android.push.common.global.b.b();
        }
        int identifier = context.getResources().getIdentifier(NOTIFICATION_LARGE_ICON_FILE, "drawable", context.getPackageName());
        return identifier != 0 ? a(context.getResources().getDrawable(identifier)) : bitmapDownloadImage;
    }

    private Notification c(Context context, b bVar, PushData pushData, NotificationConfigure notificationConfigure) {
        int iK;
        int iN;
        Uri uri;
        String strA = bVar.a();
        f3596a.d("building advanced custom notification");
        if (bVar.j() == 0) {
            return null;
        }
        RemoteViews remoteViews = new RemoteViews(context.getPackageName(), bVar.j());
        remoteViews.setTextViewText(bVar.l(), bVar.b());
        remoteViews.setTextViewText(bVar.m(), bVar.c());
        if (bVar.n() != 0) {
            iK = bVar.k();
            iN = bVar.n();
        } else {
            iK = bVar.k();
            iN = R.drawable.stat_notify_chat;
        }
        remoteViews.setImageViewResource(iK, iN);
        String strX = bVar.x();
        String strY = bVar.y();
        int i = Build.VERSION.SDK_INT;
        Notification.Builder builder = new Notification.Builder(context);
        builder.setContent(remoteViews).setPriority(bVar.p()).setSmallIcon(a(context, bVar)).setTicker("").setWhen(System.currentTimeMillis());
        if (!TextUtils.isEmpty(strX)) {
            builder.setGroup(strX);
        } else if (!TextUtils.isEmpty(strY)) {
            builder.setGroup(strY);
        }
        builder.setShowWhen(true);
        if (i >= 26 && !TextUtils.isEmpty(bVar.q())) {
            builder.setChannelId(bVar.q());
        }
        if (!TextUtils.isEmpty(strA)) {
            if (strA.startsWith("android.resource://")) {
                uri = Uri.parse(strA);
            } else {
                uri = Uri.parse(strA.startsWith("/raw/") ? "android.resource://" + context.getPackageName() + strA : "android.resource://" + context.getPackageName() + "/raw/" + strA);
            }
            builder.setSound(uri);
        }
        if (notificationConfigure != null) {
            notificationConfigure.configBuilder(builder, pushData);
        }
        if (!TextUtils.isEmpty(bVar.z())) {
            String strZ = bVar.z();
            for (Field field : Notification.class.getDeclaredFields()) {
                if (field.getName().equals(strZ)) {
                    try {
                        builder.setCategory((String) field.get(null));
                    } catch (IllegalAccessException unused) {
                        f3596a.e("set category error: " + strZ);
                    }
                }
            }
        }
        return builder.build();
    }

    public static CustomNotificationBuilder getInstance() {
        if (f3597c == null) {
            f3597c = new CustomNotificationBuilder();
        }
        return f3597c;
    }

    public Notification a(Context context, b bVar, PushData pushData, NotificationConfigure notificationConfigure) {
        if (2 == bVar.g()) {
            return b(context, bVar, pushData, notificationConfigure);
        }
        if (3 == bVar.g()) {
            return c(context, bVar, pushData, notificationConfigure);
        }
        return null;
    }

    public BasicCustomPushNotification a(int i) {
        if (this.f3598b.containsKey(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i)) {
            f3596a.d("find custom notification from cache");
            return (BasicCustomPushNotification) this.f3598b.get(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i);
        }
        f3596a.d("do not find custom notification from cache, find it from SharedPreferences");
        BasicCustomPushNotification basicCustomPushNotification = null;
        String string = com.alibaba.sdk.android.ams.common.a.a.h().getString(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i, null);
        try {
            if (string == null) {
                f3596a.e("no corresponding custom notificaiton");
                return null;
            }
            try {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(URLDecoder.decode(string, "UTF-8").getBytes("ISO-8859-1"));
                ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
                BasicCustomPushNotification basicCustomPushNotification2 = (BasicCustomPushNotification) objectInputStream.readObject();
                try {
                    objectInputStream.close();
                    byteArrayInputStream.close();
                    f3596a.d(basicCustomPushNotification2.toString());
                    this.f3598b.put(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i, basicCustomPushNotification2);
                    return basicCustomPushNotification2;
                } catch (OptionalDataException e) {
                    e = e;
                    basicCustomPushNotification = basicCustomPushNotification2;
                    f3596a.e("get custom notification failed", e);
                    f3596a.d(basicCustomPushNotification.toString());
                    this.f3598b.put(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i, basicCustomPushNotification);
                    return basicCustomPushNotification;
                } catch (StreamCorruptedException e2) {
                    e = e2;
                    basicCustomPushNotification = basicCustomPushNotification2;
                    f3596a.e("get custom notification failed", e);
                    f3596a.d(basicCustomPushNotification.toString());
                    this.f3598b.put(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i, basicCustomPushNotification);
                    return basicCustomPushNotification;
                } catch (UnsupportedEncodingException e3) {
                    e = e3;
                    basicCustomPushNotification = basicCustomPushNotification2;
                    f3596a.e("get custom notification failed", e);
                    f3596a.d(basicCustomPushNotification.toString());
                    this.f3598b.put(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i, basicCustomPushNotification);
                    return basicCustomPushNotification;
                } catch (IOException e4) {
                    e = e4;
                    basicCustomPushNotification = basicCustomPushNotification2;
                    f3596a.e("get custom notification failed", e);
                    f3596a.d(basicCustomPushNotification.toString());
                    this.f3598b.put(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i, basicCustomPushNotification);
                    return basicCustomPushNotification;
                } catch (ClassNotFoundException e5) {
                    e = e5;
                    basicCustomPushNotification = basicCustomPushNotification2;
                    f3596a.e("get custom notification failed", e);
                    f3596a.d(basicCustomPushNotification.toString());
                    this.f3598b.put(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i, basicCustomPushNotification);
                    return basicCustomPushNotification;
                } catch (Throwable unused) {
                    basicCustomPushNotification = basicCustomPushNotification2;
                    f3596a.d(basicCustomPushNotification.toString());
                    this.f3598b.put(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i, basicCustomPushNotification);
                    return basicCustomPushNotification;
                }
            } catch (OptionalDataException e6) {
                e = e6;
            } catch (StreamCorruptedException e7) {
                e = e7;
            } catch (UnsupportedEncodingException e8) {
                e = e8;
            } catch (IOException e9) {
                e = e9;
            } catch (ClassNotFoundException e10) {
                e = e10;
            }
        } catch (Throwable unused2) {
        }
    }

    public boolean setCustomNotification(int i, BasicCustomPushNotification basicCustomPushNotification) {
        AmsLogger amsLogger;
        String str;
        boolean z = false;
        if (com.alibaba.sdk.android.ams.common.a.a.a() == null) {
            amsLogger = f3596a;
            str = "need init push first";
        } else if (i <= 0) {
            amsLogger = f3596a;
            str = "custom notification id must be an integer greater than 0";
        } else {
            if (basicCustomPushNotification != null) {
                SharedPreferences sharedPreferencesH = com.alibaba.sdk.android.ams.common.a.a.h();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    objectOutputStream.writeObject(basicCustomPushNotification);
                    String strEncode = URLEncoder.encode(byteArrayOutputStream.toString("ISO-8859-1"), "UTF-8");
                    objectOutputStream.close();
                    byteArrayOutputStream.close();
                    SharedPreferences.Editor editorEdit = sharedPreferencesH.edit();
                    editorEdit.putString(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i, strEncode);
                    editorEdit.commit();
                    z = true;
                } catch (IOException e) {
                    f3596a.e("get custom notification failed", e);
                }
                if (z) {
                    if (this.f3598b.containsKey(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i)) {
                        this.f3598b.remove(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i);
                    }
                    f3596a.d("save the notification to cache");
                    this.f3598b.put(BasicCustomPushNotification.CUSTOM_NOTIFICATION_TAG + i, basicCustomPushNotification);
                }
                return z;
            }
            amsLogger = f3596a;
            str = "notification cannot be null";
        }
        amsLogger.e(str);
        return false;
    }
}
