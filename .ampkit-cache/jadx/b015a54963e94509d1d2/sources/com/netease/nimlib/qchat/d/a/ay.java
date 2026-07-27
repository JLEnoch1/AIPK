package com.netease.nimlib.qchat.d.a;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ay extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!(aVar instanceof com.netease.nimlib.qchat.d.c.bf)) {
            com.netease.nimlib.log.c.b.a.f("QChatGetMyServerIdentifyResponseHandler", "processResponse " + aVar);
            return;
        }
        com.netease.nimlib.qchat.d.c.bf bfVar = (com.netease.nimlib.qchat.d.c.bf) aVar;
        com.netease.nimlib.qchat.d.b.bc bcVar = (com.netease.nimlib.qchat.d.b.bc) b(aVar);
        if (!bfVar.n()) {
            com.netease.nimlib.qchat.d.a().b(bcVar.d(), (List<com.netease.nimlib.qchat.model.aa>) null);
            return;
        }
        com.netease.nimlib.qchat.d.a().b(bcVar.d(), bfVar.a());
        if (bfVar.b() == null || bfVar.b().size() <= 0) {
            return;
        }
        com.netease.nimlib.log.c.b.a.d("QChatGetMyServerIdentifyResponseHandler", "getFailedList " + com.netease.nimlib.o.f.f(bfVar.b()));
    }
}
