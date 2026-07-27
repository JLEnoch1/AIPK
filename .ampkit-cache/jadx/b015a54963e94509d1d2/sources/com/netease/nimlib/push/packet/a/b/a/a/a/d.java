package com.netease.nimlib.push.packet.a.b.a.a.a;

import com.netease.nimlib.push.packet.a.b.a.e;
import com.netease.nimlib.push.packet.a.b.a.h;

/* JADX INFO: loaded from: classes4.dex */
public class d extends h.a {
    public d(com.netease.nimlib.push.packet.a.b.a.d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, false);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.h
    public h b(h hVar) {
        int[] iArr;
        int[] iArr2;
        int[] iArr3;
        int[] iArr4;
        if (o()) {
            return hVar;
        }
        if (hVar.o()) {
            return this;
        }
        if (this == hVar) {
            return t();
        }
        com.netease.nimlib.push.packet.a.b.a.d dVarC = c();
        c cVar = (c) this.f16098c;
        c cVar2 = (c) this.d;
        c cVar3 = (c) hVar.g();
        c cVar4 = (c) hVar.h();
        c cVar5 = (c) this.e[0];
        c cVar6 = (c) hVar.a(0);
        int[] iArrB = com.netease.nimlib.push.packet.a.b.c.c.b();
        int[] iArrA = com.netease.nimlib.push.packet.a.b.c.c.a();
        int[] iArrA2 = com.netease.nimlib.push.packet.a.b.c.c.a();
        int[] iArrA3 = com.netease.nimlib.push.packet.a.b.c.c.a();
        boolean zH = cVar5.h();
        if (zH) {
            iArr = cVar3.h;
            iArr2 = cVar4.h;
        } else {
            b.c(cVar5.h, iArrA2);
            b.b(iArrA2, cVar3.h, iArrA);
            b.b(iArrA2, cVar5.h, iArrA2);
            b.b(iArrA2, cVar4.h, iArrA2);
            iArr = iArrA;
            iArr2 = iArrA2;
        }
        boolean zH2 = cVar6.h();
        if (zH2) {
            iArr3 = cVar.h;
            iArr4 = cVar2.h;
        } else {
            b.c(cVar6.h, iArrA3);
            b.b(iArrA3, cVar.h, iArrB);
            b.b(iArrA3, cVar6.h, iArrA3);
            b.b(iArrA3, cVar2.h, iArrA3);
            iArr3 = iArrB;
            iArr4 = iArrA3;
        }
        int[] iArrA4 = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.d(iArr3, iArr, iArrA4);
        b.d(iArr4, iArr2, iArrA);
        if (com.netease.nimlib.push.packet.a.b.c.c.b(iArrA4)) {
            return com.netease.nimlib.push.packet.a.b.c.c.b(iArrA) ? t() : dVarC.c();
        }
        b.c(iArrA4, iArrA2);
        int[] iArrA5 = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.b(iArrA2, iArrA4, iArrA5);
        b.b(iArrA2, iArr3, iArrA2);
        b.a(iArrA5, iArrA5);
        com.netease.nimlib.push.packet.a.b.c.c.c(iArr4, iArrA5, iArrB);
        b.a(com.netease.nimlib.push.packet.a.b.c.c.b(iArrA2, iArrA2, iArrA5), iArrA5);
        c cVar7 = new c(iArrA3);
        b.c(iArrA, cVar7.h);
        int[] iArr5 = cVar7.h;
        b.d(iArr5, iArrA5, iArr5);
        c cVar8 = new c(iArrA5);
        b.d(iArrA2, cVar7.h, cVar8.h);
        b.c(cVar8.h, iArrA, iArrB);
        b.b(iArrB, cVar8.h);
        c cVar9 = new c(iArrA4);
        if (!zH) {
            int[] iArr6 = cVar9.h;
            b.b(iArr6, cVar5.h, iArr6);
        }
        if (!zH2) {
            int[] iArr7 = cVar9.h;
            b.b(iArr7, cVar6.h, iArr7);
        }
        return new d(dVarC, cVar7, cVar8, new e[]{cVar9}, this.f);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.h
    public h d(h hVar) {
        return this == hVar ? u() : o() ? hVar : hVar.o() ? t() : this.d.i() ? hVar : t().b(hVar);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.h
    public h s() {
        return o() ? this : new d(this.f16097b, this.f16098c, this.d.c(), this.e, this.f);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.h
    public h t() {
        if (o()) {
            return this;
        }
        com.netease.nimlib.push.packet.a.b.a.d dVarC = c();
        c cVar = (c) this.d;
        if (cVar.i()) {
            return dVarC.c();
        }
        c cVar2 = (c) this.f16098c;
        c cVar3 = (c) this.e[0];
        int[] iArrA = com.netease.nimlib.push.packet.a.b.c.c.a();
        int[] iArrA2 = com.netease.nimlib.push.packet.a.b.c.c.a();
        int[] iArrA3 = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.c(cVar.h, iArrA3);
        int[] iArrA4 = com.netease.nimlib.push.packet.a.b.c.c.a();
        b.c(iArrA3, iArrA4);
        boolean zH = cVar3.h();
        int[] iArr = cVar3.h;
        if (!zH) {
            b.c(iArr, iArrA2);
            iArr = iArrA2;
        }
        b.d(cVar2.h, iArr, iArrA);
        b.a(cVar2.h, iArr, iArrA2);
        b.b(iArrA2, iArrA, iArrA2);
        b.a(com.netease.nimlib.push.packet.a.b.c.c.b(iArrA2, iArrA2, iArrA2), iArrA2);
        b.b(iArrA3, cVar2.h, iArrA3);
        b.a(com.netease.nimlib.push.packet.a.b.c.b.b(8, iArrA3, 2, 0), iArrA3);
        b.a(com.netease.nimlib.push.packet.a.b.c.b.a(8, iArrA4, 3, 0, iArrA), iArrA);
        c cVar4 = new c(iArrA4);
        b.c(iArrA2, cVar4.h);
        int[] iArr2 = cVar4.h;
        b.d(iArr2, iArrA3, iArr2);
        int[] iArr3 = cVar4.h;
        b.d(iArr3, iArrA3, iArr3);
        c cVar5 = new c(iArrA3);
        b.d(iArrA3, cVar4.h, cVar5.h);
        int[] iArr4 = cVar5.h;
        b.b(iArr4, iArrA2, iArr4);
        int[] iArr5 = cVar5.h;
        b.d(iArr5, iArrA, iArr5);
        c cVar6 = new c(iArrA2);
        b.d(cVar.h, cVar6.h);
        if (!zH) {
            int[] iArr6 = cVar6.h;
            b.b(iArr6, cVar3.h, iArr6);
        }
        return new d(dVarC, cVar4, cVar5, new e[]{cVar6}, this.f);
    }

    @Override // com.netease.nimlib.push.packet.a.b.a.h
    public h u() {
        return (o() || this.d.i()) ? this : t().b(this);
    }

    public d(com.netease.nimlib.push.packet.a.b.a.d dVar, e eVar, e eVar2, boolean z) {
        super(dVar, eVar, eVar2);
        if ((eVar == null) != (eVar2 == null)) {
            throw new IllegalArgumentException("Exactly one of the field elements is null");
        }
        this.f = z;
    }

    d(com.netease.nimlib.push.packet.a.b.a.d dVar, e eVar, e eVar2, e[] eVarArr, boolean z) {
        super(dVar, eVar, eVar2, eVarArr);
        this.f = z;
    }
}
