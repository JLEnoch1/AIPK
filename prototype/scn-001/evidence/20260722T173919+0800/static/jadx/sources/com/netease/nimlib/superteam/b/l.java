package com.netease.nimlib.superteam.b;

import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {21, 32}, b = {AgooConstants.ACK_FLAG_NULL})
public class l extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private long f16766c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) {
        this.f16766c = fVar.h();
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ GetSuperTeamMemberListResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "timeTag = " + this.f16766c);
        com.netease.nimlib.log.b.J("************ GetSuperTeamMemberListResponse end ****************");
        return null;
    }

    public long a() {
        return this.f16766c;
    }
}
