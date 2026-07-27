package com.xiaomi.push.service;

import android.content.Context;
import android.os.Messenger;
import android.text.TextUtils;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import com.xiaomi.mipush.sdk.ErrorCode;
import com.xiaomi.push.cy;
import com.xiaomi.push.fa;
import com.xiaomi.push.fl;
import com.xiaomi.push.fw;
import com.xiaomi.push.gc;
import com.xiaomi.push.hf;
import com.xiaomi.push.hs;
import com.xiaomi.push.hu;
import com.xiaomi.push.ib;
import com.xiaomi.push.ie;
import com.xiaomi.push.ip;
import com.xiaomi.push.iq;
import com.xiaomi.push.iv;
import com.xiaomi.push.service.av;
import java.nio.ByteBuffer;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
final class y {
    static fa a(XMPushService xMPushService, byte[] bArr) {
        ib ibVar = new ib();
        try {
            ip.a(ibVar, bArr);
            return a(m.a((Context) xMPushService), xMPushService, ibVar);
        } catch (iv e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    static fa a(l lVar, Context context, ib ibVar) {
        try {
            fa faVar = new fa();
            faVar.a(5);
            faVar.c(lVar.f1105a);
            faVar.b(a(ibVar));
            faVar.a("SECMSG", "message");
            String str = lVar.f1105a;
            ibVar.f776a.f701a = str.substring(0, str.indexOf("@"));
            ibVar.f776a.f705c = str.substring(str.indexOf(HXBridgeUtil.SPLIT_MARK) + 1);
            faVar.a(ip.a(ibVar), lVar.f19829c);
            faVar.a((short) 1);
            com.xiaomi.channel.commonutils.logger.b.m148a("try send mi push message. packagename:" + ibVar.f781b + " action:" + ibVar.f774a);
            return faVar;
        } catch (NullPointerException e) {
            com.xiaomi.channel.commonutils.logger.b.a(e);
            return null;
        }
    }

    static ib a(String str, String str2) {
        ie ieVar = new ie();
        ieVar.b(str2);
        ieVar.c("package uninstalled");
        ieVar.a(gc.i());
        ieVar.a(false);
        return a(str, str2, ieVar, hf.Notification);
    }

    static <T extends iq<T, ?>> ib a(String str, String str2, T t, hf hfVar) {
        return a(str, str2, t, hfVar, true);
    }

    private static <T extends iq<T, ?>> ib a(String str, String str2, T t, hf hfVar, boolean z) {
        byte[] bArrA = ip.a(t);
        ib ibVar = new ib();
        hu huVar = new hu();
        huVar.f700a = 5L;
        huVar.f701a = "fakeid";
        ibVar.a(huVar);
        ibVar.a(ByteBuffer.wrap(bArrA));
        ibVar.a(hfVar);
        ibVar.b(z);
        ibVar.b(str);
        ibVar.a(false);
        ibVar.a(str2);
        return ibVar;
    }

    private static String a(ib ibVar) {
        Map<String, String> map;
        hs hsVar = ibVar.f775a;
        if (hsVar != null && (map = hsVar.f691b) != null) {
            String str = map.get("ext_traffic_source_pkg");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return ibVar.f781b;
    }

    static String a(String str) {
        return str + ".permission.MIPUSH_RECEIVE";
    }

    static void a(XMPushService xMPushService) {
        l lVarA = m.a(xMPushService.getApplicationContext());
        if (lVarA != null) {
            av.b bVarA = m.a(xMPushService.getApplicationContext()).a(xMPushService);
            a(xMPushService, bVarA);
            av.a().a(bVarA);
            bk.a(xMPushService).a(new z("GAID", 172800L, xMPushService, lVarA));
            a(xMPushService, lVarA, 172800);
        }
    }

    static void a(XMPushService xMPushService, ib ibVar) {
        cy.a(ibVar.b(), xMPushService.getApplicationContext(), ibVar, -1);
        fl flVarM699a = xMPushService.m699a();
        if (flVarM699a == null) {
            throw new fw("try send msg while connection is null.");
        }
        if (!flVarM699a.mo449a()) {
            throw new fw("Don't support XMPP connection.");
        }
        fa faVarA = a(m.a((Context) xMPushService), xMPushService, ibVar);
        if (faVarA != null) {
            flVarM699a.b(faVarA);
        }
    }

    static void a(XMPushService xMPushService, av.b bVar) {
        bVar.a((Messenger) null);
        bVar.a(new ab(xMPushService));
    }

    private static void a(XMPushService xMPushService, l lVar, int i) {
        bk.a(xMPushService).a(new aa("MSAID", i, xMPushService, lVar));
    }

    static void a(XMPushService xMPushService, String str, byte[] bArr) throws fw {
        cy.a(str, xMPushService.getApplicationContext(), bArr);
        fl flVarM699a = xMPushService.m699a();
        if (flVarM699a == null) {
            throw new fw("try send msg while connection is null.");
        }
        if (!flVarM699a.mo449a()) {
            throw new fw("Don't support XMPP connection.");
        }
        fa faVarA = a(xMPushService, bArr);
        if (faVarA != null) {
            flVarM699a.b(faVarA);
        } else {
            p.a(xMPushService, str, bArr, ErrorCode.ERROR_INVALID_PAYLOAD, "not a valid message");
        }
    }

    static <T extends iq<T, ?>> ib b(String str, String str2, T t, hf hfVar) {
        return a(str, str2, t, hfVar, false);
    }
}
