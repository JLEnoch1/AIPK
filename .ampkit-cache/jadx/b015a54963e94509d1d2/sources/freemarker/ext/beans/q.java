package freemarker.ext.beans;

import defpackage.du3;
import defpackage.jt3;
import defpackage.nb2;
import defpackage.ou3;
import defpackage.xn1;
import freemarker.template.TemplateModelException;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class q extends u0 implements jt3, ou3 {
    static final nb2 h = new a();

    static class a implements nb2 {
        a() {
        }

        @Override // defpackage.nb2
        public freemarker.template.l a(Object obj, freemarker.template.h hVar) {
            return new q((Collection) obj, (f) hVar);
        }
    }

    public q(Collection collection, f fVar) {
        super(collection, fVar);
    }

    @Override // defpackage.ou3
    public freemarker.template.l get(int i) throws TemplateModelException {
        Object obj = this.f21211a;
        if (obj instanceof List) {
            try {
                return m(((List) obj).get(i));
            } catch (IndexOutOfBoundsException unused) {
                return null;
            }
        }
        throw new TemplateModelException("Underlying collection is not a list, it's " + this.f21211a.getClass().getName());
    }

    @Override // defpackage.jt3
    public du3 iterator() {
        return new xn1(((Collection) this.f21211a).iterator(), this.f21212b);
    }

    public boolean n() {
        return this.f21211a instanceof List;
    }

    @Override // freemarker.ext.beans.d, defpackage.vt3
    public int size() {
        return ((Collection) this.f21211a).size();
    }
}
