package defpackage;

import freemarker.template.TemplateModelException;
import freemarker.template.h;
import freemarker.template.l;
import org.python.core.PyException;
import org.python.core.PyObject;

/* JADX INFO: loaded from: classes5.dex */
public class as1 extends bs1 implements vt3 {
    static final nb2 e = new a();

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public l a(Object obj, h hVar) {
            return new as1((PyObject) obj, (hs1) hVar);
        }
    }

    public as1(PyObject pyObject, hs1 hs1Var) {
        super(pyObject, hs1Var);
    }

    @Override // defpackage.vt3
    public jt3 keys() throws TemplateModelException {
        try {
            PyObject pyObject__findattr__ = this.f2238a.__findattr__("keys");
            if (pyObject__findattr__ == null) {
                pyObject__findattr__ = this.f2238a.__findattr__("keySet");
            }
            if (pyObject__findattr__ != null) {
                return (jt3) this.f2239b.b(pyObject__findattr__.__call__());
            }
            throw new TemplateModelException("'?keys' is not supported as there is no 'keys' nor 'keySet' attribute on an instance of " + gs1.f21637a.a(this.f2238a));
        } catch (PyException e2) {
            throw new TemplateModelException((Exception) e2);
        }
    }

    @Override // defpackage.vt3
    public int size() throws TemplateModelException {
        try {
            return this.f2238a.__len__();
        } catch (PyException e2) {
            throw new TemplateModelException((Exception) e2);
        }
    }

    @Override // defpackage.vt3
    public jt3 values() throws TemplateModelException {
        try {
            PyObject pyObject__findattr__ = this.f2238a.__findattr__("values");
            if (pyObject__findattr__ != null) {
                return (jt3) this.f2239b.b(pyObject__findattr__.__call__());
            }
            throw new TemplateModelException("'?values' is not supported as there is no 'values' attribute on an instance of " + gs1.f21637a.a(this.f2238a));
        } catch (PyException e2) {
            throw new TemplateModelException((Exception) e2);
        }
    }
}
