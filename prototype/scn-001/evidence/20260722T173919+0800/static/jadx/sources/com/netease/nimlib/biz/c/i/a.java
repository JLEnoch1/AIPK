package com.netease.nimlib.biz.c.i;

import android.text.TextUtils;
import com.netease.nimlib.sdk.msg.model.BroadcastMessage;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.c.i {
    private HashSet<Long> b() {
        JSONArray jSONArrayB;
        HashSet<Long> hashSet = new HashSet<>();
        String strK = com.netease.nimlib.biz.l.k();
        if (!TextUtils.isEmpty(strK) && (jSONArrayB = com.netease.nimlib.o.l.b(strK)) != null) {
            for (int i = 0; i < jSONArrayB.length(); i++) {
                hashSet.add(Long.valueOf(com.netease.nimlib.o.l.c(jSONArrayB, i)));
            }
        }
        return hashSet;
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof com.netease.nimlib.biz.e.j.c) {
            BroadcastMessage broadcastMessageA = a(((com.netease.nimlib.biz.e.j.c) aVar).a());
            if (broadcastMessageA != null) {
                long id = broadcastMessageA.getId();
                com.netease.nimlib.i.c.a(broadcastMessageA, true);
                a(id);
                a(aVar, broadcastMessageA);
                return;
            }
            return;
        }
        if (aVar instanceof com.netease.nimlib.biz.e.f.a) {
            List<com.netease.nimlib.push.packet.b.c> listA = ((com.netease.nimlib.biz.e.f.a) aVar).a();
            ArrayList arrayList = new ArrayList();
            long j = com.netease.nimlib.biz.l.j();
            if (listA == null || listA.isEmpty()) {
                return;
            }
            HashSet<Long> hashSetB = b();
            ArrayList arrayList2 = new ArrayList();
            Iterator<com.netease.nimlib.push.packet.b.c> it = listA.iterator();
            while (it.hasNext()) {
                BroadcastMessage broadcastMessageA2 = a(it.next());
                if (broadcastMessageA2 != null) {
                    if (broadcastMessageA2.getId() > j) {
                        j = broadcastMessageA2.getId();
                    }
                    if (hashSetB.contains(Long.valueOf(broadcastMessageA2.getId()))) {
                        hashSetB.remove(Long.valueOf(broadcastMessageA2.getId()));
                    } else {
                        com.netease.nimlib.i.c.a(broadcastMessageA2, false);
                        arrayList.add(com.netease.nimlib.v2.i.a.b.a(broadcastMessageA2));
                        arrayList2.add(Long.valueOf(broadcastMessageA2.getId()));
                    }
                }
            }
            com.netease.nimlib.biz.l.d(j);
            if (arrayList.size() > 0) {
                com.netease.nimlib.i.c.d(arrayList);
            }
            a(hashSetB, j);
            a(arrayList2);
        }
    }

    private void a(long j) {
        JSONArray jSONArray;
        String strK = com.netease.nimlib.biz.l.k();
        if (TextUtils.isEmpty(strK)) {
            jSONArray = null;
        } else {
            jSONArray = com.netease.nimlib.o.l.b(strK);
            if (jSONArray != null) {
                boolean z = false;
                int i = 0;
                while (true) {
                    if (i >= jSONArray.length()) {
                        break;
                    }
                    if (j == com.netease.nimlib.o.l.c(jSONArray, i)) {
                        z = true;
                        break;
                    }
                    i++;
                }
                if (!z) {
                    jSONArray.put(j);
                }
            }
        }
        if (jSONArray == null) {
            jSONArray = new JSONArray();
            jSONArray.put(j);
        }
        com.netease.nimlib.biz.l.c(jSONArray.toString());
    }

    private void a(HashSet<Long> hashSet, long j) {
        if (hashSet != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<Long> it = hashSet.iterator();
            while (it.hasNext()) {
                long jLongValue = it.next().longValue();
                if (jLongValue > j) {
                    jSONArray.put(jLongValue);
                }
            }
            com.netease.nimlib.biz.l.c(jSONArray.toString());
        }
    }

    private void a(List<Long> list) {
        com.netease.nimlib.biz.d.e.a aVar = new com.netease.nimlib.biz.d.e.a();
        aVar.a((byte) 7);
        aVar.b((byte) 17);
        aVar.a(list);
        com.netease.nimlib.biz.i.a().a(aVar, com.netease.nimlib.biz.g.a.d);
    }

    private void a(com.netease.nimlib.biz.e.a aVar, BroadcastMessage broadcastMessage) {
        com.netease.nimlib.biz.d.e.b bVar = new com.netease.nimlib.biz.d.e.b();
        bVar.a(aVar.j());
        bVar.a(broadcastMessage.getId());
        com.netease.nimlib.biz.i.a().a(bVar, com.netease.nimlib.biz.g.a.d);
    }

    private BroadcastMessage a(com.netease.nimlib.push.packet.b.c cVar) {
        if (cVar == null) {
            return null;
        }
        BroadcastMessage broadcastMessage = new BroadcastMessage();
        broadcastMessage.setId(Long.parseLong(cVar.c(1)));
        broadcastMessage.setFromAccount(cVar.c(2));
        broadcastMessage.setTime(Long.parseLong(cVar.c(4)));
        broadcastMessage.setContent(cVar.c(5));
        return broadcastMessage;
    }
}
