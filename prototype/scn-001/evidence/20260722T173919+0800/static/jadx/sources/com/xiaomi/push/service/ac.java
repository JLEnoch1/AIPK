package com.xiaomi.push.service;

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
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.aliyun.ams.emas.push.AgooMessageReceiver;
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
    @android.annotation.SuppressLint({"NewApi"})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.xiaomi.push.service.ac.b a(android.content.Context r26, com.xiaomi.push.ib r27, byte[] r28, android.widget.RemoteViews r29, android.app.PendingIntent r30, int r31) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 1217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ac.a(android.content.Context, com.xiaomi.push.ib, byte[], android.widget.RemoteViews, android.app.PendingIntent, int):com.xiaomi.push.service.ac$b");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String[] a(android.content.Context r3, com.xiaomi.push.hs r4) {
        /*
            java.lang.String r0 = r4.m553c()
            java.lang.String r1 = r4.d()
            java.util.Map r4 = r4.m546a()
            if (r4 == 0) goto L73
            android.content.res.Resources r2 = r3.getResources()
            android.util.DisplayMetrics r2 = r2.getDisplayMetrics()
            int r2 = r2.widthPixels
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            float r2 = (float) r2
            float r2 = r2 / r3
            r3 = 1056964608(0x3f000000, float:0.5)
            float r2 = r2 + r3
            java.lang.Float r3 = java.lang.Float.valueOf(r2)
            int r3 = r3.intValue()
            r2 = 320(0x140, float:4.48E-43)
            if (r3 > r2) goto L51
            java.lang.String r3 = "title_short"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L42
            r0 = r3
        L42:
            java.lang.String r3 = "description_short"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L73
            goto L72
        L51:
            r2 = 360(0x168, float:5.04E-43)
            if (r3 <= r2) goto L73
            java.lang.String r3 = "title_long"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r2 = android.text.TextUtils.isEmpty(r3)
            if (r2 != 0) goto L64
            r0 = r3
        L64:
            java.lang.String r3 = "description_long"
            java.lang.Object r3 = r4.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            boolean r4 = android.text.TextUtils.isEmpty(r3)
            if (r4 != 0) goto L73
        L72:
            r1 = r3
        L73:
            r3 = 2
            java.lang.String[] r3 = new java.lang.String[r3]
            r4 = 0
            r3[r4] = r0
            r4 = 1
            r3[r4] = r1
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ac.a(android.content.Context, com.xiaomi.push.hs):java.lang.String[]");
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
        To view partially-correct add '--show-bad-code' argument
    */
    private static int d(java.util.Map<java.lang.String, java.lang.String> r3) {
        /*
            r0 = 0
            if (r3 == 0) goto L3f
            java.lang.String r1 = "notification_top_frequency"
            java.lang.Object r3 = r3.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L3f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2a
            r1.<init>()     // Catch: java.lang.Exception -> L2a
            java.lang.String r2 = "fre of top notification is "
            r1.append(r2)     // Catch: java.lang.Exception -> L2a
            r1.append(r3)     // Catch: java.lang.Exception -> L2a
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L2a
            com.xiaomi.channel.commonutils.logger.b.c(r1)     // Catch: java.lang.Exception -> L2a
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Exception -> L2a
            goto L40
        L2a:
            r3 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "parsing top notification frequency error: "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            com.xiaomi.channel.commonutils.logger.b.d(r3)
        L3f:
            r3 = 0
        L40:
            int r3 = java.lang.Math.max(r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ac.d(java.util.Map):int");
    }

    public static boolean d(ib ibVar) {
        return ibVar.a() == hf.Registration;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int e(java.util.Map<java.lang.String, java.lang.String> r3) {
        /*
            r0 = 0
            if (r3 == 0) goto L3f
            java.lang.String r1 = "notification_top_period"
            java.lang.Object r3 = r3.get(r1)
            java.lang.String r3 = (java.lang.String) r3
            boolean r1 = android.text.TextUtils.isEmpty(r3)
            if (r1 != 0) goto L3f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L2a
            r1.<init>()     // Catch: java.lang.Exception -> L2a
            java.lang.String r2 = "prd of top notification is "
            r1.append(r2)     // Catch: java.lang.Exception -> L2a
            r1.append(r3)     // Catch: java.lang.Exception -> L2a
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Exception -> L2a
            com.xiaomi.channel.commonutils.logger.b.c(r1)     // Catch: java.lang.Exception -> L2a
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Exception -> L2a
            goto L40
        L2a:
            r3 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "parsing top notification period error: "
            r1.append(r2)
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            com.xiaomi.channel.commonutils.logger.b.d(r3)
        L3f:
            r3 = 0
        L40:
            int r3 = java.lang.Math.max(r0, r3)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.ac.e(java.util.Map):int");
    }

    public static boolean e(ib ibVar) {
        return m713a(ibVar) || c(ibVar) || m717b(ibVar);
    }
}
