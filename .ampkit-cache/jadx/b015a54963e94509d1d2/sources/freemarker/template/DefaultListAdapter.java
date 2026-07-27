package freemarker.template;

import defpackage.du3;
import defpackage.e5;
import defpackage.gu3;
import defpackage.jt3;
import defpackage.ol2;
import defpackage.ou3;
import defpackage.rg4;
import defpackage.y83;
import java.io.Serializable;
import java.util.AbstractSequentialList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultListAdapter extends m implements ou3, e5, rg4, gu3, Serializable {
    protected final List list;

    private static class DefaultListAdapterWithCollectionSupport extends DefaultListAdapter implements jt3 {
        @Override // defpackage.jt3
        public du3 iterator() throws TemplateModelException {
            return new f(this.list.iterator(), getObjectWrapper());
        }

        private DefaultListAdapterWithCollectionSupport(List list, y83 y83Var) {
            super(list, y83Var);
        }
    }

    public static DefaultListAdapter adapt(List list, y83 y83Var) {
        return list instanceof AbstractSequentialList ? new DefaultListAdapterWithCollectionSupport(list, y83Var) : new DefaultListAdapter(list, y83Var);
    }

    @Override // defpackage.ou3
    public l get(int i) throws TemplateModelException {
        if (i < 0 || i >= this.list.size()) {
            return null;
        }
        return wrap(this.list.get(i));
    }

    @Override // defpackage.gu3
    public l getAPI() throws TemplateModelException {
        return ((ol2) getObjectWrapper()).a(this.list);
    }

    @Override // defpackage.e5
    public Object getAdaptedObject(Class cls) {
        return getWrappedObject();
    }

    @Override // defpackage.rg4
    public Object getWrappedObject() {
        return this.list;
    }

    @Override // defpackage.ou3
    public int size() throws TemplateModelException {
        return this.list.size();
    }

    private DefaultListAdapter(List list, y83 y83Var) {
        super(y83Var);
        this.list = list;
    }
}
