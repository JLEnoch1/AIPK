package freemarker.core;

import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class y1 extends o {
    y1() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof s6) {
            return environment.C2((s6) lVarK);
        }
        throw new UnexpectedTypeException(this.g, lVarK, "macro or function", new Class[]{s6.class}, environment);
    }
}
