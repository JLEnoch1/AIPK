package freemarker.core;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class j0 extends h0 {
    j0() {
        super();
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        return p0(environment) == null ? freemarker.template.j.j0 : freemarker.template.j.l0;
    }

    @Override // freemarker.core.f5
    boolean O(Environment environment) throws TemplateException {
        return F(environment) == freemarker.template.j.l0;
    }
}
