package com.xiaomi.push.service;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import anetwork.channel.util.RequestConstant;
import com.xiaomi.push.el;
import com.xiaomi.push.fa;
import com.xiaomi.push.fw;
import com.xiaomi.push.fz;
import com.xiaomi.push.gb;
import com.xiaomi.push.gc;
import com.xiaomi.push.gq;
import com.xiaomi.push.hf;
import com.xiaomi.push.hp;
import com.xiaomi.push.hs;
import com.xiaomi.push.hv;
import com.xiaomi.push.ib;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;
import com.xiaomi.push.service.av;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes5.dex */
public class q {
    public static Intent a(byte[] bArr, long j) {
        ib ibVarA = a(bArr);
        if (ibVarA == null) {
            return null;
        }
        Intent intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
        intent.putExtra("mipush_payload", bArr);
        intent.putExtra("mrt", Long.toString(j));
        intent.setPackage(ibVarA.f781b);
        return intent;
    }

    public static ib a(Context context, ib ibVar) {
        hv hvVar = new hv();
        hvVar.b(ibVar.m589a());
        hs hsVarM588a = ibVar.m588a();
        if (hsVarM588a != null) {
            hvVar.a(hsVarM588a.m545a());
            hvVar.a(hsVarM588a.m543a());
            if (!TextUtils.isEmpty(hsVarM588a.m550b())) {
                hvVar.c(hsVarM588a.m550b());
            }
        }
        hvVar.a(ip.a(context, ibVar));
        ib ibVarA = y.a(ibVar.b(), ibVar.m589a(), hvVar, hf.AckMessage);
        hs hsVarM544a = ibVar.m588a().m544a();
        hsVarM544a.a("mat", Long.toString(System.currentTimeMillis()));
        ibVarA.a(hsVarM544a);
        return ibVarA;
    }

    public static ib a(byte[] bArr) {
        ib ibVar = new ib();
        try {
            ip.a(ibVar, bArr);
            return ibVar;
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a(th);
            return null;
        }
    }

    private static void a(XMPushService xMPushService, ib ibVar) {
        xMPushService.a(new r(4, xMPushService, ibVar));
    }

    private static void a(XMPushService xMPushService, ib ibVar, ie ieVar) {
        xMPushService.a(new x(4, ieVar, ibVar, xMPushService));
    }

    private static void a(XMPushService xMPushService, ib ibVar, String str) {
        xMPushService.a(new v(4, xMPushService, ibVar, str));
    }

    private static void a(XMPushService xMPushService, ib ibVar, String str, String str2) {
        xMPushService.a(new w(4, xMPushService, ibVar, str, str2));
    }

