package com.netease.nimlib.qchat.d.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class bt extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        if (aVar instanceof com.netease.nimlib.qchat.d.c.cc) {
            com.netease.nimlib.qchat.d.c.cc ccVar = (com.netease.nimlib.qchat.d.c.cc) aVar;
            a(aVar, null);
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(ccVar.a());
            com.netease.nimlib.qchat.d.a().e(arrayList);
        }
    }
}
