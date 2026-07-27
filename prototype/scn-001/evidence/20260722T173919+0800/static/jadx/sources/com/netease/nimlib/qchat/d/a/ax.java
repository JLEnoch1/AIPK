package com.netease.nimlib.qchat.d.a;

import android.text.TextUtils;
import com.netease.nimlib.sdk.qchat.result.QChatGetMessageThreadInfosResult;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class ax extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        com.netease.nimlib.qchat.d.b.bb bbVar = (com.netease.nimlib.qchat.d.b.bb) b(aVar);
        HashMap map = new HashMap();
        Map<com.netease.nimlib.qchat.model.p, String> mapD = bbVar.d();
        for (com.netease.nimlib.qchat.model.s sVar : ((com.netease.nimlib.qchat.d.c.be) aVar).a()) {
            String str = mapD.get(new com.netease.nimlib.qchat.model.p(sVar.a(), sVar.b()));
            if (!TextUtils.isEmpty(str)) {
                map.put(str, sVar);
            }
        }
        a(aVar, new QChatGetMessageThreadInfosResult(map));
    }
}
