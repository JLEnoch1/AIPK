package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.o.f;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.qchat.d.a.ap;
import com.netease.nimlib.sdk.qchat.result.QChatGetInviteApplyRecordOfServerResult;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class ap extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n() || !(aVar instanceof com.netease.nimlib.qchat.d.c.aw)) {
            a(aVar, (Object) null);
            return;
        }
        ArrayList<com.netease.nimlib.push.packet.b.c> arrayListA = ((com.netease.nimlib.qchat.d.c.aw) aVar).a();
        final ArrayList arrayList = new ArrayList(com.netease.nimlib.o.f.e(arrayListA));
        com.netease.nimlib.o.f.f(arrayListA, new f.b() { // from class: hr4
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return ap.a(arrayList, (c) obj);
            }
        });
        a(aVar, new QChatGetInviteApplyRecordOfServerResult(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean a(List list, com.netease.nimlib.push.packet.b.c cVar) {
        list.add(com.netease.nimlib.qchat.model.l.a(cVar));
        return Boolean.TRUE;
    }
}
