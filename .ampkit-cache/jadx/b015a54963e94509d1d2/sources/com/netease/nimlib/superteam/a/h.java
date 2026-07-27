package com.netease.nimlib.superteam.a;

import com.netease.nimlib.superteam.SuperTeamDBHelper;
import java.util.HashMap;

/* JADX INFO: loaded from: classes4.dex */
public class h extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.j().c()) {
            return;
        }
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.push.packet.b.e eVarA = ((com.netease.nimlib.superteam.b.k) aVar).a();
        HashMap map = new HashMap();
        if (eVarA != null && eVarA.a() != null) {
            map.putAll(eVarA.a());
        }
        SuperTeamDBHelper.updateTeamMemberInvitor(((com.netease.nimlib.biz.d.h.h) b(aVar)).d(), map);
        a(aVar, map);
    }
}
