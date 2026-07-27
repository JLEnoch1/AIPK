package com.netease.nimlib.biz.e.f;

import com.qq.e.comm.managers.setting.GlobalSetting;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {4}, b = {GlobalSetting.UNIFIED_BANNER_AD})
public class c extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.biz.e f14635c;
    private long d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14635c = new com.netease.nimlib.biz.e();
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.f14635c.b(cVarA.d(1) == 2);
        this.f14635c.setOpen(cVarA.d(2) == 1);
        this.f14635c.a(cVarA.d(3));
        this.f14635c.b(cVarA.d(4));
        this.f14635c.c(cVarA.d(5));
        this.f14635c.d(cVarA.d(6));
        this.d = fVar.h();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ SyncDndConfigResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
        com.netease.nimlib.log.b.J("************ SyncDndConfigResponse end ****************");
        return null;
    }

    public long b() {
        return this.d;
    }

    public com.netease.nimlib.biz.e a() {
        return this.f14635c;
    }
}
