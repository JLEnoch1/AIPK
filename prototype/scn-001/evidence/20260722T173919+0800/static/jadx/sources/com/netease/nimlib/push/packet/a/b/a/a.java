package com.netease.nimlib.push.packet.a.b.a;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements g {
    @Override // com.netease.nimlib.push.packet.a.b.a.g
    public h a(h hVar, BigInteger bigInteger) {
        int iSignum = bigInteger.signum();
        if (iSignum == 0 || hVar.o()) {
            return hVar.c().c();
        }
        h hVarB = b(hVar, bigInteger.abs());
        if (iSignum <= 0) {
            hVarB = hVarB.s();
        }
        return a(hVarB);
    }

    protected abstract h b(h hVar, BigInteger bigInteger);

    protected h a(h hVar) {
        return b.a(hVar);
    }
}
