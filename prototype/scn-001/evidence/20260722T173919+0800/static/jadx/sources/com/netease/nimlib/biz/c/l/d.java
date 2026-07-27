package com.netease.nimlib.biz.c.l;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.d.m.f;
import com.netease.nimlib.biz.d.m.g;
import com.netease.nimlib.biz.d.m.h;
import com.netease.nimlib.biz.e;
import com.netease.nimlib.biz.e.m.j;
import com.netease.nimlib.biz.e.m.k;
import com.netease.nimlib.biz.e.m.l;
import com.netease.nimlib.o.f;
import com.netease.nimlib.sdk.v2.user.V2NIMUser;
import com.netease.nimlib.session.t;
import com.netease.nimlib.user.UserInfoDBHelper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class d extends i {
    private void b(l lVar) {
        if (lVar.r() == 200) {
            com.netease.nimlib.biz.d.m.d dVar = (com.netease.nimlib.biz.d.m.d) b((com.netease.nimlib.biz.e.a) lVar);
            com.netease.nimlib.user.c.b(dVar.e(), dVar.d());
        }
        a(lVar, null);
    }

    private void c(l lVar) {
        if (lVar.r() == 200) {
            e eVarD = ((f) b((com.netease.nimlib.biz.e.a) lVar)).d();
            eVarD.a(true);
            com.netease.nimlib.biz.l.a(eVarD);
        }
        a(lVar, null);
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        byte bQ = aVar.q();
        if (bQ == 3) {
            a((l) aVar);
            return;
        }
        if (bQ == 5) {
            b((l) aVar);
            return;
        }
        if (bQ == 7) {
            a((com.netease.nimlib.biz.e.m.b) aVar);
            return;
        }
        if (bQ == 10) {
            a((k) aVar);
        } else if (bQ == 13) {
            c((l) aVar);
        } else {
            if (bQ != 15) {
                return;
            }
            a((j) aVar);
        }
    }

    private void a(l lVar) {
        if (lVar.r() == 200) {
            com.netease.nimlib.biz.d.m.c cVar = (com.netease.nimlib.biz.d.m.c) b((com.netease.nimlib.biz.e.a) lVar);
            com.netease.nimlib.user.c.a(cVar.e(), cVar.d());
        }
        a(lVar, null);
    }

    private void a(com.netease.nimlib.biz.e.m.b bVar) {
        com.netease.nimlib.biz.d.a aVarB = b(bVar);
        boolean z = aVarB != null && aVarB.m();
        ArrayList arrayList = new ArrayList();
        if (bVar.r() == 200) {
            Iterator<com.netease.nimlib.push.packet.b.c> it = bVar.a().iterator();
            while (it.hasNext()) {
                arrayList.add(com.netease.nimlib.user.b.a(it.next()));
            }
        }
        if (arrayList.size() > 0) {
            com.netease.nimlib.user.c.a((List<com.netease.nimlib.user.b>) arrayList, true);
        }
        if ((aVarB instanceof com.netease.nimlib.biz.d.m.b) && (aVarB.j() instanceof com.netease.nimlib.i.l)) {
            com.netease.nimlib.i.l lVar = (com.netease.nimlib.i.l) aVarB.j();
            if (z) {
                if (bVar.n()) {
                    ArrayList<V2NIMUser> arrayList2 = new ArrayList(com.netease.nimlib.o.f.c(arrayList, new f.b<com.netease.nimlib.user.b, V2NIMUser>() { // from class: com.netease.nimlib.biz.c.l.d.1
                        @Override // com.netease.nimlib.o.f.b
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public V2NIMUser transform(com.netease.nimlib.user.b bVar2) {
                            return bVar2.d();
                        }
                    }));
                    com.netease.nimlib.biz.d.m.b bVar2 = (com.netease.nimlib.biz.d.m.b) aVarB;
                    if (!com.netease.nimlib.o.f.c((Collection) bVar2.d())) {
                        Iterator<com.netease.nimlib.user.b> it2 = bVar2.d().iterator();
                        while (it2.hasNext()) {
                            arrayList2.add(it2.next().d());
                        }
                    }
                    if (!com.netease.nimlib.o.f.c((Collection) bVar2.e())) {
                        ArrayList arrayList3 = new ArrayList();
                        HashMap map = new HashMap();
                        for (V2NIMUser v2NIMUser : arrayList2) {
                            map.put(v2NIMUser.getAccountId(), v2NIMUser);
                        }
                        for (String str : bVar2.e()) {
                            if (map.containsKey(str)) {
                                arrayList3.add(map.get(str));
                            }
                        }
                        lVar.b(arrayList3).o();
                        return;
                    }
                    lVar.b(arrayList2).o();
                    return;
                }
                lVar.a(bVar.r()).o();
                return;
            }
            lVar.a(bVar.r()).a(arrayList).o();
        }
    }

    private void a(k kVar) {
        h hVar;
        if (kVar.n() && (hVar = (h) b(kVar)) != null) {
            com.netease.nimlib.user.c.a(hVar.d());
            if (kVar.a() > 0) {
                t.c().a(kVar.a());
                UserInfoDBHelper.updateTimeTag(a(), kVar.a());
            }
        }
        a(kVar, null);
    }

    private void a(j jVar) {
        g gVar;
        if (jVar.n() && (gVar = (g) b(jVar)) != null) {
            com.netease.nimlib.biz.l.j(jVar.a());
            com.netease.nimlib.user.c.b(gVar.d());
        }
        a(jVar, null);
    }
}
