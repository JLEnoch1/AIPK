package defpackage;

import freemarker.ext.beans.f;
import freemarker.ext.beans.r;
import freemarker.template.l;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.List;
import java.util.Map;
import org.python.core.Py;
import org.python.core.PyDictionary;
import org.python.core.PyFloat;
import org.python.core.PyInteger;
import org.python.core.PyLong;
import org.python.core.PyNone;
import org.python.core.PyObject;
import org.python.core.PySequence;
import org.python.core.PyStringMap;

/* JADX INFO: loaded from: classes5.dex */
class cs1 extends mb2 {
    private final hs1 d;

    cs1(hs1 hs1Var) {
        this.d = hs1Var;
    }

    @Override // defpackage.mb2
    protected l b(Object obj) {
        boolean z;
        fs1 fs1Var = gs1.f21637a;
        boolean z2 = false;
        if (fs1Var.b(obj)) {
            Object objC = fs1Var.c(obj);
            if (objC instanceof l) {
                return (l) objC;
            }
            boolean z3 = objC instanceof Map;
            if (objC instanceof Date) {
                return new r((Date) objC, f.p());
            }
            if (objC instanceof Collection) {
                z = true;
                if (!(objC instanceof List)) {
                    obj = new ArrayList((Collection) objC);
                }
                z2 = z3;
            } else {
                z2 = z3;
                z = false;
            }
        } else {
            z = false;
        }
        if (!(obj instanceof PyObject)) {
            obj = Py.java2py(obj);
        }
        if (z2 || (obj instanceof PyDictionary) || (obj instanceof PyStringMap)) {
            return as1.e.a(obj, this.d);
        }
        if (z || (obj instanceof PySequence)) {
            return es1.e.a(obj, this.d);
        }
        if ((obj instanceof PyInteger) || (obj instanceof PyLong) || (obj instanceof PyFloat)) {
            return ds1.e.a(obj, this.d);
        }
        if (obj instanceof PyNone) {
            return null;
        }
        return bs1.f2237c.a(obj, this.d);
    }

    @Override // defpackage.mb2
    protected boolean d(Object obj) {
        return true;
    }
}
