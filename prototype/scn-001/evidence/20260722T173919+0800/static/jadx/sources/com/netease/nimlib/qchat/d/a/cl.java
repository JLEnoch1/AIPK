package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.qchat.d.c.df;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class cl extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (aVar instanceof df) {
            ArrayList arrayList = new ArrayList(1);
            arrayList.addAll(((df) aVar).a());
            com.netease.nimlib.qchat.k.b(arrayList);
        }
    }
}
