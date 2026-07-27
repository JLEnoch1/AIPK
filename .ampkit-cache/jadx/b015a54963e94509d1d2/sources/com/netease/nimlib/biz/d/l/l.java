package com.netease.nimlib.biz.d.l;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f14562c;
    private String d;
    private String e;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14561b);
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14562c);
        bVar.a(this.d);
        bVar.a(this.e);
        com.netease.nimlib.log.b.J("************InviteMemberRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14561b);
        com.netease.nimlib.log.b.a(b(), c(), "accounts = " + this.f14562c);
        com.netease.nimlib.log.b.a(b(), c(), "postscript = " + this.d);
        com.netease.nimlib.log.b.a(b(), c(), "customInfo = " + this.e);
        com.netease.nimlib.log.b.J("************ InviteMemberRequest end ******************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.b(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 5;
    }

    public void c(String str) {
        this.e = str;
    }

    public String d() {
        return this.f14561b;
    }

    public void b(String str) {
        this.d = str;
    }

    public void a(String str) {
        this.f14561b = str;
    }

    public void a(List<String> list) {
        this.f14562c = list;
    }
}
