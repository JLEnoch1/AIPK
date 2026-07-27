package freemarker.template;

import defpackage.du3;
import defpackage.e5;
import defpackage.gu3;
import defpackage.jt3;
import defpackage.ol2;
import defpackage.rg4;
import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultIterableAdapter extends m implements jt3, e5, rg4, gu3, Serializable {
    private final Iterable<?> iterable;

    private DefaultIterableAdapter(Iterable<?> iterable, ol2 ol2Var) {
        super(ol2Var);
        this.iterable = iterable;
    }

    public static DefaultIterableAdapter adapt(Iterable<?> iterable, ol2 ol2Var) {
        return new DefaultIterableAdapter(iterable, ol2Var);
    }

    @Override // defpackage.gu3
    public l getAPI() throws TemplateModelException {
        return ((ol2) getObjectWrapper()).a(this.iterable);
    }

    @Override // defpackage.e5
    public Object getAdaptedObject(Class cls) {
        return getWrappedObject();
    }

    @Override // defpackage.rg4
    public Object getWrappedObject() {
        return this.iterable;
    }

    @Override // defpackage.jt3
    public du3 iterator() throws TemplateModelException {
        return new f(this.iterable.iterator(), getObjectWrapper());
    }
}
