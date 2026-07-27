package com.netease.nimlib.push.packet.a.a.c;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public class k implements com.netease.nimlib.push.packet.a.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SecureRandom f16080a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.netease.nimlib.push.packet.a.a.a f16081b;

    public k(com.netease.nimlib.push.packet.a.a.a aVar, SecureRandom secureRandom) {
        this.f16080a = secureRandom;
        this.f16081b = aVar;
    }

    public SecureRandom a() {
        return this.f16080a;
    }

    public com.netease.nimlib.push.packet.a.a.a b() {
        return this.f16081b;
    }

    public k(com.netease.nimlib.push.packet.a.a.a aVar) {
        this(aVar, com.netease.nimlib.push.packet.a.a.c.a());
    }
}
