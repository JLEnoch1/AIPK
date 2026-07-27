package com.netease.nimlib.biz.e.k;

import com.facebook.stetho.dumpapp.Framer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@com.netease.nimlib.biz.e.b(a = {23, Framer.ENTER_FRAME_PREFIX}, b = {"1"})
public class k extends com.netease.nimlib.biz.e.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.netease.nimlib.push.packet.b.c f14683c;
    private int d;
    private long e;
    private List<com.netease.nimlib.push.packet.b.c> f;

    @Override // com.netease.nimlib.biz.e.a
    public com.netease.nimlib.push.packet.c.f a(com.netease.nimlib.push.packet.c.f fVar) throws Exception {
        this.f14683c = com.netease.nimlib.push.packet.c.d.a(fVar);
        com.netease.nimlib.push.packet.b.c cVarA = com.netease.nimlib.push.packet.c.d.a(fVar);
        this.d = cVarA.d(1);
        this.e = cVarA.e(2);
        int iG = fVar.g();
        this.f = new ArrayList(iG);
        for (int i = 0; i < iG; i++) {
            this.f.add(com.netease.nimlib.push.packet.c.d.a(fVar));
        }
        return null;
    }

    public int b() {
        return this.d;
    }

    public long c() {
        return this.e;
    }

    public List<com.netease.nimlib.push.packet.b.c> d() {
        return this.f;
    }

    public com.netease.nimlib.push.packet.b.c a() {
        return this.f14683c;
    }
}
