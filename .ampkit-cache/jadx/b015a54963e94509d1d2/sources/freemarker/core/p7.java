package freemarker.core;

import defpackage.du3;
import defpackage.ou3;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class p7 implements du3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ou3 f21150a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21151b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21152c = 0;

    p7(ou3 ou3Var) throws TemplateModelException {
        this.f21150a = ou3Var;
        this.f21151b = ou3Var.size();
    }

    @Override // defpackage.du3
    public boolean hasNext() {
        return this.f21152c < this.f21151b;
    }

    @Override // defpackage.du3
    public freemarker.template.l next() throws TemplateModelException {
        ou3 ou3Var = this.f21150a;
        int i = this.f21152c;
        this.f21152c = i + 1;
        return ou3Var.get(i);
    }
}
