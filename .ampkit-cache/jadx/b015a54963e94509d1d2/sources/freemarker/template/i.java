package freemarker.template;

import defpackage.ut3;

/* JADX INFO: loaded from: classes5.dex */
public class i extends b {
    static final i H = new i();

    @Deprecated
    public i() {
    }

    @Override // freemarker.template.b
    protected l T(Object obj) throws TemplateModelException {
        throw new TemplateModelException("SimpleObjectWrapper deliberately won't wrap this type: " + obj.getClass().getName());
    }

    @Override // freemarker.ext.beans.f, defpackage.ol2
    public ut3 a(Object obj) throws TemplateModelException {
        throw new TemplateModelException("SimpleObjectWrapper deliberately doesn't allow ?api.");
    }
}
