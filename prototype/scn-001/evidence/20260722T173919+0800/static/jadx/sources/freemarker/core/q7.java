package freemarker.core;

import defpackage.du3;
import defpackage.jt3;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.NullArgumentException;

/* JADX INFO: loaded from: classes5.dex */
class q7 implements jt3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private du3 f21155a;

    q7(du3 du3Var) {
        NullArgumentException.check(du3Var);
        this.f21155a = du3Var;
    }

    protected du3 b() {
        return this.f21155a;
    }

    @Override // defpackage.jt3
    public du3 iterator() throws TemplateModelException {
        du3 du3Var = this.f21155a;
        if (du3Var == null) {
            throw new IllegalStateException("Can't return the iterator again, as this TemplateCollectionModel can only be iterated once.");
        }
        this.f21155a = null;
        return du3Var;
    }
}
