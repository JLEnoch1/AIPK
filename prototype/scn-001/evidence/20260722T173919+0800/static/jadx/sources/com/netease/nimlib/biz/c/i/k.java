package com.netease.nimlib.biz.c.i;

import com.netease.nimlib.biz.c.i.k;
import com.netease.nimlib.biz.e.j.s;
import com.netease.nimlib.o.f;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.SessionAckInfo;
import com.netease.nimlib.session.v;
import com.netease.nimlib.session.w;
import defpackage.ab5;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class k extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if ((aVar.n() || aVar.r() == 700) && com.netease.nimlib.c.f().sessionReadAck) {
            if (aVar instanceof com.netease.nimlib.biz.e.f.g) {
                a((com.netease.nimlib.biz.e.f.g) aVar);
                return;
            }
            if (aVar instanceof s) {
                a((s) aVar);
            } else if (aVar instanceof com.netease.nimlib.biz.e.j.b) {
                a((com.netease.nimlib.biz.e.j.b) aVar);
            } else if (aVar instanceof com.netease.nimlib.biz.e.j.a) {
                a((com.netease.nimlib.biz.e.j.a) aVar);
            }
        }
    }

    private void a(com.netease.nimlib.biz.e.f.g gVar) {
        long jC = gVar.c();
        com.netease.nimlib.log.b.y("onLoginSyncSession syncTimeTag=" + jC);
        Map<String, Long> mapA = gVar.a();
        Map<String, Long> mapB = gVar.b();
        ArrayList arrayList = new ArrayList(mapA.size() + mapB.size());
        for (Map.Entry<String, Long> entry : mapA.entrySet()) {
            arrayList.add(new w(SessionTypeEnum.P2P, entry.getKey(), entry.getValue().longValue()));
        }
        for (Map.Entry<String, Long> entry2 : mapB.entrySet()) {
            arrayList.add(new w(SessionTypeEnum.Team, entry2.getKey(), entry2.getValue().longValue()));
        }
        a(arrayList);
        com.netease.nimlib.biz.l.e(jC);
    }

    private void a(s sVar) {
        SessionTypeEnum sessionTypeEnumA = sVar.a();
        String strB = sVar.b();
        long jC = sVar.c();
        w wVar = new w(sessionTypeEnumA, strB, jC);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(wVar);
        a(arrayList);
        com.netease.nimlib.log.b.y("onOnlineSyncSessionAckNotify, sessionId=" + strB + ",time=" + jC);
    }

    private void a(com.netease.nimlib.biz.e.j.b bVar) {
        com.netease.nimlib.biz.d.j.b bVar2 = (com.netease.nimlib.biz.d.j.b) b(bVar);
        if (bVar2 != null) {
            v.b(bVar2.d(), bVar2.e(), bVar2.f());
            com.netease.nimlib.log.b.y("session ack response, sessionId=" + bVar2.d() + ", timetag=" + bVar2.f());
        }
        a(bVar, (Object) null);
    }

    private void a(com.netease.nimlib.biz.e.j.a aVar) {
        final ArrayList arrayListC = com.netease.nimlib.o.f.c(aVar.a(), new ab5());
        com.netease.nimlib.biz.d.j.a aVar2 = (com.netease.nimlib.biz.d.j.a) b(aVar);
        if (aVar2 == null) {
            return;
        }
        com.netease.nimlib.o.f.f(com.netease.nimlib.o.f.d(aVar2.d(), new f.b() { // from class: bb5
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return k.a(arrayListC, (c) obj);
            }
        }), new f.b() { // from class: cb5
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return k.a((c) obj);
            }
        });
        a(aVar, arrayListC, 200);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(ArrayList arrayList, com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        w wVarA = w.a(cVar);
        final String sessionId = wVarA.getSessionId();
        final SessionTypeEnum sessionType = wVarA.getSessionType();
        return Boolean.valueOf(!com.netease.nimlib.o.f.b(arrayList, new f.b() { // from class: db5
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return k.a(sessionId, sessionType, (SessionAckInfo) obj);
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(String str, SessionTypeEnum sessionTypeEnum, SessionAckInfo sessionAckInfo) {
        return Boolean.valueOf(sessionAckInfo != null && str.equals(sessionAckInfo.getSessionId()) && sessionTypeEnum == sessionAckInfo.getSessionType());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return Boolean.TRUE;
        }
        w wVarA = w.a(cVar);
        v.b(wVarA.getSessionId(), wVarA.getSessionType(), wVarA.getTime());
        return Boolean.TRUE;
    }

    private void a(List<SessionAckInfo> list) {
        for (SessionAckInfo sessionAckInfo : list) {
            com.netease.nimlib.log.b.y("onSessionAck" + sessionAckInfo.toString());
            String sessionId = sessionAckInfo.getSessionId();
            SessionTypeEnum sessionType = sessionAckInfo.getSessionType();
            if (v.a(sessionId, sessionType, v.b(sessionId, sessionType, sessionAckInfo.getTime()))) {
                v.c(sessionAckInfo.getSessionId(), sessionAckInfo.getSessionType());
            }
        }
        com.netease.nimlib.l.d.a(list);
    }
}
