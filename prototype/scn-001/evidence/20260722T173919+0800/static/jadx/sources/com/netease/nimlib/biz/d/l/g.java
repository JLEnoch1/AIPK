package com.netease.nimlib.biz.d.l;

import com.facebook.stetho.dumpapp.Framer;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class g extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f14554c;

    public g(String str, List<String> list) {
        this.f14553b = str;
        this.f14554c = list;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14553b);
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14554c);
        com.netease.nimlib.log.b.J("************GetMemberInvitorRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14553b);
        com.netease.nimlib.log.b.a(b(), c(), "accounts", this.f14554c);
        com.netease.nimlib.log.b.J("************ GetMemberInvitorRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return Framer.ENTER_FRAME_PREFIX;
    }

    public String d() {
        return this.f14553b;
    }
}
