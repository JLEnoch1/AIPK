package com.netease.nimlib.biz.c.k;

import com.netease.nimlib.team.TeamDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.team.c cVarQueryTeam;
        if (aVar.n()) {
            com.netease.nimlib.biz.d.l.q qVar = (com.netease.nimlib.biz.d.l.q) b(aVar);
            if (qVar.m() && (cVarQueryTeam = TeamDBHelper.queryTeam(qVar.d())) != null && cVarQueryTeam.getMuteMode().getValue() != qVar.e()) {
                cVarQueryTeam.k(qVar.e());
                com.netease.nimlib.v2.p.a.c(cVarQueryTeam, true);
            }
        }
        a(aVar, null);
    }
}
