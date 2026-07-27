package com.netease.nimlib.push.packet.a.b.a;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public class m extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final d f16107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final com.netease.nimlib.push.packet.a.b.a.b.b f16108b;

    public m(d dVar, com.netease.nimlib.push.packet.a.b.a.b.b bVar) {
        if (dVar == null || dVar.g() == null) {
            throw new IllegalArgumentException("Need curve with known group order");
        }
        this.f16107a = dVar;
        this.f16108b = bVar;
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.a
    protected h b(h hVar, BigInteger bigInteger) {
        if (!this.f16107a.a(hVar.c())) {
            throw new IllegalStateException();
        }
        BigInteger[] bigIntegerArrA = this.f16108b.a(bigInteger.mod(hVar.c().g()));
        BigInteger bigInteger2 = bigIntegerArrA[0];
        BigInteger bigInteger3 = bigIntegerArrA[1];
        i iVarA = this.f16108b.a();
        return this.f16108b.b() ? b.a(hVar, bigInteger2, iVarA, bigInteger3) : b.a(hVar, bigInteger2, iVarA.a(hVar), bigInteger3);
    }
}
