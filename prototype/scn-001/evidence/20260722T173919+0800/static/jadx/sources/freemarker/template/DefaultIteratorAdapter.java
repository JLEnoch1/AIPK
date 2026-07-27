package freemarker.template;

import defpackage.du3;
import defpackage.e5;
import defpackage.gu3;
import defpackage.jt3;
import defpackage.ol2;
import defpackage.rg4;
import java.io.Serializable;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultIteratorAdapter extends m implements jt3, e5, rg4, gu3, Serializable {
    private final Iterator iterator;
    private boolean iteratorOwnedBySomeone;

    private class b implements du3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21310a;

        private b() {
        }

        private void a() throws TemplateModelException {
            if (DefaultIteratorAdapter.this.iteratorOwnedBySomeone) {
                throw new TemplateModelException("This collection value wraps a java.util.Iterator, thus it can be listed only once.");
            }
        }

        @Override // defpackage.du3
        public boolean hasNext() throws TemplateModelException {
            if (!this.f21310a) {
                a();
            }
            return DefaultIteratorAdapter.this.iterator.hasNext();
        }

        @Override // defpackage.du3
        public l next() throws TemplateModelException {
            if (!this.f21310a) {
                a();
                DefaultIteratorAdapter.this.iteratorOwnedBySomeone = true;
                this.f21310a = true;
            }
            if (!DefaultIteratorAdapter.this.iterator.hasNext()) {
                throw new TemplateModelException("The collection has no more items.");
            }
            Object next = DefaultIteratorAdapter.this.iterator.next();
            return next instanceof l ? (l) next : DefaultIteratorAdapter.this.wrap(next);
        }
    }

    private DefaultIteratorAdapter(Iterator it, h hVar) {
        super(hVar);
        this.iterator = it;
    }

    public static DefaultIteratorAdapter adapt(Iterator it, h hVar) {
        return new DefaultIteratorAdapter(it, hVar);
    }

    @Override // defpackage.gu3
    public l getAPI() throws TemplateModelException {
        return ((ol2) getObjectWrapper()).a(this.iterator);
    }

    @Override // defpackage.e5
    public Object getAdaptedObject(Class cls) {
        return getWrappedObject();
    }

    @Override // defpackage.rg4
    public Object getWrappedObject() {
        return this.iterator;
    }

    @Override // defpackage.jt3
    public du3 iterator() throws TemplateModelException {
        return new b();
    }
}
