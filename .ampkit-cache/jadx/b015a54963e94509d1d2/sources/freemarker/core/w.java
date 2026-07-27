package freemarker.core;

import defpackage.iu3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class w extends o {
    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof iu3) {
            return p0((iu3) lVarK, environment);
        }
        throw new NonExtendedNodeException(this.g, lVarK, environment);
    }

    @Override // freemarker.core.o, freemarker.core.z7
    public /* bridge */ /* synthetic */ String n() {
        return super.n();
    }

    abstract freemarker.template.l p0(iu3 iu3Var, Environment environment) throws TemplateModelException;
}
