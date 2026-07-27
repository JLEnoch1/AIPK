package freemarker.core;

import freemarker.core.i4;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class j4 extends o {
    j4() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        G(lVarK, environment);
        if (lVarK instanceof i4) {
            return ((i4) lVarK).d();
        }
        if (lVarK instanceof i4.d) {
            return ((i4.d) lVarK).f21084b;
        }
        throw new UnexpectedTypeException(this.g, lVarK, "regular expression matcher", new Class[]{i4.class, i4.d.class}, environment);
    }
}
