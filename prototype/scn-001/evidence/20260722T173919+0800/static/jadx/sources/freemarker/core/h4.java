package freemarker.core;

import freemarker.template.SimpleNumber;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class h4 extends z {
    h4() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        try {
            return new SimpleNumber(environment.q().k(str));
        } catch (NumberFormatException unused) {
            throw NonNumericalException.newMalformedNumberException(this, str, environment);
        }
    }
}
