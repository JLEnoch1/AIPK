package com.netease.nimlib.biz.d.h;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes4.dex */
public class o extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14478b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ArrayList<String> f14479c;
    private boolean d;

    public o(String str, ArrayList<String> arrayList, boolean z) {
        this.f14478b = str;
        this.f14479c = arrayList == null ? new ArrayList<>(0) : arrayList;
        this.d = z;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.b(this.f14478b);
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14479c);
        bVar.a(this.d ? 1 : 0);
        com.netease.nimlib.log.b.J("************ SuperMuteMemberRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "teamId = " + this.f14478b);
        com.netease.nimlib.log.b.a(b(), c(), "accountList = " + this.f14479c);
        com.netease.nimlib.log.b.a(b(), c(), "mute = " + this.d);
        com.netease.nimlib.log.b.J("************ SuperMuteMemberRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.c(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 29;
    }

    public String d() {
        return this.f14478b;
    }

    public ArrayList<String> e() {
        return this.f14479c;
    }

    public boolean f() {
        return this.d;
    }
}
