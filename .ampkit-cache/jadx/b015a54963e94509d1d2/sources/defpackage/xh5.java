package defpackage;

import defpackage.fo4;
import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.Vector;

/* JADX INFO: loaded from: classes5.dex */
public abstract class xh5 extends bh5 implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Vector f27760a = new Vector();

    public xh5() {
    }

    public static xh5 p(Object obj) {
        if (obj == null || (obj instanceof xh5)) {
            return (xh5) obj;
        }
        if (obj instanceof fj5) {
            return p(((fj5) obj).b());
        }
        if (obj instanceof byte[]) {
            try {
                return p(bh5.f((byte[]) obj));
            } catch (IOException e) {
                throw new IllegalArgumentException(bp4.a(e, ko4.a("failed to construct sequence from byte[]: ")));
            }
        }
        if (obj instanceof l65) {
            bh5 bh5VarB = ((l65) obj).b();
            if (bh5VarB instanceof xh5) {
                return (xh5) bh5VarB;
            }
        }
        throw new IllegalArgumentException(st4.a(obj, ko4.a("unknown object in getInstance: ")));
    }

    @Override // defpackage.wd5
    public int hashCode() {
        Enumeration enumerationS = s();
        int size = size();
        while (enumerationS.hasMoreElements()) {
            size = (size * 17) ^ ((l65) enumerationS.nextElement()).hashCode();
        }
        return size;
    }

    @Override // java.lang.Iterable
    public Iterator<l65> iterator() {
        l65[] l65VarArr = new l65[size()];
        for (int i = 0; i != size(); i++) {
            l65VarArr[i] = o(i);
        }
        return new fo4.a(l65VarArr);
    }

    @Override // defpackage.bh5
    public boolean j(bh5 bh5Var) {
        if (!(bh5Var instanceof xh5)) {
            return false;
        }
        xh5 xh5Var = (xh5) bh5Var;
        if (size() != xh5Var.size()) {
            return false;
        }
        Enumeration enumerationS = s();
        Enumeration enumerationS2 = xh5Var.s();
        while (enumerationS.hasMoreElements()) {
            l65 l65Var = (l65) enumerationS.nextElement();
            l65 l65Var2 = (l65) enumerationS2.nextElement();
            bh5 bh5VarB = l65Var.b();
            bh5 bh5VarB2 = l65Var2.b();
            if (bh5VarB != bh5VarB2 && !bh5VarB.equals(bh5VarB2)) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.bh5
    public boolean l() {
        return true;
    }

    @Override // defpackage.bh5
    public bh5 m() {
        h25 h25Var = new h25();
        h25Var.f27760a = this.f27760a;
        return h25Var;
    }

    @Override // defpackage.bh5
    public bh5 n() {
        ne5 ne5Var = new ne5();
        ne5Var.f27760a = this.f27760a;
        return ne5Var;
    }

    public l65 o(int i) {
        return (l65) this.f27760a.elementAt(i);
    }

    public Enumeration s() {
        return this.f27760a.elements();
    }

    public int size() {
        return this.f27760a.size();
    }

    public String toString() {
        return this.f27760a.toString();
    }

    public xh5(i75 i75Var) {
        for (int i = 0; i != i75Var.a(); i++) {
            this.f27760a.addElement(i75Var.b(i));
        }
    }

    public xh5(l65[] l65VarArr) {
        for (int i = 0; i != l65VarArr.length; i++) {
            this.f27760a.addElement(l65VarArr[i]);
        }
    }
}
