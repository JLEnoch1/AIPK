package com.netease.nimlib.push.a.a;

import com.netease.nimlib.biz.i;
import com.netease.nimlib.push.h;

/* JADX INFO: loaded from: classes4.dex */
public class d extends com.netease.nimlib.biz.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f15905a;

    public d(boolean z) {
        this.f15905a = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        com.netease.nimlib.push.a.c.c cVar = (com.netease.nimlib.push.a.c.c) aVar;
        com.netease.nimlib.push.packet.a aVarB = cVar.b();
        if (cVar.a() != 0 && com.netease.nimlib.biz.c.e.a(this.f15905a).a(aVarB) && a(aVarB, cVar.a())) {
            com.netease.nimlib.biz.d.e.b bVar = new com.netease.nimlib.biz.d.e.b();
            bVar.a(cVar.a());
            bVar.a(cVar.b());
            if (this.f15905a) {
                h.k().a(bVar);
                return;
            }
            if (aVar.l() > 0) {
                bVar.a(aVar.l());
            }
            i.a().a(bVar, com.netease.nimlib.biz.g.a.d);
        }
    }

    private boolean a(com.netease.nimlib.push.packet.a aVar, long j) {
        if (j <= 0) {
            return false;
        }
        return (aVar.j() == 7 && aVar.k() == 101) ? false : true;
    }
}
