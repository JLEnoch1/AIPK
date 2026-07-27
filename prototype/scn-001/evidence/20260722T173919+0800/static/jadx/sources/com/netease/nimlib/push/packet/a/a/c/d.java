package com.netease.nimlib.push.packet.a.a.c;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public class d implements com.netease.nimlib.push.packet.a.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f16070a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f16071b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f16072c;
    private e d;

    public d(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, e eVar) {
        this.f16070a = bigInteger3;
        this.f16072c = bigInteger;
        this.f16071b = bigInteger2;
        this.d = eVar;
    }

    public BigInteger a() {
        return this.f16072c;
    }

    public BigInteger b() {
        return this.f16071b;
    }

    public BigInteger c() {
        return this.f16070a;
    }

    public e d() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return dVar.a().equals(this.f16072c) && dVar.b().equals(this.f16071b) && dVar.c().equals(this.f16070a);
    }

    public int hashCode() {
        return (a().hashCode() ^ b().hashCode()) ^ c().hashCode();
    }
}
