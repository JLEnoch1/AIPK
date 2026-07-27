package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.ActivityManager;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.aliyun.ams.emas.push.AgooMessageReceiver;
import com.bykv.vk.component.ttvideo.ILivePlayer;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.push.ai;
import com.xiaomi.push.el;
import com.xiaomi.push.em;
import com.xiaomi.push.en;
import com.xiaomi.push.eo;
import com.xiaomi.push.g;
import com.xiaomi.push.hf;
import com.xiaomi.push.hs;
import com.xiaomi.push.ib;
import com.xiaomi.push.service.an;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
public class ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static long f19729a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static volatile aj f1015a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final LinkedList<Pair<Integer, ib>> f1016a = new LinkedList<>();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ExecutorService f1017a = Executors.newCachedThreadPool();

    private static class a implements Callable<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f19730a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f1018a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private boolean f1019a;

        public a(String str, Context context, boolean z) {
            this.f19730a = context;
            this.f1018a = str;
            this.f1019a = z;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap call() throws Throwable {
            Bitmap bitmapA = null;
            if (TextUtils.isEmpty(this.f1018a)) {
                com.xiaomi.channel.commonutils.logger.b.m148a("Failed get online picture/icon resource cause picUrl is empty");
                return null;
            }
            if (this.f1018a.startsWith("http")) {
                an.b bVarA = an.a(this.f19730a, this.f1018a, this.f1019a);
                if (bVarA != null) {
                    return bVarA.f1035a;
                }
            } else {
                bitmapA = an.a(this.f19730a, this.f1018a);
                if (bitmapA != null) {
                    return bitmapA;
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m148a("Failed get online picture/icon resource");
            return bitmapA;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        long f19731a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        Notification f1020a;
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f19732a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f1021a;
    }

    static int a(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).getInt(str, Integer.MAX_VALUE);
    }

    private static int a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return context.getResources().getIdentifier(str2, "drawable", str);
        }
        return 0;
    }

    private static int a(Context context, String str, Map<String, String> map) {
        ComponentName componentNameA;
        Intent intentA = a(context, str, map, "notify_effect", "intent_uri", "class_name", "web_uri");
        if (intentA == null || (componentNameA = g.a(context, intentA)) == null) {
            return 0;
        }
        return componentNameA.hashCode();
    }

    private static int a(Map<String, String> map) {
        String str = map == null ? null : map.get("timeout");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    private static Notification a(Notification notification) {
        Object objA = com.xiaomi.push.bh.a(notification, "extraNotification");
        if (objA != null) {
            com.xiaomi.push.bh.a(objA, "setCustomizedIcon", Boolean.TRUE);
        }
        return notification;
    }

    private static Notification a(Notification notification, String str) {
        try {
            Field declaredField = Notification.class.getDeclaredField("extraNotification");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(notification);
            Method declaredMethod = obj.getClass().getDeclaredMethod("setTargetPkg", CharSequence.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(obj, str);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
        return notification;
    }

    private static PendingIntent a(Context context, ib ibVar, String str, byte[] bArr, int i) {
        return a(context, ibVar, str, bArr, i, 0, a(context, ibVar, str));
    }

    private static PendingIntent a(Context context, ib ibVar, String str, byte[] bArr, int i, int i2, boolean z) {
        Intent intent;
        int i3 = c(ibVar) ? 1000 : m713a(ibVar) ? 3000 : -1;
        hs hsVarM588a = ibVar.m588a();
        String strM545a = hsVarM588a != null ? hsVarM588a.m545a() : "";
        boolean zM713a = m713a(ibVar);
        if (hsVarM588a != null && !TextUtils.isEmpty(hsVarM588a.f696e)) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(hsVarM588a.f696e));
            intent2.addFlags(268435456);
            intent2.putExtra(AgooMessageReceiver.MESSAGE_ID, strM545a);
            intent2.putExtra("eventMessageType", i3);
            return PendingIntent.getActivity(context, 0, intent2, 134217728);
        }
        if (zM713a) {
            intent = new Intent();
            intent.setComponent(new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler"));
            intent.putExtra("mipush_payload", bArr);
            intent.putExtra("mipush_notified", true);
            intent.addCategory(String.valueOf(i));
            intent.addCategory(String.valueOf(strM545a));
        } else {
            intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            intent.setComponent(new ComponentName(str, "com.xiaomi.mipush.sdk.PushMessageHandler"));
            intent.putExtra("mipush_payload", bArr);
            intent.putExtra("mipush_notified", true);
            intent.addCategory(String.valueOf(i));
            intent.addCategory(String.valueOf(strM545a));
        }
        intent.putExtra("notification_click_button", i2);
        intent.putExtra(AgooMessageReceiver.MESSAGE_ID, strM545a);
        intent.putExtra("eventMessageType", i3);
        if (zM713a || !z) {
            a(context, intent, ibVar, hsVarM588a);
            return PendingIntent.getService(context, 0, intent, 134217728);
        }
        Intent intent3 = new Intent();
        intent3.setComponent(a(str));
        intent3.addFlags(276824064);
        intent3.putExtra("mipush_serviceIntent", intent);
        intent3.addCategory(String.valueOf(i));
        intent3.addCategory(String.valueOf(strM545a));
        intent3.addCategory(String.valueOf(i2));
        a(context, intent3, ibVar, hsVarM588a);
        a(intent3);
        return PendingIntent.getActivity(context, 0, intent3, 134217728);
    }

    private static PendingIntent a(Context context, String str, ib ibVar, byte[] bArr, int i, int i2) {
        Map<String, String> mapM546a = ibVar.m588a().m546a();
        if (mapM546a == null) {
            return null;
        }
        boolean zA = a(context, ibVar, str);
        if (zA) {
            return a(context, ibVar, str, bArr, i, i2, zA);
        }
        Intent intentA = a(context, str, mapM546a, i2);
        if (intentA != null) {
            return PendingIntent.getActivity(context, 0, intentA, 134217728);
        }
        return null;
    }

    public static ComponentName a(String str) {
        return new ComponentName(str, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    public static Intent a(Context context, String str, Map<String, String> map, int i) {
        String str2;
        String str3;
        String str4;
        String str5;
        if (i == 1) {
            str2 = "notification_style_button_left_notify_effect";
            str3 = "notification_style_button_left_intent_uri";
            str4 = "notification_style_button_left_intent_class";
            str5 = "notification_style_button_left_web_uri";
        } else if (i == 2) {
            str2 = "notification_style_button_mid_notify_effect";
            str3 = "notification_style_button_mid_intent_uri";
            str4 = "notification_style_button_mid_intent_class";
            str5 = "notification_style_button_mid_web_uri";
        } else if (i == 3) {
            str2 = "notification_style_button_right_notify_effect";
            str3 = "notification_style_button_right_intent_uri";
            str4 = "notification_style_button_right_intent_class";
            str5 = "notification_style_button_right_web_uri";
        } else {
            if (i != 4) {
                return null;
            }
            str2 = "notification_colorful_button_notify_effect";
            str3 = "notification_colorful_button_intent_uri";
            str4 = "notification_colorful_button_intent_class";
            str5 = "notification_colorful_button_web_uri";
        }
        return a(context, str, map, str2, str3, str4, str5);
    }

    private static Intent a(Context context, String str, Map<String, String> map, String str2, String str3, String str4, String str5) {
        Intent launchIntentForPackage;
        Intent intent;
        StringBuilder sb;
        String message;
        String protocol;
        String str6 = map.get(str2);
        if (TextUtils.isEmpty(str6)) {
            return null;
        }
        if (az.f19770a.equals(str6)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e.getMessage());
                launchIntentForPackage = null;
            }
        } else if (az.f19771b.equals(str6)) {
            if (map.containsKey(str3)) {
                String str7 = map.get(str3);
                if (str7 != null) {
                    try {
                        intent = Intent.parseUri(str7, 1);
                        try {
                            intent.setPackage(str);
                        } catch (URISyntaxException e2) {
                            e = e2;
                            sb = new StringBuilder();
                            sb.append("Cause: ");
                            message = e.getMessage();
                            sb.append(message);
                            com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                        }
                    } catch (URISyntaxException e3) {
                        e = e3;
                        intent = null;
                    }
                    launchIntentForPackage = intent;
                }
            } else if (map.containsKey(str4)) {
                String str8 = map.get(str4);
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(str, str8));
                launchIntentForPackage = intent2;
            }
            launchIntentForPackage = null;
        } else {
            if (az.f19772c.equals(str6)) {
                String str9 = map.get(str5);
                if (!TextUtils.isEmpty(str9)) {
                    String strTrim = str9.trim();
                    if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                        strTrim = "http://" + strTrim;
                    }
                    try {
                        protocol = new URL(strTrim).getProtocol();
                    } catch (MalformedURLException e4) {
                        e = e4;
                        intent = null;
                    }
                    if ("http".equals(protocol) || "https".equals(protocol)) {
                        intent = new Intent("android.intent.action.VIEW");
                        try {
                            intent.setData(Uri.parse(strTrim));
                            ap.a(context, intent);
                        } catch (MalformedURLException e5) {
                            e = e5;
                            sb = new StringBuilder();
                            sb.append("Cause: ");
                            message = e.getMessage();
                            sb.append(message);
                            com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                        }
                        launchIntentForPackage = intent;
                    }
                }
            }
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) != null) {
                    return launchIntentForPackage;
                }
            } catch (Exception e6) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e6.getMessage());
            }
        }
        return null;
    }

    private static Bitmap a(Context context, int i) {
        return a(context.getResources().getDrawable(i));
    }

    private static Bitmap a(Context context, String str, boolean z) {
        Bitmap bitmap;
        Future futureSubmit = f1017a.submit(new a(str, context, z));
        try {
            try {
                bitmap = (Bitmap) futureSubmit.get(180L, TimeUnit.SECONDS);
                if (bitmap == null) {
                }
            } finally {
                futureSubmit.cancel(true);
            }
        } catch (InterruptedException | ExecutionException | TimeoutException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            futureSubmit.cancel(true);
            bitmap = null;
        }
        return bitmap;
    }

    public static Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCreateBitmap;
    }

    private static RemoteViews a(Context context, ib ibVar, byte[] bArr) {
        hs hsVarM588a = ibVar.m588a();
        String strA = a(ibVar);
        if (hsVarM588a != null && hsVarM588a.m546a() != null) {
            Map<String, String> mapM546a = hsVarM588a.m546a();
            String str = mapM546a.get("layout_name");
            String str2 = mapM546a.get("layout_value");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(strA);
                    int identifier = resourcesForApplication.getIdentifier(str, ResIdentify.RES_TYPE_LAYOUT, strA);
                    if (identifier == 0) {
                        return null;
                    }
                    RemoteViews remoteViews = new RemoteViews(strA, identifier);
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has("text")) {
                            JSONObject jSONObject2 = jSONObject.getJSONObject("text");
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String string = jSONObject2.getString(next);
                                int identifier2 = resourcesForApplication.getIdentifier(next, "id", strA);
                                if (identifier2 > 0) {
                                    remoteViews.setTextViewText(identifier2, string);
                                }
                            }
                        }
                        if (jSONObject.has("image")) {
                            JSONObject jSONObject3 = jSONObject.getJSONObject("image");
                            Iterator<String> itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                String string2 = jSONObject3.getString(next2);
                                int identifier3 = resourcesForApplication.getIdentifier(next2, "id", strA);
                                int identifier4 = resourcesForApplication.getIdentifier(string2, "drawable", strA);
                                if (identifier3 > 0) {
                                    remoteViews.setImageViewResource(identifier3, identifier4);
                                }
                            }
                        }
                        if (jSONObject.has("time")) {
                            JSONObject jSONObject4 = jSONObject.getJSONObject("time");
                            Iterator<String> itKeys3 = jSONObject4.keys();
                            while (itKeys3.hasNext()) {
                                String next3 = itKeys3.next();
                                String string3 = jSONObject4.getString(next3);
                                if (string3.length() == 0) {
                                    string3 = "yy-MM-dd hh:mm";
                                }
                                int identifier5 = resourcesForApplication.getIdentifier(next3, "id", strA);
                                if (identifier5 > 0) {
                                    remoteViews.setTextViewText(identifier5, new SimpleDateFormat(string3).format(new Date(System.currentTimeMillis())));
                                }
                            }
                        }
                        return remoteViews;
                    } catch (JSONException e) {
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        return null;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                }
            }
        }
        return null;
    }

    private static ai.a a(Context context, String str, int i, String str2, Notification notification) {
        return new ae(i, str2, context, str, notification);
    }

    @TargetApi(16)
    private static en a(Context context, ib ibVar, byte[] bArr, String str, int i) {
        PendingIntent pendingIntentA;
        String strA = a(ibVar);
        Map<String, String> mapM546a = ibVar.m588a().m546a();
        String str2 = mapM546a.get("notification_style_type");
        en enVarA = (!com.xiaomi.push.l.m675a(context) || f1015a == null) ? null : f1015a.a(context, i, strA, mapM546a);
        if (enVarA != null) {
            enVarA.a(mapM546a);
            return enVarA;
        }
        if ("2".equals(str2)) {
            en enVar = new en(context);
            Bitmap bitmapA = TextUtils.isEmpty(mapM546a.get("notification_bigPic_uri")) ? null : a(context, mapM546a.get("notification_bigPic_uri"), false);
            if (bitmapA == null) {
                com.xiaomi.channel.commonutils.logger.b.m148a("can not get big picture.");
                return enVar;
            }
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(enVar);
            bigPictureStyle.bigPicture(bitmapA);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            enVar.setStyle(bigPictureStyle);
            return enVar;
        }
        if ("1".equals(str2)) {
            en enVar2 = new en(context);
            enVar2.setStyle(new Notification.BigTextStyle().bigText(str));
            return enVar2;
        }
        if ("4".equals(str2) && com.xiaomi.push.l.m675a(context)) {
            em emVar = new em(context, strA);
            if (!TextUtils.isEmpty(mapM546a.get("notification_banner_image_uri"))) {
                emVar.setLargeIcon(a(context, mapM546a.get("notification_banner_image_uri"), false));
            }
            if (!TextUtils.isEmpty(mapM546a.get("notification_banner_icon_uri"))) {
                emVar.b(a(context, mapM546a.get("notification_banner_icon_uri"), false));
            }
            emVar.a(mapM546a);
            return emVar;
        }
        if (!"3".equals(str2) || !com.xiaomi.push.l.m675a(context)) {
            return new en(context);
        }
        eo eoVar = new eo(context, i, strA);
        if (!TextUtils.isEmpty(mapM546a.get("notification_colorful_button_text")) && (pendingIntentA = a(context, strA, ibVar, bArr, i, 4)) != null) {
            eoVar.a(mapM546a.get("notification_colorful_button_text"), pendingIntentA).a(mapM546a.get("notification_colorful_button_bg_color"));
        }
        if (!TextUtils.isEmpty(mapM546a.get("notification_colorful_bg_color"))) {
            eoVar.b(mapM546a.get("notification_colorful_bg_color"));
        } else if (!TextUtils.isEmpty(mapM546a.get("notification_colorful_bg_image_uri"))) {
            eoVar.setLargeIcon(a(context, mapM546a.get("notification_colorful_bg_image_uri"), false));
        }
        eoVar.a(mapM546a);
        return eoVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0383  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x013b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01aa  */
    /* JADX WARN: Type inference failed for: r12v19 */
    /* JADX WARN: Type inference failed for: r12v21 */
    @SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static b a(Context context, ib ibVar, byte[] bArr, RemoteViews remoteViews, PendingIntent pendingIntent, int i) throws Throwable {
        en enVar;
        boolean z;
        boolean z2;
        String str;
        boolean z3;
        boolean z4;
        boolean z5;
        b bVar;
        int iA;
        String str2;
        String str3;
        Object objA;
        String strA;
        Bitmap bitmapA;
        int i2;
        Bitmap bitmapA2;
        StringBuilder sb;
        String strA2;
        String strA3;
        b bVar2 = new b();
        hs hsVarM588a = ibVar.m588a();
        String strA4 = a(ibVar);
        Map<String, String> mapM546a = hsVarM588a.m546a();
        String[] strArrA = a(context, hsVarM588a);
        if (remoteViews != null) {
            enVar = new en(context);
            enVar.setCustomContentView(remoteViews);
        } else {
            enVar = (mapM546a == null || !mapM546a.containsKey("notification_style_type")) ? new en(context) : a(context, ibVar, bArr, strArrA[1], i);
        }
        en enVar2 = enVar;
        a(enVar2, context, ibVar.b(), ibVar, bArr, i);
        enVar2.setContentTitle(strArrA[0]);
        enVar2.setContentText(strArrA[1]);
        long jCurrentTimeMillis = System.currentTimeMillis();
        enVar2.setWhen(jCurrentTimeMillis);
        String strA5 = a(mapM546a, "notification_show_when");
        if (!TextUtils.isEmpty(strA5)) {
            enVar2.setShowWhen(Boolean.parseBoolean(strA5));
        } else if (Build.VERSION.SDK_INT >= 24) {
            enVar2.setShowWhen(true);
        }
        enVar2.setContentIntent(pendingIntent);
        int iA2 = a(context, strA4, "mipush_notification");
        int iA3 = a(context, strA4, "mipush_small_notification");
        if (iA2 > 0 && iA3 > 0) {
            enVar2.setLargeIcon(a(context, iA2));
            enVar2.setSmallIcon(iA3);
        } else if (Build.VERSION.SDK_INT >= 23) {
            enVar2.setSmallIcon(Icon.createWithResource(strA4, ap.a(context, strA4)));
        } else {
            enVar2.setSmallIcon(b(context, strA4));
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (mapM546a == null) {
                bitmapA2 = null;
                i2 = 1;
            } else {
                i2 = 1;
                bitmapA2 = a(context, mapM546a.get("notification_small_icon_uri"), true);
            }
            if (bitmapA2 != null) {
                Object[] objArr = new Object[i2];
                objArr[0] = bitmapA2;
                Object objA2 = com.xiaomi.push.bh.a("android.graphics.drawable.Icon", "createWithBitmap", objArr);
                if (objA2 != null) {
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = objA2;
                    com.xiaomi.push.bh.a((Object) enVar2, "setSmallIcon", objArr2);
                    Bundle bundle = new Bundle();
                    bundle.putBoolean("miui.isGrayscaleIcon", i2);
                    enVar2.addExtras(bundle);
                    strA3 = a(mapM546a, "notification_small_icon_color");
                    if (!TextUtils.isEmpty(strA3)) {
                        try {
                            com.xiaomi.push.bh.a((Object) enVar2, "setColor", Integer.valueOf(Color.parseColor(strA3)));
                        } catch (Exception e) {
                            com.xiaomi.channel.commonutils.logger.b.d("fail to set color. " + e);
                        }
                    }
                } else {
                    sb = new StringBuilder();
                    sb.append("failed te get small icon with url:");
                    strA2 = mapM546a.get("notification_small_icon_uri");
                }
            } else {
                sb = new StringBuilder();
                sb.append("failed to get small icon url:");
                strA2 = a(mapM546a, "notification_small_icon_uri");
            }
            sb.append(strA2);
            com.xiaomi.channel.commonutils.logger.b.m148a(sb.toString());
            strA3 = a(mapM546a, "notification_small_icon_color");
            if (!TextUtils.isEmpty(strA3)) {
            }
        }
        String strA6 = a(mapM546a, "__dynamic_icon_uri");
        boolean z6 = Boolean.parseBoolean(a(mapM546a, "__adiom")) || !com.xiaomi.push.l.m674a();
        if (TextUtils.isEmpty(strA6) || !z6) {
            z = false;
        } else {
            if (strA6.startsWith("http")) {
                an.b bVarA = an.a(context, strA6, true);
                if (bVarA != null) {
                    bitmapA = bVarA.f1035a;
                    bVar2.f19731a = bVarA.f19746a;
                } else {
                    bitmapA = null;
                }
            } else {
                bitmapA = an.a(context, strA6);
            }
            if (bitmapA != null) {
                enVar2.setLargeIcon(bitmapA);
                z = true;
            }
        }
        Bitmap bitmapA3 = mapM546a == null ? null : a(context, mapM546a.get("notification_large_icon_uri"), true);
        if (bitmapA3 != null) {
            enVar2.setLargeIcon(bitmapA3);
        }
        if (mapM546a == null || Build.VERSION.SDK_INT < 24) {
            z2 = false;
            str = null;
            z3 = false;
            z4 = true;
        } else {
            String strA7 = mapM546a.get("notification_group");
            boolean z7 = Boolean.parseBoolean(mapM546a.get("notification_is_summary"));
            boolean z8 = Boolean.parseBoolean(mapM546a.get("notification_group_disable_default"));
            if (TextUtils.isEmpty(strA7) && (com.xiaomi.push.l.m674a() || !z8)) {
                strA7 = a(ibVar);
            }
            String str4 = strA7;
            com.xiaomi.push.bh.a((Object) enVar2, "setGroupSummary", Boolean.valueOf(z7));
            String str5 = mapM546a.get("notification_style_type");
            if ("com.xiaomi.xmsf".equals(context.getPackageName()) && ("4".equals(str5) || "3".equals(str5))) {
                z3 = true;
                z4 = true;
                str = a(ibVar) + "_custom_" + jCurrentTimeMillis;
                z2 = z7;
            } else {
                z2 = z7;
                z3 = false;
                z4 = true;
                str = str4;
            }
        }
        enVar2.setAutoCancel(z4);
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        if (mapM546a != null && mapM546a.containsKey(RemoteMessageConst.Notification.TICKER)) {
            enVar2.setTicker(mapM546a.get(RemoteMessageConst.Notification.TICKER));
        }
        if (jCurrentTimeMillis2 - f19729a > ILivePlayer.RETRY_TIME_INTERVAL_DEFAULT) {
            f19729a = jCurrentTimeMillis2;
            iA = hsVarM588a.f683a;
            if (m716b(context, strA4)) {
                iA = a(context, strA4);
            }
            enVar2.setDefaults(iA);
            if (mapM546a == null || (iA & 1) == 0) {
                z5 = z;
                bVar = bVar2;
            } else {
                String str6 = mapM546a.get("sound_uri");
                if (!TextUtils.isEmpty(str6)) {
                    bVar = bVar2;
                    StringBuilder sb2 = new StringBuilder();
                    z5 = z;
                    sb2.append("android.resource://");
                    sb2.append(strA4);
                    if (str6.startsWith(sb2.toString())) {
                        enVar2.setDefaults(iA ^ 1);
                        enVar2.setSound(Uri.parse(str6));
                    }
                }
            }
        } else {
            z5 = z;
            bVar = bVar2;
            iA = -100;
        }
        if (mapM546a == null || Build.VERSION.SDK_INT < 26) {
            str2 = "com.xiaomi.xmsf";
            str3 = str;
            if (mapM546a != null && Build.VERSION.SDK_INT < 26) {
                com.xiaomi.push.bh.a((Object) enVar2, "setPriority", Integer.valueOf(c(mapM546a)));
            }
        } else {
            ao aoVarA = ao.a(context, strA4);
            if (a(mapM546a) > 0) {
                str2 = "com.xiaomi.xmsf";
                str3 = str;
                com.xiaomi.push.bh.a((Object) enVar2, "setTimeoutAfter", Long.valueOf(r15 * 1000));
            } else {
                str2 = "com.xiaomi.xmsf";
                str3 = str;
            }
            String str7 = mapM546a.get("channel_id");
            if (!TextUtils.isEmpty(str7) || context.getApplicationInfo().targetSdkVersion >= 26) {
                String strM709a = m709a(context, strA4, mapM546a);
                int iB = b(mapM546a);
                int i3 = hsVarM588a.f683a;
                String str8 = mapM546a.get("channel_description");
                String str9 = mapM546a.get("sound_uri");
                if (iB >= 4 && com.xiaomi.push.l.m675a(context) && m718b(mapM546a)) {
                    int iE = e(mapM546a);
                    if (iE == 0) {
                        com.xiaomi.channel.commonutils.logger.b.d("meet prd of top notification is zero.");
                        strA = ak.a(aoVarA);
                        if (strA == null) {
                        }
                        com.xiaomi.push.bh.a((Object) enVar2, "setChannelId", strA);
                        if (iA == -100) {
                        }
                    } else {
                        enVar2.setPriority(2);
                        int iD = d(mapM546a);
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("mipush_org_when", jCurrentTimeMillis);
                        bundle2.putBoolean("mipush_n_top_flag", true);
                        if (iD > 0 && iD <= iE) {
                            bundle2.putInt("mipush_n_top_fre", iD);
                        }
                        if (iE > 0 && iD <= iE) {
                            bundle2.putInt("mipush_n_top_prd", iE);
                        }
                        enVar2.addExtras(bundle2);
                        strA = null;
                        if (strA == null) {
                        }
                        com.xiaomi.push.bh.a((Object) enVar2, "setChannelId", strA);
                        if (iA == -100) {
                        }
                    }
                } else {
                    strA = null;
                    if (strA == null) {
                        strA = ak.a(aoVarA, str7, strM709a, str8, i3, iB, str9);
                    }
                    com.xiaomi.push.bh.a((Object) enVar2, "setChannelId", strA);
                    if (iA == -100) {
                        ap.a(enVar2, z2);
                    }
                }
            }
            String str10 = mapM546a.get("background_color");
            if (!TextUtils.isEmpty(str10)) {
                try {
                    int i4 = Integer.parseInt(str10);
                    enVar2.setOngoing(true);
                    enVar2.setColor(i4);
                    com.xiaomi.push.bh.a((Object) enVar2, "setColorized", Boolean.TRUE);
                } catch (Exception e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                }
            }
        }
        if (str3 != null) {
            com.xiaomi.push.bh.a((Object) enVar2, "setGroup", !z3 ? al.a().a(context, enVar2, str3) : str3);
        }
        if (com.xiaomi.push.l.c() && str2.equals(context.getPackageName())) {
            com.xiaomi.push.bh.a("miui.util.NotificationHelper", "setTargetPkg", context, enVar2, a(ibVar));
        }
        Notification notification = enVar2.getNotification();
        if (z5 && com.xiaomi.push.l.m674a()) {
            a(notification);
        }
        if (mapM546a != null && (objA = com.xiaomi.push.bh.a(notification, "extraNotification")) != null) {
            Bundle bundle3 = notification.extras;
            if (bundle3 == null) {
                bundle3 = new Bundle();
            }
            if (!TextUtils.isEmpty(mapM546a.get("enable_keyguard"))) {
                com.xiaomi.push.bh.a(objA, "setEnableKeyguard", Boolean.valueOf(Boolean.parseBoolean(mapM546a.get("enable_keyguard"))));
                bundle3.putBoolean("miui.enableKeyguard", Boolean.parseBoolean(mapM546a.get("enable_keyguard")));
            }
            if (!TextUtils.isEmpty(mapM546a.get("enable_float"))) {
                com.xiaomi.push.bh.a(objA, "setEnableFloat", Boolean.valueOf(Boolean.parseBoolean(mapM546a.get("enable_float"))));
                bundle3.putBoolean("miui.enableFloat", Boolean.parseBoolean(mapM546a.get("enable_float")));
            }
            notification.extras = bundle3;
        }
        b bVar3 = bVar;
        bVar3.f1020a = notification;
        return bVar3;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static c m708a(Context context, ib ibVar, byte[] bArr) {
        Map<String, String> mapM546a;
        int iC;
        String str;
        c cVar = new c();
        g.a aVarA = com.xiaomi.push.g.a(context, a(ibVar), true);
        hs hsVarM588a = ibVar.m588a();
        if (hsVarM588a != null) {
            iC = hsVarM588a.c();
            mapM546a = hsVarM588a.m546a();
        } else {
            mapM546a = null;
            iC = 0;
        }
        int iHashCode = ((a(ibVar).hashCode() / 10) * 10) + iC;
        if (com.xiaomi.push.l.m675a(context) && aVarA == g.a.NOT_ALLOWED) {
            if (hsVarM588a != null) {
                el.a(context.getApplicationContext()).a(ibVar.b(), b(ibVar), hsVarM588a.m545a(), "10:" + a(ibVar));
            }
            str = "Do not notify because user block " + a(ibVar) + "‘s notification";
        } else if (com.xiaomi.push.l.m675a(context) && f1015a != null && f1015a.m720a(context, iHashCode, a(ibVar), mapM546a)) {
            if (hsVarM588a != null) {
                el.a(context.getApplicationContext()).a(ibVar.b(), b(ibVar), hsVarM588a.m545a(), "14:" + a(ibVar));
            }
            str = "Do not notify because card notification is canceled or sequence incorrect";
        } else {
            RemoteViews remoteViewsA = a(context, ibVar, bArr);
            PendingIntent pendingIntentA = a(context, ibVar, ibVar.b(), bArr, iHashCode);
            if (pendingIntentA != null) {
                b bVarA = a(context, ibVar, bArr, remoteViewsA, pendingIntentA, iHashCode);
                cVar.f19732a = bVarA.f19731a;
                cVar.f1021a = a(ibVar);
                Notification notification = bVarA.f1020a;
                if (com.xiaomi.push.l.m674a()) {
                    if (!TextUtils.isEmpty(hsVarM588a.m545a())) {
                        notification.extras.putString("message_id", hsVarM588a.m545a());
                    }
                    notification.extras.putString("local_paid", ibVar.m589a());
                    String str2 = hsVarM588a.m551b() == null ? null : hsVarM588a.m551b().get("score_info");
                    if (!TextUtils.isEmpty(str2)) {
                        notification.extras.putString("score_info", str2);
                    }
                    notification.extras.putString("pushUid", a(hsVarM588a.f687a, "n_stats_expose"));
                    notification.extras.putString("eventMessageType", String.valueOf(c(ibVar) ? 1000 : m713a(ibVar) ? 3000 : -1));
                    notification.extras.putString(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, a(ibVar));
                }
                String str3 = hsVarM588a.m546a() != null ? hsVarM588a.m546a().get("message_count") : null;
                if (com.xiaomi.push.l.m674a() && str3 != null) {
                    try {
                        a(notification, Integer.parseInt(str3));
                    } catch (NumberFormatException e) {
                        el.a(context.getApplicationContext()).b(ibVar.b(), b(ibVar), hsVarM588a.m545a(), "8");
                        com.xiaomi.channel.commonutils.logger.b.d("fail to set message count. " + e);
                    }
                }
                if (!com.xiaomi.push.l.c() && com.xiaomi.push.l.m675a(context)) {
                    a(notification, a(ibVar));
                }
                String strA = a(ibVar);
                ao aoVarA = ao.a(context, strA);
                if (com.xiaomi.push.l.m675a(context) && f1015a != null) {
                    f1015a.a(hsVarM588a.m546a(), iHashCode, notification);
                }
                if (com.xiaomi.push.l.m675a(context) && f1015a != null && f1015a.m721a(hsVarM588a.m546a(), iHashCode, notification)) {
                    com.xiaomi.channel.commonutils.logger.b.b("consume this notificaiton by agent");
                } else {
                    aoVarA.a(iHashCode, notification);
                }
                if (com.xiaomi.push.l.m674a() && com.xiaomi.push.l.m675a(context)) {
                    al.a().a(context, iHashCode, notification);
                    if (Build.VERSION.SDK_INT >= 26 && notification != null && notification.extras.getBoolean("mipush_n_top_flag", false)) {
                        b(context, strA, iHashCode, hsVarM588a.m545a(), notification);
                    }
                }
                if (m713a(ibVar)) {
                    el.a(context.getApplicationContext()).a(ibVar.b(), b(ibVar), hsVarM588a.m545a(), 3002, null);
                }
                if (c(ibVar)) {
                    el.a(context.getApplicationContext()).a(ibVar.b(), b(ibVar), hsVarM588a.m545a(), 1002, null);
                }
                if (Build.VERSION.SDK_INT < 26) {
                    String strM545a = hsVarM588a.m545a();
                    com.xiaomi.push.ai aiVarA = com.xiaomi.push.ai.a(context);
                    int iA = a(hsVarM588a.m546a());
                    if (iA > 0 && !TextUtils.isEmpty(strM545a)) {
                        String str4 = "n_timeout_" + strM545a;
                        aiVarA.m221a(str4);
                        aiVarA.b(new ad(str4, aoVarA, iHashCode), iA);
                    }
                }
                Pair<Integer, ib> pair = new Pair<>(Integer.valueOf(iHashCode), ibVar);
                LinkedList<Pair<Integer, ib>> linkedList = f1016a;
                synchronized (linkedList) {
                    linkedList.add(pair);
                    if (linkedList.size() > 100) {
                        linkedList.remove();
                    }
                }
                return cVar;
            }
            if (hsVarM588a != null) {
                el.a(context.getApplicationContext()).a(ibVar.b(), b(ibVar), hsVarM588a.m545a(), AgooConstants.ACK_BODY_NULL);
            }
            str = "The click PendingIntent is null. ";
        }
        com.xiaomi.channel.commonutils.logger.b.m148a(str);
        return cVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static String m709a(Context context, String str, Map<String, String> map) {
        return (map == null || TextUtils.isEmpty(map.get("channel_name"))) ? com.xiaomi.push.g.m478b(context, str) : map.get("channel_name");
    }

    static String a(ib ibVar) {
        hs hsVarM588a;
        if ("com.xiaomi.xmsf".equals(ibVar.f781b) && (hsVarM588a = ibVar.m588a()) != null && hsVarM588a.m546a() != null) {
            String str = hsVarM588a.m546a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return ibVar.f781b;
    }

    private static String a(Map<String, String> map, String str) {
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    private static void a(Notification notification, int i) {
        Object objA = com.xiaomi.push.bh.a(notification, "extraNotification");
        if (objA != null) {
            com.xiaomi.push.bh.a(objA, "setMessageCount", Integer.valueOf(i));
        }
    }

    private static void a(Context context, Intent intent, ib ibVar, hs hsVar) {
        if (ibVar == null || hsVar == null) {
            return;
        }
        String strA = a(hsVar.m546a(), "notify_effect");
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        if (az.f19770a.equals(strA) || az.f19771b.equals(strA) || az.f19772c.equals(strA)) {
            intent.putExtra("local_paid", ibVar.f777a);
            if (!TextUtils.isEmpty(ibVar.f781b)) {
                intent.putExtra(HiAnalyticsConstant.BI_KEY_TARGET_PACKAGE, ibVar.f781b);
            }
            intent.putExtra("job_key", a(hsVar.m546a(), "jobkey"));
            intent.putExtra("target_component", a(context, ibVar.f781b, hsVar.m546a()));
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m710a(Context context, String str) {
        a(context, str, -1);
    }

    public static void a(Context context, String str, int i) {
        ao aoVarA = ao.a(context, str);
        int iHashCode = ((str.hashCode() / 10) * 10) + i;
        LinkedList linkedList = new LinkedList();
        if (i >= 0) {
            aoVarA.a(iHashCode);
        }
        LinkedList<Pair<Integer, ib>> linkedList2 = f1016a;
        synchronized (linkedList2) {
            for (Pair<Integer, ib> pair : linkedList2) {
                ib ibVar = (ib) pair.second;
                if (ibVar != null) {
                    String strA = a(ibVar);
                    if (i >= 0) {
                        if (iHashCode == ((Integer) pair.first).intValue() && TextUtils.equals(strA, str)) {
                            linkedList.add(pair);
                        }
                    } else if (i == -1 && TextUtils.equals(strA, str)) {
                        aoVarA.a(((Integer) pair.first).intValue());
                        linkedList.add(pair);
                    }
                }
            }
            LinkedList<Pair<Integer, ib>> linkedList3 = f1016a;
            if (linkedList3 != null) {
                linkedList3.removeAll(linkedList);
                a(context, (LinkedList<? extends Object>) linkedList);
            }
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        LinkedList<Pair<Integer, ib>> linkedList2 = f1016a;
        synchronized (linkedList2) {
            for (Pair<Integer, ib> pair : linkedList2) {
                ib ibVar = (ib) pair.second;
                if (ibVar != null) {
                    String strA = a(ibVar);
                    hs hsVarM588a = ibVar.m588a();
                    if (hsVarM588a != null && TextUtils.equals(strA, str)) {
                        String strM553c = hsVarM588a.m553c();
                        String strD = hsVarM588a.d();
                        if (!TextUtils.isEmpty(strM553c) && !TextUtils.isEmpty(strD) && a(str2, strM553c) && a(str3, strD)) {
                            ao.a(context, str).a(((Integer) pair.first).intValue());
                            linkedList.add(pair);
                        }
                    }
                }
            }
            LinkedList<Pair<Integer, ib>> linkedList3 = f1016a;
            if (linkedList3 != null) {
                linkedList3.removeAll(linkedList);
                a(context, (LinkedList<? extends Object>) linkedList);
            }
        }
    }

    public static void a(Context context, LinkedList<? extends Object> linkedList) {
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        bm.a(context, "category_clear_notification", "clear_notification", linkedList.size(), "");
    }

    private static void a(Intent intent) {
        try {
            Method declaredMethod = intent.getClass().getDeclaredMethod("addMiuiFlags", Integer.TYPE);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(intent, 2);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.b("insert flags error " + e);
        }
    }

    @TargetApi(16)
    private static void a(en enVar, Context context, String str, ib ibVar, byte[] bArr, int i) {
        PendingIntent pendingIntentA;
        PendingIntent pendingIntentA2;
        PendingIntent pendingIntentA3;
        Map<String, String> mapM546a = ibVar.m588a().m546a();
        if (TextUtils.equals("3", mapM546a.get("notification_style_type")) || TextUtils.equals("4", mapM546a.get("notification_style_type"))) {
            return;
        }
        if (!TextUtils.isEmpty(mapM546a.get("notification_style_button_left_name")) && (pendingIntentA3 = a(context, str, ibVar, bArr, i, 1)) != null) {
            enVar.addAction(0, mapM546a.get("notification_style_button_left_name"), pendingIntentA3);
        }
        if (!TextUtils.isEmpty(mapM546a.get("notification_style_button_mid_name")) && (pendingIntentA2 = a(context, str, ibVar, bArr, i, 2)) != null) {
            enVar.addAction(0, mapM546a.get("notification_style_button_mid_name"), pendingIntentA2);
        }
        if (TextUtils.isEmpty(mapM546a.get("notification_style_button_right_name")) || (pendingIntentA = a(context, str, ibVar, bArr, i, 3)) == null) {
            return;
        }
        enVar.addAction(0, mapM546a.get("notification_style_button_right_name"), pendingIntentA);
    }

    private static boolean a(Context context, ib ibVar, String str) {
        if (ibVar != null && ibVar.m588a() != null && ibVar.m588a().m546a() != null && !TextUtils.isEmpty(str)) {
            return Boolean.parseBoolean(ibVar.m588a().m546a().get("use_clicked_activity")) && g.a(context, a(str));
        }
        com.xiaomi.channel.commonutils.logger.b.m148a("should clicked activity params are null.");
        return false;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m712a(Context context, String str) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.importance == 100 && Arrays.asList(runningAppProcessInfo.pkgList).contains(str)) {
                return true;
            }
        }
        return false;
    }

    private static boolean a(hs hsVar) {
        if (hsVar == null) {
            return false;
        }
        String strM545a = hsVar.m545a();
        return !TextUtils.isEmpty(strM545a) && strM545a.length() == 22 && "satuigmo".indexOf(strM545a.charAt(0)) >= 0;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m713a(ib ibVar) {
        hs hsVarM588a = ibVar.m588a();
        return a(hsVarM588a) && hsVarM588a.l();
    }

    private static boolean a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static boolean m714a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return "1".equals(map.get("notify_foreground"));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0072 A[PHI: r0 r3
      0x0072: PHI (r0v4 java.lang.String) = (r0v2 java.lang.String), (r0v5 java.lang.String) binds: [B:18:0x0070, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]
      0x0072: PHI (r3v15 java.lang.String) = (r3v14 java.lang.String), (r3v21 java.lang.String) binds: [B:18:0x0070, B:10:0x004e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static String[] a(Context context, hs hsVar) {
        String str;
        String strM553c = hsVar.m553c();
        String strD = hsVar.d();
        Map<String, String> mapM546a = hsVar.m546a();
        if (mapM546a != null) {
            int iIntValue = Float.valueOf((context.getResources().getDisplayMetrics().widthPixels / context.getResources().getDisplayMetrics().density) + 0.5f).intValue();
            if (iIntValue <= 320) {
                String str2 = mapM546a.get("title_short");
                if (!TextUtils.isEmpty(str2)) {
                    strM553c = str2;
                }
                str = mapM546a.get("description_short");
                if (!TextUtils.isEmpty(str)) {
                    strD = str;
                }
            } else if (iIntValue > 360) {
                String str3 = mapM546a.get("title_long");
                if (!TextUtils.isEmpty(str3)) {
                    strM553c = str3;
                }
                str = mapM546a.get("description_long");
                if (!TextUtils.isEmpty(str)) {
                }
            }
        }
        return new String[]{strM553c, strD};
    }

    private static int b(Context context, String str) {
        int iA = a(context, str, "mipush_notification");
        int iA2 = a(context, str, "mipush_small_notification");
        if (iA <= 0) {
            iA = iA2 > 0 ? iA2 : context.getApplicationInfo().icon;
        }
        return iA == 0 ? context.getApplicationInfo().logo : iA;
    }

    private static int b(Map<String, String> map) {
        if (map == null) {
            return 3;
        }
        String str = map.get("channel_importance");
        if (TextUtils.isEmpty(str)) {
            return 3;
        }
        try {
            com.xiaomi.channel.commonutils.logger.b.c("importance=" + str);
            return Integer.parseInt(str);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("parsing channel importance error: " + e);
            return 3;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String b(int i, String str) {
        return "n_top_update_" + i + HXBridgeUtil.UNDERLINE_STR + str;
    }

    public static String b(ib ibVar) {
        return m713a(ibVar) ? "E100002" : c(ibVar) ? "E100000" : m717b(ibVar) ? "E100001" : d(ibVar) ? "E100003" : "";
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static void m715b(Context context, String str) {
        context.getSharedPreferences("pref_notify_type", 0).edit().remove(str).commit();
    }

    static void b(Context context, String str, int i) {
        context.getSharedPreferences("pref_notify_type", 0).edit().putInt(str, i).commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @TargetApi(19)
    public static void b(Context context, String str, int i, String str2, Notification notification) {
        boolean z;
        Notification notification2 = notification;
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || ao.a(context, str) == null || Build.VERSION.SDK_INT < 26) {
            return;
        }
        ao aoVarA = ao.a(context, str);
        if (notification2 == null) {
            List<StatusBarNotification> listM735b = aoVarA.m735b();
            if (listM735b == null) {
                return;
            }
            Iterator<StatusBarNotification> it = listM735b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    notification2 = null;
                    break;
                }
                StatusBarNotification next = it.next();
                Notification notification3 = next.getNotification();
                String string = notification3.extras.getString("message_id");
                if (i == next.getId() && str2.equals(string)) {
                    notification2 = notification3;
                    break;
                }
            }
            z = false;
        } else if (!str2.equals(notification2.extras.getString("message_id"))) {
            return;
        } else {
            z = true;
        }
        if (notification2 != null) {
            if (notification2.getGroupAlertBehavior() != 1) {
                com.xiaomi.push.bh.a((Object) notification2, "mGroupAlertBehavior", (Object) 1);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = notification2.extras.getLong("mipush_org_when", 0L);
            int i2 = notification2.extras.getInt("mipush_n_top_fre", 0);
            int iMin = notification2.extras.getInt("mipush_n_top_prd", 0);
            if (iMin <= 0 || iMin < i2) {
                return;
            }
            long j2 = ((long) (iMin * 1000)) + j;
            if (j >= jCurrentTimeMillis || jCurrentTimeMillis >= j2) {
                iMin = 0;
            } else if (i2 > 0 && (iMin = (int) Math.min((j2 - jCurrentTimeMillis) / 1000, i2)) > 0 && !z) {
                notification2.when = jCurrentTimeMillis;
                com.xiaomi.channel.commonutils.logger.b.m148a("update top notification: " + str2);
                aoVarA.a(i, notification2);
            }
            if (iMin > 0) {
                com.xiaomi.channel.commonutils.logger.b.m148a("schedule top notification next update delay: " + iMin);
                com.xiaomi.push.ai.a(context).m221a(b(i, str2));
                com.xiaomi.push.ai.a(context).b(a(context, str, i, str2, (Notification) null), iMin);
                return;
            }
            String strA = ak.a(aoVarA);
            Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, notification2);
            builderRecoverBuilder.setChannelId(strA);
            builderRecoverBuilder.setPriority(0);
            com.xiaomi.channel.commonutils.logger.b.m148a("update top notification to common: " + str2);
            aoVarA.a(i, builderRecoverBuilder.build());
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    static boolean m716b(Context context, String str) {
        return context.getSharedPreferences("pref_notify_type", 0).contains(str);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public static boolean m717b(ib ibVar) {
        hs hsVarM588a = ibVar.m588a();
        return a(hsVarM588a) && hsVarM588a.f689b == 1 && !m713a(ibVar);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private static boolean m718b(Map<String, String> map) {
        if (map != null) {
            String str = map.get("notification_top_repeat");
            if (!TextUtils.isEmpty(str)) {
                boolean z = Boolean.parseBoolean(str);
                com.xiaomi.channel.commonutils.logger.b.c("top notification' repeat is " + z);
                return z;
            }
        }
        return true;
    }

    private static int c(Map<String, String> map) {
        if (map == null) {
            return 0;
        }
        String str = map.get("notification_priority");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            com.xiaomi.channel.commonutils.logger.b.c("priority=" + str);
            return Integer.parseInt(str);
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d("parsing notification priority error: " + e);
            return 0;
        }
    }

    public static boolean c(ib ibVar) {
        hs hsVarM588a = ibVar.m588a();
        return a(hsVarM588a) && hsVarM588a.f689b == 0 && !m713a(ibVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int d(Map<String, String> map) {
        int i;
        if (map != null) {
            String str = map.get("notification_top_frequency");
            if (TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                try {
                    com.xiaomi.channel.commonutils.logger.b.c("fre of top notification is " + str);
                    i = Integer.parseInt(str);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.d("parsing top notification frequency error: " + e);
                    i = 0;
                }
            }
        }
        return Math.max(0, i);
    }

    public static boolean d(ib ibVar) {
        return ibVar.a() == hf.Registration;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static int e(Map<String, String> map) {
        int i;
        if (map != null) {
            String str = map.get("notification_top_period");
            if (TextUtils.isEmpty(str)) {
                i = 0;
            } else {
                try {
                    com.xiaomi.channel.commonutils.logger.b.c("prd of top notification is " + str);
                    i = Integer.parseInt(str);
                } catch (Exception e) {
                    com.xiaomi.channel.commonutils.logger.b.d("parsing top notification period error: " + e);
                    i = 0;
                }
            }
        }
        return Math.max(0, i);
    }

    public static boolean e(ib ibVar) {
        return m713a(ibVar) || c(ibVar) || m717b(ibVar);
    }
}
