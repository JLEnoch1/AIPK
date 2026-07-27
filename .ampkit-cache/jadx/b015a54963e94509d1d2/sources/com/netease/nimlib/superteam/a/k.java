package com.netease.nimlib.superteam.a;

import com.netease.nimlib.superteam.SuperTeamDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class k extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.biz.d.h.o oVar = (com.netease.nimlib.biz.d.h.o) b(aVar);
            SuperTeamDBHelper.updateTeamMemberTimeTag(oVar.d(), ((com.netease.nimlib.superteam.b.s) aVar).a());
            com.netease.nimlib.superteam.a.a(oVar.d(), oVar.e(), oVar.f(), com.netease.nimlib.superteam.c.a.f16772a);
        }
        a(aVar, null);
    }
}
