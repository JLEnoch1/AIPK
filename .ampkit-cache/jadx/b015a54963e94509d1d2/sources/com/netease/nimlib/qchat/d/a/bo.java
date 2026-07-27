package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatKickOtherClientsResult;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class bo extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof com.netease.nimlib.qchat.d.c.bv) {
            com.netease.nimlib.qchat.d.c.bv bvVar = (com.netease.nimlib.qchat.d.c.bv) aVar;
            Iterator<String> it = bvVar.a().iterator();
            while (it.hasNext()) {
                com.netease.nimlib.log.c.b.a.d("KickOtherClientsRH", String.format("DeviceId: %s", it.next()));
            }
            if ((b(aVar) instanceof com.netease.nimlib.qchat.d.b.bs) && (b(aVar).j() instanceof com.netease.nimlib.i.l)) {
                com.netease.nimlib.i.l lVar = (com.netease.nimlib.i.l) b(aVar).j();
                if (aVar.n()) {
                    lVar.a(aVar.r()).a(new QChatKickOtherClientsResult(bvVar.a())).o();
                } else {
                    lVar.a(aVar.r()).o();
                }
            }
        }
    }
}
