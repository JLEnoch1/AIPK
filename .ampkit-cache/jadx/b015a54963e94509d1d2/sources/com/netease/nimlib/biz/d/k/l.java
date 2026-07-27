package com.netease.nimlib.biz.d.k;

import androidx.annotation.NonNull;
import com.netease.nimlib.sdk.msg.constant.SessionTypeEnum;
import com.netease.nimlib.sdk.msg.model.MessageKey;

/* JADX INFO: loaded from: classes4.dex */
public class l extends com.netease.nimlib.biz.d.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SessionTypeEnum f14537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f14538c;
    private final String d;
    private final long e;
    private final long f;
    private final String g;
    private final String h;

    public l(SessionTypeEnum sessionTypeEnum, String str, String str2, long j, long j2, String str3, String str4) {
        this.f14537b = sessionTypeEnum;
        this.f14538c = str;
        this.d = str2;
        this.e = j;
        this.f = j2;
        this.g = str3;
        this.h = str4;
    }

    @Override // com.netease.nimlib.biz.d.a
    public com.netease.nimlib.push.packet.c.b a() {
        com.netease.nimlib.push.packet.c.b bVar = new com.netease.nimlib.push.packet.c.b();
        com.netease.nimlib.push.packet.b.c cVar = new com.netease.nimlib.push.packet.b.c();
        cVar.a(0, this.f14537b.getValue());
        cVar.a(2, this.f14538c);
        cVar.a(1, this.d);
        cVar.a(7, this.e);
        cVar.a(12, this.f);
        cVar.a(11, this.g);
        bVar.a(cVar);
        com.netease.nimlib.push.packet.b.c cVar2 = new com.netease.nimlib.push.packet.b.c();
        cVar2.a(2, this.h);
        bVar.a(cVar2);
        return bVar;
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte b() {
        return com.netease.nimlib.v2.l.a.d(m());
    }

    @Override // com.netease.nimlib.biz.d.a
    public byte c() {
        return (byte) 17;
    }

    @NonNull
    public MessageKey d() {
        return new MessageKey(this.f14537b, this.f14538c, this.d, this.e, this.f, this.g);
    }

    public long e() {
        return this.e;
    }

    public String f() {
        return this.h;
    }
}
