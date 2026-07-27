package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.sdk.qchat.result.QChatEnterServerAsVisitorResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class p extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.qchat.d.c.v vVar = (com.netease.nimlib.qchat.d.c.v) aVar;
        List<Long> listD = ((com.netease.nimlib.qchat.d.b.u) b(aVar)).d();
        ArrayList arrayList = new ArrayList();
        if (listD != null) {
            List<Long> listA = vVar.a();
            ArrayList arrayList2 = new ArrayList(listD);
            Iterator<Long> it = listA.iterator();
            while (it.hasNext()) {
                arrayList2.remove(it.next());
            }
            arrayList = arrayList2;
        }
        com.netease.nimlib.qchat.d.a().c((List<Long>) arrayList, false);
        a(aVar, new QChatEnterServerAsVisitorResult(vVar.a()));
    }
}
