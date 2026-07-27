package freemarker.core;

import anetwork.channel.util.RequestConstant;
import defpackage.fj4;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class f4 extends z {
    f4() {
    }

    @Override // freemarker.core.z
    freemarker.template.l p0(String str, Environment environment) throws TemplateException {
        boolean z = true;
        if (!str.equals(RequestConstant.TRUE)) {
            if (str.equals(RequestConstant.FALSE)) {
                z = false;
            } else if (!str.equals(environment.j0())) {
                if (!str.equals(environment.M())) {
                    throw new _MiscTemplateException(this, environment, "Can't convert this string to boolean: ", new fj4(str));
                }
                z = false;
            }
        }
        return z ? freemarker.template.j.l0 : freemarker.template.j.j0;
    }
}
