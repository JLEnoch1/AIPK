package freemarker.core;

import anetwork.channel.util.RequestConstant;
import defpackage.lu3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
abstract class b1 extends o {
    b1() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof lu3) {
            return p0(environment, lVarK);
        }
        if (lVarK instanceof freemarker.template.j) {
            return new SimpleScalar(((freemarker.template.j) lVarK).getAsBoolean() ? RequestConstant.TRUE : RequestConstant.FALSE);
        }
        throw new UnexpectedTypeException(this.g, lVarK, "number or boolean", new Class[]{lu3.class, freemarker.template.j.class}, environment);
    }

    protected abstract freemarker.template.l p0(Environment environment, freemarker.template.l lVar) throws TemplateModelException;
}
