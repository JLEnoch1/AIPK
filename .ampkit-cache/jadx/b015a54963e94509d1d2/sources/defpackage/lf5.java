package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public class lf5 extends bh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public me5 f23906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public yc5 f23907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public bh5 f23908c;
    public int d;
    public bh5 e;

    public lf5(i75 i75Var) {
        int i = 0;
        bh5 bh5VarO = o(i75Var, 0);
        if (bh5VarO instanceof me5) {
            this.f23906a = (me5) bh5VarO;
            bh5VarO = o(i75Var, 1);
            i = 1;
        }
        if (bh5VarO instanceof yc5) {
            this.f23907b = (yc5) bh5VarO;
            i++;
            bh5VarO = o(i75Var, i);
        }
        if (!(bh5VarO instanceof qn4)) {
            this.f23908c = bh5VarO;
            i++;
            bh5VarO = o(i75Var, i);
        }
        if (i75Var.a() != i + 1) {
            throw new IllegalArgumentException("input vector too large");
        }
        if (!(bh5VarO instanceof qn4)) {
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
        qn4 qn4Var = (qn4) bh5VarO;
        p(qn4Var.p());
        this.e = qn4Var.o();
    }

    @Override // defpackage.wd5
    public int hashCode() {
        me5 me5Var = this.f23906a;
        int iHashCode = me5Var != null ? me5Var.f24209a.hashCode() : 0;
        yc5 yc5Var = this.f23907b;
        if (yc5Var != null) {
            iHashCode ^= yc5Var.hashCode();
        }
        bh5 bh5Var = this.f23908c;
        if (bh5Var != null) {
            iHashCode ^= bh5Var.hashCode();
        }
        return iHashCode ^ this.e.hashCode();
    }

    @Override // defpackage.bh5
    public void i(tg5 tg5Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        me5 me5Var = this.f23906a;
        if (me5Var != null) {
            byteArrayOutputStream.write(me5Var.a("DER"));
        }
        yc5 yc5Var = this.f23907b;
        if (yc5Var != null) {
            byteArrayOutputStream.write(yc5Var.a("DER"));
        }
        bh5 bh5Var = this.f23908c;
        if (bh5Var != null) {
            byteArrayOutputStream.write(bh5Var.a("DER"));
        }
        byteArrayOutputStream.write(new t75(true, this.d, this.e).a("DER"));
        tg5Var.d(32, 8, byteArrayOutputStream.toByteArray());
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        bh5 bh5Var2;
        yc5 yc5Var;
        me5 me5Var;
        if (!(bh5Var instanceof lf5)) {
            return false;
        }
        if (this == bh5Var) {
            return true;
        }
        lf5 lf5Var = (lf5) bh5Var;
        me5 me5Var2 = this.f23906a;
        if (me5Var2 != null && ((me5Var = lf5Var.f23906a) == null || !me5Var.equals(me5Var2))) {
            return false;
        }
        yc5 yc5Var2 = this.f23907b;
        if (yc5Var2 != null && ((yc5Var = lf5Var.f23907b) == null || !yc5Var.equals(yc5Var2))) {
            return false;
        }
        bh5 bh5Var3 = this.f23908c;
        if (bh5Var3 == null || ((bh5Var2 = lf5Var.f23908c) != null && bh5Var2.equals(bh5Var3))) {
            return this.e.equals(lf5Var.e);
        }
        return false;
    }

    @Override // defpackage.bh5
    public int k() {
        return e().length;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return true;
    }

    public final bh5 o(i75 i75Var, int i) {
        if (i75Var.f22122a.size() > i) {
            return ((l65) i75Var.f22122a.elementAt(i)).b();
        }
        throw new IllegalArgumentException("too few objects in input vector");
    }

    public final void p(int i) {
        if (i < 0 || i > 2) {
            throw new IllegalArgumentException(xo4.a("invalid encoding value: ", i));
        }
        this.d = i;
    }
}
