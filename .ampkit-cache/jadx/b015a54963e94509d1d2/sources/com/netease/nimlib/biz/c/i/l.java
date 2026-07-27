package com.netease.nimlib.biz.c.i;

import android.text.TextUtils;
import android.util.Pair;
import com.netease.nimlib.biz.e.j.ae;
import com.netease.nimlib.biz.e.j.af;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.constant.RevokeType;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.RevokeMsgNotification;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.r;
import com.netease.nimlib.session.s;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, (Object) null);
            return;
        }
        if (aVar instanceof com.netease.nimlib.biz.e.j.l) {
            a((com.netease.nimlib.biz.e.j.l) aVar);
            return;
        }
        if (aVar instanceof com.netease.nimlib.biz.e.j.m) {
            a((com.netease.nimlib.biz.e.j.m) aVar);
            return;
        }
        if (aVar instanceof af) {
            a((af) aVar);
        } else if (aVar instanceof com.netease.nimlib.biz.e.j.i) {
            a((com.netease.nimlib.biz.e.j.i) aVar);
        } else if (aVar instanceof ae) {
            a((ae) aVar);
        }
    }

    private void a(com.netease.nimlib.biz.e.j.l lVar) {
        boolean zEquals = "1".equals(lVar.a().c(5));
        ArrayList<com.netease.nimlib.push.packet.b.c> arrayListB = lVar.b();
        ArrayList arrayList = new ArrayList(arrayListB.size());
        String strC = "";
        RevokeMsgNotification revokeMsgNotificationA = null;
        for (com.netease.nimlib.push.packet.b.c cVar : arrayListB) {
            String strC2 = cVar.c(1);
            long j = Long.parseLong(cVar.c(2));
            String strC3 = cVar.c(3);
            int iD = cVar.d(5);
            if (iD == 0) {
                strC = cVar.c(4);
            } else if (iD == 1) {
                revokeMsgNotificationA = a(a(strC2), cVar.c(4));
            }
            arrayList.add(new r(strC2, j, strC3, strC, iD, revokeMsgNotificationA));
        }
        a(lVar, new s(zEquals, arrayList));
    }

    private void a(com.netease.nimlib.biz.e.j.m mVar) {
        RevokeMsgNotification revokeMsgNotificationA;
        String str;
        String strA = mVar.a();
        long jB = mVar.b();
        String strC = mVar.c();
        String strD = mVar.d();
        int iE = mVar.e();
        if (iE == 0) {
            revokeMsgNotificationA = null;
            str = strD;
        } else {
            revokeMsgNotificationA = iE == 1 ? a(a(strA), strD) : null;
            str = "";
        }
        a(mVar, new r(strA, jB, strC, str, iE, revokeMsgNotificationA));
    }

    private void a(af afVar) {
        ((com.netease.nimlib.i.l) b(afVar).j()).a(afVar.r()).o();
    }

    private void a(com.netease.nimlib.biz.e.j.i iVar) {
        ((com.netease.nimlib.i.l) b(iVar).j()).a(iVar.r()).o();
    }

    private void a(ae aeVar) {
        String str;
        RevokeMsgNotification revokeMsgNotificationA;
        String strA = aeVar.a();
        long jB = aeVar.b();
        String strC = aeVar.c();
        String strD = aeVar.d();
        int iE = aeVar.e();
        if (iE == 0) {
            revokeMsgNotificationA = null;
            str = strD;
        } else {
            str = "";
            revokeMsgNotificationA = iE == 1 ? a(a(strA), strD) : null;
        }
        com.netease.nimlib.i.c.a(new r(strA, jB, strC, str, iE, revokeMsgNotificationA));
    }

    private RevokeMsgNotification a(Pair<SessionTypeEnum, String> pair, String str) {
        IMMessageImpl iMMessageImplQueryMessageByUuid;
        try {
            JSONObject jSONObject = new JSONObject(str);
            String strOptString = jSONObject.optString(String.valueOf(10));
            if (TextUtils.isEmpty(strOptString) || (iMMessageImplQueryMessageByUuid = MsgDBHelper.queryMessageByUuid(strOptString)) == null) {
                iMMessageImplQueryMessageByUuid = (IMMessageImpl) MessageBuilder.createEmptyMessage((String) pair.second, (SessionTypeEnum) pair.first, jSONObject.optLong(String.valueOf(14)));
                iMMessageImplQueryMessageByUuid.setFromAccount(jSONObject.optString(String.valueOf(3)));
                iMMessageImplQueryMessageByUuid.setContent(jSONObject.optString(String.valueOf(4)));
                iMMessageImplQueryMessageByUuid.setPushPayloadStr(jSONObject.optString(String.valueOf(9)));
                iMMessageImplQueryMessageByUuid.setUuid(strOptString);
                iMMessageImplQueryMessageByUuid.setServerId(jSONObject.optLong(String.valueOf(11)));
            }
            return new RevokeMsgNotification(iMMessageImplQueryMessageByUuid, "", jSONObject.optString(String.valueOf(16)), jSONObject.optString(String.valueOf(8)), 0, RevokeType.typeOfValue(jSONObject.optInt(String.valueOf(1))), "");
        } catch (JSONException unused) {
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Pair<SessionTypeEnum, String> a(String str) {
        SessionTypeEnum sessionTypeEnum = null;
        if (TextUtils.isEmpty(str)) {
            return new Pair<>(null, "");
        }
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit.length < 2) {
            return new Pair<>(null, "");
        }
        String str2 = strArrSplit[0];
        str2.hashCode();
        switch (str2) {
            case "super_team":
                sessionTypeEnum = SessionTypeEnum.SUPER_TEAM;
                break;
            case "p2p":
                sessionTypeEnum = SessionTypeEnum.P2P;
                break;
            case "team":
                sessionTypeEnum = SessionTypeEnum.Team;
                break;
        }
        return new Pair<>(sessionTypeEnum, strArrSplit[1]);
    }
}
