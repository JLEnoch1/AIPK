package defpackage;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes.dex */
public class fy4 extends pa5 implements lu4 {
    public static po4 e = tt4.d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21400a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f21401b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public po4 f21402c;
    public vu4[] d;

    public fy4(po4 po4Var, pe5 pe5Var) {
        this.f21402c = po4Var;
        this.d = new vu4[pe5Var.p()];
        Enumeration enumerationO = pe5Var.o();
        int i = 0;
        while (enumerationO.hasMoreElements()) {
            this.d[i] = vu4.f(enumerationO.nextElement());
            i++;
        }
    }

    @Override // defpackage.pa5, defpackage.wx4
    public vd5 b() {
        return new ak5(this.d);
    }

    @Override // defpackage.pa5
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof fy4) && !(obj instanceof pe5)) {
            return false;
        }
        if (b().equals(((wx4) obj).b())) {
            return true;
        }
        try {
            return this.f21402c.d(this, new fy4(e, pe5.n(((wx4) obj).b())));
        } catch (Exception unused) {
            return false;
        }
    }

    public vu4[] f() {
        vu4[] vu4VarArr = this.d;
        int length = vu4VarArr.length;
        vu4[] vu4VarArr2 = new vu4[length];
        System.arraycopy(vu4VarArr, 0, vu4VarArr2, 0, length);
        return vu4VarArr2;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        if (this.f21400a) {
            return this.f21401b;
        }
        this.f21400a = true;
        this.f21402c.getClass();
        vu4[] vu4VarArrF = f();
        int iHashCode = 0;
        for (int i = 0; i != vu4VarArrF.length; i++) {
            if (vu4VarArrF[i].i()) {
                qq4[] qq4VarArrH = vu4VarArrF[i].h();
                for (int i2 = 0; i2 != qq4VarArrH.length; i2++) {
                    iHashCode = (iHashCode ^ qq4VarArrH[i2].f25672a.f23871a.hashCode()) ^ kx4.b(kx4.a(qq4VarArrH[i2].f25673b)).hashCode();
                }
            } else {
                iHashCode = (iHashCode ^ vu4VarArrF[i].g().f25672a.f23871a.hashCode()) ^ kx4.b(kx4.a(vu4VarArrF[i].g().f25673b)).hashCode();
            }
        }
        this.f21401b = iHashCode;
        return iHashCode;
    }

    public String toString() {
        return this.f21402c.a(this);
    }
}
