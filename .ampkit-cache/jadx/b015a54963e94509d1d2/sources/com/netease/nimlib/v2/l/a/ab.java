package com.netease.nimlib.v2.l.a;

/* JADX INFO: loaded from: classes4.dex */
public class ab extends com.netease.nimlib.biz.c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f17375a;

    public ab(boolean z) {
        this.f17375a = z;
    }

    @Override // com.netease.nimlib.biz.c.a
    public void a(com.netease.nimlib.biz.e.a aVar) {
        if (this.f17375a) {
            com.netease.nimlib.push.h.k().h();
            if (aVar.n()) {
                com.netease.nimlib.log.c.b.a.O("SDK login sync data succeed");
                return;
            }
            com.netease.nimlib.log.c.b.a.O("SDK login sync data failed, disconnect link! code=" + aVar.r());
            com.netease.nimlib.push.h.k().g();
        }
    }
}
