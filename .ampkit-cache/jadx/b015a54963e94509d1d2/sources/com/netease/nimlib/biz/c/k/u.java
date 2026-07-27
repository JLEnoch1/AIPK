package com.netease.nimlib.biz.c.k;

import com.netease.nimlib.biz.e.l.ae;
import com.netease.nimlib.team.TeamDBHelper;

/* JADX INFO: loaded from: classes4.dex */
public class u extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            TeamDBHelper.updateTeamMemberTimeTag(aVar.q() == 6 ? ((com.netease.nimlib.biz.d.l.n) b(aVar)).d() : aVar.q() == 5 ? ((com.netease.nimlib.biz.d.l.l) b(aVar)).d() : null, ((ae) aVar).a());
        }
        if (aVar.q() == 5) {
            if (aVar.j().m() == 813) {
                aVar.j().a(200);
            }
            a(aVar, ((ae) aVar).b());
        } else if (aVar.q() == 6) {
            a(aVar, null);
        }
    }
}
