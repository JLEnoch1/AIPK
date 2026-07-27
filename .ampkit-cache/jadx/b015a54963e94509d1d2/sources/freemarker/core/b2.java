package freemarker.core;

import defpackage.hu3;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class b2 extends v {
    b2() {
    }

    @Override // freemarker.core.v
    freemarker.template.l p0(hu3 hu3Var, Environment environment) throws TemplateModelException {
        BuiltInsForNodes$AncestorSequence builtInsForNodes$AncestorSequence = new BuiltInsForNodes$AncestorSequence(environment);
        for (hu3 parentNode = hu3Var.getParentNode(); parentNode != null; parentNode = parentNode.getParentNode()) {
            builtInsForNodes$AncestorSequence.add(parentNode);
        }
        return builtInsForNodes$AncestorSequence;
    }
}
