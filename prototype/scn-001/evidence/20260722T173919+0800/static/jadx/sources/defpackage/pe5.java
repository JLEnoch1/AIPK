package defpackage;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Vector;

/* JADX INFO: loaded from: classes6.dex */
public abstract class pe5 extends vd5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f25226a = new Vector();

    public pe5() {
    }

    public pe5(q25 q25Var) {
        for (int i = 0; i != q25Var.a(); i++) {
            this.f25226a.addElement(q25Var.b(i));
        }
    }

    public pe5(wx4[] wx4VarArr) {
        for (int i = 0; i != wx4VarArr.length; i++) {
            this.f25226a.addElement(wx4VarArr[i]);
        }
    }

    public static pe5 n(Object obj) {
        if (obj == null || (obj instanceof pe5)) {
            return (pe5) obj;
        }
        if (obj instanceof we5) {
            return n(((we5) obj).b());
        }
        if (obj instanceof byte[]) {
            try {
                return n(vd5.f((byte[]) obj));
            } catch (IOException e) {
                throw new IllegalArgumentException(bp4.a(e, ko4.a("failed to construct sequence from byte[]: ")));
            }
        }
        if (obj instanceof wx4) {
            vd5 vd5VarB = ((wx4) obj).b();
            if (vd5VarB instanceof pe5) {
                return (pe5) vd5VarB;
            }
        }
        throw new IllegalArgumentException(st4.a(obj, ko4.a("unknown object in getInstance: ")));
    }

    @Override // defpackage.vd5
    public boolean h(vd5 vd5Var) {
        if (!(vd5Var instanceof pe5)) {
            return false;
        }
        pe5 pe5Var = (pe5) vd5Var;
        if (p() != pe5Var.p()) {
            return false;
        }
        Enumeration enumerationO = o();
        Enumeration enumerationO2 = pe5Var.o();
        while (enumerationO.hasMoreElements()) {
            wx4 wx4Var = (wx4) enumerationO.nextElement();
            wx4 wx4Var2 = (wx4) enumerationO2.nextElement();
            vd5 vd5VarB = wx4Var.b();
            vd5 vd5VarB2 = wx4Var2.b();
            if (vd5VarB != vd5VarB2 && !vd5VarB.equals(vd5VarB2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.pa5
    public int hashCode() {
        Enumeration enumerationO = o();
        int iP = p();
        while (enumerationO.hasMoreElements()) {
            iP = (iP * 17) ^ ((wx4) enumerationO.nextElement()).hashCode();
        }
        return iP;
    }

    @Override // defpackage.vd5
    public boolean j() {
        return true;
    }

    @Override // defpackage.vd5
    public vd5 k() {
        ak5 ak5Var = new ak5();
        ak5Var.f25226a = this.f25226a;
        return ak5Var;
    }

    @Override // defpackage.vd5
    public vd5 l() {
        e75 e75Var = new e75();
        e75Var.f25226a = this.f25226a;
        return e75Var;
    }

    public wx4 m(int i) {
        return (wx4) this.f25226a.elementAt(i);
    }

    public Enumeration o() {
        return this.f25226a.elements();
    }

    public int p() {
        return this.f25226a.size();
    }

    public String toString() {
        return this.f25226a.toString();
    }
}
