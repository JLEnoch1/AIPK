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
import com.xiaomi.push.cy;
import com.xiaomi.push.ek;
import com.xiaomi.push.el;
import com.xiaomi.push.ev;
import com.xiaomi.push.hf;
import com.xiaomi.push.hk;
import com.xiaomi.push.hp;
import com.xiaomi.push.hr;
import com.xiaomi.push.hs;
import com.xiaomi.push.ht;
import com.xiaomi.push.hv;
import com.xiaomi.push.hw;
import com.xiaomi.push.ia;
import com.xiaomi.push.ib;
import com.xiaomi.push.ic;
import com.xiaomi.push.id;
import com.xiaomi.push.ie;
import com.xiaomi.push.ig;
import com.xiaomi.push.ii;
import com.xiaomi.push.ik;
import com.xiaomi.push.im;
import com.xiaomi.push.io;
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
    */
    private PushMessageHandler.a a(ib ibVar, boolean z, byte[] bArr, String str, int i, Intent intent) {
        el elVarA;
        String packageName;
        String strM415a;
        int i2;
        String str2;
        MiPushMessage miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        miPushMessage = null;
        ArrayList arrayList = null;
        ArrayList arrayList2 = null;
        miPushMessage = null;
        ArrayList arrayList3 = null;
        miPushMessage = null;
        try {
            iq iqVarA = ah.a(this.f208a, ibVar);
            if (iqVarA == null) {
                com.xiaomi.channel.commonutils.logger.b.d("receiving an un-recognized message. " + ibVar.f774a);
                el.a(this.f208a).b(this.f208a.getPackageName(), ek.m415a(i), str, "18");
                return null;
            }
            hf hfVarA = ibVar.a();
            com.xiaomi.channel.commonutils.logger.b.m148a("processing a message, action=" + hfVarA);
            switch (am.f19219a[hfVarA.ordinal()]) {
                case 1:
                    if (!ibVar.m596b()) {
                        com.xiaomi.channel.commonutils.logger.b.d("receiving an un-encrypt message(SendMessage).");
                        return null;
                    }
                    if (b.m189a(this.f208a).m200e() && !z) {
                        com.xiaomi.channel.commonutils.logger.b.m148a("receive a message in pause state. drop it");
                        el.a(this.f208a).a(this.f208a.getPackageName(), ek.m415a(i), str, AgooConstants.ACK_PACK_NULL);
                        return null;
                    }
                    ii iiVar = (ii) iqVarA;
                    hr hrVarA = iiVar.a();
                    if (hrVarA == null) {
                        com.xiaomi.channel.commonutils.logger.b.d("receive an empty message without push content, drop it");
                        el.a(this.f208a).b(this.f208a.getPackageName(), ek.m415a(i), str, AgooConstants.REPORT_ENCRYPT_FAIL);
                        return null;
                    }
                    if (z) {
                        if (com.xiaomi.push.service.ac.m713a(ibVar)) {
                            MiPushClient.reportIgnoreRegMessageClicked(this.f208a, hrVarA.m537a(), ibVar.m588a(), ibVar.f781b, hrVarA.b());
                        } else {
                            MiPushClient.reportMessageClicked(this.f208a, hrVarA.m537a(), ibVar.m588a(), hrVarA.b());
                        }
                    }
                    if (!z) {
                        if (!TextUtils.isEmpty(iiVar.d()) && MiPushClient.aliasSetTime(this.f208a, iiVar.d()) < 0) {
                            MiPushClient.addAlias(this.f208a, iiVar.d());
                        } else if (!TextUtils.isEmpty(iiVar.c()) && MiPushClient.topicSubscribedTime(this.f208a, iiVar.c()) < 0) {
                            MiPushClient.addTopic(this.f208a, iiVar.c());
                        }
                    }
                    hs hsVar = ibVar.f775a;
                    String strM537a = (hsVar == null || hsVar.m546a() == null) ? null : ibVar.f775a.f687a.get("jobkey");
                    String str3 = strM537a;
                    if (TextUtils.isEmpty(strM537a)) {
                        strM537a = hrVarA.m537a();
                    }
                    if (z || !m170a(this.f208a, strM537a)) {
                        MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage(iiVar, ibVar.m588a(), z);
                        if (miPushMessageGenerateMessage.getPassThrough() == 0 && !z && com.xiaomi.push.service.ac.m714a(miPushMessageGenerateMessage.getExtra())) {
                            com.xiaomi.push.service.ac.m708a(this.f208a, ibVar, bArr);
                            return null;
                        }
                        com.xiaomi.channel.commonutils.logger.b.m148a("receive a message, msgid=" + hrVarA.m537a() + ", jobkey=" + strM537a);
                        if (z && miPushMessageGenerateMessage.getExtra() != null && miPushMessageGenerateMessage.getExtra().containsKey("notify_effect")) {
                            Map<String, String> extra = miPushMessageGenerateMessage.getExtra();
                            String str4 = extra.get("notify_effect");
                            int intExtra = intent.getIntExtra("notification_click_button", 0);
                            com.xiaomi.channel.commonutils.logger.b.m148a("click style button is " + intExtra);
                            if (intExtra != 0 && ibVar.m588a() != null) {
                                MiPushClient.clearNotification(this.f208a, ibVar.m588a().c());
                            }
                            if (com.xiaomi.push.service.ac.m713a(ibVar)) {
                                Intent intentA = a(this.f208a, ibVar.f781b, extra, intExtra);
                                intentA.putExtra("eventMessageType", i);
                                intentA.putExtra(AgooMessageReceiver.MESSAGE_ID, str);
                                intentA.putExtra("jobkey", str3);
                                String strC = hrVarA.c();
                                if (!TextUtils.isEmpty(strC)) {
                                    intentA.putExtra("payload", strC);
                                }
                                this.f208a.startActivity(intentA);
                                el.a(this.f208a).a(this.f208a.getPackageName(), ek.m415a(i), str, 3006, str4);
                            } else {
                                Context context = this.f208a;
                                Intent intentA2 = a(context, context.getPackageName(), extra, intExtra);
                                if (intentA2 != null) {
                                    if (!str4.equals(az.f19772c)) {
                                        intentA2.putExtra(PushMessageHelper.KEY_MESSAGE, miPushMessageGenerateMessage);
                                        intentA2.putExtra("eventMessageType", i);
                                        intentA2.putExtra(AgooMessageReceiver.MESSAGE_ID, str);
                                        intentA2.putExtra("jobkey", str3);
                                    }
                                    this.f208a.startActivity(intentA2);
                                    com.xiaomi.channel.commonutils.logger.b.m148a("start activity succ");
                                    el.a(this.f208a).a(this.f208a.getPackageName(), ek.m415a(i), str, 1006, str4);
                                    if (str4.equals(az.f19772c)) {
                                        el.a(this.f208a).a(this.f208a.getPackageName(), ek.m415a(i), str, AgooConstants.ACK_FLAG_NULL);
                                    }
                                }
                            }
                            return null;
                        }
                        miPushMessage = miPushMessageGenerateMessage;
                    } else {
                        com.xiaomi.channel.commonutils.logger.b.m148a("drop a duplicate message, key=" + strM537a);
                        el.a(this.f208a).c(this.f208a.getPackageName(), ek.m415a(i), str, "2:" + strM537a);
                    }
                    if (ibVar.m588a() == null && !z) {
                        a(iiVar, ibVar);
                    }
                    return miPushMessage;
                case 2:
                    ig igVar = (ig) iqVarA;
                    String str5 = b.m189a(this.f208a).f224a;
                    if (TextUtils.isEmpty(str5) || !TextUtils.equals(str5, igVar.m617a())) {
                        com.xiaomi.channel.commonutils.logger.b.m148a("bad Registration result:");
                        el.a(this.f208a).b(this.f208a.getPackageName(), ek.m415a(i), str, AgooConstants.REPORT_MESSAGE_NULL);
                        return null;
                    }
                    b.m189a(this.f208a).f224a = null;
                    long j = igVar.f837a;
                    Context context2 = this.f208a;
                    if (j == 0) {
                        b.m189a(context2).b(igVar.f847e, igVar.f848f, igVar.f854l);
                        elVarA = el.a(this.f208a);
                        packageName = this.f208a.getPackageName();
                        strM415a = ek.m415a(i);
                        i2 = 6006;
                        str2 = "1";
                    } else {
                        elVarA = el.a(context2);
                        packageName = this.f208a.getPackageName();
                        strM415a = ek.m415a(i);
                        i2 = 6006;
                        str2 = "2";
                    }
                    elVarA.a(packageName, strM415a, str, i2, str2);
                    if (!TextUtils.isEmpty(igVar.f847e)) {
                        arrayList3 = new ArrayList();
                        arrayList3.add(igVar.f847e);
                    }
                    MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(ev.COMMAND_REGISTER.f483a, arrayList3, igVar.f837a, igVar.f846d, null);
                    an.a(this.f208a).m187d();
                    return miPushCommandMessageGenerateCommandMessage;
                case 3:
                    if (((im) iqVarA).f913a == 0) {
                        b.m189a(this.f208a).m191a();
                        MiPushClient.clearExtras(this.f208a);
                    }
                    PushMessageHandler.a();
                    return miPushMessage;
                case 4:
                    ik ikVar = (ik) iqVarA;
                    if (ikVar.f888a == 0) {
                        MiPushClient.addTopic(this.f208a, ikVar.b());
                    }
                    if (!TextUtils.isEmpty(ikVar.b())) {
                        arrayList2 = new ArrayList();
                        arrayList2.add(ikVar.b());
                    }
                    StringBuilder sb = new StringBuilder();
                    sb.append("resp-cmd:");
                    ev evVar = ev.COMMAND_SUBSCRIBE_TOPIC;
                    sb.append(evVar);
                    sb.append(", ");
                    sb.append(ikVar.a());
                    com.xiaomi.channel.commonutils.logger.b.e(sb.toString());
                    return PushMessageHelper.generateCommandMessage(evVar.f483a, arrayList2, ikVar.f888a, ikVar.f894d, ikVar.c());
                case 5:
                    io ioVar = (io) iqVarA;
                    if (ioVar.f933a == 0) {
                        MiPushClient.removeTopic(this.f208a, ioVar.b());
                    }
                    if (!TextUtils.isEmpty(ioVar.b())) {
                        arrayList = new ArrayList();
                        arrayList.add(ioVar.b());
                    }
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("resp-cmd:");
                    ev evVar2 = ev.COMMAND_UNSUBSCRIBE_TOPIC;
                    sb2.append(evVar2);
                    sb2.append(", ");
                    sb2.append(ioVar.a());
                    com.xiaomi.channel.commonutils.logger.b.e(sb2.toString());
                    return PushMessageHelper.generateCommandMessage(evVar2.f483a, arrayList, ioVar.f933a, ioVar.f939d, ioVar.c());
                case 6:
                    cy.a(this.f208a.getPackageName(), this.f208a, iqVarA, hf.Command, bArr.length);
                    ia iaVar = (ia) iqVarA;
                    String strB = iaVar.b();
                    List<String> listM582a = iaVar.m582a();
                    if (iaVar.f762a == 0) {
                        if (TextUtils.equals(strB, ev.COMMAND_SET_ACCEPT_TIME.f483a) && listM582a != null && listM582a.size() > 1) {
                            MiPushClient.addAcceptTime(this.f208a, listM582a.get(0), listM582a.get(1));
                            if ("00:00".equals(listM582a.get(0)) && "00:00".equals(listM582a.get(1))) {
                                b.m189a(this.f208a).a(true);
                            } else {
                                b.m189a(this.f208a).a(false);
                            }
                            listM582a = a(TimeZone.getTimeZone("GMT+08"), TimeZone.getDefault(), listM582a);
                        } else if (TextUtils.equals(strB, ev.COMMAND_SET_ALIAS.f483a) && listM582a != null && listM582a.size() > 0) {
                            MiPushClient.addAlias(this.f208a, listM582a.get(0));
                        } else if (TextUtils.equals(strB, ev.COMMAND_UNSET_ALIAS.f483a) && listM582a != null && listM582a.size() > 0) {
                            MiPushClient.removeAlias(this.f208a, listM582a.get(0));
                        } else if (TextUtils.equals(strB, ev.COMMAND_SET_ACCOUNT.f483a) && listM582a != null && listM582a.size() > 0) {
                            MiPushClient.addAccount(this.f208a, listM582a.get(0));
                        } else if (TextUtils.equals(strB, ev.COMMAND_UNSET_ACCOUNT.f483a) && listM582a != null && listM582a.size() > 0) {
                            MiPushClient.removeAccount(this.f208a, listM582a.get(0));
                        } else if (TextUtils.equals(strB, ev.COMMAND_CHK_VDEVID.f483a)) {
                            if (listM582a != null && listM582a.size() > 0) {
                                com.xiaomi.push.i.a(this.f208a, listM582a.get(0));
                            }
                            return null;
                        }
                    }
                    com.xiaomi.channel.commonutils.logger.b.e("resp-cmd:" + strB + ", " + iaVar.a());
                    return PushMessageHelper.generateCommandMessage(strB, listM582a, iaVar.f762a, iaVar.f770d, iaVar.c());
                case 7:
                    cy.a(this.f208a.getPackageName(), this.f208a, iqVarA, hf.Notification, bArr.length);
                    if (iqVarA instanceof hw) {
                        hw hwVar = (hw) iqVarA;
                        String strA = hwVar.a();
                        com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + hwVar.b() + ", code:" + hwVar.f730a + ", " + strA);
                        if (hp.DisablePushMessage.f652a.equalsIgnoreCase(hwVar.f737d)) {
                            if (hwVar.f730a == 0) {
                                synchronized (ae.class) {
                                    if (ae.a(this.f208a).m169a(strA)) {
                                        ae.a(this.f208a).c(strA);
                                        ae aeVarA = ae.a(this.f208a);
                                        at atVar = at.DISABLE_PUSH;
                                        if ("syncing".equals(aeVarA.a(atVar))) {
                                            ae.a(this.f208a).a(atVar, "synced");
                                            MiPushClient.clearNotification(this.f208a);
                                            MiPushClient.clearLocalNotificationType(this.f208a);
                                            PushMessageHandler.a();
                                            an.a(this.f208a).m184b();
                                        }
                                    }
                                }
                            } else if ("syncing".equals(ae.a(this.f208a).a(at.DISABLE_PUSH))) {
                                synchronized (ae.class) {
                                    if (ae.a(this.f208a).m169a(strA)) {
                                        if (ae.a(this.f208a).a(strA) < 10) {
                                            ae.a(this.f208a).b(strA);
                                            an.a(this.f208a).a(true, strA);
                                        } else {
                                            ae.a(this.f208a).c(strA);
                                        }
                                    }
                                }
                            } else {
                                ae.a(this.f208a).c(strA);
                            }
                            break;
                        } else if (hp.EnablePushMessage.f652a.equalsIgnoreCase(hwVar.f737d)) {
                            if (hwVar.f730a == 0) {
                                synchronized (ae.class) {
                                    if (ae.a(this.f208a).m169a(strA)) {
                                        ae.a(this.f208a).c(strA);
                                        ae aeVarA2 = ae.a(this.f208a);
                                        at atVar2 = at.ENABLE_PUSH;
                                        if ("syncing".equals(aeVarA2.a(atVar2))) {
                                            ae.a(this.f208a).a(atVar2, "synced");
                                        }
                                    }
                                    break;
                                }
                            } else if ("syncing".equals(ae.a(this.f208a).a(at.ENABLE_PUSH))) {
                                synchronized (ae.class) {
                                    if (ae.a(this.f208a).m169a(strA)) {
                                        if (ae.a(this.f208a).a(strA) < 10) {
                                            ae.a(this.f208a).b(strA);
                                            an.a(this.f208a).a(false, strA);
                                        } else {
                                            ae.a(this.f208a).c(strA);
                                        }
                                    }
                                    break;
                                }
                            }
                        } else if (hp.ThirdPartyRegUpdate.f652a.equalsIgnoreCase(hwVar.f737d)) {
                            b(hwVar);
                        } else if (hp.UploadTinyData.f652a.equalsIgnoreCase(hwVar.f737d)) {
                            a(hwVar);
                        }
                    } else if (iqVarA instanceof ie) {
                        ie ieVar = (ie) iqVarA;
                        if ("registration id expired".equalsIgnoreCase(ieVar.f798d)) {
                            List<String> allAlias = MiPushClient.getAllAlias(this.f208a);
                            List<String> allTopic = MiPushClient.getAllTopic(this.f208a);
                            List<String> allUserAccount = MiPushClient.getAllUserAccount(this.f208a);
                            String acceptTime = MiPushClient.getAcceptTime(this.f208a);
                            com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + ieVar.f798d + ", " + ieVar.m603a());
                            MiPushClient.reInitialize(this.f208a, ht.RegIdExpired);
                            for (String str6 : allAlias) {
                                MiPushClient.removeAlias(this.f208a, str6);
                                MiPushClient.setAlias(this.f208a, str6, null);
                            }
                            for (String str7 : allTopic) {
                                MiPushClient.removeTopic(this.f208a, str7);
                                MiPushClient.subscribe(this.f208a, str7, null);
                            }
                            for (String str8 : allUserAccount) {
                                MiPushClient.removeAccount(this.f208a, str8);
                                MiPushClient.setUserAccount(this.f208a, str8, null);
                            }
                            String[] strArrSplit = acceptTime.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            if (strArrSplit.length == 2) {
                                MiPushClient.removeAcceptTime(this.f208a);
                                MiPushClient.addAcceptTime(this.f208a, strArrSplit[0], strArrSplit[1]);
                            }
                        } else if (hp.ClientInfoUpdateOk.f652a.equalsIgnoreCase(ieVar.f798d)) {
                            if (ieVar.m604a() != null && ieVar.m604a().containsKey("app_version")) {
                                b.m189a(this.f208a).m192a(ieVar.m604a().get("app_version"));
                            }
                        } else if (!hp.AwakeApp.f652a.equalsIgnoreCase(ieVar.f798d)) {
                            try {
                                if (hp.NormalClientConfigUpdate.f652a.equalsIgnoreCase(ieVar.f798d)) {
                                    id idVar = new id();
                                    ip.a(idVar, ieVar.m609a());
                                    com.xiaomi.push.service.ar.a(com.xiaomi.push.service.aq.a(this.f208a), idVar);
                                } else if (hp.CustomClientConfigUpdate.f652a.equalsIgnoreCase(ieVar.f798d)) {
                                    ic icVar = new ic();
                                    ip.a(icVar, ieVar.m609a());
                                    com.xiaomi.push.service.ar.a(com.xiaomi.push.service.aq.a(this.f208a), icVar);
                                } else if (hp.SyncInfoResult.f652a.equalsIgnoreCase(ieVar.f798d)) {
                                    au.a(this.f208a, ieVar);
                                } else if (hp.ForceSync.f652a.equalsIgnoreCase(ieVar.f798d)) {
                                    com.xiaomi.channel.commonutils.logger.b.m148a("receive force sync notification");
                                    au.a(this.f208a, false);
                                } else if (hp.CancelPushMessage.f652a.equals(ieVar.f798d)) {
                                    com.xiaomi.channel.commonutils.logger.b.e("resp-type:" + ieVar.f798d + ", " + ieVar.m603a());
                                    if (ieVar.m604a() != null) {
                                        int i3 = -2;
                                        if (ieVar.m604a().containsKey(az.K)) {
                                            String str9 = ieVar.m604a().get(az.K);
                                            if (!TextUtils.isEmpty(str9)) {
                                                try {
                                                    i3 = Integer.parseInt(str9);
                                                } catch (NumberFormatException e) {
                                                    e.printStackTrace();
                                                }
                                            }
                                        }
                                        if (i3 >= -1) {
                                            MiPushClient.clearNotification(this.f208a, i3);
                                        } else {
                                            MiPushClient.clearNotification(this.f208a, ieVar.m604a().containsKey(az.I) ? ieVar.m604a().get(az.I) : "", ieVar.m604a().containsKey(az.J) ? ieVar.m604a().get(az.J) : "");
                                        }
                                    }
                                    a(ieVar);
                                    break;
                                } else {
                                    try {
                                        if (hp.HybridRegisterResult.f652a.equals(ieVar.f798d)) {
                                            ig igVar2 = new ig();
                                            ip.a(igVar2, ieVar.m609a());
                                            MiPushClient4Hybrid.onReceiveRegisterResult(this.f208a, igVar2);
                                        } else if (hp.HybridUnregisterResult.f652a.equals(ieVar.f798d)) {
                                            im imVar = new im();
                                            ip.a(imVar, ieVar.m609a());
                                            MiPushClient4Hybrid.onReceiveUnregisterResult(this.f208a, imVar);
                                        } else if (!hp.PushLogUpload.f652a.equals(ieVar.f798d) && com.xiaomi.push.service.d.a(ieVar)) {
                                            com.xiaomi.channel.commonutils.logger.b.b("receive notification handle by cpra");
                                        }
                                    } catch (iv e2) {
                                        com.xiaomi.channel.commonutils.logger.b.a(e2);
                                    }
                                }
                                break;
                            } catch (iv unused) {
                            }
                        } else if (ibVar.m596b() && ieVar.m604a() != null && ieVar.m604a().containsKey("awake_info")) {
                            String str10 = ieVar.m604a().get("awake_info");
                            Context context3 = this.f208a;
                            o.a(context3, b.m189a(context3).m190a(), com.xiaomi.push.service.aq.a(this.f208a).a(hk.AwakeInfoUploadWaySwitch.a(), 0), str10);
                        }
                    }
                    return miPushMessage;
                default:
                    return miPushMessage;
            }
        } catch (t e3) {
            com.xiaomi.channel.commonutils.logger.b.a(e3);
            a(ibVar);
            el.a(this.f208a).b(this.f208a.getPackageName(), ek.m415a(i), str, "19");
            return null;
        } catch (iv e4) {
            com.xiaomi.channel.commonutils.logger.b.a(e4);
            com.xiaomi.channel.commonutils.logger.b.d("receive a message which action string is not valid. is the reg expired?");
            el.a(this.f208a).b(this.f208a.getPackageName(), ek.m415a(i), str, "20");
            return null;
        }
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
