package defpackage;

import java.util.Enumeration;
import java.util.Hashtable;

/* JADX INFO: loaded from: classes4.dex */
public abstract class yp4 {
    public static Hashtable c(Hashtable hashtable) {
        Hashtable hashtable2 = new Hashtable();
        Enumeration enumerationKeys = hashtable.keys();
        while (enumerationKeys.hasMoreElements()) {
            Object objNextElement = enumerationKeys.nextElement();
            hashtable2.put(objNextElement, hashtable.get(objNextElement));
        }
        return hashtable2;
    }

    public abstract l65 a(me5 me5Var, String str);

    public abstract String b(px4 px4Var);

    public boolean d(du4 du4Var, du4 du4Var2) {
        if (!du4Var.k()) {
            if (du4Var2.k()) {
                return false;
            }
            return m25.f(du4Var.i(), du4Var2.i());
        }
        if (!du4Var2.k()) {
            return false;
        }
        vp4[] vp4VarArrJ = du4Var.j();
        vp4[] vp4VarArrJ2 = du4Var2.j();
        if (vp4VarArrJ.length != vp4VarArrJ2.length) {
            return false;
        }
        for (int i = 0; i != vp4VarArrJ.length; i++) {
            if (!m25.f(vp4VarArrJ[i], vp4VarArrJ2[i])) {
                return false;
            }
        }
        return true;
    }

    public boolean e(px4 px4Var, px4 px4Var2) {
        boolean z;
        du4[] du4VarArrF = px4Var.f();
        du4[] du4VarArrF2 = px4Var2.f();
        if (du4VarArrF.length != du4VarArrF2.length) {
            return false;
        }
        boolean z2 = (du4VarArrF[0].i() == null || du4VarArrF2[0].i() == null) ? false : !du4VarArrF[0].i().f27181a.equals(du4VarArrF2[0].i().f27181a);
        for (int i = 0; i != du4VarArrF.length; i++) {
            du4 du4Var = du4VarArrF[i];
            if (z2) {
                for (int length = du4VarArrF2.length - 1; length >= 0; length--) {
                    du4 du4Var2 = du4VarArrF2[length];
                    if (du4Var2 != null && d(du4Var, du4Var2)) {
                        du4VarArrF2[length] = null;
                        z = true;
                        break;
                    }
                }
                z = false;
            } else {
                for (int i2 = 0; i2 != du4VarArrF2.length; i2++) {
                    du4 du4Var3 = du4VarArrF2[i2];
                    if (du4Var3 != null && d(du4Var, du4Var3)) {
                        du4VarArrF2[i2] = null;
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
