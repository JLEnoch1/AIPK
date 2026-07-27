package com.netease.nimlib.team;

import com.netease.nimlib.o.r;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.constant.TeamMessageNotifyTypeEnum;
import com.netease.nimlib.superteam.SuperTeamDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static boolean f16813a = false;

    public static void a(boolean z) {
        f16813a = z;
    }

    private static boolean b(String str, String str2) {
        c cVarQueryTeam = (c) r.a().a(c.class, (Object) str);
        if (cVarQueryTeam == null) {
            cVarQueryTeam = TeamDBHelper.queryTeam(str);
            r.a().a(str, cVarQueryTeam);
        }
        if (cVarQueryTeam.getMessageNotifyType() == TeamMessageNotifyTypeEnum.Mute) {
            return true;
        }
        if (cVarQueryTeam.getMessageNotifyType() != TeamMessageNotifyTypeEnum.Manager) {
            return false;
        }
        e eVar = new e(str, str2);
        f fVarQueryTeamMember = (f) r.a().a(f.class, (Object) eVar);
        if (fVarQueryTeamMember == null) {
            fVarQueryTeamMember = TeamDBHelper.queryTeamMember(str, str2);
            r.a().a(eVar, fVarQueryTeamMember);
        }
        return (fVarQueryTeamMember.getType() == TeamMemberType.Manager || fVarQueryTeamMember.getType() == TeamMemberType.Owner) ? false : true;
    }

    private static boolean c(String str, String str2) {
        TeamMemberType memberType;
        long memberBits = TeamDBHelper.getMemberBits(str);
        if (a.a(memberBits)) {
            return true;
        }
        return (!a.b(memberBits) || (memberType = TeamDBHelper.getMemberType(str, str2)) == TeamMemberType.Manager || memberType == TeamMemberType.Owner) ? false : true;
    }

    private static boolean d(String str, String str2) {
        return f16813a ? e(str, str2) : f(str, str2);
    }

    private static boolean e(String str, String str2) {
        com.netease.nimlib.superteam.b bVarQuerySuperTeam = (com.netease.nimlib.superteam.b) r.a().a(com.netease.nimlib.superteam.b.class, (Object) str);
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
        e eVar = new e(str, str2);
        com.netease.nimlib.superteam.c cVarQueryTeamMember = (com.netease.nimlib.superteam.c) r.a().a(com.netease.nimlib.superteam.c.class, (Object) eVar);
        if (cVarQueryTeamMember == null) {
            cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(str, str2);
            r.a().a(eVar, cVarQueryTeamMember);
        }
        return (cVarQueryTeamMember.getType() == TeamMemberType.Manager || cVarQueryTeamMember.getType() == TeamMemberType.Owner) ? false : true;
    }

    private static boolean f(String str, String str2) {
        TeamMemberType memberType;
        long memberBits = SuperTeamDBHelper.getMemberBits(str);
        if (a.a(memberBits)) {
            return true;
        }
        return (!a.b(memberBits) || (memberType = SuperTeamDBHelper.getMemberType(str, str2)) == TeamMemberType.Manager || memberType == TeamMemberType.Owner) ? false : true;
    }

    public static boolean a(com.netease.nimlib.v2.i.a.a aVar) {
        if (aVar.getConversationTypeV1() == SessionTypeEnum.Team) {
            return a(aVar.getSessionId(), aVar.getSenderId());
        }
        if (aVar.getConversationTypeV1() == SessionTypeEnum.SUPER_TEAM) {
            return d(aVar.getSessionId(), aVar.getSenderId());
        }
        return false;
    }

    public static void a() {
        if (f16813a) {
            f16813a = false;
            r.a().a(c.class);
            r.a().a(f.class);
            r.a().a(com.netease.nimlib.superteam.b.class);
            r.a().a(com.netease.nimlib.superteam.c.class);
        }
    }

    private static boolean a(String str, String str2) {
        return f16813a ? b(str, str2) : c(str, str2);
    }
}
