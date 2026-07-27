package freemarker.template;

import defpackage.du3;
import defpackage.jt3;
import defpackage.ou3;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class SimpleSequence extends m implements ou3, Serializable {
    protected final List list;
    private List unwrappedList;

    private class SynchronizedSequence extends SimpleSequence {
        private SynchronizedSequence() {
        }

        @Override // freemarker.template.SimpleSequence
        public void add(Object obj) {
            synchronized (SimpleSequence.this) {
                SimpleSequence.this.add(obj);
            }
        }

        @Override // freemarker.template.SimpleSequence, defpackage.ou3
        public l get(int i) throws TemplateModelException {
            l lVar;
            synchronized (SimpleSequence.this) {
                lVar = SimpleSequence.this.get(i);
            }
            return lVar;
        }

        @Override // freemarker.template.SimpleSequence, defpackage.ou3
        public int size() {
            int size;
            synchronized (SimpleSequence.this) {
                size = SimpleSequence.this.size();
            }
            return size;
        }

        @Override // freemarker.template.SimpleSequence
        public List toList() throws TemplateModelException {
            List list;
            synchronized (SimpleSequence.this) {
                list = SimpleSequence.this.toList();
            }
            return list;
        }
    }

    @Deprecated
    public SimpleSequence() {
        this((h) null);
    }

    public void add(Object obj) {
        this.list.add(obj);
        this.unwrappedList = null;
    }

    @Override // defpackage.ou3
    public l get(int i) throws TemplateModelException {
        try {
            Object obj = this.list.get(i);
            if (obj instanceof l) {
                return (l) obj;
            }
            l lVarWrap = wrap(obj);
            this.list.set(i, lVarWrap);
            return lVarWrap;
        } catch (IndexOutOfBoundsException unused) {
            return null;
        }
    }

    @Override // defpackage.ou3
    public int size() {
        return this.list.size();
    }

    public SimpleSequence synchronizedWrapper() {
        return new SynchronizedSequence();
    }

    @Deprecated
    public List toList() throws TemplateModelException {
        if (this.unwrappedList == null) {
            Class<?> cls = this.list.getClass();
            try {
                List list = (List) cls.newInstance();
                freemarker.ext.beans.f fVarP = freemarker.ext.beans.f.p();
                for (int i = 0; i < this.list.size(); i++) {
                    Object objC = this.list.get(i);
                    if (objC instanceof l) {
                        objC = fVarP.c((l) objC);
                    }
                    list.add(objC);
                }
                this.unwrappedList = list;
            } catch (Exception e) {
                throw new TemplateModelException("Error instantiating an object of type " + cls.getName(), e);
            }
        }
        return this.unwrappedList;
    }

    public String toString() {
        return this.list.toString();
    }

    @Deprecated
    public SimpleSequence(int i) {
        this.list = new ArrayList(i);
    }

    @Deprecated
    public void add(boolean z) {
        add(z ? j.l0 : j.j0);
    }

    @Deprecated
    public SimpleSequence(Collection collection) {
        this(collection, (h) null);
    }

    public SimpleSequence(jt3 jt3Var) throws TemplateModelException {
        ArrayList arrayList = new ArrayList();
        du3 it = jt3Var.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.trimToSize();
        this.list = arrayList;
    }

    public SimpleSequence(h hVar) {
        super(hVar);
        this.list = new ArrayList();
    }

    public SimpleSequence(int i, h hVar) {
        super(hVar);
        this.list = new ArrayList(i);
    }

    public SimpleSequence(Collection collection, h hVar) {
        super(hVar);
        this.list = new ArrayList(collection);
    }
}
