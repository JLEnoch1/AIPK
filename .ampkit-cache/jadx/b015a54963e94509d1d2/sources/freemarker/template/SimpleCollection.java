package freemarker.template;

import defpackage.du3;
import defpackage.jt3;
import java.io.Serializable;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleCollection extends m implements jt3, Serializable {
    private final Iterable iterable;
    private final Iterator iterator;
    private boolean iteratorOwned;

    private class a implements du3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Iterator f21312a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f21313b;

        a(Iterator it, boolean z) {
            this.f21312a = it;
            this.f21313b = z;
        }

        private void a() throws TemplateModelException {
            if (SimpleCollection.this.iteratorOwned) {
                throw new TemplateModelException("This collection value wraps a java.util.Iterator, thus it can be listed only once.");
            }
        }

        @Override // defpackage.du3
        public boolean hasNext() throws TemplateModelException {
            if (!this.f21313b) {
                synchronized (SimpleCollection.this) {
                    a();
                }
            }
            return this.f21312a.hasNext();
        }

        @Override // defpackage.du3
        public l next() throws TemplateModelException {
            if (!this.f21313b) {
                synchronized (SimpleCollection.this) {
                    a();
                    SimpleCollection.this.iteratorOwned = true;
                    this.f21313b = true;
                }
            }
            if (!this.f21312a.hasNext()) {
                throw new TemplateModelException("The collection has no more items.");
            }
            Object next = this.f21312a.next();
            return next instanceof l ? (l) next : SimpleCollection.this.wrap(next);
        }
    }

    @Deprecated
    public SimpleCollection(Iterator it) {
        this.iterator = it;
        this.iterable = null;
    }

    @Override // defpackage.jt3
    public du3 iterator() {
        Iterator it = this.iterator;
        return it != null ? new a(it, false) : new a(this.iterable.iterator(), true);
    }

    @Deprecated
    public SimpleCollection(Iterable iterable) {
        this.iterable = iterable;
        this.iterator = null;
    }

    @Deprecated
    public SimpleCollection(Collection collection) {
        this((Iterable) collection);
    }

    public SimpleCollection(Collection collection, h hVar) {
        this((Iterable) collection, hVar);
    }

    public SimpleCollection(Iterator it, h hVar) {
        super(hVar);
        this.iterator = it;
        this.iterable = null;
    }

    public SimpleCollection(Iterable iterable, h hVar) {
        super(hVar);
        this.iterable = iterable;
        this.iterator = null;
    }
}
