package freemarker.core;

import defpackage.ou3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
abstract class y extends o {
    y() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof ou3) {
            return p0((ou3) lVarK);
        }
        throw new NonSequenceException(this.g, lVarK, environment);
    }

    abstract freemarker.template.l p0(ou3 ou3Var) throws TemplateModelException;
}
