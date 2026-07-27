package defpackage;

import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes.dex */
public abstract class po4 {
    public static Hashtable b(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Object objNextElement = enumerationKeys.nextElement();
            hashtable2.put(objNextElement, hashtable.get(objNextElement));
        }
        return hashtable2;
    }

    public abstract String a(fy4 fy4Var);

    public boolean c(vu4 vu4Var, vu4 vu4Var2) {
        if (!vu4Var.i()) {
            if (vu4Var2.i()) {
                return false;
            }
            return kx4.e(vu4Var.g(), vu4Var2.g());
        }
        if (!vu4Var2.i()) {
            return false;
        }
        qq4[] qq4VarArrH = vu4Var.h();
        qq4[] qq4VarArrH2 = vu4Var2.h();
        if (qq4VarArrH.length != qq4VarArrH2.length) {
            return false;
        }
        for (int i = 0; i != qq4VarArrH.length; i++) {
            if (!kx4.e(qq4VarArrH[i], qq4VarArrH2[i])) {
                return false;
            }
        }
        return true;
    }

    public boolean d(fy4 fy4Var, fy4 fy4Var2) {
        boolean z;
        vu4[] vu4VarArrF = fy4Var.f();
        vu4[] vu4VarArrF2 = fy4Var2.f();
        if (vu4VarArrF.length != vu4VarArrF2.length) {
            return false;
        }
        boolean z2 = (vu4VarArrF[0].g() == null || vu4VarArrF2[0].g() == null) ? false : !vu4VarArrF[0].g().f25672a.equals(vu4VarArrF2[0].g().f25672a);
        for (int i = 0; i != vu4VarArrF.length; i++) {
            vu4 vu4Var = vu4VarArrF[i];
            if (z2) {
                for (int length = vu4VarArrF2.length - 1; length >= 0; length--) {
                    vu4 vu4Var2 = vu4VarArrF2[length];
                    if (vu4Var2 != null && c(vu4Var, vu4Var2)) {
                        vu4VarArrF2[length] = null;
                        z = true;
                        break;
                    }
                }
                z = false;
            } else {
                for (int i2 = 0; i2 != vu4VarArrF2.length; i2++) {
                    vu4 vu4Var3 = vu4VarArrF2[i2];
                    if (vu4Var3 != null && c(vu4Var, vu4Var3)) {
                        vu4VarArrF2[i2] = null;
                        z = true;
                        break;
                    }
                }
                z = false;
            }
            if (!z) {
                return false;
            }
        }
        return true;
    }
}
