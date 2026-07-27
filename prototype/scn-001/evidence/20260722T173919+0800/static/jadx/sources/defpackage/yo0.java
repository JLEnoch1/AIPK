package defpackage;

import freemarker.ext.beans.d;
import freemarker.ext.beans.f;
import freemarker.template.TemplateModelException;
import freemarker.template.l;
import java.util.Enumeration;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class yo0 extends d implements du3, jt3 {
    private boolean g;

    public yo0(Enumeration enumeration, f fVar) {
        super(enumeration, fVar);
        this.g = false;
    }

    @Override // defpackage.du3
    public boolean hasNext() {
        return ((Enumeration) this.f21211a).hasMoreElements();
    }

    @Override // defpackage.jt3
    public du3 iterator() throws TemplateModelException {
        synchronized (this) {
            if (this.g) {
                throw new TemplateModelException("This collection is stateful and can not be iterated over the second time.");
            }
            this.g = true;
        }
        return this;
    }

    @Override // defpackage.du3
    public l next() throws TemplateModelException {
        try {
            return m(((Enumeration) this.f21211a).nextElement());
        } catch (NoSuchElementException unused) {
            throw new TemplateModelException("No more elements in the enumeration.");
        }
    }
}
