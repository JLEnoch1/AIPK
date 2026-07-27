package defpackage;

import freemarker.template.TemplateModelException;
import freemarker.template.h;
import freemarker.template.l;
import org.python.core.PyException;
import org.python.core.PyObject;

/* JADX INFO: loaded from: classes5.dex */
public class es1 extends bs1 implements ou3, jt3 {
    static final nb2 e = new a();

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public l a(Object obj, h hVar) {
            return new es1((PyObject) obj, (hs1) hVar);
        }
    }

    class b implements du3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f20587a = 0;

        b() {
        }

        @Override // defpackage.du3
        public boolean hasNext() throws TemplateModelException {
            return this.f20587a < es1.this.size();
        }

        @Override // defpackage.du3
        public l next() throws TemplateModelException {
            es1 es1Var = es1.this;
            int i = this.f20587a;
            this.f20587a = i + 1;
            return es1Var.get(i);
        }
    }

    public es1(PyObject pyObject, hs1 hs1Var) {
        super(pyObject, hs1Var);
    }

    @Override // defpackage.ou3
    public l get(int i) throws TemplateModelException {
        try {
            return this.f2239b.b(this.f2238a.__finditem__(i));
        } catch (PyException e2) {
            throw new TemplateModelException((Exception) e2);
        }
    }

    @Override // defpackage.jt3
    public du3 iterator() {
        return new b();
    }

    @Override // defpackage.ou3
    public int size() throws TemplateModelException {
        try {
            return this.f2238a.__len__();
        } catch (PyException e2) {
            throw new TemplateModelException((Exception) e2);
        }
    }
}
