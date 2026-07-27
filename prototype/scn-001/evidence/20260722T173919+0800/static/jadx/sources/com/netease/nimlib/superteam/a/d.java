package com.netease.nimlib.superteam.a;

import com.netease.nimlib.sdk.team.constant.TeamMemberType;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n() && aVar.r() != 810) {
            a(aVar, null);
            return;
        }
        aVar.j().a(200);
        com.netease.nimlib.superteam.b.d dVar = (com.netease.nimlib.superteam.b.d) aVar;
        com.netease.nimlib.superteam.b bVarA = com.netease.nimlib.superteam.b.a(dVar.a());
        bVarA.c(a());
        bVarA.c(1);
        bVarA.f(1);
        ArrayList<String> arrayListB = dVar.b();
        com.netease.nimlib.biz.d.h.c cVar = (com.netease.nimlib.biz.d.h.c) b(aVar);
        if (cVar != null) {
            a(bVarA, cVar, arrayListB, aVar.n());
            com.netease.nimlib.biz.l.b(bVarA.getId(), bVarA.c());
        } else {
            com.netease.nimlib.log.c.b.a.d("CreateSuperTeamResponseHandler", "request is null,start GetSuperMemberListRequest");
            com.netease.nimlib.biz.d.h.e eVar = new com.netease.nimlib.biz.d.h.e();
            eVar.a(bVarA.getId());
            eVar.a(0L);
            eVar.b(dVar.j().c());
            com.netease.nimlib.biz.i.a().a(eVar);
        }
        com.netease.nimlib.v2.p.a.b bVarA2 = com.netease.nimlib.v2.p.a.a(bVarA, com.netease.nimlib.superteam.c.a.f16772a, true);
        if (cVar == null || !cVar.m()) {
            return;
        }
        a(aVar, new com.netease.nimlib.v2.p.a.a(bVarA2, arrayListB));
    }

    private void a(com.netease.nimlib.superteam.b bVar, com.netease.nimlib.biz.d.l.c cVar, List<String> list, boolean z) {
        if (cVar.d() == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        long jC = bVar.c();
        if (jC == 0) {
            jC = bVar.getCreateTime();
        }
        if (z) {
            for (String str : cVar.d()) {
                if (!str.equals(a()) && (list == null || !list.contains(str))) {
                    com.netease.nimlib.superteam.c cVar2 = new com.netease.nimlib.superteam.c();
                    cVar2.a(bVar.getId());
                    cVar2.b(1);
                    cVar2.b(str);
                    cVar2.a(TeamMemberType.Normal);
                    cVar2.d(a());
                    cVar2.b(jC);
                    cVar2.c(jC);
                    arrayList.add(cVar2);
                }
            }
        }
        com.netease.nimlib.superteam.c cVar3 = new com.netease.nimlib.superteam.c();
        cVar3.a(bVar.getId());
        cVar3.b(1);
        cVar3.b(a());
        cVar3.a(TeamMemberType.Owner);
        cVar3.d("");
        cVar3.b(jC);
        cVar3.c(jC);
        arrayList.add(cVar3);
        SuperTeamDBHelper.saveTeamMembers(arrayList);
    }
}
