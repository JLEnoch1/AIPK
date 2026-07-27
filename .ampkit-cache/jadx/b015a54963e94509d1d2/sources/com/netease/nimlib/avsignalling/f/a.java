package com.netease.nimlib.avsignalling.f;

import com.netease.nimlib.sdk.avsignalling.model.MemberInfo;
import com.umeng.analytics.pro.ei;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {ei.m}, b = {"1#2", "2#2", "4#2", "15#2", "16#2", "17#2"})
public class a extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.avsignalling.d.a f14290c;
    private ArrayList<MemberInfo> d;
    private int e = -1;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        if (!n()) {
            return null;
        }
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.a aVarJ = j();
        if (aVarJ != null) {
            com.netease.nimlib.log.b.J("************ CreateChannelResponse begin ****************");
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "code = " + r());
            com.netease.nimlib.log.b.a(aVarJ.j(), aVarJ.k(), "property", cVarA);
            com.netease.nimlib.log.b.J("************ CreateChannelResponse end ****************");
        }
        this.f14290c = com.netease.nimlib.avsignalling.b.a.a(cVarA);
        if (q() == 2 || q() == 4 || q() == 15 || q() == 16 || q() == 17) {
            this.d = com.netease.nimlib.avsignalling.b.a.b(cVarA);
        }
        if ((q() != 16 && q() != 17) || !cVarA.g(30)) {
            return null;
        }
        this.e = cVarA.d(30);
        return null;
    }

    public ArrayList<MemberInfo> b() {
        return this.d;
    }

    public int c() {
        return this.e;
    }

    public com.netease.nimlib.avsignalling.d.a a() {
        return this.f14290c;
    }
}
