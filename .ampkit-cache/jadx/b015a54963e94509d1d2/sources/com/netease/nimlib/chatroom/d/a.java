package com.netease.nimlib.chatroom.d;

import com.umeng.analytics.pro.ei;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {36, ei.k}, b = {"26"})
public class a extends g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f14959c;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14959c = com.netease.nimlib.push.packet.c.d.b(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ == null) {
            return null;
        }
        com.netease.nimlib.log.b.J("************ BatchUpdateQueueResponse begin ****************");
        com.netease.nimlib.log.b.a(aVarJ.p(), aVarJ.j(), aVarJ.k(), "notExistList", this.f14959c);
        com.netease.nimlib.log.b.J("************ BatchUpdateQueueResponse end ****************");
        return null;
    }

    public List<String> a() {
        return this.f14959c;
    }
}
