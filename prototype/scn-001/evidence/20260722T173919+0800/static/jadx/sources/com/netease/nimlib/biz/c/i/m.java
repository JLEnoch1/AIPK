package com.netease.nimlib.biz.c.i;

import com.netease.nimlib.biz.e.j.aa;

/* JADX INFO: loaded from: classes4.dex */
public class m extends com.netease.nimlib.biz.c.i {
    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (!aVar.n()) {
            a(aVar, null);
        } else if (aVar instanceof aa) {
            a((aa) aVar);
        }
    }

    private void a(aa aaVar) {
        com.netease.nimlib.session.a.d.a().a(com.netease.nimlib.session.a.f.a(aaVar.a(), aaVar.b()));
    }
}
