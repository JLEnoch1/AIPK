package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatLeaveServerAsVisitorResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class bp extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.qchat.d.c.bx bxVar = (com.netease.nimlib.qchat.d.c.bx) aVar;
        List<Long> listD = ((com.netease.nimlib.qchat.d.b.bu) b(aVar)).d();
        ArrayList arrayList = new ArrayList();
        if (listD != null) {
            List<Long> listA = bxVar.a();
            ArrayList arrayList2 = new ArrayList(listD);
            Iterator<Long> it = listA.iterator();
            while (it.hasNext()) {
                arrayList2.remove(it.next());
            }
            arrayList = arrayList2;
        }
        com.netease.nimlib.qchat.d.a().c((List<Long>) arrayList, true);
        a(aVar, new QChatLeaveServerAsVisitorResult(bxVar.a()));
        com.netease.nimlib.qchat.e.j().a(arrayList);
    }
}
