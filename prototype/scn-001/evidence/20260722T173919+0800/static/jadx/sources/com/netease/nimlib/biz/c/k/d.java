package com.netease.nimlib.biz.c.k;

import com.netease.nimlib.sdk.v2.team.enums.V2NIMTeamType;
import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.team.TeamDBHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.biz.e.l.e eVar = (com.netease.nimlib.biz.e.l.e) aVar;
        com.netease.nimlib.biz.d.l.h hVar = (com.netease.nimlib.biz.d.l.h) b(aVar);
        com.netease.nimlib.v2.p.a.f fVar = new com.netease.nimlib.v2.p.a.f();
        ArrayList arrayList = new ArrayList();
        fVar.a(eVar.c());
        fVar.a(arrayList);
        fVar.a(!eVar.b());
        List<com.netease.nimlib.push.packet.b.c> listA = eVar.a();
        if (com.netease.nimlib.o.f.c((Collection) listA)) {
            a(aVar, fVar);
            return;
        }
        V2NIMTeamType v2NIMTeamTypeE = hVar.e();
        String strD = hVar.d();
        if (v2NIMTeamTypeE == V2NIMTeamType.V2NIM_TEAM_TYPE_SUPER) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
            while (it.hasNext()) {
                com.netease.nimlib.superteam.c cVarA = com.netease.nimlib.superteam.c.a(it.next());
                cVarA.a(strD);
                arrayList2.add(cVarA);
                arrayList.add(com.netease.nimlib.v2.p.a.e.a(cVarA));
            }
            if (!arrayList2.isEmpty()) {
                SuperTeamDBHelper.saveTeamMembers(arrayList2);
            }
        } else {
            ArrayList arrayList3 = new ArrayList();
            Iterator<com.netease.nimlib.push.packet.b.c> it2 = listA.iterator();
            while (it2.hasNext()) {
                com.netease.nimlib.team.f fVarA = com.netease.nimlib.team.f.a(it2.next());
                fVarA.a(strD);
                arrayList3.add(fVarA);
                arrayList.add(com.netease.nimlib.v2.p.a.e.a(fVarA));
            }
            if (!arrayList3.isEmpty()) {
                TeamDBHelper.saveTeamMembers(arrayList3);
            }
        }
        a(aVar, fVar);
    }
}
