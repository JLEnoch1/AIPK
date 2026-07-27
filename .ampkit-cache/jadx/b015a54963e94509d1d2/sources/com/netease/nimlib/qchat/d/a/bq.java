package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.plugin.interact.IMixPushInteract;

/* JADX INFO: loaded from: classes4.dex */
public class bq extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n()) {
            com.netease.nimlib.qchat.model.j jVarA = ((com.netease.nimlib.qchat.d.c.bz) aVar).a();
            if (jVarA != null) {
                int iA = jVarA.a();
                boolean z = jVarA.b() == 1;
                String deviceId = jVarA.getDeviceId();
                IMixPushInteract iMixPushInteract = (IMixPushInteract) com.netease.nimlib.plugin.interact.b.a().a(IMixPushInteract.class);
                if (iMixPushInteract != null) {
                    iMixPushInteract.b(new com.netease.nimlib.ipc.a.c(iA, z, deviceId));
                }
            }
            com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
            cVar.a(1, 0);
            cVar.a(2, com.netease.nimlib.biz.l.d());
            com.netease.nimlib.qchat.e.j().c(new com.netease.nimlib.qchat.d.b.cx(cVar, false));
        }
        com.netease.nimlib.qchat.e.k().a((com.netease.nimlib.qchat.d.c.bz) aVar);
    }
}
