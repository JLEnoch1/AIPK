package com.netease.nimlib.push.packet.a.b.a.a.a;

import com.netease.nimlib.push.packet.a.b.a.e;
import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public class c extends e.a {
    public static final BigInteger g = a.i;
    protected int[] h;

    public c(BigInteger bigInteger) {
        if (bigInteger == null || bigInteger.signum() < 0 || bigInteger.compareTo(g) >= 0) {
            throw new IllegalArgumentException("x value invalid for SM2P256V1FieldElement");
        }
        this.h = b.a(bigInteger);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public BigInteger a() {
        return com.netease.nimlib.push.packet.a.b.c.c.c(this.h);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public int b() {
        return g.bitLength();
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public e c() {
        int[] iArrA = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.a(this.h, iArrA);
        return new c(iArrA);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public e d() {
        int[] iArrA = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.c(this.h, iArrA);
        return new c(iArrA);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public e e() {
        int[] iArrA = com.netease.nimlib.push.packet.a.b.c.c.a();
        com.netease.nimlib.push.packet.a.b.c.a.a(b.f16085a, this.h, iArrA);
        return new c(iArrA);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof c) {
            return com.netease.nimlib.push.packet.a.b.c.c.a(this.h, ((c) obj).h);
        }
        return false;
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public e f() {
        int[] iArr = this.h;
        if (com.netease.nimlib.push.packet.a.b.c.c.b(iArr) || com.netease.nimlib.push.packet.a.b.c.c.a(iArr)) {
            return this;
        }
        int[] iArrA = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.c(iArr, iArrA);
        b.b(iArrA, iArr, iArrA);
        int[] iArrA2 = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.a(iArrA, 2, iArrA2);
        b.b(iArrA2, iArrA, iArrA2);
        int[] iArrA3 = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.a(iArrA2, 2, iArrA3);
        b.b(iArrA3, iArrA, iArrA3);
        b.a(iArrA3, 6, iArrA);
        b.b(iArrA, iArrA3, iArrA);
        int[] iArrA4 = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.a(iArrA, 12, iArrA4);
        b.b(iArrA4, iArrA, iArrA4);
        b.a(iArrA4, 6, iArrA);
        b.b(iArrA, iArrA3, iArrA);
        b.c(iArrA, iArrA3);
        b.b(iArrA3, iArr, iArrA3);
        b.a(iArrA3, 31, iArrA4);
        b.b(iArrA4, iArrA3, iArrA);
        b.a(iArrA4, 32, iArrA4);
        b.b(iArrA4, iArrA, iArrA4);
        b.a(iArrA4, 62, iArrA4);
        b.b(iArrA4, iArrA, iArrA4);
        b.a(iArrA4, 4, iArrA4);
        b.b(iArrA4, iArrA2, iArrA4);
        b.a(iArrA4, 32, iArrA4);
        b.b(iArrA4, iArr, iArrA4);
        b.a(iArrA4, 62, iArrA4);
        b.c(iArrA4, iArrA2);
        if (com.netease.nimlib.push.packet.a.b.c.c.a(iArr, iArrA2)) {
            return new c(iArrA4);
        }
        return null;
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public boolean h() {
        return com.netease.nimlib.push.packet.a.b.c.c.a(this.h);
    }

    public int hashCode() {
        return g.hashCode() ^ com.netease.nimlib.push.packet.a.c.a.a(this.h, 0, 8);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public boolean i() {
        return com.netease.nimlib.push.packet.a.b.c.c.b(this.h);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public boolean j() {
        return com.netease.nimlib.push.packet.a.b.c.c.a(this.h, 0) == 1;
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public e a(e eVar) {
        int[] iArrA = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.a(this.h, ((c) eVar).h, iArrA);
        return new c(iArrA);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.e
    public e b(e eVar) {
        int[] iArrA = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.b(this.h, ((c) eVar).h, iArrA);
        return new c(iArrA);
    }

    public c() {
        this.h = com.netease.nimlib.push.packet.a.b.c.c.a();
    }

    protected c(int[] iArr) {
        this.h = iArr;
    }
}
