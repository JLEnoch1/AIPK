package com.netease.nimlib.biz.c.k;

import com.netease.nimlib.team.TeamDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class k extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.biz.d.l.p pVar = (com.netease.nimlib.biz.d.l.p) b(aVar);
            TeamDBHelper.updateTeamMemberTimeTag(pVar.d(), ((com.netease.nimlib.biz.e.l.p) aVar).a());
            com.netease.nimlib.team.b.a(pVar.d(), pVar.e(), pVar.f());
        }
        a(aVar, null);
    }
}
