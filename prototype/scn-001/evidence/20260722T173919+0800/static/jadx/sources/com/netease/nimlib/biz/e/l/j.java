package com.netease.nimlib.biz.e.l;

import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {"9"})
public class j extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14704c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14704c = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ GetTeamInfoResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), UpdateTeamAttachment.TAG_TINFO, this.f14704c);
        com.netease.nimlib.log.b.J("************ GetTeamInfoResponse end ****************");
        return null;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f14704c;
    }
}
