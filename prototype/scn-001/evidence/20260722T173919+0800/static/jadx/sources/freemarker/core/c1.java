package freemarker.core;

import defpackage.gu3;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class c1 extends o {
    c1() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        if (!environment.r0()) {
            throw new _MiscTemplateException(this, "Can't use ?api, because the \"", "api_builtin_enabled", "\" configuration setting is false. Think twice before you set it to true though. Especially, it shouldn't abused for modifying Map-s and Collection-s.");
        }
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof gu3) {
            return ((gu3) lVarK).getAPI();
        }
        this.g.G(lVarK, environment);
        throw new APINotSupportedTemplateException(environment, this.g, lVarK);
    }
}
