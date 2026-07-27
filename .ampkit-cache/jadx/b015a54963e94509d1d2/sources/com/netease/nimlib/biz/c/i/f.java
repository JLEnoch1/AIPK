package com.netease.nimlib.biz.c.i;

import com.netease.nimlib.biz.e.j.w;
import com.netease.nimlib.biz.e.j.y;
import com.netease.nimlib.sdk.msg.model.MessageReceipt;
import com.netease.nimlib.session.MsgDBHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class f extends com.netease.nimlib.biz.c.i {
    private List<MessageReceipt> b(List<com.netease.nimlib.session.f> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (com.netease.nimlib.session.f fVar : list) {
            arrayList.add(new MessageReceipt(fVar.f16691a, fVar.f16692b));
        }
        return arrayList;
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        if (aVar instanceof w) {
            com.netease.nimlib.biz.d.j.q qVar = (com.netease.nimlib.biz.d.j.q) b(aVar);
            MessageReceipt messageReceipt = new MessageReceipt(qVar.d(), Math.min(qVar.e(), ((w) aVar).a()));
            MsgDBHelper.saveSendReceiptRecord(messageReceipt);
            com.netease.nimlib.session.e.b().b(messageReceipt);
            a(aVar, null);
            return;
        }
        if (aVar instanceof com.netease.nimlib.biz.e.j.p) {
            a((com.netease.nimlib.biz.e.j.p) aVar);
        } else if (aVar instanceof y) {
            a((y) aVar);
        }
    }

    private void a(com.netease.nimlib.biz.e.j.p pVar) {
        String strA = pVar.a();
        String strB = pVar.b();
        long jC = pVar.c();
        long messageTimeByUuid = MsgDBHelper.getMessageTimeByUuid(strB);
        if (messageTimeByUuid <= 0) {
            messageTimeByUuid = jC;
        }
        com.netease.nimlib.session.f fVar = new com.netease.nimlib.session.f(strA, messageTimeByUuid, jC);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(fVar);
        a(arrayList);
    }

    private void a(y yVar) {
        List<com.netease.nimlib.session.f> listA = yVar.a();
        ArrayList arrayList = new ArrayList(listA.size());
        ArrayList arrayList2 = new ArrayList(listA.size());
        Iterator<com.netease.nimlib.session.f> it = listA.iterator();
        while (it.hasNext()) {
            arrayList2.add(it.next().f16691a);
        }
        Map<String, com.netease.nimlib.session.f> mapQueryMessageReceipt = MsgDBHelper.queryMessageReceipt(arrayList2);
        for (com.netease.nimlib.session.f fVar : listA) {
            if (!mapQueryMessageReceipt.containsKey(fVar.f16691a) || fVar.f16693c > mapQueryMessageReceipt.get(fVar.f16691a).f16693c) {
                fVar.f16692b = fVar.f16693c;
                arrayList.add(fVar);
            }
        }
        a(arrayList);
        com.netease.nimlib.biz.l.r(yVar.b());
    }

    private void a(List<com.netease.nimlib.session.f> list) {
        if (list == null || list.isEmpty()) {
            return;
        }
        MsgDBHelper.saveMessageReceipt(list);
        com.netease.nimlib.session.e.b().a(list);
        com.netease.nimlib.i.c.e(b(list));
    }
}
