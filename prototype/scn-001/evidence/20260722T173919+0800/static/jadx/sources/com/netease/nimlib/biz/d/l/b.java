package com.netease.nimlib.biz.d.l;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected boolean f14546b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14547c;
    private List<String> d;

    public b(String str, List<String> list, boolean z) {
        this.f14547c = str;
        this.d = list;
        this.f14546b = z;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14547c);
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.d);
        com.netease.nimlib.log.b.J("************ChangeManagerRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14547c);
        com.netease.nimlib.log.b.a(b(), c(), "accounts = " + this.d);
        com.netease.nimlib.log.b.J("************ ChangeManagerRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return this.f14546b ? (byte) 16 : (byte) 17;
    }
}
