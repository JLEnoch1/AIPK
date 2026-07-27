package com.netease.nimlib.biz.d.l;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class n extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14565b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f14566c;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14565b);
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14566c);
        com.netease.nimlib.log.b.J("************KickMemberRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14565b);
        com.netease.nimlib.log.b.a(b(), c(), "accounts = " + this.f14566c);
        com.netease.nimlib.log.b.J("************ KickMemberRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 6;
    }

    public String d() {
        return this.f14565b;
    }

    public void a(String str) {
        this.f14565b = str;
    }

    public void a(List<String> list) {
        this.f14566c = list;
    }
}
