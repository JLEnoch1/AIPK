package com.aliyun.ams.emas.push;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.aliyun.ams.emas.push.notification.CPushMessage;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.JsonUtility;
import java.util.Map;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class b {
    b() {
    }

    public static void a(Context context, Intent intent, IAgooPushConfig iAgooPushConfig, IAgooPushCallback iAgooPushCallback) {
        Map<String, String> map;
        try {
            String stringExtra = intent.getStringExtra("id");
            if (TextUtils.isEmpty(stringExtra)) {
                ALog.e("AgooPushHandler", "handle message Null messageId!", new Object[0]);
                return;
            }
            String stringExtra2 = intent.getStringExtra(AgooConstants.MESSAGE_BODY);
            String stringExtra3 = intent.getStringExtra("task_id");
            String stringExtra4 = intent.getStringExtra("extData");
            String stringExtra5 = intent.getStringExtra(AgooConstants.MESSAGE_SOURCE);
            if (TextUtils.isEmpty(stringExtra2)) {
                ALog.e("AgooPushHandler", "handle message json body is Empty!", new Object[0]);
                return;
            }
            try {
                map = JsonUtility.toMap(new JSONObject(stringExtra2));
            } catch (JSONException e) {
                ALog.e("AgooPushHandler", "Parse json error:", e, new Object[0]);
                map = null;
            }
            Map<String, String> map2 = map;
            try {
                int i = Integer.parseInt(map2.get("type"));
                h.importantLogger.d("handle message, messageId:" + stringExtra + ", type:" + i + ", msg receive:" + stringExtra2);
                for (Map.Entry<String, String> entry : map2.entrySet()) {
                    h.importantLogger.d(entry.getKey() + " --> " + entry.getValue());
                }
                String str = map2.get("msg_id");
                map2.put("task_id", stringExtra3);
                map2.put("extData", stringExtra4);
                map2.put(AgooConstants.MESSAGE_SOURCE, stringExtra5);
                map2.put(AgooConstants.MESSAGE_BODY_MSG_ID_ALIYUN_FLAG, str);
                if (h.b()) {
                    h.importantLogger.d("Push received in DoNotDisturb time window, ignored.");
                } else {
                    a(context, iAgooPushConfig, iAgooPushCallback, stringExtra, map2, i);
                }
            } catch (Throwable th) {
                ALog.e("AgooPushHandler", "Wrong message Type Define!", th, new Object[0]);
            }
        } catch (Throwable th2) {
            ALog.e("AgooPushHandler", "onHandleCallException", th2, new Object[0]);
        }
    }

    public static void b(Context context, Intent intent, IAgooPushCallback iAgooPushCallback) {
        try {
            String stringExtra = intent.getStringExtra(AgooMessageReceiver.MESSAGE_ID);
            String stringExtra2 = intent.getStringExtra("title");
            String stringExtra3 = intent.getStringExtra("summary");
            String stringExtra4 = intent.getStringExtra("extraMap");
            int intExtra = intent.getIntExtra("notificationOpenType", 1);
            String stringExtra5 = intent.getStringExtra("group");
            h.importantLogger.d("notification deleted " + stringExtra);
            if (!TextUtils.isEmpty(stringExtra5)) {
                com.aliyun.ams.emas.push.a.a.a().a(stringExtra5);
            }
            iAgooPushCallback.onNotificationRemoved(context, stringExtra2, stringExtra3, stringExtra4, intExtra, stringExtra);
        } catch (Throwable th) {
            ALog.e("AgooPushHandler", "Handle notification delete action failed.", th, new Object[0]);
        }
    }

    private static void a(Context context, IAgooPushConfig iAgooPushConfig, Map<String, String> map, g gVar) {
        String str = map.get("image");
        String str2 = map.get("big_picture");
        String str3 = map.get(AgooConstants.MESSAGE_BODY_GROUP);
        boolean zCheckNotificationShowInInnerGroup = iAgooPushConfig.checkNotificationShowInInnerGroup(map);
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            gVar.a(iAgooPushConfig.customNotificationUI(context, map), (!TextUtils.isEmpty(str3) || zCheckNotificationShowInInnerGroup) ? iAgooPushConfig.customSummaryNotification(context, map) : null);
        } else {
            ThreadPoolExecutorFactory.execute(new c(iAgooPushConfig, context, map, str3, zCheckNotificationShowInInnerGroup, Looper.myLooper() != null ? new Handler(Looper.myLooper()) : null, gVar));
        }
    }

    private static void a(Context context, IAgooPushConfig iAgooPushConfig, IAgooPushCallback iAgooPushCallback, String str, Map<String, String> map, int i) {
        com.aliyun.ams.emas.push.notification.b bVar = new com.aliyun.ams.emas.push.notification.b();
        if (i != 1) {
            if (i != 2) {
                ALog.e("AgooPushHandler", "Wrong message Type Define!", new Object[0]);
                return;
            }
            try {
                CPushMessage cPushMessageA = bVar.a(map, Config.b(context), str);
                if (cPushMessageA != null) {
                    h.a(context, cPushMessageA.getMessageId(), i);
                    try {
                        ALog.i("AgooPushHandler", "messageId=" + cPushMessageA.getMessageId() + ";appId=" + cPushMessageA.getAppId() + ";messageType=msg", null, 1);
                    } catch (Throwable th) {
                        ALog.e("AgooPushHandler", "ut log error", th, new Object[0]);
                    }
                    iAgooPushCallback.onMessageArrived(context, cPushMessageA);
                    return;
                }
                return;
            } catch (Throwable th2) {
                ALog.e("AgooPushHandler", "Custom message parse error:", th2, new Object[0]);
                return;
            }
        }
        try {
            String strB = Config.b(context);
            com.aliyun.ams.emas.push.notification.a aVarB = bVar.b(map, strB, str);
            if (aVarB != null) {
                h.a(context, aVarB.f(), i);
                if (iAgooPushConfig.showNotificationNow(context, map)) {
                    String strO = aVarB.o();
                    if (!TextUtils.isEmpty(strO)) {
                        com.aliyun.ams.emas.push.a.a.a().a(strO, aVarB);
                    }
                    a(context, iAgooPushConfig, map, new e(map, aVarB, bVar, context, iAgooPushCallback));
                    return;
                }
                h.importantLogger.i("do not build notification as user request");
                iAgooPushCallback.onNotificationReceivedWithoutShow(context, aVarB.b(), aVarB.c(), aVarB.e(), aVarB.a(), aVarB.h(), aVarB.d());
                return;
            }
            ALog.e("AgooPushHandler", "Notify title is null or server push data Error appId =  " + strB, new Object[0]);
        } catch (Throwable th3) {
            ALog.e("AgooPushHandler", "Notify message error:", th3, new Object[0]);
        }
    }

    public static void a(Context context, Intent intent, IAgooPushCallback iAgooPushCallback) {
        try {
            String stringExtra = intent.getStringExtra(AgooMessageReceiver.MESSAGE_ID);
            String stringExtra2 = intent.getStringExtra("title");
            String stringExtra3 = intent.getStringExtra("summary");
            String stringExtra4 = intent.getStringExtra("extraMap");
            String stringExtra5 = intent.getStringExtra("group");
            int intExtra = intent.getIntExtra("notificationOpenType", 1);
            h.importantLogger.d("notification opened " + stringExtra);
            if (!TextUtils.isEmpty(stringExtra5)) {
                com.aliyun.ams.emas.push.a.a.a().a(stringExtra5);
            }
            iAgooPushCallback.onNotificationOpened(context, stringExtra2, stringExtra3, stringExtra4, intExtra);
        } catch (Throwable th) {
            ALog.e("AgooPushHandler", "Handle notification open action failed.", th, new Object[0]);
        }
    }
}
