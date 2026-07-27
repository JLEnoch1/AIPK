package com.aliyun.ams.emas.push.notification;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.alibaba.sdk.android.logger.ILog;
import com.aliyun.ams.emas.push.AgooMessageReceiver;
import com.aliyun.ams.emas.push.h;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.agoo.TaobaoRegister;
import java.util.Iterator;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static final int TYPE_FROM_ACTIVITY = 1;
    public static final int TYPE_FROM_SERVICE = 0;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v14, types: [android.content.Intent] */
    /* JADX WARN: Type inference failed for: r3v10, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v6, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v9, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r7v10, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v8, types: [int] */
    /* JADX WARN: Type inference failed for: r7v9 */
    public int a(Intent intent, Context context, int i) {
        String str;
        ILog iLog;
        StringBuilder sb;
        String str2;
        String str3;
        String str4;
        ?? r7;
        ?? r3;
        ?? r32;
        ?? r72;
        boolean z;
        Class<?> clsA = h.a();
        if (!AgooConstants.NOTIFICATION_TYPE_OPEN.equals(intent.getStringExtra(AgooConstants.ACTION_TYPE))) {
            if (!AgooConstants.NOTIFICATION_TYPE_DELETE.equals(intent.getStringExtra(AgooConstants.ACTION_TYPE))) {
                if (AgooConstants.MESSAGE_TYPE_OPEN.equals(intent.getStringExtra(AgooConstants.ACTION_TYPE))) {
                    TaobaoRegister.clickMessage(context, intent.getStringExtra("msgId"), intent.getStringExtra("extData"));
                    return 0;
                }
                if (!AgooConstants.MESSAGE_TYPE_DELETE.equals(intent.getStringExtra(AgooConstants.ACTION_TYPE))) {
                    return 0;
                }
                TaobaoRegister.dismissMessage(context, intent.getStringExtra("msgId"), intent.getStringExtra("extData"));
                return 0;
            }
            String stringExtra = intent.getStringExtra("msgId");
            intent.getStringExtra("task_id");
            String stringExtra2 = intent.getStringExtra("extData");
            try {
                Intent intent2 = new Intent();
                intent2.setPackage(context.getPackageName());
                intent2.setAction(AgooMessageReceiver.NOTIFICATION_REMOVED_ACTION);
                intent2.putExtra(AgooMessageReceiver.MESSAGE_ID, stringExtra);
                intent2.putExtra("title", intent.getStringExtra("title"));
                intent2.putExtra("summary", intent.getStringExtra("summary"));
                intent2.putExtra("extraMap", intent.getStringExtra("extraMap"));
                intent2.putExtra("notificationOpenType", intent.getIntExtra("notificationOpenType", 1));
                intent2.putExtra("group", intent.getStringExtra("group"));
                intent2.setFlags(32);
                if (clsA == null) {
                    context.sendBroadcast(intent2, context.getPackageName() + ".AGOO");
                } else {
                    intent2.setClass(context, clsA);
                    IntentDispatch.dispatchIntent(context, intent2, clsA.getName());
                }
                iLog = h.importantLogger;
                sb = new StringBuilder();
                str = "Delete msg(";
            } catch (Throwable th) {
                str = "Delete msg(";
                try {
                    ALog.e("MPS:CPushServiceListener", "send intent failed.", th, new Object[0]);
                    iLog = h.importantLogger;
                    sb = new StringBuilder();
                } catch (Throwable th2) {
                    h.importantLogger.i(str + stringExtra + ")");
                    TaobaoRegister.dismissMessage(context, stringExtra, stringExtra2);
                    throw th2;
                }
            }
            sb.append(str);
            sb.append(stringExtra);
            sb.append(")");
            iLog.i(sb.toString());
            TaobaoRegister.dismissMessage(context, stringExtra, stringExtra2);
            return 0;
        }
        Intent intent3 = (Intent) intent.getExtras().get(AgooConstants.KEY_REAL_INTENT);
        intent3.setFlags(335544320);
        String stringExtra3 = intent3.getStringExtra("msgId");
        String stringExtra4 = intent3.getStringExtra("title");
        ?? stringExtra5 = intent3.getStringExtra("summary");
        String stringExtra6 = intent.getStringExtra("extData");
        String stringExtra7 = intent.getStringExtra("group");
        int intExtra = intent3.getIntExtra("notificationOpenType", 1);
        ?? intExtra2 = intent3.getIntExtra("notificationId", 0);
        String stringExtra8 = intent3.getStringExtra("extraMap");
        try {
            ?? intent4 = new Intent();
            intent4.setPackage(context.getPackageName());
            intent4.setAction(AgooMessageReceiver.NOTIFICATION_OPENED_ACTION);
            intent4.putExtra(AgooMessageReceiver.MESSAGE_ID, stringExtra3);
            intent4.putExtra("title", stringExtra4);
            intent4.putExtra("summary", stringExtra5);
            intent4.putExtra("extraMap", stringExtra8);
            intent4.putExtra("notificationOpenType", intExtra);
            intent4.putExtra("notificationId", intExtra2);
            if (!TextUtils.isEmpty(stringExtra7)) {
                intent4.putExtra("group", stringExtra7);
            }
            intent4.setFlags(32);
            try {
                if (clsA == null) {
                    ?? r33 = context;
                    r33.sendBroadcast(intent4, context.getPackageName() + ".AGOO");
                    stringExtra5 = r33;
                } else {
                    Context context2 = context;
                    intent4.setClass(context2, clsA);
                    IntentDispatch.dispatchIntent(context2, intent4, clsA.getName());
                    stringExtra5 = context2;
                }
                if (i == 0 && "android.intent.action.MAIN".equals(intent3.getAction()) && g.a(context)) {
                    h.importantLogger.d("app is in front, action:" + intent3.getAction());
                } else {
                    try {
                        if (intExtra == 4) {
                            try {
                                ALog.i("MPS:CPushServiceListener", "open with no action", new Object[0]);
                            } catch (Throwable th3) {
                                th = th3;
                                r72 = "MPS:CPushServiceListener";
                                str2 = stringExtra6;
                                str3 = ")";
                                str4 = "Open msg(";
                                r3 = stringExtra5;
                                r7 = r72;
                                try {
                                    ALog.e(r7, "startActivity error", th, new Object[0]);
                                    h.importantLogger.i(str4 + stringExtra3 + str3);
                                    r32 = r3;
                                } catch (Throwable th4) {
                                    h.importantLogger.i(str4 + stringExtra3 + str3);
                                    TaobaoRegister.clickMessage(r3, stringExtra3, str2);
                                    throw th4;
                                }
                            }
                        } else {
                            intExtra2 = "MPS:CPushServiceListener";
                            if (intExtra == 1) {
                                ALog.i(intExtra2, "open app", new Object[0]);
                                if (i != 0) {
                                    ALog.w(intExtra2, "sdk version < 11 or start from activity, start app with launch activity", new Object[0]);
                                    stringExtra5.startActivity(intent3);
                                } else if (ContextCompat.checkSelfPermission(stringExtra5, "android.permission.GET_TASKS") == 0 && ContextCompat.checkSelfPermission(stringExtra5, "android.permission.REORDER_TASKS") == 0) {
                                    ActivityManager activityManager = (ActivityManager) stringExtra5.getSystemService("activity");
                                    Iterator<ActivityManager.RunningTaskInfo> it = activityManager.getRunningTasks(Integer.MAX_VALUE).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            z = true;
                                            break;
                                        }
                                        ActivityManager.RunningTaskInfo next = it.next();
                                        if (next.topActivity.getPackageName().equals(context.getPackageName())) {
                                            ALog.d(intExtra2, "move task to front", new Object[0]);
                                            try {
                                                activityManager.moveTaskToFront(next.id, 0);
                                                z = false;
                                                break;
                                            } catch (Throwable th5) {
                                                ALog.w(intExtra2, "move task to front fail", th5, new Object[0]);
                                            }
                                        }
                                    }
                                    if (true == z) {
                                        ALog.w(intExtra2, "do not find corresponing running task, start app with launch activity", new Object[0]);
                                        stringExtra5.startActivity(intent3);
                                    }
                                } else {
                                    ALog.d(intExtra2, "no get tasks and reorder tasks permission, start app with launch activity", new Object[0]);
                                    stringExtra5.startActivity(intent3);
                                }
                            } else {
                                if (intExtra == 2) {
                                    ALog.d(intExtra2, "open activity", new Object[0]);
                                } else if (intExtra == 3) {
                                    ALog.d(intExtra2, "open url", new Object[0]);
                                }
                                stringExtra5.startActivity(intent3);
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        r72 = intExtra2;
                    }
                }
                h.importantLogger.i("Open msg(" + stringExtra3 + ")");
                str2 = stringExtra6;
                r32 = stringExtra5;
            } catch (Throwable th7) {
                th = th7;
                str2 = stringExtra6;
                str3 = ")";
                str4 = "Open msg(";
                r7 = "MPS:CPushServiceListener";
                r3 = stringExtra5;
                ALog.e(r7, "startActivity error", th, new Object[0]);
                h.importantLogger.i(str4 + stringExtra3 + str3);
                r32 = r3;
                TaobaoRegister.clickMessage(r32, stringExtra3, str2);
                return 0;
            }
        } catch (Throwable th8) {
            th = th8;
            stringExtra5 = context;
        }
        TaobaoRegister.clickMessage(r32, stringExtra3, str2);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int a(Intent intent, Context context) {
        return a(intent, context, 0);
    }
}