    /* JADX WARN: Removed duplicated region for block: B:146:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x044d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(com.xiaomi.push.service.XMPushService r22, java.lang.String r23, byte[] r24, android.content.Intent r25) {
        /*
            Method dump skipped, instruction units count: 1243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.q.a(com.xiaomi.push.service.XMPushService, java.lang.String, byte[], android.content.Intent):void");
    }

    private static void a(XMPushService xMPushService, byte[] bArr, long j) {
        Map<String, String> mapM546a;
        ib ibVarA = a(bArr);
        if (ibVarA == null) {
            return;
        }
        if (TextUtils.isEmpty(ibVarA.f781b)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("receive a mipush message without package name");
            return;
        }
        Long lValueOf = Long.valueOf(System.currentTimeMillis());
        Intent intentA = a(bArr, lValueOf.longValue());
        String strA = ac.a(ibVarA);
        gq.a(xMPushService, strA, j, true, true, System.currentTimeMillis());
        hs hsVarM588a = ibVarA.m588a();
        if (hsVarM588a != null && hsVarM588a.m545a() != null) {
            com.xiaomi.channel.commonutils.logger.b.e(String.format("receive a message. appid=%1$s, msgid= %2$s, action=%3$s", ibVarA.m589a(), hsVarM588a.m545a(), ibVarA.a()));
        }
        if (hsVarM588a != null) {
            hsVarM588a.a("mrt", Long.toString(lValueOf.longValue()));
        }
        hf hfVar = hf.SendMessage;
        String strM545a = "";
        if (hfVar == ibVarA.a() && n.a(xMPushService).m771a(ibVarA.f781b) && !ac.m713a(ibVarA)) {
            if (hsVarM588a != null) {
                strM545a = hsVarM588a.m545a();
                if (ac.e(ibVarA)) {
                    el.a(xMPushService.getApplicationContext()).a(ibVarA.b(), ac.b(ibVarA), strM545a, "1");
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m148a("Drop a message for unregistered, msgid=" + strM545a);
            a(xMPushService, ibVarA, ibVarA.f781b);
            return;
        }
        if (hfVar == ibVarA.a() && n.a(xMPushService).m773c(ibVarA.f781b) && !ac.m713a(ibVarA)) {
            if (hsVarM588a != null) {
                strM545a = hsVarM588a.m545a();
                if (ac.e(ibVarA)) {
                    el.a(xMPushService.getApplicationContext()).a(ibVarA.b(), ac.b(ibVarA), strM545a, "2");
                }
            }
            com.xiaomi.channel.commonutils.logger.b.m148a("Drop a message for push closed, msgid=" + strM545a);
            a(xMPushService, ibVarA, ibVarA.f781b);
            return;
        }
        if (hfVar == ibVarA.a() && !TextUtils.equals(xMPushService.getPackageName(), "com.xiaomi.xmsf") && !TextUtils.equals(xMPushService.getPackageName(), ibVarA.f781b)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("Receive a message with wrong package name, expect " + xMPushService.getPackageName() + ", received " + ibVarA.f781b);
            a(xMPushService, ibVarA, "unmatched_package", "package should be " + xMPushService.getPackageName() + ", but got " + ibVarA.f781b);
            if (hsVarM588a == null || !ac.e(ibVarA)) {
                return;
            }
            el.a(xMPushService.getApplicationContext()).a(ibVarA.b(), ac.b(ibVarA), hsVarM588a.m545a(), "3");
            return;
        }
        if (hsVarM588a != null && (mapM546a = hsVarM588a.m546a()) != null && mapM546a.containsKey("hide") && RequestConstant.TRUE.equalsIgnoreCase(mapM546a.get("hide"))) {
            b(xMPushService, ibVarA);
            return;
        }
        if (hsVarM588a != null && hsVarM588a.m546a() != null && hsVarM588a.m546a().containsKey("__miid")) {
            String str = hsVarM588a.m546a().get("__miid");
            String strA2 = com.xiaomi.push.t.a(xMPushService.getApplicationContext());
            if (TextUtils.isEmpty(strA2) || !TextUtils.equals(str, strA2)) {
                if (ac.e(ibVarA)) {
                    el.a(xMPushService.getApplicationContext()).a(ibVarA.b(), ac.b(ibVarA), hsVarM588a.m545a(), "4");
                }
                com.xiaomi.channel.commonutils.logger.b.m148a(str + " should be login, but got " + strA2);
                a(xMPushService, ibVarA, "miid already logout or anther already login", str + " should be login, but got " + strA2);
                return;
            }
        }
        a(xMPushService, strA, bArr, intentA);
    }

    private static boolean a(Context context, Intent intent) {
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 32);
            if (listQueryBroadcastReceivers != null) {
                if (!listQueryBroadcastReceivers.isEmpty()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return true;
        }
    }

    private static boolean a(Context context, String str) {
        Intent intent = new Intent("com.xiaomi.mipush.miui.CLICK_MESSAGE");
        intent.setPackage(str);
        Intent intent2 = new Intent("com.xiaomi.mipush.miui.RECEIVE_MESSAGE");
        intent2.setPackage(str);
        PackageManager packageManager = context.getPackageManager();
        try {
            List<ResolveInfo> listQueryBroadcastReceivers = packageManager.queryBroadcastReceivers(intent2, 32);
            List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 32);
            if (listQueryBroadcastReceivers.isEmpty()) {
                if (listQueryIntentServices.isEmpty()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return false;
        }
    }

    private static boolean a(ib ibVar) {
        return "com.xiaomi.xmsf".equals(ibVar.f781b) && ibVar.m588a() != null && ibVar.m588a().m546a() != null && ibVar.m588a().m546a().containsKey("miui_package_name");
    }

    private static boolean a(XMPushService xMPushService, String str, ib ibVar, hs hsVar) {
        boolean z = true;
        if (hsVar != null && hsVar.m546a() != null && hsVar.m546a().containsKey("__check_alive") && hsVar.m546a().containsKey("__awake")) {
            ie ieVar = new ie();
            ieVar.b(ibVar.m589a());
            ieVar.d(str);
            ieVar.c(hp.AwakeSystemApp.f652a);
            ieVar.a(hsVar.m545a());
            ieVar.f793a = new HashMap();
            boolean zM477a = com.xiaomi.push.g.m477a(xMPushService.getApplicationContext(), str);
            ieVar.f793a.put("app_running", Boolean.toString(zM477a));
            if (!zM477a) {
                boolean z2 = Boolean.parseBoolean(hsVar.m546a().get("__awake"));
                ieVar.f793a.put("awaked", Boolean.toString(z2));
                if (!z2) {
                    z = false;
                }
            }
            try {
                y.a(xMPushService, y.a(ibVar.b(), ibVar.m589a(), ieVar, hf.Notification));
            } catch (fw e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
        return z;
    }

    private static void b(XMPushService xMPushService, ib ibVar) {
        xMPushService.a(new s(4, xMPushService, ibVar));
    }

    private static boolean b(ib ibVar) {
        Map<String, String> mapM546a = ibVar.m588a().m546a();
        return mapM546a != null && mapM546a.containsKey("notify_effect");
    }

    private static void c(XMPushService xMPushService, ib ibVar) {
        xMPushService.a(new t(4, xMPushService, ibVar));
    }

    private static boolean c(ib ibVar) {
        if (ibVar.m588a() == null || ibVar.m588a().m546a() == null) {
            return false;
        }
        return "1".equals(ibVar.m588a().m546a().get("obslete_ads_message"));
    }

    private static void d(XMPushService xMPushService, ib ibVar) {
        xMPushService.a(new u(4, xMPushService, ibVar));
    }

    public void a(Context context, av.b bVar, boolean z, int i, String str) {
        l lVarA;
        if (z || (lVarA = m.a(context)) == null || !"token-expired".equals(str)) {
            return;
        }
        try {
            m.a(context, lVarA.f, lVarA.d, lVarA.e);
        } catch (IOException | JSONException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public void a(XMPushService xMPushService, fa faVar, av.b bVar) {
        try {
            a(xMPushService, faVar.m440a(bVar.h), faVar.c());
        } catch (IllegalArgumentException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
        }
    }

    public void a(XMPushService xMPushService, gc gcVar, av.b bVar) {
        if (!(gcVar instanceof gb)) {
            com.xiaomi.channel.commonutils.logger.b.m148a("not a mipush message");
            return;
        }
        gb gbVar = (gb) gcVar;
        fz fzVarA = gbVar.a("s");
        if (fzVarA != null) {
            try {
                a(xMPushService, be.a(be.a(bVar.h, gbVar.j()), fzVarA.c()), gq.a(gcVar.mo481a()));
            } catch (IllegalArgumentException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
            }
        }
    }
}
