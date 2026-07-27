package freemarker.ext.beans;

import defpackage.cu3;
import defpackage.du3;
import defpackage.jt3;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.UndeclaredThrowableException;
import java.util.AbstractCollection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
class p extends AbstractCollection implements cu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f21255a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final jt3 f21256b;

    class a implements Iterator {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final du3 f21257a;

        a() throws TemplateModelException {
            this.f21257a = p.this.f21256b.iterator();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            try {
                return this.f21257a.hasNext();
            } catch (TemplateModelException e) {
                throw new UndeclaredThrowableException(e);
            }
        }

        @Override // java.util.Iterator
        public Object next() {
            try {
                return p.this.f21255a.c(this.f21257a.next());
            } catch (TemplateModelException e) {
                throw new UndeclaredThrowableException(e);
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            throw new UnsupportedOperationException();
        }
    }

    p(jt3 jt3Var, f fVar) {
        this.f21256b = jt3Var;
        this.f21255a = fVar;
    }

    @Override // defpackage.cu3
    public freemarker.template.l a() {
        return this.f21256b;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        try {
            return new a();
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public int size() {
        throw new UnsupportedOperationException();
    }
}
