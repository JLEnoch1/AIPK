package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.xiaomi.mipush.sdk.b;
import com.xiaomi.push.Cif;
import com.xiaomi.push.bm;
import com.xiaomi.push.ev;
import com.xiaomi.push.g;
import com.xiaomi.push.hf;
import com.xiaomi.push.hp;
import com.xiaomi.push.hs;
import com.xiaomi.push.ht;
import com.xiaomi.push.hv;
import com.xiaomi.push.ie;
import com.xiaomi.push.ig;
import com.xiaomi.push.il;
import com.xiaomi.push.im;
import com.xiaomi.push.ip;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class MiPushClient4Hybrid {
    private static MiPushCallback sCallback;
    private static Map<String, b.a> dataMap = new HashMap();
    private static Map<String, Long> sRegisterTimeMap = new HashMap();

    public static class MiPushCallback {
        public void onCommandResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveRegisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveUnregisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }
    }

    private static void addPullNotificationTime(Context context, String str) {
        context.getSharedPreferences("mipush_extra", 0).edit().putLong("last_pull_notification_" + str, System.currentTimeMillis()).commit();
    }

    private static short getDeviceStatus(MiPushMessage miPushMessage, boolean z) {
        String str = miPushMessage.getExtra() == null ? "" : miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
        int iIntValue = !TextUtils.isEmpty(str) ? Integer.valueOf(str).intValue() : 0;
        if (!z) {
            iIntValue = (iIntValue & (-4)) + g.a.NOT_ALLOWED.a();
        }
        return (short) iIntValue;
    }

    public static boolean isRegistered(Context context, String str) {
        return b.m189a(context).a(str) != null;
    }

    public static void onReceiveRegisterResult(Context context, ig igVar) {
        ArrayList arrayList;
        b.a aVar;
        String strB = igVar.b();
        if (igVar.a() == 0 && (aVar = dataMap.get(strB)) != null) {
            aVar.a(igVar.f847e, igVar.f848f);
            b.m189a(context).a(strB, aVar);
        }
        if (TextUtils.isEmpty(igVar.f847e)) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            arrayList.add(igVar.f847e);
        }
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(ev.COMMAND_REGISTER.f483a, arrayList, igVar.f837a, igVar.f846d, null);
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveRegisterResult(strB, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void onReceiveUnregisterResult(Context context, im imVar) {
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(ev.COMMAND_UNREGISTER.f483a, null, imVar.f913a, imVar.f921d, null);
        String strA = imVar.a();
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveUnregisterResult(strA, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        if (b.m189a(context).m194a(str2, str3, str)) {
            ArrayList arrayList = new ArrayList();
            b.a aVarA = b.m189a(context).a(str);
            if (aVarA != null) {
                arrayList.add(aVarA.f19236c);
                MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(ev.COMMAND_REGISTER.f483a, arrayList, 0L, null, null);
                MiPushCallback miPushCallback = sCallback;
                if (miPushCallback != null) {
                    miPushCallback.onReceiveRegisterResult(str, miPushCommandMessageGenerateCommandMessage);
                }
            }
            if (shouldPullNotification(context, str)) {
                ie ieVar = new ie();
                ieVar.b(str2);
                ieVar.c(hp.PullOfflineMessage.f652a);
                ieVar.a(com.xiaomi.push.service.at.a());
                ieVar.a(false);
                an.a(context).a(ieVar, hf.Notification, false, true, null, false, str, str2);
                com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid pull offline pass through message");
                addPullNotificationTime(context, str);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - (sRegisterTimeMap.get(str) != null ? sRegisterTimeMap.get(str).longValue() : 0L)) < PushUIConfig.dismissTime) {
            com.xiaomi.channel.commonutils.logger.b.m148a("MiPushClient4Hybrid  Could not send register message within 5s repeatedly.");
            return;
        }
        sRegisterTimeMap.put(str, Long.valueOf(jCurrentTimeMillis));
        String strA = bm.a(6);
        b.a aVar = new b.a(context);
        aVar.c(str2, str3, strA);
        dataMap.put(str, aVar);
        Cif cif = new Cif();
        cif.a(com.xiaomi.push.service.at.a());
        cif.b(str2);
        cif.e(str3);
        cif.d(str);
        cif.f(strA);
        cif.c(com.xiaomi.push.g.m475a(context, context.getPackageName()));
        cif.b(com.xiaomi.push.g.a(context, context.getPackageName()));
        cif.h("3_8_5");
        cif.a(30805);
        cif.a(ht.Init);
        if (!com.xiaomi.push.l.d()) {
            String strG = com.xiaomi.push.i.g(context);
            if (!TextUtils.isEmpty(strG)) {
                cif.i(bm.a(strG));
            }
        }
        int iA = com.xiaomi.push.i.a();
        if (iA >= 0) {
            cif.c(iA);
        }
        ie ieVar2 = new ie();
        ieVar2.c(hp.HybridRegister.f652a);
        ieVar2.b(b.m189a(context).m190a());
        ieVar2.d(context.getPackageName());
        ieVar2.a(ip.a(cif));
        ieVar2.a(com.xiaomi.push.service.at.a());
        an.a(context).a(ieVar2, hf.Notification, (hs) null);
    }

    public static void removeDuplicateCache(Context context, MiPushMessage miPushMessage) {
        String messageId = miPushMessage.getExtra() != null ? miPushMessage.getExtra().get("jobkey") : null;
        if (TextUtils.isEmpty(messageId)) {
            messageId = miPushMessage.getMessageId();
        }
        al.a(context, messageId);
    }

    public static void reportMessageArrived(Context context, MiPushMessage miPushMessage, boolean z) {
        if (miPushMessage == null || miPushMessage.getExtra() == null) {
            com.xiaomi.channel.commonutils.logger.b.m148a("do not ack message, message is null");
            return;
        }
        try {
            hv hvVar = new hv();
            hvVar.b(b.m189a(context).m190a());
            hvVar.a(miPushMessage.getMessageId());
            hvVar.a(Long.valueOf(miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS)).longValue());
            hvVar.a(getDeviceStatus(miPushMessage, z));
            if (!TextUtils.isEmpty(miPushMessage.getTopic())) {
                hvVar.c(miPushMessage.getTopic());
            }
            an.a(context).a(hvVar, hf.AckMessage, false, PushMessageHelper.generateMessage(miPushMessage));
            com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid ack mina message, messageId is " + miPushMessage.getMessageId());
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        MiPushClient.reportMessageClicked(context, miPushMessage);
    }

    public static void setCallback(MiPushCallback miPushCallback) {
        sCallback = miPushCallback;
    }

    private static boolean shouldPullNotification(Context context, String str) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("mipush_extra", 0);
        StringBuilder sb = new StringBuilder();
        sb.append("last_pull_notification_");
        sb.append(str);
        return Math.abs(System.currentTimeMillis() - sharedPreferences.getLong(sb.toString(), -1L)) > Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    }

    public static void unregisterPush(Context context, String str) {
        sRegisterTimeMap.remove(str);
        b.a aVarA = b.m189a(context).a(str);
        if (aVarA == null) {
            return;
        }
        il ilVar = new il();
        ilVar.a(com.xiaomi.push.service.at.a());
        ilVar.d(str);
        ilVar.b(aVarA.f227a);
        ilVar.c(aVarA.f19236c);
        ilVar.e(aVarA.f19235b);
        ie ieVar = new ie();
        ieVar.c(hp.HybridUnregister.f652a);
        ieVar.b(b.m189a(context).m190a());
        ieVar.d(context.getPackageName());
        ieVar.a(ip.a(ilVar));
        ieVar.a(com.xiaomi.push.service.at.a());
        an.a(context).a(ieVar, hf.Notification, (hs) null);
        b.m189a(context).b(str);
    }

    public static void uploadClearMessageData(Context context, LinkedList<? extends Object> linkedList) {
        com.xiaomi.push.service.ac.a(context, linkedList);
    }
}
