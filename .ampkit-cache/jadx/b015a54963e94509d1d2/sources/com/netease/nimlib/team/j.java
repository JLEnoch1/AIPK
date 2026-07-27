package com.netease.nimlib.team;

import android.util.Pair;
import com.netease.nimlib.i.l;
import com.netease.nimlib.sdk.msg.model.IMMessage;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f16817a = new b();

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final j f16818a = new j();
    }

    private class b extends com.netease.nimlib.c.a.a<IMMessage> {
        private List<Pair<String, Long>> c(List<IMMessage> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (IMMessage iMMessage : list) {
                if (iMMessage instanceof IMMessageImpl) {
                    arrayList.add(new Pair(iMMessage.getSessionId(), Long.valueOf(iMMessage.getServerId())));
                }
            }
            return arrayList;
        }

        @Override // com.netease.nimlib.c.a.a
        public void a(List<IMMessage> list) {
            if (list == null) {
                return;
            }
            final ArrayList arrayList = new ArrayList(list.size());
            HashSet hashSet = new HashSet(list.size());
            for (IMMessage iMMessage : list) {
                if (!hashSet.contains(iMMessage.getUuid())) {
                    hashSet.add(iMMessage.getUuid());
                    arrayList.add(iMMessage);
                }
            }
            final List<IMMessage> listA = g.c().a(arrayList);
            List<Pair<String, Long>> listC = c(listA);
            if (listC == null || listC.isEmpty()) {
                j.this.a(list, 200);
                return;
            }
            com.netease.nimlib.log.c.b.a.N("send team message receipts request, size=" + listC.size());
            com.netease.nimlib.biz.i.a().a(new com.netease.nimlib.biz.g.c(new com.netease.nimlib.biz.d.l.a(listC)) { // from class: com.netease.nimlib.team.j.b.1
                @Override // com.netease.nimlib.biz.g.c, com.netease.nimlib.biz.g.d
                public void a(com.netease.nimlib.biz.e.a aVar) {
                    ArrayList arrayList2;
                    if (!aVar.n()) {
                        if (aVar.r() != 414) {
                            g.c().b(listA);
                        }
                        j.this.a(arrayList, aVar.r());
                        return;
                    }
                    HashSet hashSet2 = new HashSet(listA.size());
                    Iterator it = listA.iterator();
                    while (it.hasNext()) {
                        hashSet2.add(((IMMessage) it.next()).getUuid());
                    }
                    Set<String> setA = ((com.netease.nimlib.biz.e.l.a) aVar).a();
                    if (setA != null) {
                        arrayList2 = new ArrayList(setA.size());
                        for (IMMessage iMMessage2 : listA) {
                            if (setA.contains(iMMessage2.getUuid())) {
                                arrayList2.add(iMMessage2);
                                hashSet2.remove(iMMessage2.getUuid());
                            } else if (iMMessage2 instanceof IMMessageImpl) {
                                ((IMMessageImpl) iMMessage2).setHasSendAck(true);
                            }
                        }
                    } else {
                        arrayList2 = null;
                    }
                    MsgDBHelper.markHasSendTeamMsgAck(new ArrayList(hashSet2));
                    g.c().b(arrayList2);
                    j.this.a(arrayList, 200);
                }
            });
        }

        private b() {
            super(500, "NIM_TEAM_MSG_RECEIPT_SENDER", 50);
        }
    }

    public static j b() {
        return a.f16818a;
    }

    public void a(IMMessage iMMessage) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(iMMessage);
        this.f16817a.b(arrayList);
    }

    public void a() {
        this.f16817a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<IMMessage> list, int i) {
        if (list == null) {
            return;
        }
        com.netease.nimlib.log.c.b.a.N("reply team message receipts request, size=" + list.size() + ", code=" + i);
        Iterator<IMMessage> it = list.iterator();
        while (it.hasNext()) {
            List<l> listD = g.c().d(it.next().getUuid());
            if (listD != null) {
                for (l lVar : listD) {
                    if (lVar == null) {
                        com.netease.nimlib.log.c.b.a.N("reply team message transaction == null");
                    } else {
                        lVar.a(i).o();
                    }
                }
            }
        }
    }
}
