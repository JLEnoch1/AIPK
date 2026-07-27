package com.netease.nimlib.biz.c.k;

import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.team.TeamDBHelper;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class s extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.biz.d.l.u uVar = (com.netease.nimlib.biz.d.l.u) b(aVar);
        String strD = uVar.d();
        String strE = uVar.e();
        boolean zF = uVar.f();
        ArrayList arrayList = new ArrayList();
        com.netease.nimlib.team.f fVarQueryTeamMember = TeamDBHelper.queryTeamMember(strD, strE);
        if (fVarQueryTeamMember != null) {
            fVarQueryTeamMember.a(TeamMemberType.Owner);
            arrayList.add(fVarQueryTeamMember);
        }
        com.netease.nimlib.team.f fVarQueryTeamMember2 = TeamDBHelper.queryTeamMember(strD, com.netease.nimlib.e.b());
        if (fVarQueryTeamMember2 != null) {
            fVarQueryTeamMember2.a(TeamMemberType.Normal);
            arrayList.add(fVarQueryTeamMember2);
        }
        if (zF) {
            a(aVar, null);
        } else if (uVar.m()) {
            a(aVar, null);
        } else {
            a(aVar, arrayList);
        }
    }
}
