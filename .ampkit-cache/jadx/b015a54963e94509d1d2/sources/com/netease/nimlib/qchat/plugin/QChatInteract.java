package com.netease.nimlib.qchat.plugin;

import com.netease.nimlib.i.l;
import com.netease.nimlib.log.c.b.a;
import com.netease.nimlib.plugin.interact.IQChatInteract;
import com.netease.nimlib.qchat.b;
import com.netease.nimlib.qchat.d.b.dj;
import com.netease.nimlib.qchat.d.b.dn;
import com.netease.nimlib.qchat.e;
import com.netease.nimlib.qchat.model.t;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.qchat.enums.QChatPushMsgType;
import com.netease.nimlib.sdk.qchat.param.QChatPushConfigParam;

/* JADX INFO: loaded from: classes4.dex */
public class QChatInteract implements IQChatInteract {
    @Override // com.netease.nimlib.plugin.interact.IQChatInteract
    public StatusCode getStatus() {
        return b.a().f();
    }

    @Override // com.netease.nimlib.plugin.interact.IQChatInteract
    public void updatePushConfig(l lVar, QChatPushConfigParam qChatPushConfigParam) {
        if (b.a().f() != StatusCode.LOGINED) {
            a.N("set noDisturbConfig failed, reason: SDK offline");
            if (lVar != null) {
                lVar.a(1).o();
            }
        }
        t tVarC = com.netease.nimlib.biz.l.c();
        Boolean pushShowNoDetail = qChatPushConfigParam.getPushShowNoDetail();
        if (pushShowNoDetail != null) {
            tVarC.setPushShowNoDetail(pushShowNoDetail.booleanValue());
        }
        Boolean noDisturbOpen = qChatPushConfigParam.getNoDisturbOpen();
        if (noDisturbOpen != null) {
            tVarC.setNoDisturbOpen(noDisturbOpen.booleanValue());
            tVarC.setStartTime(qChatPushConfigParam.getStartNoDisturbTime());
            tVarC.setStopTime(qChatPushConfigParam.getStopNoDisturbTime());
        }
        QChatPushMsgType pushMsgType = qChatPushConfigParam.getPushMsgType();
        if (pushMsgType != null) {
            tVarC.setPushMsgType(pushMsgType);
        }
        dj djVar = new dj(tVarC);
        djVar.a(lVar);
        e.j().b(djVar);
    }

    @Override // com.netease.nimlib.plugin.interact.IQChatInteract
    public void updatePushToken(String str, String str2, final com.netease.nimlib.plugin.b bVar) {
        e.j().a(new com.netease.nimlib.qchat.f.b(new dn(str, str2)) { // from class: com.netease.nimlib.qchat.plugin.QChatInteract.1
            @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
            public void a(com.netease.nimlib.biz.e.a aVar) {
                com.netease.nimlib.plugin.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.a(aVar);
                }
            }
        });
    }
}
