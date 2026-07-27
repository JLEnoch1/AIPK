package com.netease.nimlib.biz.c.i;

import com.netease.nimlib.biz.c.i.c;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.msg.MessageBuilder;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.msg.model.MsgDeleteSelfOption;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import defpackage.lv4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class c extends com.netease.nimlib.biz.c.i {
    /* JADX INFO: Access modifiers changed from: private */
    public IMMessageImpl b(MsgDeleteSelfOption msgDeleteSelfOption) {
        IMMessageImpl iMMessageImpl = null;
        if (msgDeleteSelfOption == null) {
            return null;
        }
        String sessionId = msgDeleteSelfOption.getSessionId();
        SessionTypeEnum type = msgDeleteSelfOption.getType();
        String deleteMsgClientId = msgDeleteSelfOption.getDeleteMsgClientId();
        if (sessionId != null && type != null && deleteMsgClientId != null) {
            iMMessageImpl = (IMMessageImpl) MessageBuilder.createEmptyMessage(sessionId, type, msgDeleteSelfOption.getDeleteMsgCreateTime());
            iMMessageImpl.setUuid(msgDeleteSelfOption.getDeleteMsgClientId());
            iMMessageImpl.setFromAccount(msgDeleteSelfOption.getFrom());
            try {
                iMMessageImpl.setServerId(Long.parseLong(msgDeleteSelfOption.getDeleteMsgServerId()));
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return iMMessageImpl;
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, (Object) null);
            return;
        }
        if (aVar instanceof com.netease.nimlib.biz.e.j.f) {
            a((com.netease.nimlib.biz.e.j.f) aVar);
            return;
        }
        if (aVar instanceof com.netease.nimlib.biz.e.j.e) {
            a((com.netease.nimlib.biz.e.j.e) aVar);
            return;
        }
        if (aVar instanceof com.netease.nimlib.biz.e.j.h) {
            a((com.netease.nimlib.biz.e.j.h) aVar);
        } else if (aVar instanceof com.netease.nimlib.biz.e.j.g) {
            a((com.netease.nimlib.biz.e.j.g) aVar);
        } else if (aVar instanceof com.netease.nimlib.biz.e.f.b) {
            a((com.netease.nimlib.biz.e.f.b) aVar);
        }
    }

    private void a(com.netease.nimlib.biz.e.j.f fVar) {
        long jA = fVar.a();
        com.netease.nimlib.biz.l.v(jA);
        com.netease.nimlib.biz.d.a aVarB = b(fVar);
        if (aVarB == null || !(aVarB.j() instanceof com.netease.nimlib.i.l)) {
            return;
        }
        com.netease.nimlib.i.l lVar = (com.netease.nimlib.i.l) aVarB.j();
        if (aVarB.j() instanceof com.netease.nimlib.v2.g.k) {
            lVar.a(fVar.r()).o();
        } else {
            lVar.a(fVar.r()).a(Long.valueOf(jA)).o();
        }
    }

    private void a(com.netease.nimlib.biz.e.j.e eVar) {
        List<com.netease.nimlib.push.packet.b.c> listA = eVar.a();
        if (com.netease.nimlib.o.f.c((Collection) listA)) {
            com.netease.nimlib.i.c.a(new ArrayList(0), new ArrayList(0));
            return;
        }
        ArrayList arrayListC = com.netease.nimlib.o.f.c(listA, new lv4());
        com.netease.nimlib.biz.l.v(arrayListC.get(0).getTime());
        List<IMMessage> listA2 = a(arrayListC);
        com.netease.nimlib.i.c.a(listA2, arrayListC);
        com.netease.nimlib.v2.conversation.cache.a.a().a((List<? extends com.netease.nimlib.v2.i.a.a>) listA2, false);
    }

    private void a(com.netease.nimlib.biz.e.j.h hVar) {
        long jA = hVar.a();
        com.netease.nimlib.biz.l.v(jA);
        com.netease.nimlib.biz.d.a aVarB = b(hVar);
        if (aVarB == null || !(aVarB.j() instanceof com.netease.nimlib.i.l)) {
            return;
        }
        com.netease.nimlib.i.l lVar = (com.netease.nimlib.i.l) aVarB.j();
        if (aVarB.j() instanceof com.netease.nimlib.v2.g.k) {
            lVar.a(hVar.r()).o();
        } else {
            lVar.a(hVar.r()).a(Long.valueOf(jA)).o();
        }
    }

    private void a(com.netease.nimlib.biz.e.j.g gVar) {
        MsgDeleteSelfOption msgDeleteSelfOption = new MsgDeleteSelfOption(gVar.a());
        com.netease.nimlib.biz.l.v(msgDeleteSelfOption.getTime());
        a(msgDeleteSelfOption);
    }

    private void a(com.netease.nimlib.biz.e.f.b bVar) {
        MsgDeleteSelfOption msgDeleteSelfOption;
        List<com.netease.nimlib.push.packet.b.c> listA = bVar.a();
        ArrayList arrayListB = com.netease.nimlib.o.f.b(listA, true, new lv4());
        int iA = com.netease.nimlib.o.f.a(arrayListB, new Comparator() { // from class: yv4
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return c.a((MsgDeleteSelfOption) obj, (MsgDeleteSelfOption) obj2);
            }
        });
        if (iA >= 0 && iA < arrayListB.size() && (msgDeleteSelfOption = (MsgDeleteSelfOption) arrayListB.get(iA)) != null) {
            com.netease.nimlib.biz.l.v(msgDeleteSelfOption.getTime());
        }
        Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
        while (it.hasNext()) {
            a(new MsgDeleteSelfOption(it.next()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(MsgDeleteSelfOption msgDeleteSelfOption, MsgDeleteSelfOption msgDeleteSelfOption2) {
        if (msgDeleteSelfOption == null && msgDeleteSelfOption2 == null) {
            return 0;
        }
        if (msgDeleteSelfOption == null) {
            return -1;
        }
        if (msgDeleteSelfOption2 == null) {
            return 1;
        }
        return Long.compare(msgDeleteSelfOption.getTime(), msgDeleteSelfOption2.getTime());
    }

    private void a(MsgDeleteSelfOption msgDeleteSelfOption) {
        IMMessageImpl iMMessageImplB = b(msgDeleteSelfOption);
        if (iMMessageImplB == null) {
            com.netease.nimlib.log.c.b.a.d("DeleteMsgSelfResponseHandler", "deleteLocalMsgAndNotify with empty message");
            com.netease.nimlib.i.c.a((IMMessageImpl) null, msgDeleteSelfOption);
        } else {
            MsgDBHelper.deleteMessage(iMMessageImplB);
            com.netease.nimlib.session.j.e(iMMessageImplB);
            com.netease.nimlib.i.c.a(iMMessageImplB, msgDeleteSelfOption);
            com.netease.nimlib.v2.conversation.cache.a.a().a((com.netease.nimlib.v2.i.a.a) iMMessageImplB, false);
        }
    }

    private List<IMMessage> a(List<MsgDeleteSelfOption> list) {
        if (com.netease.nimlib.o.f.c((Collection) list)) {
            return new ArrayList(0);
        }
        MsgDeleteSelfOption msgDeleteSelfOption = list.get(0);
        if (MsgDBHelper.queryRecentContact(msgDeleteSelfOption.getSessionId(), msgDeleteSelfOption.getType()) == null) {
            return new ArrayList(0);
        }
        ArrayList arrayListC = com.netease.nimlib.o.f.c(list, new f.b() { // from class: yu4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return this.f28512a.b((MsgDeleteSelfOption) obj);
            }
        });
        com.netease.nimlib.session.j.b((List<com.netease.nimlib.v2.i.a.a>) new ArrayList(arrayListC), false);
        return new ArrayList(arrayListC);
    }
}
