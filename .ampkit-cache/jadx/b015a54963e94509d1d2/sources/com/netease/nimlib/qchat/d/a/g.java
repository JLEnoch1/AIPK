package com.netease.nimlib.qchat.d.a;

import com.netease.nimlib.o.f;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.qchat.d.a.g;
import com.netease.nimlib.qchat.model.ae;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class g extends cn {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if ((aVar instanceof com.netease.nimlib.qchat.d.c.i) && aVar.n()) {
            com.netease.nimlib.qchat.d.c.i iVar = (com.netease.nimlib.qchat.d.c.i) aVar;
            ArrayList arrayListC = com.netease.nimlib.o.f.c(iVar.a(), new f.b() { // from class: v55
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return g.a((c) obj);
                }
            });
            if (com.netease.nimlib.o.f.d((Collection) arrayListC)) {
                com.netease.nimlib.qchat.d.a().f(new ArrayList(arrayListC));
            }
            ArrayList arrayListC2 = com.netease.nimlib.o.f.c(iVar.b(), new f.b() { // from class: x55
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return ae.a((c) obj);
                }
            });
            if (com.netease.nimlib.o.f.d((Collection) arrayListC2)) {
                com.netease.nimlib.qchat.d.a().e(arrayListC2);
                com.netease.nimlib.qchat.d.a().a(arrayListC, arrayListC2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Long a(com.netease.nimlib.push.packet.b.c cVar) {
        return Long.valueOf(cVar.e(1));
    }
}
