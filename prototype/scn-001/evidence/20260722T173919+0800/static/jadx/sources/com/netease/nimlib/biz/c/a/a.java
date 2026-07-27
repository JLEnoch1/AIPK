package com.netease.nimlib.biz.c.a;

import com.netease.nimlib.biz.c.i;
import com.netease.nimlib.biz.e.a.b;
import com.netease.nimlib.biz.e.a.c;
import com.netease.nimlib.biz.e.a.d;
import com.netease.nimlib.biz.e.a.e;
import com.netease.nimlib.biz.e.a.f;
import com.netease.nimlib.sdk.event.model.Event;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class a extends i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        switch (aVar.q()) {
            case 1:
                a((c) aVar);
                break;
            case 2:
                a((d) aVar);
                break;
            case 3:
            case 4:
                a((f) aVar);
                break;
            case 5:
                a((b) aVar);
                break;
            case 6:
            case 7:
                a((e) aVar);
                break;
            case 9:
                a((com.netease.nimlib.biz.e.a.a) aVar);
                break;
        }
    }

    private void a(c cVar) {
        if (cVar.n()) {
            com.netease.nimlib.f.a aVarD = ((com.netease.nimlib.biz.d.a.b) b(cVar)).d();
            aVarD.a(cVar.a());
            a(cVar, aVarD);
            return;
        }
        a(cVar, null);
    }

    private void a(d dVar) {
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(new com.netease.nimlib.f.a(dVar.a()));
        com.netease.nimlib.i.c.a((ArrayList<Event>) arrayList);
    }

    private void a(com.netease.nimlib.biz.e.a.a aVar) {
        com.netease.nimlib.i.c.a(aVar.a());
    }

    private void a(f fVar) {
        a(fVar, fVar.a());
    }

    private void a(b bVar) {
        a(bVar, null);
    }

    private void a(e eVar) {
        a(eVar, eVar.a());
    }
}
