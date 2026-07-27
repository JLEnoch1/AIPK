package freemarker.ext.beans;

import defpackage.bu3;
import defpackage.ou3;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateModelException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class h0 implements bu3, ou3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f21229a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g0 f21230b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final f f21231c;

    h0(Object obj, g0 g0Var, f fVar) {
        this.f21229a = obj;
        this.f21230b = g0Var;
        this.f21231c = fVar;
    }

    @Override // defpackage.bu3, defpackage.au3
    public Object exec(List list) throws TemplateModelException {
        a0 a0VarG = this.f21230b.g(list, this.f21231c);
        try {
            return a0VarG.c(this.f21231c, this.f21229a);
        } catch (Exception e) {
            if (e instanceof TemplateModelException) {
                throw ((TemplateModelException) e);
            }
            throw z0.k(this.f21229a, a0VarG.a(), e);
        }
    }

    @Override // defpackage.ou3
    public freemarker.template.l get(int i) throws TemplateModelException {
        return (freemarker.template.l) exec(Collections.singletonList(new SimpleNumber(Integer.valueOf(i))));
    }

    @Override // defpackage.ou3
    public int size() throws TemplateModelException {
        throw new TemplateModelException("?size is unsupported for " + getClass().getName());
    }
}
