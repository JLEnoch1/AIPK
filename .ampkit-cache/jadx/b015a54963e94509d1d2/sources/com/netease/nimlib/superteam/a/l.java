package com.netease.nimlib.superteam.a;

import com.netease.nimlib.superteam.SuperTeamDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.superteam.b bVarQuerySuperTeam;
        if (aVar.n()) {
            com.netease.nimlib.biz.d.h.j jVar = (com.netease.nimlib.biz.d.h.j) b(aVar);
            if (jVar.m() && (bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(jVar.d())) != null && bVarQuerySuperTeam.getMuteMode().getValue() != jVar.e()) {
                bVarQuerySuperTeam.k(jVar.e());
                com.netease.nimlib.v2.p.a.c(bVarQuerySuperTeam, com.netease.nimlib.superteam.c.a.f16772a, true);
            }
        }
        a(aVar, null);
    }
}
