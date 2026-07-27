package defpackage;

import freemarker.template.TemplateModelException;
import freemarker.template.h;
import freemarker.template.l;
import java.math.BigDecimal;
import java.math.BigInteger;
import org.python.core.Py;
import org.python.core.PyLong;
import org.python.core.PyObject;
import org.python.core.PyString;

/* JADX INFO: loaded from: classes5.dex */
public class hs1 implements h {
    private static final Class g = PyObject.class;
    public static final hs1 h = new hs1();
    private final mb2 e = new cs1(this);
    private boolean f = true;

    private class a extends PyObject implements cu3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final l f21984a;

        a(l lVar) {
            this.f21984a = lVar;
        }

        @Override // defpackage.cu3
        public l a() {
            return this.f21984a;
        }
    }

    @Override // freemarker.template.h
    public l b(Object obj) {
        if (obj == null) {
            return null;
        }
        return this.e.c(obj);
    }

    boolean d() {
        return this.f;
    }

    public PyObject e(l lVar) throws TemplateModelException {
        if (lVar instanceof e5) {
            return Py.java2py(((e5) lVar).getAdaptedObject(g));
        }
        if (lVar instanceof rg4) {
            return Py.java2py(((rg4) lVar).getWrappedObject());
        }
        if (lVar instanceof nu3) {
            return new PyString(((nu3) lVar).getAsString());
        }
        if (!(lVar instanceof lu3)) {
            return new a(lVar);
        }
        Number asNumber = ((lu3) lVar).getAsNumber();
        if (asNumber instanceof BigDecimal) {
            asNumber = qn2.a(asNumber);
        }
        return asNumber instanceof BigInteger ? new PyLong((BigInteger) asNumber) : Py.java2py(asNumber);
    }
}
