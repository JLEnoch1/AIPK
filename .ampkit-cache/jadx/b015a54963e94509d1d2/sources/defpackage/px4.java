package defpackage;

import java.util.Enumeration;

/* JADX INFO: loaded from: classes4.dex */
public class px4 extends wd5 implements n55 {
    public static yp4 e = qx4.n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f25368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25369b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public yp4 f25370c;
    public du4[] d;

    public px4(yp4 yp4Var, xh5 xh5Var) {
        this.f25370c = yp4Var;
        this.d = new du4[xh5Var.size()];
        Enumeration enumerationS = xh5Var.s();
        int i = 0;
        while (enumerationS.hasMoreElements()) {
            this.d[i] = du4.f(enumerationS.nextElement());
            i++;
        }
    }

    @Override // defpackage.wd5, defpackage.l65
    public bh5 b() {
        return new h25(this.d);
    }

    @Override // defpackage.wd5
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof px4) && !(obj instanceof xh5)) {
            return false;
        }
        if (b().equals(((l65) obj).b())) {
            return true;
        }
        try {
            return this.f25370c.e(this, new px4(e, xh5.p(((l65) obj).b())));
        } catch (Exception unused) {
            return false;
        }
    }

    public du4[] f() {
        du4[] du4VarArr = this.d;
        int length = du4VarArr.length;
        du4[] du4VarArr2 = new du4[length];
        System.arraycopy(du4VarArr, 0, du4VarArr2, 0, length);
        return du4VarArr2;
    }

    @Override // defpackage.wd5
    public int hashCode() {
        if (this.f25368a) {
            return this.f25369b;
        }
        this.f25368a = true;
        this.f25370c.getClass();
        du4[] du4VarArrF = f();
        int iHashCode = 0;
        for (int i = 0; i != du4VarArrF.length; i++) {
            if (du4VarArrF[i].k()) {
                vp4[] vp4VarArrJ = du4VarArrF[i].j();
                for (int i2 = 0; i2 != vp4VarArrJ.length; i2++) {
                    iHashCode = (iHashCode ^ vp4VarArrJ[i2].f27181a.f24209a.hashCode()) ^ m25.c(m25.b(vp4VarArrJ[i2].f27182b)).hashCode();
                }
            } else {
                iHashCode = (iHashCode ^ du4VarArrF[i].i().f27181a.f24209a.hashCode()) ^ m25.c(m25.b(du4VarArrF[i].i().f27182b)).hashCode();
            }
        }
        this.f25369b = iHashCode;
        return iHashCode;
    }

    public String toString() {
        return this.f25370c.b(this);
    }

    public px4(yp4 yp4Var, du4[] du4VarArr) {
        this.d = du4VarArr;
        this.f25370c = yp4Var;
    }
}
