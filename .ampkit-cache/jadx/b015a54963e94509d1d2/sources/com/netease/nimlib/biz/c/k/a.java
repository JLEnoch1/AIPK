package com.netease.nimlib.biz.c.k;

import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.sdk.team.model.CreateTeamResult;
import com.netease.nimlib.team.TeamDBHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n() && aVar.r() != 810) {
            a(aVar, null);
            return;
        }
        boolean zN = aVar.n();
        aVar.j().a(200);
        com.netease.nimlib.biz.e.l.b bVar = (com.netease.nimlib.biz.e.l.b) aVar;
        com.netease.nimlib.team.c cVarA = com.netease.nimlib.team.c.a(bVar.a());
        cVarA.c(a());
        cVarA.c(1);
        cVarA.f(1);
        ArrayList<String> arrayListB = bVar.b();
        com.netease.nimlib.biz.d.l.c cVar = (com.netease.nimlib.biz.d.l.c) b(aVar);
        if (cVar != null) {
            a(cVarA, cVar, arrayListB, !cVar.m() && zN);
            com.netease.nimlib.biz.l.a(cVarA.getId(), cVarA.c());
        } else {
            com.netease.nimlib.log.c.b.a.d("CreateTeamResponseHandler", "request is null,start GetMemberListRequest");
            com.netease.nimlib.biz.d.l.i iVar = new com.netease.nimlib.biz.d.l.i();
            iVar.a(cVarA.getId());
            iVar.a(0L);
            iVar.b(bVar.j().c());
            com.netease.nimlib.biz.i.a().a(iVar);
        }
        com.netease.nimlib.v2.p.a.b bVarA = com.netease.nimlib.v2.p.a.a(cVarA, true);
        if (cVar != null) {
            if (cVar.m()) {
                a(aVar, new com.netease.nimlib.v2.p.a.a(bVarA, arrayListB));
            } else {
                a(aVar, new CreateTeamResult(cVarA, arrayListB));
            }
        }
    }

    private void a(com.netease.nimlib.team.c cVar, com.netease.nimlib.biz.d.l.c cVar2, List<String> list, boolean z) {
        if (cVar2.d() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        long jC = cVar.c();
        if (jC == 0) {
            jC = cVar.getCreateTime();
        }
        if (z) {
            for (String str : cVar2.d()) {
                if (!str.equals(a()) && (list == null || !list.contains(str))) {
                    com.netease.nimlib.team.f fVar = new com.netease.nimlib.team.f();
                    fVar.a(cVar.getId());
                    fVar.b(1);
                    fVar.b(str);
                    fVar.a(TeamMemberType.Normal);
                    fVar.d(a());
                    fVar.b(jC);
                    fVar.c(jC);
                    arrayList.add(fVar);
                }
            }
        }
        com.netease.nimlib.team.f fVar2 = new com.netease.nimlib.team.f();
        fVar2.a(cVar.getId());
        fVar2.b(1);
        fVar2.b(a());
        fVar2.a(TeamMemberType.Owner);
        fVar2.d("");
        fVar2.b(jC);
        fVar2.c(jC);
        arrayList.add(fVar2);
        TeamDBHelper.saveTeamMembers(arrayList);
    }
}
