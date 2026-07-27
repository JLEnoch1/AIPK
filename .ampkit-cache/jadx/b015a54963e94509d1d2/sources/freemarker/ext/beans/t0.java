package freemarker.ext.beans;

import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class t0 extends l {
    t0(f fVar) {
        super(fVar);
    }

    @Override // freemarker.ext.beans.l
    protected freemarker.template.l d(Class cls) throws TemplateModelException {
        return new s0(cls, g());
    }
}
