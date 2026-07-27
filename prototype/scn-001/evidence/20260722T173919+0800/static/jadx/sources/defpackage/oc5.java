package defpackage;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
public class oc5 extends vd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public lb5 f24801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public h75 f24802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public vd5 f24803c;
    public int d;
    public vd5 e;

    public oc5(q25 q25Var) {
        int i = 0;
        vd5 vd5VarM = m(q25Var, 0);
        if (vd5VarM instanceof lb5) {
            this.f24801a = (lb5) vd5VarM;
            vd5VarM = m(q25Var, 1);
            i = 1;
        }
        if (vd5VarM instanceof h75) {
            this.f24802b = (h75) vd5VarM;
            i++;
            vd5VarM = m(q25Var, i);
        }
        if (!(vd5VarM instanceof ax4)) {
            this.f24803c = vd5VarM;
            i++;
            vd5VarM = m(q25Var, i);
        }
        if (q25Var.a() != i + 1) {
            throw new IllegalArgumentException("input vector too large");
        }
        if (!(vd5VarM instanceof ax4)) {
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
        ax4 ax4Var = (ax4) vd5VarM;
        n(ax4Var.n());
        this.e = ax4Var.m();
    }

    @Override // defpackage.vd5
    public void g(pd5 pd5Var) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        lb5 lb5Var = this.f24801a;
        if (lb5Var != null) {
            byteArrayOutputStream.write(lb5Var.a("DER"));
        }
        h75 h75Var = this.f24802b;
        if (h75Var != null) {
            byteArrayOutputStream.write(h75Var.a("DER"));
        }
        vd5 vd5Var = this.f24803c;
        if (vd5Var != null) {
            byteArrayOutputStream.write(vd5Var.a("DER"));
        }
        byteArrayOutputStream.write(new ax4(true, this.d, this.e).a("DER"));
        pd5Var.d(32, 8, byteArrayOutputStream.toByteArray());
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        vd5 vd5Var2;
        h75 h75Var;
        lb5 lb5Var;
        if (!(vd5Var instanceof oc5)) {
            return false;
        }
        if (this == vd5Var) {
            return true;
        }
        oc5 oc5Var = (oc5) vd5Var;
        lb5 lb5Var2 = this.f24801a;
        if (lb5Var2 != null && ((lb5Var = oc5Var.f24801a) == null || !lb5Var.equals(lb5Var2))) {
            return false;
        }
        h75 h75Var2 = this.f24802b;
        if (h75Var2 != null && ((h75Var = oc5Var.f24802b) == null || !h75Var.equals(h75Var2))) {
            return false;
        }
        vd5 vd5Var3 = this.f24803c;
        if (vd5Var3 == null || ((vd5Var2 = oc5Var.f24803c) != null && vd5Var2.equals(vd5Var3))) {
            return this.e.equals(oc5Var.e);
        }
        return false;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        lb5 lb5Var = this.f24801a;
        int iHashCode = lb5Var != null ? lb5Var.f23871a.hashCode() : 0;
        h75 h75Var = this.f24802b;
        if (h75Var != null) {
            iHashCode ^= h75Var.hashCode();
        }
        vd5 vd5Var = this.f24803c;
        if (vd5Var != null) {
            iHashCode ^= vd5Var.hashCode();
        }
        return iHashCode ^ this.e.hashCode();
    }

    @Override // defpackage.vd5
    public int i() {
        return e().length;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return true;
    }

    public final vd5 m(q25 q25Var, int i) {
        if (q25Var.f25443a.size() > i) {
            return ((wx4) q25Var.f25443a.elementAt(i)).b();
        }
        throw new IllegalArgumentException("too few objects in input vector");
    }

    public final void n(int i) {
        if (i < 0 || i > 2) {
            throw new IllegalArgumentException(xo4.a("invalid encoding value: ", i));
        }
        this.d = i;
    }
}
