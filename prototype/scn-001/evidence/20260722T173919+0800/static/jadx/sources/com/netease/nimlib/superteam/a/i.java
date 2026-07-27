package com.netease.nimlib.superteam.a;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.superteam.b.l lVar = (com.netease.nimlib.superteam.b.l) aVar;
            com.netease.nimlib.biz.d.h.e eVar = (com.netease.nimlib.biz.d.h.e) b(aVar);
            if (eVar == null) {
                return;
            }
            com.netease.nimlib.biz.l.b(eVar.d(), lVar.a());
            com.netease.nimlib.log.c.b.a.d("GET_SUPER_TEAM_MEMBER", "time = " + lVar.a());
        }
    }
}
