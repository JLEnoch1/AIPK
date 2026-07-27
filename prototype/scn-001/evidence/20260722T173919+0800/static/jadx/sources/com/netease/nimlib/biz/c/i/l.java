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
        To view partially-correct add '--show-bad-code' argument
    */
    public android.util.Pair<com.netease.nimlib.sdk.msg.constant.SessionTypeEnum, java.lang.String> a(java.lang.String r8) {
        /*
            r7 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            java.lang.String r1 = ""
            r2 = 0
            if (r0 == 0) goto Lf
            android.util.Pair r8 = new android.util.Pair
            r8.<init>(r2, r1)
            return r8
        Lf:
            java.lang.String r0 = "\\|"
            java.lang.String[] r8 = r8.split(r0)
            int r0 = r8.length
            r3 = 2
            if (r0 >= r3) goto L1f
            android.util.Pair r8 = new android.util.Pair
            r8.<init>(r2, r1)
            return r8
        L1f:
            r0 = 0
            r1 = r8[r0]
            r1.hashCode()
            int r4 = r1.hashCode()
            r5 = 1
            r6 = -1
            switch(r4) {
                case -1718157151: goto L44;
                case 109294: goto L39;
                case 3555933: goto L30;
                default: goto L2e;
            }
        L2e:
            r3 = -1
            goto L4e
        L30:
            java.lang.String r0 = "team"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L4e
            goto L2e
        L39:
            java.lang.String r0 = "p2p"
            boolean r0 = r1.equals(r0)
            if (r0 != 0) goto L42
            goto L2e
        L42:
            r3 = 1
            goto L4e
        L44:
            java.lang.String r3 = "super_team"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L4d
            goto L2e
        L4d:
            r3 = 0
        L4e:
            switch(r3) {
                case 0: goto L58;
                case 1: goto L55;
                case 2: goto L52;
                default: goto L51;
            }
        L51:
            goto L5a
        L52:
            com.netease.nimlib.sdk.msg.constant.SessionTypeEnum r2 = com.netease.nimlib.sdk.msg.constant.SessionTypeEnum.Team
            goto L5a
        L55:
            com.netease.nimlib.sdk.msg.constant.SessionTypeEnum r2 = com.netease.nimlib.sdk.msg.constant.SessionTypeEnum.P2P
            goto L5a
        L58:
            com.netease.nimlib.sdk.msg.constant.SessionTypeEnum r2 = com.netease.nimlib.sdk.msg.constant.SessionTypeEnum.SUPER_TEAM
        L5a:
            android.util.Pair r0 = new android.util.Pair
            r8 = r8[r5]
            r0.<init>(r2, r8)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.netease.nimlib.biz.c.i.l.a(java.lang.String):android.util.Pair");
    }
}
