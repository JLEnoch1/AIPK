package com.netease.nimlib.biz.d.l;

import com.umeng.analytics.pro.ei;

/* JADX INFO: loaded from: classes4.dex */
public class m extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14563b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14564c;

    public m(String str, String str2) {
        this.f14563b = str;
        this.f14564c = str2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14563b);
        bVar.a(this.f14564c);
        com.netease.nimlib.log.b.J("************JoinApplyRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14563b);
        com.netease.nimlib.log.b.a(b(), c(), "postscript = " + this.f14564c);
        com.netease.nimlib.log.b.J("************ JoinApplyRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return ei.k;
    }
}
