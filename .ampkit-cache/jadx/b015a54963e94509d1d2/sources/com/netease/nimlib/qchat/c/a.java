package com.netease.nimlib.qchat.c;

import android.text.TextUtils;
import com.netease.nimlib.o.p;
import com.netease.nimlib.o.v;
import com.netease.nimlib.plugin.interact.IMixPushInteract;
import com.netease.nimlib.sdk.qchat.enums.QChatAuthType;
import com.netease.nimlib.sdk.qchat.param.QChatLoginParam;

/* JADX INFO: loaded from: classes4.dex */
public class a {
    public static boolean a(int i) {
        if (i == 398 || i == 399 || i == 408 || i == 415 || i == 500 || i == 1001) {
            return !com.netease.nimlib.qchat.b.a().o();
        }
        return false;
    }

    public static com.netease.nimlib.push.packet.b.c a(QChatLoginParam qChatLoginParam) {
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(1, qChatLoginParam.getAppKey());
        String account = qChatLoginParam.getAccount();
        cVar.a(2, account);
        int value = qChatLoginParam.getAuthType().getValue();
        cVar.a(3, value);
        if (value != QChatAuthType.DYNAMIC.getValue() || com.netease.nimlib.c.f().authProvider == null) {
            cVar.a(4, qChatLoginParam.getToken());
        } else {
            cVar.a(4, com.netease.nimlib.c.f().authProvider.getToken(account));
        }
        String loginExt = qChatLoginParam.getLoginExt();
        if (!TextUtils.isEmpty(loginExt)) {
            cVar.a(5, loginExt);
        }
        cVar.a(6, 1);
        cVar.a(7, com.netease.nimlib.qchat.b.a().b());
        cVar.a(8, com.netease.nimlib.push.c.c());
        cVar.a(9, 100206);
        String strE = com.netease.nimlib.c.e();
        if (TextUtils.isEmpty(strE)) {
            cVar.a(14, "10.2.6-beta");
            cVar.a(10, 1);
        } else {
            cVar.a(14, strE);
            cVar.a(10, 4);
        }
        cVar.a(11, "Native/10.2.6-beta.14430");
        String customTag = qChatLoginParam.getCustomTag();
        if (!TextUtils.isEmpty(customTag)) {
            cVar.a(12, customTag);
        }
        if (qChatLoginParam.getCustomClientType() != null) {
            cVar.a(13, qChatLoginParam.getCustomClientType().intValue());
        }
        cVar.a(30, v.b());
        cVar.a(32, com.netease.nimlib.c.c());
        cVar.a(33, p.k(com.netease.nimlib.c.b()));
        int iJ = p.j(com.netease.nimlib.c.b());
        cVar.a(35, iJ != 1 ? iJ != 2 ? iJ != 3 ? iJ != 10 ? -1 : 4 : 3 : 2 : 1);
        cVar.a(37, v.a());
        String strC = v.c();
        if (!TextUtils.isEmpty(strC)) {
            cVar.a(38, strC);
        }
        cVar.a(24, a());
        String customPushContentType = qChatLoginParam.getCustomPushContentType();
        if (!TextUtils.isEmpty(customPushContentType)) {
            cVar.a(25, customPushContentType);
        }
        String strA = com.netease.nimlib.biz.a.a(com.netease.nimlib.c.b());
        if (!TextUtils.isEmpty(strA)) {
            cVar.a(42, strA);
        }
        return cVar;
    }

    private static String a() {
        IMixPushInteract iMixPushInteract = (IMixPushInteract) com.netease.nimlib.plugin.interact.b.a().a(IMixPushInteract.class);
        return iMixPushInteract != null ? iMixPushInteract.f() : com.netease.nimlib.push.d.a();
    }
}
