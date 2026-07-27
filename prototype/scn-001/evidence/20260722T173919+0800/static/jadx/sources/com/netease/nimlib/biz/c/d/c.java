package com.netease.nimlib.biz.c.d;

import android.os.SystemClock;
import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.e.f.j;
import com.netease.nimlib.n.p;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.msg.constant.MsgStatusEnum;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.sdk.v2.utils.V2NIMConversationIdUtil;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.a.d;
import com.netease.nimlib.session.g;
import com.netease.nimlib.session.q;
import com.netease.nimlib.session.u;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class c extends i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f14405a = 0;

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        q qVarA;
        IMMessage iMMessage;
        String str;
        ArrayList arrayList;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        com.netease.nimlib.push.packet.a aVarJ = aVar.j();
        com.netease.nimlib.log.c.b.a.d("SyncUnreadMsgResponseHandler", "SyncUnreadMsgResponse processResponse IN," + (aVarJ != null ? aVarJ.toString() : null));
        if (aVar.n()) {
            boolean zD = d(aVar);
            List<com.netease.nimlib.push.packet.b.c> listA = ((j) aVar).a();
            if (listA == null || listA.size() == 0) {
                p.a(aVarJ, 0);
                return;
            }
            com.netease.nimlib.log.c.b.a.d("SyncUnreadMsgResponseHandler", "current msg size = " + listA.size());
            this.f14405a = this.f14405a + listA.size();
            com.netease.nimlib.log.c.b.a.d("SyncUnreadMsgResponseHandler", "msgCount = " + this.f14405a);
            d.a().a(listA, zD ? com.netease.nimlib.session.a.b.OFFLINE : com.netease.nimlib.session.a.b.ROAM, a());
            ArrayList arrayList2 = new ArrayList();
            HashSet hashSet = new HashSet();
            int size = listA.size();
            while (true) {
                size--;
                if (size < 0) {
                    break;
                }
                com.netease.nimlib.push.packet.b.c cVar = listA.get(size);
                if (!hashSet.contains(cVar.c(11))) {
                    hashSet.add(cVar.c(11));
                    arrayList2.add(cVar);
                }
            }
            Set<String> setQueryExistUuidsByUuids = MsgDBHelper.queryExistUuidsByUuids(arrayList2);
            com.netease.nimlib.log.c.b.a.d("SyncUnreadMsgResponseHandler", " msg has exist = " + setQueryExistUuidsByUuids);
            HashMap map = new HashMap();
            String strA = a();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            ArrayList<IMMessageImpl> arrayList5 = new ArrayList();
            ArrayList arrayList6 = new ArrayList();
            ArrayList arrayList7 = new ArrayList(f.e(listA));
            HashMap map2 = new HashMap();
            int size2 = arrayList2.size() - 1;
            while (size2 >= 0) {
                long j = jElapsedRealtime;
                com.netease.nimlib.push.packet.b.c cVar2 = arrayList2.get(size2);
                String strC = cVar2.c(2);
                ArrayList arrayList8 = arrayList2;
                String strC2 = cVar2.c(11);
                boolean z = !Objects.equals(strC, strA);
                IMMessageImpl iMMessageImplA = g.a(cVar2, a());
                arrayList7.add(iMMessageImplA);
                if (com.netease.nimlib.session.j.a((IMMessage) iMMessageImplA)) {
                    com.netease.nimlib.log.c.b.a.d("SyncUnreadMsgResponseHandler", "IMMessageFilter ignore received message, uuid= " + iMMessageImplA.getUuid());
                } else {
                    if (!z) {
                        str = strA;
                        if (setQueryExistUuidsByUuids.contains(strC2)) {
                            arrayList5.add(iMMessageImplA);
                            arrayList6.add(cVar2);
                        } else {
                            String sessionId = iMMessageImplA.getSessionId();
                            ArrayList arrayList9 = (ArrayList) map2.get(sessionId);
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                                map2.put(sessionId, arrayList9);
                            }
                            arrayList9.add(iMMessageImplA);
                            arrayList3.add(iMMessageImplA);
                            arrayList4.add(cVar2);
                        }
                    } else if (!setQueryExistUuidsByUuids.contains(strC2)) {
                        String sessionId2 = iMMessageImplA.getSessionId();
                        ArrayList arrayList10 = (ArrayList) map2.get(sessionId2);
                        str = strA;
                        if (arrayList10 == null) {
                            arrayList = new ArrayList();
                            map2.put(sessionId2, arrayList);
                        } else {
                            arrayList = arrayList10;
                        }
                        arrayList.add(iMMessageImplA);
                        arrayList3.add(iMMessageImplA);
                        arrayList4.add(cVar2);
                        map.put(strC, iMMessageImplA.getMsgFromNick());
                    }
                    size2--;
                    arrayList2 = arrayList8;
                    jElapsedRealtime = j;
                    strA = str;
                }
                str = strA;
                size2--;
                arrayList2 = arrayList8;
                jElapsedRealtime = j;
                strA = str;
            }
            long j2 = jElapsedRealtime;
            ArrayList arrayList11 = arrayList2;
            if (MsgDBHelper.saveMessages(arrayList3)) {
                d.a().a(arrayList7, zD ? com.netease.nimlib.session.a.b.OFFLINE : com.netease.nimlib.session.a.b.ROAM);
            }
            u.c().a(arrayList3);
            Map<String, IMMessage> mapQueryMsgMapByProperty = MsgDBHelper.queryMsgMapByProperty(arrayList6);
            MsgDBHelper.updateSyncSelfMessageStatus(arrayList5);
            for (IMMessageImpl iMMessageImpl : arrayList5) {
                if (iMMessageImpl != null && (iMMessage = mapQueryMsgMapByProperty.get(iMMessageImpl.getUuid())) != null && (iMMessage.getStatus() != MsgStatusEnum.success || iMMessage.isInBlackList() != iMMessageImpl.isInBlackList())) {
                    com.netease.nimlib.i.c.a(iMMessageImpl);
                }
            }
            com.netease.nimlib.session.j.b((List<com.netease.nimlib.push.packet.b.c>) arrayList4);
            com.netease.nimlib.session.j.d((List<IMMessageImpl>) arrayList3);
            ArrayList<q> arrayList12 = new ArrayList();
            for (String str2 : map2.keySet()) {
                ArrayList arrayList13 = (ArrayList) map2.get(str2);
                com.netease.nimlib.log.c.b.a.d("SyncUnreadMsgResponseHandler", "session id = " + str2);
                if (!f.c((Collection) arrayList13)) {
                    if (com.netease.nimlib.c.f().sessionReadAck || zD) {
                        qVarA = g.a((ArrayList<IMMessageImpl>) arrayList13, (String) map.get(str2), false);
                    } else {
                        g.b((ArrayList<IMMessageImpl>) arrayList13);
                        com.netease.nimlib.i.c.b(arrayList13);
                        qVarA = com.netease.nimlib.session.j.a((IMMessageImpl) arrayList13.get(arrayList13.size() - 1));
                    }
                    if (qVarA != null) {
                        arrayList12.add(qVarA);
                    }
                }
            }
            if (!arrayList12.isEmpty()) {
                com.netease.nimlib.i.c.g(arrayList12);
                ArrayList arrayList14 = new ArrayList();
                for (q qVar : arrayList12) {
                    arrayList14.add(V2NIMConversationIdUtil.conversationId(qVar.getContactId(), qVar.getSessionType()));
                }
                com.netease.nimlib.v2.conversation.cache.a.a().a((List<String>) arrayList14);
            }
            if (zD) {
                a(arrayList11, aVar.l());
            }
            StringBuilder sb = new StringBuilder();
            sb.append("received ");
            sb.append(zD ? "offline" : "roaming");
            sb.append(" messages, count=" + arrayList3.size());
            com.netease.nimlib.log.c.b.a.N(sb.toString());
            com.netease.nimlib.log.c.b.a.d("SyncUnreadMsgResponseHandler", "SyncUnreadMsgResponse processResponse OUT,cost = " + (SystemClock.elapsedRealtime() - j2) + Constants.ACCEPT_TIME_SEPARATOR_SP + aVarJ);
            p.a(aVarJ, listA.size());
        }
    }

    protected boolean d(com.netease.nimlib.biz.e.a aVar) {
        return aVar.q() == 4;
    }

    protected void a(List<com.netease.nimlib.push.packet.b.c> list, int i) {
        ArrayList arrayList = new ArrayList(list.size());
        HashMap map = new HashMap();
        for (com.netease.nimlib.push.packet.b.c cVar : list) {
            long jE = cVar.e(12);
            int iD = cVar.d(0);
            if (iD == 0) {
                arrayList.add(Long.valueOf(jE));
            } else if (iD == 1) {
                String strC = cVar.c(1);
                Long l = (Long) map.get(strC);
                if (l == null || l.longValue() < jE) {
                    map.put(strC, Long.valueOf(jE));
                }
            }
        }
        if (!arrayList.isEmpty()) {
            com.netease.nimlib.biz.d.e.a aVar = new com.netease.nimlib.biz.d.e.a();
            aVar.a((byte) 7);
            aVar.b((byte) 2);
            aVar.a((List<Long>) arrayList);
            com.netease.nimlib.biz.i.a().a(aVar, com.netease.nimlib.biz.g.a.d);
        }
        if (map.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(map.values());
        com.netease.nimlib.biz.d.e.a aVar2 = new com.netease.nimlib.biz.d.e.a();
        aVar2.a((byte) 8);
        aVar2.b((byte) 3);
        aVar2.a((List<Long>) arrayList2);
        if (i > 0) {
            aVar2.a(i);
        }
        com.netease.nimlib.biz.i.a().a(aVar2, com.netease.nimlib.biz.g.a.d);
    }
}
