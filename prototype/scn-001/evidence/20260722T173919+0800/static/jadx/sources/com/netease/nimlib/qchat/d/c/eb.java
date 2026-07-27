package com.netease.nimlib.qchat.d.c;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"80"})
public class eb extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Map<Long, Long> f16459c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f16459c = new HashMap();
        int iG = fVar.g();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.qchat.model.z zVarA = com.netease.nimlib.qchat.model.z.a(com.netease.nimlib.push.packet.c.d.a(fVar));
            this.f16459c.put(Long.valueOf(zVarA.getRoleId()), Long.valueOf(zVarA.getPriority()));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatUpdateServerRolePrioritiesResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), this.f16459c.toString());
        com.netease.nimlib.log.b.J("************ QChatUpdateServerRolePrioritiesResponse end ****************");
        return null;
    }

    public Map<Long, Long> a() {
        return this.f16459c;
    }
}
