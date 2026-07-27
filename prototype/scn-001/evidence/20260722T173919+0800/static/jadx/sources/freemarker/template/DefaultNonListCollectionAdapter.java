package freemarker.template;

import defpackage.du3;
import defpackage.e5;
import defpackage.gu3;
import defpackage.hj4;
import defpackage.kt3;
import defpackage.nl2;
import defpackage.ol2;
import defpackage.rg4;
import freemarker.core._TemplateModelException;
import java.io.Serializable;
import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultNonListCollectionAdapter extends m implements kt3, e5, rg4, gu3, Serializable {
    private final Collection collection;

    private DefaultNonListCollectionAdapter(Collection collection, ol2 ol2Var) {
        super(ol2Var);
        this.collection = collection;
    }

    public static DefaultNonListCollectionAdapter adapt(Collection collection, ol2 ol2Var) {
        return new DefaultNonListCollectionAdapter(collection, ol2Var);
    }

    public boolean contains(l lVar) throws TemplateModelException {
        Object objC = ((nl2) getObjectWrapper()).c(lVar);
        try {
            return this.collection.contains(objC);
        } catch (ClassCastException e) {
            Object[] objArr = new Object[3];
            objArr[0] = "Failed to check if the collection contains the item. Probably the item's Java type, ";
            objArr[1] = objC != null ? new hj4(objC.getClass()) : "Null";
            objArr[2] = ", doesn't match the type of (some of) the collection items; see cause exception.";
            throw new _TemplateModelException(e, objArr);
        }
    }

    @Override // defpackage.gu3
    public l getAPI() throws TemplateModelException {
        return ((ol2) getObjectWrapper()).a(this.collection);
    }

    @Override // defpackage.e5
    public Object getAdaptedObject(Class cls) {
        return getWrappedObject();
    }

    @Override // defpackage.rg4
    public Object getWrappedObject() {
        return this.collection;
    }

    @Override // defpackage.kt3
    public boolean isEmpty() {
        return this.collection.isEmpty();
    }

    @Override // defpackage.jt3
    public du3 iterator() throws TemplateModelException {
        return new f(this.collection.iterator(), getObjectWrapper());
    }

    @Override // defpackage.kt3
    public int size() {
        return this.collection.size();
    }
}
