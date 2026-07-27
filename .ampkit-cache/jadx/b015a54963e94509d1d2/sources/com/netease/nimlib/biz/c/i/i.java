package com.netease.nimlib.biz.c.i;

import com.netease.nimlib.biz.e.j.r;
import com.netease.nimlib.o.f;
import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.sdk.v2.message.V2NIMMessage;
import com.netease.nimlib.session.IMMessageImpl;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class i extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else if (aVar instanceof r) {
            a((r) aVar);
        }
    }

    private void a(r rVar) {
        ArrayList arrayListB = com.netease.nimlib.o.f.b(rVar.a(), true, new f.b() { // from class: l75
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return this.f23841a.a((c) obj);
            }
        });
        com.netease.nimlib.biz.d.a aVarB = b(rVar);
        if (aVarB == null || !(aVarB.j() instanceof com.netease.nimlib.i.l)) {
            return;
        }
        com.netease.nimlib.i.l lVar = (com.netease.nimlib.i.l) aVarB.j();
        if (aVarB.j() instanceof com.netease.nimlib.v2.g.k) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(com.netease.nimlib.o.f.c(arrayListB, new f.b<IMMessageImpl, V2NIMMessage>() { // from class: com.netease.nimlib.biz.c.i.i.1
                @Override // com.netease.nimlib.o.f.b
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public V2NIMMessage transform(IMMessageImpl iMMessageImpl) {
                    if (iMMessageImpl != null) {
                        return com.netease.nimlib.v2.i.a.b.a(iMMessageImpl);
                    }
                    return null;
                }
            }));
            lVar.a(rVar.r()).a(arrayList).o();
            return;
        }
        lVar.a(rVar.r()).a(arrayListB).o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ IMMessageImpl a(com.netease.nimlib.push.packet.b.c cVar) {
        return com.netease.nimlib.session.g.a(cVar, false, false, a());
    }
}
