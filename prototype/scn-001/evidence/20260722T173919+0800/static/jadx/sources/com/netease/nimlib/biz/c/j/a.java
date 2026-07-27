package com.netease.nimlib.biz.c.j;

import android.util.Pair;
import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.d.k.g;
import com.netease.nimlib.biz.e.k.h;
import com.netease.nimlib.biz.e.k.l;
import com.netease.nimlib.biz.e.k.s;
import com.netease.nimlib.session.MsgDBHelper;
import com.netease.nimlib.v2.g.k;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
            return;
        }
        if (aVar instanceof com.netease.nimlib.biz.e.k.a) {
            a((com.netease.nimlib.biz.e.k.a) aVar);
            return;
        }
        if (aVar instanceof l) {
            a((l) aVar);
        } else if (aVar instanceof s) {
            a((s) aVar);
        } else if (aVar instanceof h) {
            a((h) aVar);
        }
    }

    private void a(com.netease.nimlib.biz.e.k.a aVar) {
        com.netease.nimlib.session.a aVarA = aVar.a();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(aVarA);
        MsgDBHelper.saveCollectInfo(arrayList);
        com.netease.nimlib.biz.d.a aVarB = b(aVar);
        if (aVarB == null || !(aVarB.j() instanceof com.netease.nimlib.i.l)) {
            return;
        }
        com.netease.nimlib.i.l lVar = (com.netease.nimlib.i.l) aVarB.j();
        if (aVarB.j() instanceof k) {
            lVar.a(aVar.r()).a(com.netease.nimlib.v2.i.b.b.a(aVarA)).o();
        } else {
            lVar.a(aVar.r()).a(aVarA).o();
        }
    }

    private void a(l lVar) {
        com.netease.nimlib.biz.d.k.k kVar = (com.netease.nimlib.biz.d.k.k) b(lVar);
        List<Pair<Long, Long>> listD = kVar.d();
        if (listD != null && !listD.isEmpty()) {
            ArrayList arrayList = new ArrayList(listD.size());
            Iterator<Pair<Long, Long>> it = listD.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().first);
            }
            MsgDBHelper.deleteCollectInfo(arrayList);
        }
        if (kVar.j() instanceof com.netease.nimlib.i.l) {
            com.netease.nimlib.i.l lVar2 = (com.netease.nimlib.i.l) kVar.j();
            if (kVar.j() instanceof k) {
                lVar2.a(lVar.r()).o();
            } else {
                lVar2.a(lVar.r()).a(Integer.valueOf(lVar.a())).o();
            }
        }
    }

    private void a(s sVar) {
        MsgDBHelper.updateCollectInfo(sVar.a());
        com.netease.nimlib.biz.d.a aVarB = b(sVar);
        if (aVarB == null || !(aVarB.j() instanceof com.netease.nimlib.i.l)) {
            return;
        }
        com.netease.nimlib.i.l lVar = (com.netease.nimlib.i.l) aVarB.j();
        if (aVarB.j() instanceof k) {
            lVar.a(sVar.r()).a(com.netease.nimlib.v2.i.b.b.a(sVar.a())).o();
        } else {
            lVar.a(sVar.r()).a(sVar.a()).o();
        }
    }

    private void a(h hVar) {
        ArrayList<com.netease.nimlib.session.a> arrayListB = hVar.b();
        g gVar = (g) b(hVar);
        if (gVar.d()) {
            MsgDBHelper.saveCollectInfo(arrayListB);
        }
        if (gVar.j() instanceof com.netease.nimlib.i.l) {
            com.netease.nimlib.i.l lVar = (com.netease.nimlib.i.l) gVar.j();
            if (gVar.j() instanceof k) {
                ArrayList arrayList = new ArrayList();
                if (arrayListB != null) {
                    Iterator<com.netease.nimlib.session.a> it = arrayListB.iterator();
                    while (it.hasNext()) {
                        arrayList.add(com.netease.nimlib.v2.i.b.b.a(it.next()));
                    }
                }
                lVar.a(hVar.r()).a(arrayList).o();
                return;
            }
            lVar.a(hVar.r()).a(new com.netease.nimlib.session.b(hVar.a(), arrayListB)).o();
        }
    }
}
