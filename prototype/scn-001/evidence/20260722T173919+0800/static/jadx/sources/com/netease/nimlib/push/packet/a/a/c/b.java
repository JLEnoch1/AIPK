package com.netease.nimlib.push.packet.a.a.c;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public class b implements com.netease.nimlib.push.packet.a.a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f16065a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f16066b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f16067c;
    private BigInteger d;
    private int e;
    private int f;
    private c g;

    public b(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, int i, int i2, BigInteger bigInteger4, c cVar) {
        if (i2 != 0) {
            if (i2 > bigInteger.bitLength()) {
                throw new IllegalArgumentException("when l value specified, it must satisfy 2^(l-1) <= p");
            }
            if (i2 < i) {
                throw new IllegalArgumentException("when l value specified, it may not be less than m value");
            }
        }
        if (i > bigInteger.bitLength()) {
            throw new IllegalArgumentException("unsafe p value so small specific l required");
        }
        this.f16065a = bigInteger2;
        this.f16066b = bigInteger;
        this.f16067c = bigInteger3;
        this.e = i;
        this.f = i2;
        this.d = bigInteger4;
        this.g = cVar;
    }

    public BigInteger a() {
        return this.f16066b;
    }

    public BigInteger b() {
        return this.f16065a;
    }

    public BigInteger c() {
        return this.f16067c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (c() != null) {
            if (!c().equals(bVar.c())) {
                return false;
            }
        } else if (bVar.c() != null) {
            return false;
        }
        return bVar.a().equals(this.f16066b) && bVar.b().equals(this.f16065a);
    }

    public int hashCode() {
        return (a().hashCode() ^ b().hashCode()) ^ (c() != null ? c().hashCode() : 0);
    }
}
