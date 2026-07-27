package com.netease.nimlib.qchat.d.a;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class bs extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar.n() && (aVar instanceof com.netease.nimlib.qchat.d.c.cb)) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.add(((com.netease.nimlib.qchat.d.c.cb) aVar).a());
            com.netease.nimlib.qchat.d.a().e(arrayList);
        }
    }
}
