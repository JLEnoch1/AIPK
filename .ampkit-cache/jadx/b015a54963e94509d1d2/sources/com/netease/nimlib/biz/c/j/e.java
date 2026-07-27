package com.netease.nimlib.biz.c.j;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.c.j.e;
import com.netease.nimlib.biz.d.k.h;
import com.netease.nimlib.biz.d.k.j;
import com.netease.nimlib.biz.e.k.k;
import com.netease.nimlib.o.f;
import com.netease.nimlib.session.IMMessageImpl;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.session.ab;
import com.netease.nimlib.session.g;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e extends i {
    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Boolean b(IMMessageImpl iMMessageImpl) {
        return Boolean.valueOf(iMMessageImpl != null && g.a(iMMessageImpl.getUuid()));
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else if (aVar instanceof k) {
            a((k) aVar);
        } else if (aVar instanceof com.netease.nimlib.biz.e.k.i) {
            a((com.netease.nimlib.biz.e.k.i) aVar);
        }
    }

    private void a(k kVar) {
        j jVar = (j) b(kVar);
        boolean zM = jVar.m();
        boolean zD = jVar.d();
        com.netease.nimlib.push.packet.b.c cVarA = kVar.a();
        IMMessageImpl iMMessageImplA = g.a(cVarA, false, false, a());
        if (iMMessageImplA == null) {
            com.netease.nimlib.log.c.b.a.d("ThreadTalkResponseHandler", "failed to convert from Property to , uuid is " + cVarA.c(11));
        }
        List<com.netease.nimlib.push.packet.b.c> listD = kVar.d();
        ArrayList arrayList = new ArrayList(listD.size());
        for (com.netease.nimlib.push.packet.b.c cVar : listD) {
            IMMessageImpl iMMessageImplA2 = g.a(cVar, false, false, a());
            if (iMMessageImplA2 == null) {
                com.netease.nimlib.log.c.b.a.d("ThreadTalkResponseHandler", "failed to convert from Property to IMMessage, uuid is " + cVar.c(11));
            } else {
                arrayList.add(iMMessageImplA2);
            }
        }
        if (zD) {
            List listD2 = f.d(arrayList, new f.b() { // from class: d35
                @Override // com.netease.nimlib.o.f.b
                public final Object transform(Object obj) {
                    return e.b((IMMessageImpl) obj);
                }
            });
            if (iMMessageImplA != null && g.a(iMMessageImplA.getUuid())) {
                listD2.add(iMMessageImplA);
            }
            MsgDBHelper.saveMessages(listD2);
        }
        if (zM) {
            com.netease.nimlib.v2.i.b.d dVarA = com.netease.nimlib.v2.i.a.b.a(iMMessageImplA);
            ArrayList arrayList2 = new ArrayList(listD.size());
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(com.netease.nimlib.v2.i.a.b.a((IMMessageImpl) it.next()));
            }
            a(kVar, new com.netease.nimlib.v2.i.b.b.c(dVarA, kVar.c(), kVar.b(), arrayList2));
            return;
        }
        a(kVar, new ab(iMMessageImplA, kVar.c(), kVar.b(), arrayList));
    }

    private void a(com.netease.nimlib.biz.e.k.i iVar) {
        h hVar = (h) b(iVar);
        boolean zD = hVar.d();
        List<com.netease.nimlib.push.packet.b.c> listA = iVar.a();
        ArrayList arrayList = new ArrayList(listA.size());
        for (com.netease.nimlib.push.packet.b.c cVar : listA) {
            if (cVar == null) {
                com.netease.nimlib.log.c.b.a.d("ThreadTalkResponseHandler", "with null in the received property list");
            } else {
                IMMessageImpl iMMessageImplA = g.a(cVar, false, false, a());
                if (iMMessageImplA == null) {
                    com.netease.nimlib.log.c.b.a.d("ThreadTalkResponseHandler", "failed to convert from Property to IMMessage, uuid is " + cVar.c(11));
                } else {
                    if (zD && g.a(iMMessageImplA.getUuid())) {
                        MsgDBHelper.saveMessage(iMMessageImplA);
                    }
                    arrayList.add(iMMessageImplA);
                }
            }
        }
        com.netease.nimlib.log.c.b.a.d("ThreadTalkResponseHandler", "onQueryHistoryByIdsResponse, " + f.a(arrayList, ", ", new f.b() { // from class: j35
            @Override // com.netease.nimlib.o.f.b
            public final Object transform(Object obj) {
                return e.a((IMMessageImpl) obj);
            }
        }));
        if (hVar.m()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(com.netease.nimlib.v2.i.a.b.a((IMMessageImpl) it.next()));
            }
            if (hVar.e() != null) {
                arrayList2.addAll(hVar.e());
            }
            a(iVar, arrayList2);
            return;
        }
        a(iVar, new ArrayList(arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String a(IMMessageImpl iMMessageImpl) {
        return iMMessageImpl == null ? "" : iMMessageImpl.getUuid();
    }
}
