package com.netease.nimlib.mixpush.f;

import com.netease.nimlib.push.packet.b.c;
import com.netease.nimlib.push.packet.c.b;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.mixpush.d.a {
    public a(com.netease.nimlib.mixpush.b.a aVar) {
        super(aVar);
    }

    @Override // com.netease.nimlib.mixpush.d.a, com.netease.nimlib.biz.d.a
    public b a() {
        c cVar = new c();
        cVar.a(1, d().getTokenName());
        cVar.a(2, d().getToken());
        cVar.a(5, d().e());
        b bVar = new b();
        bVar.a(cVar);
        return bVar;
    }

    @Override // com.netease.nimlib.mixpush.d.a, com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 26;
    }

    @Override // com.netease.nimlib.mixpush.d.a, com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 6;
    }
}
