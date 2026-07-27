package freemarker.core;

import defpackage.au3;
import defpackage.hu3;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class BuiltInsForNodes$AncestorSequence extends SimpleSequence implements au3 {
    private Environment env;

    BuiltInsForNodes$AncestorSequence(Environment environment) {
        this.env = environment;
    }

    @Override // defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        if (list == null || list.isEmpty()) {
            return this;
        }
        BuiltInsForNodes$AncestorSequence builtInsForNodes$AncestorSequence = new BuiltInsForNodes$AncestorSequence(this.env);
        for (int i = 0; i < size(); i++) {
            hu3 hu3Var = (hu3) get(i);
            String nodeName = hu3Var.getNodeName();
            String strL = hu3Var.l();
            if (strL != null) {
                int i2 = 0;
                while (true) {
                    if (i2 >= list.size()) {
                        break;
                    }
                    if (freemarker.ext.dom.m.a((String) list.get(i2), nodeName, strL, this.env)) {
                        builtInsForNodes$AncestorSequence.add(hu3Var);
                        break;
                    }
                    i2++;
                }
            } else if (list.contains(nodeName)) {
                builtInsForNodes$AncestorSequence.add(hu3Var);
            }
        }
        return builtInsForNodes$AncestorSequence;
    }
}
