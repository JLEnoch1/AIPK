package defpackage;

import freemarker.template.TemplateModelException;
import freemarker.template.h;
import freemarker.template.j;
import freemarker.template.l;
import java.util.Iterator;
import java.util.List;
import org.python.core.Py;
import org.python.core.PyException;
import org.python.core.PyObject;

/* JADX INFO: loaded from: classes5.dex */
public class bs1 implements j, nu3, ut3, bu3, e5, rg4 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final nb2 f2237c = new a();
    public static final /* synthetic */ int d = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final PyObject f2238a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final hs1 f2239b;

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public l a(Object obj, h hVar) {
            return new bs1((PyObject) obj, (hs1) hVar);
        }
    }

    public bs1(PyObject pyObject, hs1 hs1Var) {
        this.f2238a = pyObject;
        this.f2239b = hs1Var;
    }

    @Override // defpackage.bu3, defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        int size = list.size();
        try {
            if (size == 0) {
                return this.f2239b.b(this.f2238a.__call__());
            }
            int i = 0;
            if (size == 1) {
                hs1 hs1Var = this.f2239b;
                return hs1Var.b(this.f2238a.__call__(hs1Var.e((l) list.get(0))));
            }
            PyObject[] pyObjectArr = new PyObject[size];
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pyObjectArr[i] = this.f2239b.e((l) it.next());
                i++;
            }
            return this.f2239b.b(this.f2238a.__call__(pyObjectArr));
        } catch (PyException e) {
            throw new TemplateModelException((Exception) e);
        }
    }

    @Override // defpackage.ut3
    public l get(String str) throws TemplateModelException {
        PyObject pyObject__finditem__;
        if (str != null) {
            str = str.intern();
        }
        try {
            if (this.f2239b.d()) {
                pyObject__finditem__ = this.f2238a.__findattr__(str);
                if (pyObject__finditem__ == null) {
                    pyObject__finditem__ = this.f2238a.__finditem__(str);
                }
            } else {
                pyObject__finditem__ = this.f2238a.__finditem__(str);
                if (pyObject__finditem__ == null) {
                    pyObject__finditem__ = this.f2238a.__findattr__(str);
                }
            }
            return this.f2239b.b(pyObject__finditem__);
        } catch (PyException e) {
            throw new TemplateModelException((Exception) e);
        }
    }

    @Override // defpackage.e5
    public Object getAdaptedObject(Class cls) {
        PyObject pyObject = this.f2238a;
        if (pyObject == null) {
            return null;
        }
        Object obj__tojava__ = pyObject.__tojava__(cls);
        return obj__tojava__ == Py.NoConversion ? this.f2238a.__tojava__(Object.class) : obj__tojava__;
    }

    @Override // freemarker.template.j
    public boolean getAsBoolean() throws TemplateModelException {
        try {
            return this.f2238a.__nonzero__();
        } catch (PyException e) {
            throw new TemplateModelException((Exception) e);
        }
    }

    @Override // defpackage.nu3
    public String getAsString() throws TemplateModelException {
        try {
            return this.f2238a.toString();
        } catch (PyException e) {
            throw new TemplateModelException((Exception) e);
        }
    }

    @Override // defpackage.rg4
    public Object getWrappedObject() {
        PyObject pyObject = this.f2238a;
        if (pyObject == null) {
            return null;
        }
        return pyObject.__tojava__(Object.class);
    }

    @Override // defpackage.ut3
    public boolean isEmpty() throws TemplateModelException {
        try {
            return this.f2238a.__len__() == 0;
        } catch (PyException e) {
            throw new TemplateModelException((Exception) e);
        }
    }
}
