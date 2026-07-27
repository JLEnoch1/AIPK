package freemarker.core;

import defpackage.jt3;
import defpackage.ou3;
import defpackage.vt3;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class n0 extends r {
    n0() {
    }

    @Override // freemarker.core.r
    freemarker.template.l p0(vt3 vt3Var, Environment environment) throws TemplateModelException, InvalidReferenceException {
        jt3 jt3VarValues = vt3Var.values();
        if (jt3VarValues != null) {
            return jt3VarValues instanceof ou3 ? jt3VarValues : new CollectionAndSequence(jt3VarValues);
        }
        throw q0("values", vt3Var, environment);
    }
}
