package com.netease.nimlib.superteam.b;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {21, 32}, b = {"109"})
public class af extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f16762c;
    private boolean d;
    private long e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f16762c = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f16762c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        this.d = fVar.k();
        this.e = fVar.h();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************SyncSuperTInfoResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "tinfos", this.f16762c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "full = " + this.d);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "timetag = " + this.e);
        com.netease.nimlib.log.b.J("************ SyncSuperTInfoResponse end ****************");
        return null;
    }

    public long b() {
        return this.e;
    }

    public boolean c() {
        return this.d;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f16762c;
    }
}
