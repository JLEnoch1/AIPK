package com.netease.nimlib.biz.e.l;

import com.netease.nimlib.sdk.team.model.UpdateTeamAttachment;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {8, 31}, b = {"1", "101"})
public class b extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14697c;
    private List<String> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        if (n() || r() == 810) {
            this.f14697c = com.netease.nimlib.push.packet.c.d.a(fVar);
            if (q() == 1) {
                this.d = com.netease.nimlib.push.packet.c.d.b(fVar);
            }
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ CreateTeamResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), UpdateTeamAttachment.TAG_TINFO, this.f14697c);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failedAccounts", this.d);
        com.netease.nimlib.log.b.J("************ CreateTeamResponse end ****************");
        return null;
    }

    public ArrayList<String> b() {
        if (this.d == null) {
            return null;
        }
        return new ArrayList<>(this.d);
    }

    @Override // com.netease.nimlib.biz.e.a
    protected boolean m() {
        return true;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f14697c;
    }
}
