package com.netease.nimlib.qchat.d.c;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"36"})
public class bt extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f16420c;
    private List<String> d;
    private com.netease.nimlib.qchat.model.m e;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        com.netease.nimlib.push.packet.b.c cVarA;
        this.f16420c = new ArrayList(com.netease.nimlib.push.packet.c.d.b(fVar));
        this.d = new ArrayList(com.netease.nimlib.push.packet.c.d.b(fVar));
        if (fVar.a() > 0) {
            cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            this.e = com.netease.nimlib.qchat.model.m.a(cVarA);
        } else {
            cVarA = null;
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ QChatInviteServerMembersResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "failedAccids", this.f16420c);
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "bannedAccids", this.d);
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "inviteServerMemberInfo", cVarA);
            com.netease.nimlib.log.b.J("************ QChatInviteServerMembersResponse end ****************");
        }
        return null;
    }

    public List<String> b() {
        return this.d;
    }

    public com.netease.nimlib.qchat.model.m c() {
        return this.e;
    }

    public List<String> a() {
        return this.f16420c;
    }
}
