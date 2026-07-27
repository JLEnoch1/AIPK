package com.netease.nimlib.biz.d.m;

import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class b extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f14585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<com.netease.nimlib.user.b> f14586c;
    private final List<String> d;

    public b(List<String> list) {
        this(list, null, null);
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.c.d.a(bVar, (Collection<?>) this.f14585b);
        com.netease.nimlib.log.b.J("************ GetUserInfoRequest begin ****************");
        com.netease.nimlib.log.b.a(b(), c(), "accounts", this.f14585b);
        com.netease.nimlib.log.b.J("************ GetUserInfoRequest end ****************");
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.f(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 7;
    }

    public List<com.netease.nimlib.user.b> d() {
        return this.f14586c;
    }

    public List<String> e() {
        return this.d;
    }

    public b(List<String> list, List<com.netease.nimlib.user.b> list2, List<String> list3) {
        this.f14585b = list;
        this.f14586c = list2;
        this.d = list3;
    }
}
