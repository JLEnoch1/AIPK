package com.netease.nimlib.qchat.d.c;

import com.netease.nimlib.sdk.qchat.model.QChatServerRole;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"64"})
public class bn extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<QChatServerRole> f16415c;
    private Set<Long> d;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f16415c = new ArrayList(iG);
        this.d = new HashSet();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < iG; i++) {
            com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
            arrayList.add(cVarA);
            com.netease.nimlib.qchat.model.z zVarA = com.netease.nimlib.qchat.model.z.a(cVarA);
            this.f16415c.add(zVarA);
            if (cVarA.d(12) != 0) {
                this.d.add(Long.valueOf(zVarA.getRoleId()));
            }
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetServerRolesResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "roleList", arrayList);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "isMemberSet", this.d);
        com.netease.nimlib.log.b.J("************ QChatGetServerRolesResponse end ****************");
        return null;
    }

    public Set<Long> b() {
        return this.d;
    }

    public List<QChatServerRole> a() {
        return this.f16415c;
    }
}
