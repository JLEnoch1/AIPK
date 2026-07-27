package defpackage;

import freemarker.template.TemplateModelException;
import freemarker.template.h;
import freemarker.template.l;
import org.python.core.Py;
import org.python.core.PyException;
import org.python.core.PyObject;

/* JADX INFO: loaded from: classes5.dex */
public class ds1 extends bs1 implements lu3 {
    static final nb2 e = new a();

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public l a(Object obj, h hVar) {
            return new ds1((PyObject) obj, (hs1) hVar);
        }
    }

    public ds1(PyObject pyObject, hs1 hs1Var) {
        super(pyObject, hs1Var);
    }

    @Override // defpackage.lu3
    public Number getAsNumber() throws TemplateModelException {
        try {
            Object obj__tojava__ = this.f2238a.__tojava__(Number.class);
            if (obj__tojava__ != null && obj__tojava__ != Py.NoConversion) {
                return (Number) obj__tojava__;
            }
            return Double.valueOf(this.f2238a.__float__().getValue());
        } catch (PyException e2) {
            throw new TemplateModelException((Exception) e2);
        }
    }
}
