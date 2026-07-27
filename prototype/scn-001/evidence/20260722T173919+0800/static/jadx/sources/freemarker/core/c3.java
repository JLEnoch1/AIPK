package freemarker.core;

import freemarker.template.SimpleNumber;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class c3 extends z {
    c3() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        return new SimpleNumber(str.length());
    }
}
