package com.netease.nimlib.biz.c.k;

import com.netease.nimlib.team.TeamDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof com.netease.nimlib.biz.e.l.j) {
            a((com.netease.nimlib.biz.e.l.j) aVar);
        }
    }

    private void a(com.netease.nimlib.biz.e.l.j jVar) {
        if (jVar.n()) {
            com.netease.nimlib.team.c cVarA = com.netease.nimlib.team.c.a(jVar.a());
            com.netease.nimlib.team.c cVarQueryTeam = TeamDBHelper.queryTeam(cVarA.getId());
            if (cVarQueryTeam != null && cVarQueryTeam.isMyTeam()) {
                cVarA.f(1);
            }
            com.netease.nimlib.team.b.a(cVarA);
            com.netease.nimlib.biz.d.a aVarB = b(jVar);
            if (aVarB != null) {
                if (aVarB.m()) {
                    a(jVar, com.netease.nimlib.v2.p.a.b.a(cVarA));
                    return;
                } else {
                    a(jVar, cVarA);
                    return;
                }
            }
            return;
        }
        a(jVar, null);
    }
}
