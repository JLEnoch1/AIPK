package com.netease.nimlib.superteam.a;

import com.netease.nimlib.superteam.SuperTeamDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.superteam.b bVarA = com.netease.nimlib.superteam.b.a(((com.netease.nimlib.superteam.b.j) aVar).a());
        com.netease.nimlib.superteam.b bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(bVarA.getId());
        if (bVarQuerySuperTeam != null && bVarQuerySuperTeam.isMyTeam()) {
            bVarA.f(1);
        }
        com.netease.nimlib.superteam.a.a(bVarA, com.netease.nimlib.superteam.c.a.f16772a);
        com.netease.nimlib.biz.d.a aVarB = b(aVar);
        if (aVarB != null) {
            if (aVarB.m()) {
                a(aVar, com.netease.nimlib.v2.p.a.b.a(bVarA));
            } else {
                a(aVar, bVarA);
            }
        }
    }
}
