package freemarker.template;

import defpackage.du3;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
class f implements du3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator<?> f21322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f21323b;

    f(Iterator<?> it, h hVar) {
        this.f21322a = it;
        this.f21323b = hVar;
    }

    @Override // defpackage.du3
    public boolean hasNext() throws TemplateModelException {
        return this.f21322a.hasNext();
    }

    @Override // defpackage.du3
    public l next() throws TemplateModelException {
        try {
            return this.f21323b.b(this.f21322a.next());
        } catch (NoSuchElementException e) {
            throw new TemplateModelException("The collection has no more items.", (Exception) e);
        }
    }
}
