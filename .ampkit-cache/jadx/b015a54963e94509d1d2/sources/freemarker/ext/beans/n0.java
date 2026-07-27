package freemarker.ext.beans;

import defpackage.cu3;
import defpackage.ou3;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.UndeclaredThrowableException;
import java.util.AbstractList;

/* JADX INFO: loaded from: classes5.dex */
class n0 extends AbstractList implements cu3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f f21250a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ou3 f21251b;

    n0(ou3 ou3Var, f fVar) {
        this.f21251b = ou3Var;
        this.f21250a = fVar;
    }

    @Override // defpackage.cu3
    public freemarker.template.l a() {
        return this.f21251b;
    }

    public ou3 c() {
        return this.f21251b;
    }

    @Override // java.util.AbstractList, java.util.List
    public Object get(int i) {
        try {
            return this.f21250a.c(this.f21251b.get(i));
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        try {
            return this.f21251b.size();
        } catch (TemplateModelException e) {
            throw new UndeclaredThrowableException(e);
        }
    }
}
