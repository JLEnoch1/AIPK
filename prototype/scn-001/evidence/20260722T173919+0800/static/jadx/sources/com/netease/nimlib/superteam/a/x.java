package com.netease.nimlib.superteam.a;

import com.netease.nimlib.superteam.SuperTeamDBHelper;
import com.netease.nimlib.superteam.b.af;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class x extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            af afVar = (af) aVar;
            ArrayList arrayList = new ArrayList();
            if (afVar.c()) {
                com.netease.nimlib.superteam.a.a();
                Iterator<com.netease.nimlib.push.packet.b.c> it = afVar.a().iterator();
                while (it.hasNext()) {
                    arrayList.add(com.netease.nimlib.superteam.b.a(it.next()));
                }
            } else {
                for (com.netease.nimlib.push.packet.b.c cVar : afVar.a()) {
                    if ((cVar.d(8) == 0) || cVar.d(13) == 0) {
                        String strC = cVar.c(1);
                        boolean z = cVar.d(8) == 0;
                        com.netease.nimlib.superteam.b bVarQuerySuperTeam = SuperTeamDBHelper.querySuperTeam(strC);
                        if (bVarQuerySuperTeam == null) {
                            SuperTeamDBHelper.saveSuperTeam(com.netease.nimlib.superteam.b.a(cVar));
                            com.netease.nimlib.superteam.a.a(strC, z);
                        } else if (z) {
                            com.netease.nimlib.v2.p.a.e(bVarQuerySuperTeam, com.netease.nimlib.superteam.c.a.f16772a, false);
                        } else {
                            com.netease.nimlib.v2.p.a.d(bVarQuerySuperTeam, com.netease.nimlib.superteam.c.a.f16772a, false);
                        }
                    } else {
                        arrayList.add(com.netease.nimlib.superteam.b.a(cVar));
                    }
                }
            }
            if (arrayList.size() > 0) {
                com.netease.nimlib.superteam.a.a(arrayList, com.netease.nimlib.superteam.c.a.f16772a);
                com.netease.nimlib.v2.conversation.cache.a.a().c((Collection<com.netease.nimlib.superteam.b>) arrayList);
                com.netease.nimlib.log.c.b.a.N("save team info and size is " + arrayList.size());
            }
            com.netease.nimlib.biz.l.n(afVar.b());
        }
    }
}
