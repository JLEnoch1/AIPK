package freemarker.core;

import defpackage.du3;
import defpackage.jt3;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class k6 implements du3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final jt3 f21107a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private du3 f21108b;

    public k6(jt3 jt3Var) {
        this.f21107a = jt3Var;
    }

    private void a() throws TemplateModelException {
        if (this.f21108b == null) {
            this.f21108b = this.f21107a.iterator();
        }
    }

    @Override // defpackage.du3
    public boolean hasNext() throws TemplateModelException {
        a();
        return this.f21108b.hasNext();
    }

    @Override // defpackage.du3
    public freemarker.template.l next() throws TemplateModelException {
        a();
        return this.f21108b.next();
    }
}
