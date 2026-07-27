package com.netease.nimlib.mixpush.d;

import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.push.packet.c.b;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.mixpush.b.a f15434b;

    public a(com.netease.nimlib.mixpush.b.a aVar) {
        this.f15434b = aVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public b a() {
        b bVar = new b();
        com.netease.nimlib.mixpush.b.a aVar = this.f15434b;
        if (aVar == null) {
            bVar.a("");
            bVar.a("");
            bVar.a(0);
            bVar.a("");
        } else {
            bVar.a(aVar.getTokenName());
            bVar.a(this.f15434b.getToken());
            bVar.a(0);
            c cVar = new c();
            cVar.a(1, this.f15434b.e());
            bVar.a(cVar);
        }
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.f(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 1;
    }

    public com.netease.nimlib.mixpush.b.a d() {
        return this.f15434b;
    }
}
