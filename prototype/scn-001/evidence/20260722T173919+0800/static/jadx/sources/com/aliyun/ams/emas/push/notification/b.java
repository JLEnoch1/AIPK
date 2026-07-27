package com.aliyun.ams.emas.push.notification;

import android.R;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.aliyun.ams.emas.push.MsgService;
import com.aliyun.ams.emas.push.NotificationActivity;
import com.aliyun.ams.emas.push.h;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.JsonUtility;
import java.util.HashMap;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final String APP_ID = "appId";
    public static final String EXTRA_MAP = "extraMap";
    public static final String EXT_DATA = "extData";
    public static final String MSG_ID = "msgId";
    public static final String NOTIFICATION_GROUP = "group";
    public static final String NOTIFICATION_ID = "notificationId";
    public static final String NOTIFICATION_OPEN_TYPE = "notificationOpenType";
    public static final String SUMMARY = "summary";
    public static final String TAG = "MPS:MessageNotification";
    public static final String TASK_ID = "task_id";
    public static final String TITLE = "title";

    public CPushMessage a(Map<String, String> map, String str, String str2) {
        String str3 = map.get("title");
        String str4 = map.get("content");
        String str5 = map.get("extData");
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            ALog.e(TAG, "Message title or content is empty:" + map.toString(), new Object[0]);
            return null;
        }
        CPushMessage cPushMessage = new CPushMessage();
        cPushMessage.setMessageId(str2);
        cPushMessage.setAppId(str);
        cPushMessage.setTitle(str3);
        cPushMessage.setContent(str4);
        cPushMessage.setTraceInfo(str5);
        return cPushMessage;
    }

    public a b(Map<String, String> map, String str, String str2) {
        String str3 = map.get("title");
        String str4 = map.get("content");
        if (TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4)) {
            ALog.e(TAG, "title or content of notify is empty: " + map, new Object[0]);
            return null;
        }
        a aVar = new a();
        String strValueOf = map.get("open");
        if (TextUtils.isEmpty(strValueOf)) {
            strValueOf = String.valueOf(1);
        }
        String str5 = map.get("url");
        String str6 = map.get("activity");
        String str7 = map.get("ext");
        String str8 = map.get("task_id");
        String str9 = map.get("extData");
        String str10 = map.get("notification_channel");
        String str11 = map.get("notify_id");
        String str12 = map.get(AgooConstants.MESSAGE_BODY_GROUP);
        String str13 = map.get(AgooConstants.KEY_BADGE);
        int i = !TextUtils.isEmpty(str11) ? Integer.parseInt(str11) : h.c();
        aVar.e(str);
        aVar.d(str2);
        aVar.h(str8);
        aVar.i(str9);
        aVar.k(map.get(AgooConstants.MESSAGE_SOURCE));
        aVar.a(str3);
        aVar.b(str4);
        aVar.a(Integer.parseInt(strValueOf));
        if (TextUtils.isEmpty(str5)) {
            str5 = null;
        }
        aVar.c(str5);
        if (TextUtils.isEmpty(str6)) {
            str6 = null;
        }
        aVar.f(str6);
        aVar.b(i);
        aVar.j(str10);
        aVar.l(str12);
        if (!TextUtils.isEmpty(str7)) {
            try {
                Map<String, String> map2 = JsonUtility.toMap(new JSONObject(str7));
                map2.put("_ALIYUN_NOTIFICATION_ID_", String.valueOf(aVar.i()));
                if (map2.containsKey("_ALIYUN_NOTIFICATION_PRIORITY_")) {
                    aVar.g(map2.get("_ALIYUN_NOTIFICATION_PRIORITY_"));
                } else {
                    aVar.g(String.valueOf(0));
                }
                map2.put(AgooConstants.MESSAGE_BODY_MSG_ID_ALIYUN_FLAG, map.get(AgooConstants.MESSAGE_BODY_MSG_ID_ALIYUN_FLAG));
                aVar.a(map2);
            } catch (JSONException e) {
                ALog.e(TAG, "Parse inner json(ext) error:", e, new Object[0]);
            }
        }
        if (!TextUtils.isEmpty(str13)) {
            if (aVar.e() == null) {
                aVar.a(new HashMap());
            }
            aVar.e().put(AgooConstants.LOCAL_ALIYUN_NOTIFICATION_BADGE, str13);
            aVar.n(str13);
        }
        return aVar;
    }

    public void a(Context context, Notification notification, Notification notification2, a aVar) {
        try {
            NotificationManager notificationManager = (NotificationManager) context.getSystemService(RemoteMessageConst.NOTIFICATION);
            String str = "";
            if (notification == null) {
                c cVar = new c();
                cVar.a(aVar.b());
                cVar.b(aVar.c());
                cVar.a(aVar.j());
                cVar.c(aVar.m());
                cVar.d(aVar.o());
                notification = cVar.a(context);
                if (notification == null) {
                    notification = new Notification(R.drawable.stat_notify_chat, "", System.currentTimeMillis());
                }
            }
            Intent intent = new Intent();
            intent.putExtra(APP_ID, aVar.g());
            intent.putExtra("msgId", aVar.f());
            intent.putExtra("task_id", aVar.k());
            intent.putExtra("extData", aVar.l());
            intent.putExtra(AgooConstants.MESSAGE_SOURCE, aVar.n());
            intent.setFlags(270532608);
            try {
                int iA = aVar.a();
                if (iA == 1) {
                    str = "app";
                    intent = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
                } else if (iA == 2) {
                    str = "activity";
                    try {
                        intent.setClass(context, Class.forName(aVar.h()));
                    } catch (Throwable th) {
                        ALog.e(TAG, "can't find certain activity class: ", th, new Object[0]);
                    }
                } else if (iA == 3) {
                    str = "url";
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(aVar.d()));
                } else if (iA == 4) {
                    str = "no action";
                }
                ALog.i(TAG, "open type:" + str, new Object[0]);
            } catch (Throwable th2) {
                ALog.e(TAG, "openType exception", th2, new Object[0]);
            }
            notification.contentIntent = a(context, aVar, intent, h.d());
            notification.deleteIntent = a(context, aVar, h.d());
            try {
                ALog.i(TAG, "messageId=" + aVar.f() + ";appId=" + aVar.g() + ";messageType=notify", null, 1);
            } catch (Throwable th3) {
                ALog.e(TAG, "ut log error", th3, new Object[0]);
            }
            com.aliyun.ams.emas.push.a.a.a().a(aVar.i());
            notificationManager.notify(aVar.i(), notification);
            h.importantLogger.d("push notify notification");
            String strO = aVar.o();
            String strP = aVar.p();
            if (notification2 != null) {
                if (!TextUtils.isEmpty(strO)) {
                    notificationManager.notify(strO.hashCode(), notification2);
                } else {
                    if (TextUtils.isEmpty(strP)) {
                        return;
                    }
                    notificationManager.notify(0, notification2);
                }
            }
        } catch (Throwable th4) {
            h.importantLogger.e("onNotification", th4);
            Log.e(TAG, Log.getStackTraceString(th4));
        }
    }

    private PendingIntent a(Context context, a aVar, int i) {
        Intent intent = new Intent();
        intent.setClassName(context.getPackageName(), MsgService.class.getName());
        intent.setAction(h.f3649a);
        intent.putExtra(AgooConstants.ACTION_TYPE, AgooConstants.NOTIFICATION_TYPE_DELETE);
        intent.putExtra("task_id", aVar.k());
        intent.putExtra("extData", aVar.l());
        intent.putExtra("msgId", aVar.f());
        intent.putExtra("title", aVar.b());
        intent.putExtra("summary", aVar.c());
        intent.putExtra("notificationOpenType", aVar.a());
        intent.putExtra("notificationId", aVar.i());
        intent.putExtra("group", aVar.o());
        if (aVar.e() != null) {
            intent.putExtra("extraMap", new JSONObject(aVar.e()).toString());
        }
        ALog.d(TAG, "delete content messageId:" + aVar.f(), new Object[0]);
        intent.putExtra(APP_ID, aVar.g());
        if (Build.VERSION.SDK_INT >= 23) {
            return PendingIntent.getService(context, i, intent, 201326592);
        }
        return PendingIntent.getService(context, i, intent, 134217728);
    }

    private PendingIntent a(Context context, a aVar, Intent intent, int i) {
        Intent intent2 = new Intent();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 <= 30 && context.getApplicationInfo().targetSdkVersion <= 30) {
            intent2.setClassName(context.getPackageName(), MsgService.class.getName());
        } else {
            intent2.setClassName(context.getPackageName(), NotificationActivity.class.getName());
        }
        intent2.setAction(h.f3649a);
        intent2.putExtra(AgooConstants.ACTION_TYPE, AgooConstants.NOTIFICATION_TYPE_OPEN);
        intent2.putExtra("task_id", aVar.k());
        intent2.putExtra("extData", aVar.l());
        String strO = aVar.o();
        if (!TextUtils.isEmpty(strO)) {
            intent2.putExtra("group", strO);
        }
        intent.putExtra("title", aVar.b());
        intent.putExtra("summary", aVar.c());
        intent.putExtra("msgId", aVar.f());
        intent.putExtra(APP_ID, aVar.g());
        intent.putExtra("notificationOpenType", aVar.a());
        intent.putExtra("notificationId", aVar.i());
        if (!TextUtils.isEmpty(strO)) {
            intent.putExtra("group", strO);
        }
        intent2.putExtra("msgId", aVar.f());
        if (aVar.e() != null) {
            intent.putExtra("extraMap", new JSONObject(aVar.e()).toString());
        }
        ALog.d(TAG, "build content messageId:" + aVar.f(), new Object[0]);
        intent2.putExtra(AgooConstants.KEY_REAL_INTENT, intent);
        if (i2 > 30 || context.getApplicationInfo().targetSdkVersion > 30) {
            return PendingIntent.getActivity(context, i, intent2, 201326592);
        }
        if (i2 >= 23) {
            return PendingIntent.getService(context, i, intent2, 201326592);
        }
        return PendingIntent.getService(context, i, intent2, 134217728);
    }
}
