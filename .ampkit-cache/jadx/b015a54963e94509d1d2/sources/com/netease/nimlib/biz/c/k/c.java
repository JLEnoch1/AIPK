package com.netease.nimlib.biz.c.k;

import com.netease.nimlib.team.TeamDBHelper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.j().c()) {
            return;
        }
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.push.packet.b.e eVarA = ((com.netease.nimlib.biz.e.l.d) aVar).a();
        HashMap map = new HashMap();
        if (eVarA != null && eVarA.a() != null) {
            map.putAll(eVarA.a());
        }
        TeamDBHelper.updateTeamMemberInvitor(((com.netease.nimlib.biz.d.l.g) b(aVar)).d(), map);
        a(aVar, map);
    }
}
