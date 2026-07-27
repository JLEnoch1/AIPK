package com.netease.nimlib.biz.e.l;

import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {AgooConstants.ACK_FLAG_NULL})
public class n extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14707c;
    private boolean d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        if (r() == 808 || n()) {
            this.f14707c = com.netease.nimlib.push.packet.c.d.a(fVar);
        }
        if (r() == 808) {
            this.d = false;
        } else if (n()) {
            if (j().c()) {
                this.d = fVar.f() == 1;
            } else {
                this.d = true;
            }
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ JoinApplyResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), UpdateTeamAttachment.TAG_TINFO, this.f14707c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "isTeamMember = " + this.d);
        com.netease.nimlib.log.b.J("************ JoinApplyResponse end ****************");
        return null;
    }

    public boolean b() {
        return this.d;
    }

    @Override // com.netease.nimlib.biz.e.a
    protected boolean m() {
        return true;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f14707c;
    }
}
