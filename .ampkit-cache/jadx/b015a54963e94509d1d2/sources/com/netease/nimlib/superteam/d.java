package com.netease.nimlib.superteam;

import com.netease.nimlib.o.r;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f16797a = false;

    public static boolean a(com.netease.nimlib.v2.i.a.a aVar) {
        return aVar.getConversationTypeV1() == SessionTypeEnum.SUPER_TEAM && a(aVar.getSessionId(), aVar.getSenderId());
    }

    private static boolean b(String str, String str2) {
        b bVarQuerySuperTeam = (b) r.a().a(b.class, (Object) str);
        if (bVarQuerySuperTeam == null) {
            bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(str);
            r.a().a(str, bVarQuerySuperTeam);
        }
        if (bVarQuerySuperTeam.getMessageNotifyType() == TeamMessageNotifyTypeEnum.Mute) {
            return true;
        }
        if (bVarQuerySuperTeam.getMessageNotifyType() != TeamMessageNotifyTypeEnum.Manager) {
            return false;
        }
        com.netease.nimlib.team.e eVar = new com.netease.nimlib.team.e(str, str2);
        c cVarQueryTeamMember = (c) r.a().a(c.class, (Object) eVar);
        if (cVarQueryTeamMember == null) {
            cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(str, str2);
            r.a().a(eVar, cVarQueryTeamMember);
        }
        return (cVarQueryTeamMember.getType() == TeamMemberType.Manager || cVarQueryTeamMember.getType() == TeamMemberType.Owner) ? false : true;
    }

    private static boolean c(String str, String str2) {
        TeamMemberType memberType;
        long memberBits = SuperTeamDBHelper.getMemberBits(str);
        if (com.netease.nimlib.team.a.a(memberBits)) {
            return true;
        }
        return (!com.netease.nimlib.team.a.b(memberBits) || (memberType = SuperTeamDBHelper.getMemberType(str, str2)) == TeamMemberType.Manager || memberType == TeamMemberType.Owner) ? false : true;
    }

    private static boolean a(String str, String str2) {
        return f16797a ? b(str, str2) : c(str, str2);
    }
}
