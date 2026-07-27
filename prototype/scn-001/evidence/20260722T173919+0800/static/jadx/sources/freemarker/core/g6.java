package freemarker.core;

import defpackage.du3;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
final class g6 extends f6 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f21061c;

    g6(du3 du3Var, int i, boolean z) {
        super(du3Var, z);
        this.f21061c = i;
    }

    @Override // freemarker.core.e6
    protected e6 e() {
        return new g6(b(), this.f21061c, true);
    }

    @Override // defpackage.kt3
    public boolean isEmpty() {
        return this.f21061c == 0;
    }

    @Override // defpackage.kt3
    public int size() throws TemplateModelException {
        return this.f21061c;
    }
}
