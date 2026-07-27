package com.xiaomi.mipush.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.aliyun.ams.emas.push.AgooMessageReceiver;
import com.xiaomi.mipush.sdk.PushMessageHandler;
import com.xiaomi.push.bm;
import com.xiaomi.push.bu;
import com.xiaomi.push.el;
import com.xiaomi.push.hf;
import com.xiaomi.push.hp;
import com.xiaomi.push.hr;
import com.xiaomi.push.hs;
import com.xiaomi.push.ht;
import com.xiaomi.push.hv;
import com.xiaomi.push.hw;
import com.xiaomi.push.ib;
import com.xiaomi.push.ie;
import com.xiaomi.push.ii;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;
import com.xiaomi.push.iv;
import com.xiaomi.push.service.az;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.TimeZone;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public class al {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static al f19218a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Object f206a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static Queue<String> f207a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f208a;

    private al(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f208a = applicationContext;
        if (applicationContext == null) {
            this.f208a = context;
        }
    }

    public static Intent a(Context context, String str, Map<String, String> map, int i) {
        Intent launchIntentForPackage;
        String str2;
        Intent intent;
        StringBuilder sb;
        String message;
        String protocol;
        if (map == null) {
            return null;
        }
        if (i != 0) {
            return com.xiaomi.push.service.ac.a(context, str, map, i);
        }
        if (!map.containsKey("notify_effect")) {
            return null;
        }
        String str3 = map.get("notify_effect");
        String str4 = map.get("intent_flag");
        int i2 = -1;
        try {
            if (!TextUtils.isEmpty(str4)) {
                i2 = Integer.parseInt(str4);
            }
        } catch (NumberFormatException e) {
            com.xiaomi.channel.commonutils.logger.b.d("Cause by intent_flag: " + e.getMessage());
        }
        if (az.f19770a.equals(str3)) {
            try {
                launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(str);
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e2.getMessage());
                launchIntentForPackage = null;
            }
        } else if (az.f19771b.equals(str3)) {
            if (map.containsKey("intent_uri")) {
                String str5 = map.get("intent_uri");
                if (str5 != null) {
                    try {
                        intent = Intent.parseUri(str5, 1);
                    } catch (URISyntaxException e3) {
                        e = e3;
                        intent = null;
                    }
                    try {
                        intent.setPackage(str);
                    } catch (URISyntaxException e4) {
                        e = e4;
                        sb = new StringBuilder();
                        sb.append("Cause: ");
                        message = e.getMessage();
                        sb.append(message);
                        com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                    }
                    launchIntentForPackage = intent;
                }
            } else if (map.containsKey("class_name")) {
                String str6 = map.get("class_name");
                Intent intent2 = new Intent();
                intent2.setComponent(new ComponentName(str, str6));
                launchIntentForPackage = intent2;
            }
            launchIntentForPackage = null;
        } else {
            if (az.f19772c.equals(str3) && (str2 = map.get("web_uri")) != null) {
                String strTrim = str2.trim();
                if (!strTrim.startsWith("http://") && !strTrim.startsWith("https://")) {
                    strTrim = "http://" + strTrim;
                }
                try {
                    protocol = new URL(strTrim).getProtocol();
                } catch (MalformedURLException e5) {
                    e = e5;
                    intent = null;
                }
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    intent = new Intent("android.intent.action.VIEW");
                    try {
                        intent.setData(Uri.parse(strTrim));
                    } catch (MalformedURLException e6) {
                        e = e6;
                        sb = new StringBuilder();
                        sb.append("Cause: ");
                        message = e.getMessage();
                        sb.append(message);
                        com.xiaomi.channel.commonutils.logger.b.d(sb.toString());
                    }
                    launchIntentForPackage = intent;
                }
            }
            launchIntentForPackage = null;
        }
        if (launchIntentForPackage != null) {
            if (i2 >= 0) {
                launchIntentForPackage.setFlags(i2);
            }
            launchIntentForPackage.addFlags(268435456);
            try {
                if (context.getPackageManager().resolveActivity(launchIntentForPackage, 65536) != null) {
                    return launchIntentForPackage;
                }
                com.xiaomi.channel.commonutils.logger.b.m148a("not resolve activity:" + launchIntentForPackage);
            } catch (Exception e7) {
                com.xiaomi.channel.commonutils.logger.b.d("Cause: " + e7.getMessage());
            }
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.xiaomi.mipush.sdk.PushMessageHandler.a a(com.xiaomi.push.ib r17, boolean r18, byte[] r19, java.lang.String r20, int r21, android.content.Intent r22) {
        /*
            Method dump skipped, instruction units count: 2708
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.al.a(com.xiaomi.push.ib, boolean, byte[], java.lang.String, int, android.content.Intent):com.xiaomi.mipush.sdk.PushMessageHandler$a");
    }

    private PushMessageHandler.a a(ib ibVar, byte[] bArr) {
        String str;
        String str2 = null;
        try {
            iq iqVarA = ah.a(this.f208a, ibVar);
            if (iqVarA == null) {
                com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an un-recognized message. " + ibVar.f774a);
                return null;
            }
            hf hfVarA = ibVar.a();
            com.xiaomi.channel.commonutils.logger.b.m148a("message arrived: processing an arrived message, action=" + hfVarA);
            if (am.f19219a[hfVarA.ordinal()] != 1) {
                return null;
            }
            if (ibVar.m596b()) {
                ii iiVar = (ii) iqVarA;
                hr hrVarA = iiVar.a();
                if (hrVarA != null) {
                    hs hsVar = ibVar.f775a;
                    if (hsVar != null && hsVar.m546a() != null) {
                        str2 = ibVar.f775a.f687a.get("jobkey");
                    }
                    MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(iiVar, ibVar.m588a(), false);
                    miPushMessageGenerateMessage.setArrivedMessage(true);
                    com.xiaomi.channel.commonutils.logger.b.m148a("message arrived: receive a message, msgid=" + hrVarA.m537a() + ", jobkey=" + str2);
                    return miPushMessageGenerateMessage;
                }
                str = "message arrived: receive an empty message without push content, drop it";
            } else {
                str = "message arrived: receiving an un-encrypt message(SendMessage).";
            }
        } catch (t e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            str = "message arrived: receive a message but decrypt failed. report when click.";
        } catch (iv e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            str = "message arrived: receive a message which action string is not valid. is the reg expired?";
        }
        com.xiaomi.channel.commonutils.logger.b.d(str);
        return null;
    }

    public static al a(Context context) {
        if (f19218a == null) {
            f19218a = new al(context);
        }
        return f19218a;
    }

    private void a() {
        SharedPreferences sharedPreferences = this.f208a.getSharedPreferences("mipush_extra", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - sharedPreferences.getLong(Constants.SP_KEY_LAST_REINITIALIZE, 0L)) > 1800000) {
            MiPushClient.reInitialize(this.f208a, ht.PackageUnregistered);
            sharedPreferences.edit().putLong(Constants.SP_KEY_LAST_REINITIALIZE, jCurrentTimeMillis).commit();
        }
    }

    public static void a(Context context, String str) {
        synchronized (f206a) {
            f207a.remove(str);
            b.m189a(context);
            SharedPreferences sharedPreferencesA = b.a(context);
            String strA = bm.a(f207a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("pref_msg_ids", strA);
            com.xiaomi.push.r.a(editorEdit);
        }
    }

    private void a(hw hwVar) {
        String strA = hwVar.a();
        com.xiaomi.channel.commonutils.logger.b.b("receive ack " + strA);
        Map<String, String> mapM560a = hwVar.m560a();
        if (mapM560a != null) {
            String str = mapM560a.get("real_source");
            if (TextUtils.isEmpty(str)) {
                return;
            }
            com.xiaomi.channel.commonutils.logger.b.b("receive ack : messageId = " + strA + "  realSource = " + str);
            bu.a(this.f208a).a(strA, str, Boolean.valueOf(hwVar.f730a == 0));
        }
    }

    private void a(ib ibVar) {
        com.xiaomi.channel.commonutils.logger.b.m148a("receive a message but decrypt failed. report now.");
        ie ieVar = new ie(ibVar.m588a().f685a, false);
        ieVar.c(hp.DecryptMessageFail.f652a);
        ieVar.b(ibVar.m589a());
        ieVar.d(ibVar.f781b);
        HashMap map = new HashMap();
        ieVar.f793a = map;
        map.put("regid", MiPushClient.getRegId(this.f208a));
        an.a(this.f208a).a(ieVar, hf.Notification, false, (hs) null);
    }

    private void a(ie ieVar) {
        hw hwVar = new hw();
        hwVar.c(hp.CancelPushMessageACK.f652a);
        hwVar.a(ieVar.m603a());
        hwVar.a(ieVar.a());
        hwVar.b(ieVar.b());
        hwVar.e(ieVar.c());
        hwVar.a(0L);
        hwVar.d("success clear push message.");
        an.a(this.f208a).a(hwVar, hf.Notification, false, true, null, false, this.f208a.getPackageName(), b.m189a(this.f208a).m190a(), false);
    }

    private void a(ii iiVar, ib ibVar) {
        hs hsVarM588a = ibVar.m588a();
        hv hvVar = new hv();
        hvVar.b(iiVar.b());
        hvVar.a(iiVar.m624a());
        hvVar.a(iiVar.a().a());
        if (!TextUtils.isEmpty(iiVar.c())) {
            hvVar.c(iiVar.c());
        }
        if (!TextUtils.isEmpty(iiVar.d())) {
            hvVar.d(iiVar.d());
        }
        hvVar.a(ip.a(this.f208a, ibVar));
        an.a(this.f208a).a(hvVar, hf.AckMessage, hsVarM588a);
    }

    private void a(String str, long j, e eVar) {
        at atVarA = l.a(eVar);
        if (atVarA == null) {
            return;
        }
        if (j == 0) {
            synchronized (ae.class) {
                if (ae.a(this.f208a).m169a(str)) {
                    ae.a(this.f208a).c(str);
                    if ("syncing".equals(ae.a(this.f208a).a(atVarA))) {
                        ae.a(this.f208a).a(atVarA, "synced");
                    }
                }
            }
            return;
        }
        if (!"syncing".equals(ae.a(this.f208a).a(atVarA))) {
            ae.a(this.f208a).c(str);
            return;
        }
        synchronized (ae.class) {
            if (ae.a(this.f208a).m169a(str)) {
                if (ae.a(this.f208a).a(str) < 10) {
                    ae.a(this.f208a).b(str);
                    an.a(this.f208a).a(str, atVarA, eVar);
                } else {
                    ae.a(this.f208a).c(str);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static boolean m170a(Context context, String str) {
        synchronized (f206a) {
            b.m189a(context);
            SharedPreferences sharedPreferencesA = b.a(context);
            if (f207a == null) {
                String[] strArrSplit = sharedPreferencesA.getString("pref_msg_ids", "").split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                f207a = new LinkedList();
                for (String str2 : strArrSplit) {
                    f207a.add(str2);
                }
            }
            if (f207a.contains(str)) {
                return true;
            }
            f207a.add(str);
            if (f207a.size() > 25) {
                f207a.poll();
            }
            String strA = bm.a(f207a, Constants.ACCEPT_TIME_SEPARATOR_SP);
            SharedPreferences.Editor editorEdit = sharedPreferencesA.edit();
            editorEdit.putString("pref_msg_ids", strA);
            com.xiaomi.push.r.a(editorEdit);
            return false;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m171a(ib ibVar) {
        Map<String, String> mapM546a = ibVar.m588a() == null ? null : ibVar.m588a().m546a();
        if (mapM546a == null) {
            return false;
        }
        String str = mapM546a.get(Constants.EXTRA_KEY_PUSH_SERVER_ACTION);
        return TextUtils.equals(str, Constants.EXTRA_VALUE_HYBRID_MESSAGE) || TextUtils.equals(str, Constants.EXTRA_VALUE_PLATFORM_MESSAGE);
    }

    private void b(hw hwVar) {
        Context context;
        e eVar;
        com.xiaomi.channel.commonutils.logger.b.c("ASSEMBLE_PUSH : " + hwVar.toString());
        String strA = hwVar.a();
        Map<String, String> mapM560a = hwVar.m560a();
        if (mapM560a != null) {
            String str = mapM560a.get(Constants.ASSEMBLE_PUSH_REG_INFO);
            if (TextUtils.isEmpty(str)) {
                return;
            }
            if (str.contains("brand:" + af.FCM.name())) {
                com.xiaomi.channel.commonutils.logger.b.m148a("ASSEMBLE_PUSH : receive fcm token sync ack");
                context = this.f208a;
                eVar = e.ASSEMBLE_PUSH_FCM;
            } else {
                if (str.contains("brand:" + af.HUAWEI.name())) {
                    com.xiaomi.channel.commonutils.logger.b.m148a("ASSEMBLE_PUSH : receive hw token sync ack");
                    context = this.f208a;
                    eVar = e.ASSEMBLE_PUSH_HUAWEI;
                } else {
                    if (str.contains("brand:" + af.OPPO.name())) {
                        com.xiaomi.channel.commonutils.logger.b.m148a("ASSEMBLE_PUSH : receive COS token sync ack");
                        context = this.f208a;
                        eVar = e.ASSEMBLE_PUSH_COS;
                    } else {
                        if (!str.contains("brand:" + af.VIVO.name())) {
                            return;
                        }
                        com.xiaomi.channel.commonutils.logger.b.m148a("ASSEMBLE_PUSH : receive FTOS token sync ack");
                        context = this.f208a;
                        eVar = e.ASSEMBLE_PUSH_FTOS;
                    }
                }
            }
            i.b(context, eVar, str);
            a(strA, hwVar.f730a, eVar);
        }
    }

    private void b(ib ibVar) {
        hs hsVarM588a = ibVar.m588a();
        hv hvVar = new hv();
        hvVar.b(ibVar.m589a());
        hvVar.a(hsVarM588a.m545a());
        hvVar.a(hsVarM588a.m543a());
        if (!TextUtils.isEmpty(hsVarM588a.m550b())) {
            hvVar.c(hsVarM588a.m550b());
        }
        hvVar.a(ip.a(this.f208a, ibVar));
        an.a(this.f208a).a(hvVar, hf.AckMessage, false, ibVar.m588a());
    }

    public PushMessageHandler.a a(Intent intent) {
        String str;
        el elVarA;
        String packageName;
        String str2;
        el elVarA2;
        String packageName2;
        String str3;
        String action = intent.getAction();
        com.xiaomi.channel.commonutils.logger.b.m148a("receive an intent from server, action=" + action);
        String stringExtra = intent.getStringExtra("mrt");
        if (stringExtra == null) {
            stringExtra = Long.toString(System.currentTimeMillis());
        }
        String stringExtra2 = intent.getStringExtra(AgooMessageReceiver.MESSAGE_ID);
        int intExtra = intent.getIntExtra("eventMessageType", -1);
        if ("com.xiaomi.mipush.RECEIVE_MESSAGE".equals(action)) {
            byte[] byteArrayExtra = intent.getByteArrayExtra("mipush_payload");
            boolean booleanExtra = intent.getBooleanExtra("mipush_notified", false);
            if (byteArrayExtra == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an empty message, drop");
                el.a(this.f208a).a(this.f208a.getPackageName(), intent, AgooConstants.ACK_PACK_NULL);
                return null;
            }
            ib ibVar = new ib();
            try {
                ip.a(ibVar, byteArrayExtra);
                b bVarM189a = b.m189a(this.f208a);
                hs hsVarM588a = ibVar.m588a();
                hf hfVarA = ibVar.a();
                hf hfVar = hf.SendMessage;
                if (hfVarA == hfVar && hsVarM588a != null && !bVarM189a.m200e() && !booleanExtra) {
                    hsVarM588a.a("mrt", stringExtra);
                    hsVarM588a.a("mat", Long.toString(System.currentTimeMillis()));
                    if (m171a(ibVar)) {
                        com.xiaomi.channel.commonutils.logger.b.b("this is a mina's message, ack later");
                        hsVarM588a.a(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS, String.valueOf(hsVarM588a.m543a()));
                        hsVarM588a.a(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS, String.valueOf((int) ip.a(this.f208a, ibVar)));
                    } else {
                        b(ibVar);
                    }
                }
                if (ibVar.a() == hfVar && !ibVar.m596b()) {
                    if (com.xiaomi.push.service.ac.m713a(ibVar)) {
                        Object[] objArr = new Object[2];
                        objArr[0] = ibVar.b();
                        objArr[1] = hsVarM588a != null ? hsVarM588a.m545a() : "";
                        com.xiaomi.channel.commonutils.logger.b.m148a(String.format("drop an un-encrypted wake-up messages. %1$s, %2$s", objArr));
                        elVarA2 = el.a(this.f208a);
                        packageName2 = this.f208a.getPackageName();
                        str3 = String.format("13: %1$s", ibVar.b());
                    } else {
                        Object[] objArr2 = new Object[2];
                        objArr2[0] = ibVar.b();
                        objArr2[1] = hsVarM588a != null ? hsVarM588a.m545a() : "";
                        com.xiaomi.channel.commonutils.logger.b.m148a(String.format("drop an un-encrypted messages. %1$s, %2$s", objArr2));
                        elVarA2 = el.a(this.f208a);
                        packageName2 = this.f208a.getPackageName();
                        str3 = String.format("14: %1$s", ibVar.b());
                    }
                    elVarA2.a(packageName2, intent, str3);
                    return null;
                }
                if (ibVar.a() == hfVar && ibVar.m596b() && com.xiaomi.push.service.ac.m713a(ibVar) && (!booleanExtra || hsVarM588a == null || hsVarM588a.m546a() == null || !hsVarM588a.m546a().containsKey("notify_effect"))) {
                    Object[] objArr3 = new Object[2];
                    objArr3[0] = ibVar.b();
                    objArr3[1] = hsVarM588a != null ? hsVarM588a.m545a() : "";
                    com.xiaomi.channel.commonutils.logger.b.m148a(String.format("drop a wake-up messages which not has 'notify_effect' attr. %1$s, %2$s", objArr3));
                    el.a(this.f208a).a(this.f208a.getPackageName(), intent, String.format("25: %1$s", ibVar.b()));
                    return null;
                }
                if (bVarM189a.m198c() || ibVar.f774a == hf.Registration) {
                    if (!bVarM189a.m198c() || !bVarM189a.m201f()) {
                        return a(ibVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    }
                    if (ibVar.f774a == hf.UnRegistration) {
                        bVarM189a.m191a();
                        MiPushClient.clearExtras(this.f208a);
                        PushMessageHandler.a();
                    } else {
                        MiPushClient.unregisterPush(this.f208a);
                    }
                } else {
                    if (com.xiaomi.push.service.ac.m713a(ibVar)) {
                        return a(ibVar, booleanExtra, byteArrayExtra, stringExtra2, intExtra, intent);
                    }
                    boolean zM199d = bVarM189a.m199d();
                    com.xiaomi.channel.commonutils.logger.b.d("receive message without registration. need re-register!registered?" + zM199d);
                    el.a(this.f208a).a(this.f208a.getPackageName(), intent, AgooConstants.ACK_PACK_ERROR);
                    if (zM199d) {
                        a();
                    }
                }
            } catch (iv e) {
                e = e;
                elVarA = el.a(this.f208a);
                packageName = this.f208a.getPackageName();
                str2 = "16";
                elVarA.a(packageName, intent, str2);
                com.xiaomi.channel.commonutils.logger.b.a(e);
            } catch (Exception e2) {
                e = e2;
                elVarA = el.a(this.f208a);
                packageName = this.f208a.getPackageName();
                str2 = "17";
                elVarA.a(packageName, intent, str2);
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        } else {
            if ("com.xiaomi.mipush.ERROR".equals(action)) {
                MiPushCommandMessage miPushCommandMessage = new MiPushCommandMessage();
                ib ibVar2 = new ib();
                try {
                    byte[] byteArrayExtra2 = intent.getByteArrayExtra("mipush_payload");
                    if (byteArrayExtra2 != null) {
                        ip.a(ibVar2, byteArrayExtra2);
                    }
                } catch (iv unused) {
                }
                miPushCommandMessage.setCommand(String.valueOf(ibVar2.a()));
                miPushCommandMessage.setResultCode(intent.getIntExtra("mipush_error_code", 0));
                miPushCommandMessage.setReason(intent.getStringExtra("mipush_error_msg"));
                com.xiaomi.channel.commonutils.logger.b.d("receive a error message. code = " + intent.getIntExtra("mipush_error_code", 0) + ", msg= " + intent.getStringExtra("mipush_error_msg"));
                return miPushCommandMessage;
            }
            if ("com.xiaomi.mipush.MESSAGE_ARRIVED".equals(action)) {
                byte[] byteArrayExtra3 = intent.getByteArrayExtra("mipush_payload");
                if (byteArrayExtra3 == null) {
                    com.xiaomi.channel.commonutils.logger.b.d("message arrived: receiving an empty message, drop");
                    return null;
                }
                ib ibVar3 = new ib();
                try {
                    ip.a(ibVar3, byteArrayExtra3);
                    b bVarM189a2 = b.m189a(this.f208a);
                    if (com.xiaomi.push.service.ac.m713a(ibVar3)) {
                        str = "message arrived: receive ignore reg message, ignore!";
                    } else if (!bVarM189a2.m198c()) {
                        str = "message arrived: receive message without registration. need unregister or re-register!";
                    } else {
                        if (!bVarM189a2.m198c() || !bVarM189a2.m201f()) {
                            return a(ibVar3, byteArrayExtra3);
                        }
                        str = "message arrived: app info is invalidated";
                    }
                    com.xiaomi.channel.commonutils.logger.b.d(str);
                } catch (Exception e3) {
                    com.xiaomi.channel.commonutils.logger.b.d("fail to deal with arrived message. " + e3);
                }
            }
        }
        return null;
    }

    public List<String> a(TimeZone timeZone, TimeZone timeZone2, List<String> list) {
        if (timeZone.equals(timeZone2)) {
            return list;
        }
        long rawOffset = ((timeZone.getRawOffset() - timeZone2.getRawOffset()) / 1000) / 60;
        long j = ((((Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(0).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        long j2 = ((((Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[0]) * 60) + Long.parseLong(list.get(1).split(Constants.COLON_SEPARATOR)[1])) - rawOffset) + 1440) % 1440;
        ArrayList arrayList = new ArrayList();
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j / 60), Long.valueOf(j % 60)));
        arrayList.add(String.format("%1$02d:%2$02d", Long.valueOf(j2 / 60), Long.valueOf(j2 % 60)));
        return arrayList;
    }
}
