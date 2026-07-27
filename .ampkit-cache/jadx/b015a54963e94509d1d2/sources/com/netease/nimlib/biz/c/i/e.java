package com.netease.nimlib.biz.c.i;

import com.netease.nimlib.biz.c.i.e;
import com.netease.nimlib.biz.e.j.x;
import com.netease.nimlib.o.f;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.msg.model.SessionMsgDeleteOption;
import com.netease.nimlib.session.MsgDBHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, (Object) null);
        } else if (aVar instanceof x) {
            a((x) aVar);
        } else if (aVar instanceof com.netease.nimlib.biz.e.j.k) {
            a((com.netease.nimlib.biz.e.j.k) aVar);
        }
    }

    private void a(com.netease.nimlib.biz.e.j.k kVar) {
        a(kVar.a());
    }

    private void a(x xVar) {
        a(xVar.a());
    }

    private void a(com.netease.nimlib.push.packet.b.c cVar) {
        SessionMsgDeleteOption sessionMsgDeleteOptionFromProperty = SessionMsgDeleteOption.fromProperty(cVar);
        com.netease.nimlib.session.a.d.a().b(sessionMsgDeleteOptionFromProperty.getSessionId(), sessionMsgDeleteOptionFromProperty.getSessionType());
        MsgDBHelper.deleteRangeHistory(sessionMsgDeleteOptionFromProperty.getSessionId(), sessionMsgDeleteOptionFromProperty.getSessionType(), 0L, sessionMsgDeleteOptionFromProperty.getTime());
        com.netease.nimlib.session.q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(sessionMsgDeleteOptionFromProperty.getSessionId(), sessionMsgDeleteOptionFromProperty.getSessionType());
        com.netease.nimlib.biz.l.y(sessionMsgDeleteOptionFromProperty.getTime());
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(sessionMsgDeleteOptionFromProperty);
        com.netease.nimlib.i.c.h(arrayList);
        if (qVarQueryRecentContact == null || qVarQueryRecentContact.getTime() > sessionMsgDeleteOptionFromProperty.getTime()) {
            return;
        }
        com.netease.nimlib.i.c.a(com.netease.nimlib.session.j.a(sessionMsgDeleteOptionFromProperty.getSessionId(), sessionMsgDeleteOptionFromProperty.getSessionType(), qVarQueryRecentContact));
    }

    private void a(List<com.netease.nimlib.push.packet.b.c> list) {
        ArrayList<SessionMsgDeleteOption> arrayListC = com.netease.nimlib.o.f.c(list, new f.b() { // from class: i35
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return SessionMsgDeleteOption.fromProperty((c) obj);
            }
        });
        if (com.netease.nimlib.o.f.c((Collection) arrayListC)) {
            return;
        }
        ArrayList arrayList = new ArrayList(arrayListC.size());
        for (SessionMsgDeleteOption sessionMsgDeleteOption : arrayListC) {
            com.netease.nimlib.session.a.d.a().b(sessionMsgDeleteOption.getSessionId(), sessionMsgDeleteOption.getSessionType());
            MsgDBHelper.deleteRangeHistory(sessionMsgDeleteOption.getSessionId(), sessionMsgDeleteOption.getSessionType(), 0L, sessionMsgDeleteOption.getTime());
            com.netease.nimlib.session.q qVarQueryRecentContact = MsgDBHelper.queryRecentContact(sessionMsgDeleteOption.getSessionId(), sessionMsgDeleteOption.getSessionType());
            if (qVarQueryRecentContact != null && qVarQueryRecentContact.getTime() <= sessionMsgDeleteOption.getTime()) {
                arrayList.add(com.netease.nimlib.session.j.a(sessionMsgDeleteOption.getSessionId(), sessionMsgDeleteOption.getSessionType(), qVarQueryRecentContact));
            }
        }
        com.netease.nimlib.biz.l.y(((SessionMsgDeleteOption) Collections.max(arrayListC, new Comparator() { // from class: k35
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return e.a((SessionMsgDeleteOption) obj, (SessionMsgDeleteOption) obj2);
            }
        })).getTime());
        com.netease.nimlib.i.c.g(arrayList);
        com.netease.nimlib.i.c.h(arrayListC);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(SessionMsgDeleteOption sessionMsgDeleteOption, SessionMsgDeleteOption sessionMsgDeleteOption2) {
        return Long.compare(sessionMsgDeleteOption.getTime(), sessionMsgDeleteOption2.getTime());
    }
}
