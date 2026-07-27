package com.netease.nimlib.biz.e.l;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {"126"})
public class s extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f14710c;
    private List<com.netease.nimlib.push.packet.b.c> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.d = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.d.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        this.f14710c = fVar.h();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ SyncMyTeamMemberResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "members", this.d);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "timetag = " + this.f14710c);
        com.netease.nimlib.log.b.J("************ SyncMyTeamMemberResponse end ****************");
        return null;
    }

    public long b() {
        return this.f14710c;
    }

    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.d;
    }
}
