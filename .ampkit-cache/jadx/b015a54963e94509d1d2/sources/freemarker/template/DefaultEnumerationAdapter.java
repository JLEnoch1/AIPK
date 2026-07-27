package freemarker.template;

import defpackage.du3;
import defpackage.e5;
import defpackage.gu3;
import defpackage.jt3;
import defpackage.ol2;
import defpackage.rg4;
import java.io.Serializable;
import java.util.Enumeration;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultEnumerationAdapter extends m implements jt3, e5, rg4, gu3, Serializable {
    private final Enumeration<?> enumeration;
    private boolean enumerationOwnedBySomeone;

    private class b implements du3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f21308a;

        private b() {
        }

        private void a() throws TemplateModelException {
            if (DefaultEnumerationAdapter.this.enumerationOwnedBySomeone) {
                throw new TemplateModelException("This collection value wraps a java.util.Enumeration, thus it can be listed only once.");
            }
        }

        @Override // defpackage.du3
        public boolean hasNext() throws TemplateModelException {
            if (!this.f21308a) {
                a();
            }
            return DefaultEnumerationAdapter.this.enumeration.hasMoreElements();
        }

        @Override // defpackage.du3
        public l next() throws TemplateModelException {
            if (!this.f21308a) {
                a();
                DefaultEnumerationAdapter.this.enumerationOwnedBySomeone = true;
                this.f21308a = true;
            }
            if (!DefaultEnumerationAdapter.this.enumeration.hasMoreElements()) {
                throw new TemplateModelException("The collection has no more items.");
            }
            Object objNextElement = DefaultEnumerationAdapter.this.enumeration.nextElement();
            return objNextElement instanceof l ? (l) objNextElement : DefaultEnumerationAdapter.this.wrap(objNextElement);
        }
    }

    private DefaultEnumerationAdapter(Enumeration<?> enumeration, h hVar) {
        super(hVar);
        this.enumeration = enumeration;
    }

    public static DefaultEnumerationAdapter adapt(Enumeration<?> enumeration, h hVar) {
        return new DefaultEnumerationAdapter(enumeration, hVar);
    }

    @Override // defpackage.gu3
    public l getAPI() throws TemplateModelException {
        return ((ol2) getObjectWrapper()).a(this.enumeration);
    }

    @Override // defpackage.e5
    public Object getAdaptedObject(Class<?> cls) {
        return getWrappedObject();
    }

    @Override // defpackage.rg4
    public Object getWrappedObject() {
        return this.enumeration;
    }

    @Override // defpackage.jt3
    public du3 iterator() throws TemplateModelException {
        return new b();
    }
}
