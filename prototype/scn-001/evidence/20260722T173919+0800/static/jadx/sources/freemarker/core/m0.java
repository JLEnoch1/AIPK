package freemarker.core;

import defpackage.jt3;
import defpackage.ou3;
import defpackage.vt3;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class m0 extends r {
    m0() {
    }

    @Override // freemarker.core.r
    freemarker.template.l p0(vt3 vt3Var, Environment environment) throws TemplateModelException, InvalidReferenceException {
        jt3 jt3VarKeys = vt3Var.keys();
        if (jt3VarKeys != null) {
            return jt3VarKeys instanceof ou3 ? jt3VarKeys : new CollectionAndSequence(jt3VarKeys);
        }
        throw q0("keys", vt3Var, environment);
    }
}
