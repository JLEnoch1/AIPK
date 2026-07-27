package freemarker.core;

import defpackage.du3;
import defpackage.kt3;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: loaded from: classes5.dex */
class h6 extends f6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final kt3 f21064c;

    public h6(du3 du3Var, kt3 kt3Var, boolean z) {
        super(du3Var, z);
        NullArgumentException.check(kt3Var);
        this.f21064c = kt3Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // freemarker.core.e6
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public h6 e() {
        return new h6(b(), this.f21064c, true);
    }

    @Override // defpackage.kt3
    public boolean isEmpty() throws TemplateModelException {
        return this.f21064c.isEmpty();
    }

    @Override // defpackage.kt3
    public int size() throws TemplateModelException {
        return this.f21064c.size();
    }
}
