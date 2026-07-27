package com.netease.nimlib.superteam;

import android.text.TextUtils;
import com.netease.nimlib.biz.d.h.r;
import com.netease.nimlib.biz.i;
import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.v2.f;

/* JADX INFO: loaded from: classes4.dex */
public class e {
    public static void a(l lVar, com.netease.nimlib.v2.i.a.a aVar, String str, String str2, boolean z, String str3, String str4, String str5, boolean z2) {
        String str6;
        r rVar;
        String strB = com.netease.nimlib.e.b();
        if (aVar == null || aVar.getServerIdV1() == 0 || aVar.getSessionId().equals(strB)) {
            if (aVar == null) {
                str6 = " message == null";
            } else {
                str6 = "serverId = " + aVar.getServerIdV1() + " , sessionId = " + aVar.getSessionId() + " , self account = " + strB;
            }
            com.netease.nimlib.log.c.b.a.d("SuperTeams", str6);
            lVar.a(f.b(z2)).o();
            return;
        }
        if (TextUtils.equals(aVar.getSenderId(), strB)) {
            rVar = new r(aVar, null, str, str2, z, str3, str4, str5, z2);
        } else {
            if (!a(aVar)) {
                com.netease.nimlib.log.c.b.a.d("SuperTeams", "from account = " + aVar.getSenderId() + " , self account = " + strB + ", session type = " + aVar.getConversationTypeV1());
                lVar.a(f.b(z2)).o();
                return;
            }
            rVar = new r(aVar, strB, str, str2, z, str3, str4, str5, z2);
        }
        rVar.a(lVar);
        i.a().a(rVar);
    }

    private static boolean a(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar.getConversationTypeV1() != SessionTypeEnum.SUPER_TEAM) {
            return false;
        }
        TeamMemberType memberType = SuperTeamDBHelper.getMemberType(aVar.getSessionId(), com.netease.nimlib.e.b());
        return memberType == TeamMemberType.Manager || memberType == TeamMemberType.Owner;
    }
}
