package com.netease.nimlib.superteam.a;

import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.superteam.b.ac;

/* JADX INFO: loaded from: classes4.dex */
public class u extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            SuperTeamDBHelper.updateTeamMemberTimeTag(aVar.q() == 6 ? ((com.netease.nimlib.biz.d.h.n) b(aVar)).d() : aVar.q() == 5 ? ((com.netease.nimlib.biz.d.h.l) b(aVar)).d() : null, ((ac) aVar).a());
        }
        if (aVar.q() == 5) {
            if (aVar.j().m() == 813) {
                aVar.j().a(200);
            }
            a(aVar, ((ac) aVar).b());
        } else if (aVar.q() == 6) {
            a(aVar, null);
        }
    }
}
