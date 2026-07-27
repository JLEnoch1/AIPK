package com.netease.nimlib.push.packet.a.b.a;

import java.math.BigInteger;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final e[] f16096a = new e[0];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected d f16097b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected e f16098c;
    protected e d;
    protected e[] e;
    protected boolean f;
    protected Hashtable g;

    public static abstract class a extends h {
        protected a(d dVar, e eVar, e eVar2) {
            super(dVar, eVar, eVar2);
        }

        @Override // com.netease.nimlib.push.packet.a.b.a.h
        protected boolean a() {
            e eVar = this.f16098c;
            e eVar2 = this.d;
            e eVarE = this.f16097b.e();
            e eVarF = this.f16097b.f();
            e eVarD = eVar2.d();
            int iD = d();
            if (iD != 0) {
                if (iD == 1) {
                    e eVar3 = this.e[0];
                    if (!eVar3.h()) {
                        e eVarD2 = eVar3.d();
                        e eVarB = eVar3.b(eVarD2);
                        eVarD = eVarD.b(eVar3);
                        eVarE = eVarE.b(eVarD2);
                        eVarF = eVarF.b(eVarB);
                    }
                } else {
                    if (iD != 2 && iD != 3 && iD != 4) {
                        throw new IllegalStateException("unsupported coordinate system");
                    }
                    e eVar4 = this.e[0];
                    if (!eVar4.h()) {
                        e eVarD3 = eVar4.d();
                        e eVarD4 = eVarD3.d();
                        e eVarB2 = eVarD3.b(eVarD4);
                        eVarE = eVarE.b(eVarD4);
                        eVarF = eVarF.b(eVarB2);
                    }
                }
            }
            return eVarD.equals(eVar.d().a(eVarE).b(eVar).a(eVarF));
        }

        @Override // com.netease.nimlib.push.packet.a.b.a.h
        public h c(h hVar) {
            return hVar.o() ? this : b(hVar.s());
        }

        @Override // com.netease.nimlib.push.packet.a.b.a.h
        protected boolean r() {
            return f().j();
        }

        protected a(d dVar, e eVar, e eVar2, e[] eVarArr) {
            super(dVar, eVar, eVar2, eVarArr);
        }
    }

    protected h(d dVar, e eVar, e eVar2) {
        this(dVar, eVar, eVar2, a(dVar));
    }

    protected static e[] a(d dVar) {
        int i = dVar == null ? 0 : dVar.i();
        if (dVar == null) {
            return f16096a;
        }
        if (i == 0 || i == 5) {
            return f16096a;
        }
        e eVarA = dVar.a(c.f16088b);
        if (i != 1 && i != 2) {
            if (i == 3) {
                return new e[]{eVarA, eVarA, eVarA};
            }
            if (i == 4) {
                return new e[]{eVarA, dVar.e()};
            }
            if (i != 6) {
                throw new IllegalArgumentException("unknown coordinate system");
            }
        }
        return new e[]{eVarA};
    }

    protected abstract boolean a();

    public abstract h b(h hVar);

    protected boolean b() {
        BigInteger bigIntegerG;
        return c.f16088b.equals(this.f16097b.h()) || (bigIntegerG = this.f16097b.g()) == null || b.a(this, bigIntegerG).o();
    }

    public d c() {
        return this.f16097b;
    }

    public abstract h c(h hVar);

    protected int d() {
        d dVar = this.f16097b;
        if (dVar == null) {
            return 0;
        }
        return dVar.i();
    }

    public e e() {
        l();
        return g();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof h) {
            return a((h) obj);
        }
        return false;
    }

    public e f() {
        l();
        return h();
    }

    public e g() {
        return this.f16098c;
    }

    public e h() {
        return this.d;
    }

    public int hashCode() {
        d dVarC = c();
        int i = dVarC == null ? 0 : ~dVarC.hashCode();
        if (o()) {
            return i;
        }
        h hVarN = n();
        return (i ^ (hVarN.g().hashCode() * 17)) ^ (hVarN.h().hashCode() * 257);
    }

    public final e i() {
        return this.f16098c;
    }

    public final e j() {
        return this.d;
    }

    protected final e[] k() {
        return this.e;
    }

    protected void l() {
        if (!m()) {
            throw new IllegalStateException("point not in normal form");
        }
    }

    public boolean m() {
        int iD = d();
        return iD == 0 || iD == 5 || o() || this.e[0].h();
    }

    public h n() {
        int iD;
        if (o() || (iD = d()) == 0 || iD == 5) {
            return this;
        }
        e eVarA = a(0);
        return eVarA.h() ? this : a(eVarA.e());
    }

    public boolean o() {
        if (this.f16098c != null && this.d != null) {
            e[] eVarArr = this.e;
            if (eVarArr.length <= 0 || !eVarArr[0].i()) {
                return false;
            }
        }
        return true;
    }

    public boolean p() {
        return a(false, true);
    }

    boolean q() {
        return a(false, false);
    }

    protected abstract boolean r();

    public abstract h s();

    public abstract h t();

    public String toString() {
        if (o()) {
            return "INF";
        }
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append('(');
        stringBuffer.append(i());
        stringBuffer.append(',');
        stringBuffer.append(j());
        for (int i = 0; i < this.e.length; i++) {
            stringBuffer.append(',');
            stringBuffer.append(this.e[i]);
        }
        stringBuffer.append(')');
        return stringBuffer.toString();
    }

    public h u() {
        return d(this);
    }

    protected h(d dVar, e eVar, e eVar2, e[] eVarArr) {
        this.g = null;
        this.f16097b = dVar;
        this.f16098c = eVar;
        this.d = eVar2;
        this.e = eVarArr;
    }

    public h c(e eVar) {
        return o() ? this : c().a(i(), j().b(eVar), k(), this.f);
    }

    public h d(h hVar) {
        return t().b(hVar);
    }

    public h b(e eVar) {
        return o() ? this : c().a(i().b(eVar), j(), k(), this.f);
    }

    public h b(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("'e' cannot be negative");
        }
        h hVarT = this;
        while (true) {
            i--;
            if (i < 0) {
                return hVarT;
            }
            hVarT = hVarT.t();
        }
    }

    public e a(int i) {
        if (i >= 0) {
            e[] eVarArr = this.e;
            if (i < eVarArr.length) {
                return eVarArr[i];
            }
        }
        return null;
    }

    h a(e eVar) {
        int iD = d();
        if (iD != 1) {
            if (iD == 2 || iD == 3 || iD == 4) {
                e eVarD = eVar.d();
                return a(eVarD, eVarD.b(eVar));
            }
            if (iD != 6) {
                throw new IllegalStateException("not a projective coordinate system");
            }
        }
        return a(eVar, eVar);
    }

    protected h a(e eVar, e eVar2) {
        return c().a(i().b(eVar), j().b(eVar2), this.f);
    }

    boolean a(final boolean z, final boolean z2) {
        if (o()) {
            return true;
        }
        return !((q) c().a(this, "bc_validity", new o() { // from class: com.netease.nimlib.push.packet.a.b.a.h.1
            @Override // com.netease.nimlib.push.packet.a.b.a.o
            public p a(p pVar) {
                q qVar = pVar instanceof q ? (q) pVar : null;
                if (qVar == null) {
                    qVar = new q();
                }
                if (qVar.a()) {
                    return qVar;
                }
                if (!qVar.c()) {
                    if (!z && !h.this.a()) {
                        qVar.b();
                        return qVar;
                    }
                    qVar.d();
                }
                if (z2 && !qVar.e()) {
                    if (!h.this.b()) {
                        qVar.b();
                        return qVar;
                    }
                    qVar.f();
                }
                return qVar;
            }
        })).a();
    }

    public boolean a(h hVar) {
        h hVarN;
        if (hVar == null) {
            return false;
        }
        d dVarC = c();
        d dVarC2 = hVar.c();
        boolean z = dVarC == null;
        boolean z2 = dVarC2 == null;
        boolean zO = o();
        boolean zO2 = hVar.o();
        if (zO || zO2) {
            if (zO && zO2) {
                return z || z2 || dVarC.a(dVarC2);
            }
            return false;
        }
        if (z && z2) {
            hVarN = this;
        } else if (z) {
            hVar = hVar.n();
            hVarN = this;
        } else if (z2) {
            hVarN = n();
        } else {
            if (!dVarC.a(dVarC2)) {
                return false;
            }
            h[] hVarArr = {this, dVarC.a(hVar)};
            dVarC.a(hVarArr);
            hVarN = hVarArr[0];
            hVar = hVarArr[1];
        }
        return hVarN.g().equals(hVar.g()) && hVarN.h().equals(hVar.h());
    }

    public byte[] a(boolean z) {
        if (o()) {
            return new byte[1];
        }
        h hVarN = n();
        byte[] bArrK = hVarN.g().k();
        if (z) {
            byte[] bArr = new byte[bArrK.length + 1];
            bArr[0] = (byte) (hVarN.r() ? 3 : 2);
            System.arraycopy(bArrK, 0, bArr, 1, bArrK.length);
            return bArr;
        }
        byte[] bArrK2 = hVarN.h().k();
        byte[] bArr2 = new byte[bArrK.length + bArrK2.length + 1];
        bArr2[0] = 4;
        System.arraycopy(bArrK, 0, bArr2, 1, bArrK.length);
        System.arraycopy(bArrK2, 0, bArr2, bArrK.length + 1, bArrK2.length);
        return bArr2;
    }

    public h a(BigInteger bigInteger) {
        return c().j().a(this, bigInteger);
    }
}
