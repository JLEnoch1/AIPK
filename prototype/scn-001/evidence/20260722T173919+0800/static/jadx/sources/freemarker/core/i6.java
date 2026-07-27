package freemarker.core;

import defpackage.du3;
import defpackage.ou3;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: loaded from: classes5.dex */
class i6 extends f6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ou3 f21088c;

    public i6(du3 du3Var, ou3 ou3Var) {
        super(du3Var, true);
        NullArgumentException.check(ou3Var);
        this.f21088c = ou3Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // freemarker.core.e6
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public i6 e() {
        return this;
    }

    @Override // defpackage.kt3
    public boolean isEmpty() throws TemplateModelException {
        return this.f21088c.size() == 0;
    }

    @Override // defpackage.kt3
    public int size() throws TemplateModelException {
        return this.f21088c.size();
    }
}
