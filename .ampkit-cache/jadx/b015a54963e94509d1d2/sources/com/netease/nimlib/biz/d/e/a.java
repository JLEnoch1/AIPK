package com.netease.nimlib.biz.d.e;

import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte f14468b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f14469c;
    private List<Long> d;

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14468b);
        bVar.a(this.f14469c);
        bVar.b(this.d.size());
        Iterator<Long> it = this.d.iterator();
        while (it.hasNext()) {
            bVar.a(it.next().longValue());
        }
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return (byte) 4;
    }

    public void b(byte b2) {
        this.f14469c = b2;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 5;
    }

    public void a(byte b2) {
        this.f14468b = b2;
    }

    public void a(List<Long> list) {
        this.d = list;
    }
}
