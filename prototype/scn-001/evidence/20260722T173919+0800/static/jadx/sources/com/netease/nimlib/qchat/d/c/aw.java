package com.netease.nimlib.qchat.d.c;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {24}, b = {"124"})
public class aw extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<com.netease.nimlib.push.packet.b.c> f16400c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        int iG = fVar.g();
        this.f16400c = new ArrayList<>(iG);
        for (int i = 0; i < iG; i++) {
            this.f16400c.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ QChatGetInviteApplyHistoryByServerResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
        com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "properties", this.f16400c);
        com.netease.nimlib.log.b.J("************ QChatGetInviteApplyHistoryByServerResponse end ****************");
        return null;
    }

    public ArrayList<com.netease.nimlib.push.packet.b.c> a() {
        return this.f16400c;
    }
}
