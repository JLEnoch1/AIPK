package com.netease.nimlib.biz.d.b;

import com.netease.nimlib.biz.i;
import com.netease.nimlib.o.y;

/* JADX INFO: loaded from: classes4.dex */
public class a extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f14439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte f14440c;
    private String d;
    private final long e;

    public a(String str, byte b2, String str2) {
        this.f14439b = str;
        this.f14440c = b2;
        this.d = str2;
        if (i.a().b().a()) {
            this.e = i.a().b().c();
        } else {
            this.e = y.a();
        }
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        bVar.a(this.f14439b);
        bVar.a(this.f14440c);
        bVar.a(this.d);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.g(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 1;
    }

    public String d() {
        return this.f14439b;
    }

    public byte e() {
        return this.f14440c;
    }

    public String f() {
        return this.d;
    }
}
