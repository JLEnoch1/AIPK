package freemarker.ext.beans;

import defpackage.cu3;
import defpackage.du3;
import defpackage.ut3;
import defpackage.vt3;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.UndeclaredThrowableException;
import java.util.AbstractMap;
import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
public class v extends AbstractMap implements cu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f21274a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ut3 f21275b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Set f21276c;

    class a extends AbstractSet {

        /* JADX INFO: renamed from: freemarker.ext.beans.v$a$a, reason: collision with other inner class name */
        class C0677a implements Iterator {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ du3 f21278a;

            /* JADX INFO: renamed from: freemarker.ext.beans.v$a$a$a, reason: collision with other inner class name */
            class C0678a implements Map.Entry {

                /* JADX INFO: renamed from: a, reason: collision with root package name */
                final /* synthetic */ Object f21280a;

                C0678a(Object obj) {
                    this.f21280a = obj;
                }

                @Override // java.util.Map.Entry
                public boolean equals(Object obj) {
                    if (!(obj instanceof Map.Entry)) {
                        return false;
                    }
                    Map.Entry entry = (Map.Entry) obj;
                    Object key = getKey();
                    Object key2 = entry.getKey();
                    if (key == key2 || (key != null && key.equals(key2))) {
                        Object value = getValue();
                        Object value2 = entry.getValue();
                        if (value == value2) {
                            return true;
                        }
                        if (value != null && value.equals(value2)) {
                            return true;
                        }
                    }
                    return false;
                }

                @Override // java.util.Map.Entry
                public Object getKey() {
                    return this.f21280a;
                }

                @Override // java.util.Map.Entry
                public Object getValue() {
                    return v.this.get(this.f21280a);
                }

                @Override // java.util.Map.Entry
                public int hashCode() {
                    Object value = getValue();
                    Object obj = this.f21280a;
                    return (obj == null ? 0 : obj.hashCode()) ^ (value != null ? value.hashCode() : 0);
                }

                @Override // java.util.Map.Entry
                public Object setValue(Object obj) {
                    throw new UnsupportedOperationException();
                }
            }

            C0677a(du3 du3Var) {
                this.f21278a = du3Var;
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                try {
                    return this.f21278a.hasNext();
                } catch (TemplateModelException e) {
                    throw new UndeclaredThrowableException(e);
                }
            }

            @Override // java.util.Iterator
            public Object next() {
                try {
                    return new C0678a(v.this.f21274a.c(this.f21278a.next()));
                } catch (TemplateModelException e) {
                    throw new UndeclaredThrowableException(e);
                }
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }
        }

        a() {
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
        public Iterator iterator() {
            try {
                return new C0677a(v.this.d().keys().iterator());
            } catch (TemplateModelException e) {
                throw new UndeclaredThrowableException(e);
            }
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
        public int size() {
            try {
                return v.this.d().size();
            } catch (TemplateModelException e) {
                throw new UndeclaredThrowableException(e);
            }
        }
    }

    v(ut3 ut3Var, f fVar) {
        this.f21275b = ut3Var;
        this.f21274a = fVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public vt3 d() {
        ut3 ut3Var = this.f21275b;
        if (ut3Var instanceof vt3) {
            return (vt3) ut3Var;
        }
        throw new UnsupportedOperationException("Operation supported only on TemplateHashModelEx. " + this.f21275b.getClass().getName() + " does not implement it though.");
    }

    @Override // defpackage.cu3
    public freemarker.template.l a() {
        return this.f21275b;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean containsKey(Object obj) {
        if (get(obj) != null) {
            return true;
        }
        return super.containsKey(obj);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Set entrySet() {
        Set set = this.f21276c;
        if (set != null) {
            return set;
        }
        a aVar = new a();
        this.f21276c = aVar;
        return aVar;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public Object get(Object obj) {
        try {
            return this.f21274a.c(this.f21275b.get(String.valueOf(obj)));
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public boolean isEmpty() {
        try {
            return this.f21275b.isEmpty();
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    @Override // java.util.AbstractMap, java.util.Map
    public int size() {
        try {
            return d().size();
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }
}
