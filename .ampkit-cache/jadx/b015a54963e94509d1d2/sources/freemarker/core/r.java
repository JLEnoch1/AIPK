package freemarker.core;

import defpackage.vt3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
abstract class r extends o {
    r() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof vt3) {
            return p0((vt3) lVarK, environment);
        }
        throw new NonExtendedHashException(this.g, lVarK, environment);
    }

    abstract freemarker.template.l p0(vt3 vt3Var, Environment environment) throws TemplateModelException, InvalidReferenceException;

    protected InvalidReferenceException q0(String str, freemarker.template.l lVar, Environment environment) {
        return environment.q2() ? InvalidReferenceException.FAST_INSTANCE : new InvalidReferenceException(new j8("The exteneded hash (of class ", lVar.getClass().getName(), ") has returned null for its \"", str, "\" property. This is maybe a bug. The extended hash was returned by this expression:").b(this.g), environment, this);
    }
}
