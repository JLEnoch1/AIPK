package com.netease.nimlib.biz.d.h;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f14477c;
    private String d;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14476b);
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14477c);
        bVar.a(this.d);
        com.netease.nimlib.log.b.J("************ SuperInviteMemberRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "tid = " + this.f14476b);
        com.netease.nimlib.log.b.a(b(), c(), "accounts = " + this.f14477c);
        com.netease.nimlib.log.b.a(b(), c(), "postscript = " + this.d);
        com.netease.nimlib.log.b.J("************ SuperInviteMemberRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.c(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 5;
    }

    public String d() {
        return this.f14476b;
    }

    public void b(String str) {
        this.d = str;
    }

    public void a(String str) {
        this.f14476b = str;
    }

    public void a(List<String> list) {
        this.f14477c = list;
    }
}
