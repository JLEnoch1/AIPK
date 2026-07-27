package com.netease.nimlib.biz.c.k;

import com.netease.nimlib.team.TeamDBHelper;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class n extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.biz.e.l.t tVar = (com.netease.nimlib.biz.e.l.t) aVar;
            ArrayList arrayList = new ArrayList();
            for (com.netease.nimlib.push.packet.b.c cVar : tVar.a()) {
                if (cVar.d(8) == 0 || cVar.d(13) == 0) {
                    String strC = cVar.c(1);
                    boolean z = cVar.d(8) == 0;
                    com.netease.nimlib.team.c cVarQueryTeam = TeamDBHelper.queryTeam(strC);
                    if (cVarQueryTeam == null) {
                        TeamDBHelper.saveTeam(com.netease.nimlib.team.c.a(cVar));
                        com.netease.nimlib.team.b.b(strC, z);
                    } else if (z) {
                        com.netease.nimlib.v2.p.a.e(cVarQueryTeam, false);
                    } else {
                        com.netease.nimlib.v2.p.a.d(cVarQueryTeam, false);
                    }
                } else {
                    arrayList.add(com.netease.nimlib.team.c.a(cVar));
                }
            }
            if (arrayList.size() > 0) {
                com.netease.nimlib.team.b.a(arrayList);
                com.netease.nimlib.v2.conversation.cache.a.a().b((Collection<com.netease.nimlib.team.c>) arrayList);
                com.netease.nimlib.log.c.b.a.N("save team info and size is " + arrayList.size());
            }
            com.netease.nimlib.biz.l.m(tVar.b());
        }
    }
}
