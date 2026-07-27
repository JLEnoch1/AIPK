package freemarker.core;

import defpackage.du3;
import defpackage.ou3;
import freemarker.template.TemplateModelException;

/* JADX INFO: loaded from: classes5.dex */
class l6 implements du3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ou3 f21120a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f21121b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21122c = 0;

    l6(ou3 ou3Var) throws TemplateModelException {
        this.f21120a = ou3Var;
    }

    @Override // defpackage.du3
    public boolean hasNext() {
        if (this.f21121b == null) {
            try {
                this.f21121b = Integer.valueOf(this.f21120a.size());
            } catch (TemplateModelException e) {
                throw new RuntimeException("Error when getting sequence size", e);
            }
        }
        return this.f21122c < this.f21121b.intValue();
    }

    @Override // defpackage.du3
    public freemarker.template.l next() throws TemplateModelException {
        ou3 ou3Var = this.f21120a;
        int i = this.f21122c;
        this.f21122c = i + 1;
        return ou3Var.get(i);
    }
}
