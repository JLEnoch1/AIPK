package com.netease.nimlib.superteam.a;

import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class aa extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.biz.d.h.t tVar = (com.netease.nimlib.biz.d.h.t) b(aVar);
        String strD = tVar.d();
        String strE = tVar.e();
        boolean zF = tVar.f();
        if (aVar.n()) {
            ArrayList arrayList = new ArrayList();
            com.netease.nimlib.superteam.c cVarQueryTeamMember = SuperTeamDBHelper.queryTeamMember(strD, strE);
            cVarQueryTeamMember.a(TeamMemberType.Owner);
            arrayList.add(cVarQueryTeamMember);
            com.netease.nimlib.superteam.c cVarQueryTeamMember2 = SuperTeamDBHelper.queryTeamMember(strD, com.netease.nimlib.e.b());
            cVarQueryTeamMember2.a(TeamMemberType.Normal);
            arrayList.add(cVarQueryTeamMember2);
            if (zF) {
                a(aVar, null);
            } else if (tVar.m()) {
                a(aVar, null);
            } else {
                a(aVar, arrayList);
            }
        }
    }
}
