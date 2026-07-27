package com.netease.nimlib.chatroom.d;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {6}, b = {"1"})
public class e extends g implements com.netease.nimlib.biz.e.d.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<com.netease.nimlib.push.packet.b.c> f14963c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14963c = new ArrayList();
        int iG = fVar.g();
        for (int i = 0; i < iG; i++) {
            this.f14963c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ ChatroomGetNosTokenResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ);
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "tokens", this.f14963c);
        com.netease.nimlib.log.b.J("************ ChatroomGetNosTokenResponse end ****************");
        return null;
    }

    @Override // com.netease.nimlib.biz.e.d.k
    public List<com.netease.nimlib.push.packet.b.c> a() {
        return this.f14963c;
    }
}
