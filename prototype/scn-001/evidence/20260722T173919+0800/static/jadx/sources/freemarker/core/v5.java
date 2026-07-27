package freemarker.core;

import defpackage.au3;
import defpackage.du3;
import defpackage.jt3;
import defpackage.ou3;
import freemarker.core.f5;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
abstract class v5 extends b0 {
    private f5 l;
    private a m;
    private boolean n;

    interface a {
        freemarker.template.l a(freemarker.template.l lVar, Environment environment) throws TemplateException;
    }

    private static class b implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final s6 f21174a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f5 f21175b;

        public b(s6 s6Var, f5 f5Var) {
            this.f21174a = s6Var;
            this.f21175b = f5Var;
        }

        @Override // freemarker.core.v5.a
        public freemarker.template.l a(freemarker.template.l lVar, Environment environment) throws TemplateException {
            return environment.r3(environment, this.f21174a, Collections.singletonList(new g5(lVar, this.f21175b)), this.f21175b);
        }
    }

    private static class c implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final r6 f21176a;

        public c(r6 r6Var) {
            this.f21176a = r6Var;
        }

        @Override // freemarker.core.v5.a
        public freemarker.template.l a(freemarker.template.l lVar, Environment environment) throws TemplateException {
            return this.f21176a.e0(lVar, environment);
        }
    }

    private static class d implements a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final au3 f21177a;

        public d(au3 au3Var) {
            this.f21177a = au3Var;
        }

        @Override // freemarker.core.v5.a
        public freemarker.template.l a(freemarker.template.l lVar, Environment environment) throws TemplateModelException {
            Object objExec = this.f21177a.exec(Collections.singletonList(lVar));
            return objExec instanceof freemarker.template.l ? (freemarker.template.l) objExec : environment.Y().b(objExec);
        }
    }

    v5() {
    }

    private a y0(Environment environment) throws TemplateException {
        a aVar = this.m;
        if (aVar != null) {
            return aVar;
        }
        freemarker.template.l lVarK = this.l.K(environment);
        if (lVarK instanceof au3) {
            return new d((au3) lVarK);
        }
        if (lVarK instanceof s6) {
            return new b((s6) lVarK, this.l);
        }
        throw new NonMethodException(this.l, lVarK, true, true, null, environment);
    }

    protected final boolean A0() {
        return this.n;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        du3 l6Var;
        boolean zD;
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof jt3) {
            l6Var = A0() ? new k6((jt3) lVarK) : ((jt3) lVarK).iterator();
            zD = lVarK instanceof e6 ? ((e6) lVarK).d() : lVarK instanceof ou3;
        } else {
            if (!(lVarK instanceof ou3)) {
                throw new NonSequenceOrCollectionException(this.g, lVarK, environment);
            }
            l6Var = new l6((ou3) lVarK);
            zD = true;
        }
        return x0(l6Var, lVarK, zD, y0(environment), environment);
    }

    @Override // freemarker.core.f5
    final void J() {
        this.n = true;
    }

    @Override // freemarker.core.o
    protected void o0(f5 f5Var) {
        super.o0(f5Var);
        f5Var.J();
    }

    @Override // freemarker.core.b0
    void p0(List<f5> list, Token token, Token token2) throws ParseException {
        if (list.size() != 1) {
            throw w0("requires exactly 1", token, token2);
        }
        f5 f5Var = list.get(0);
        this.l = f5Var;
        if (f5Var instanceof r6) {
            r6 r6Var = (r6) f5Var;
            q0(r6Var, 1);
            this.m = new c(r6Var);
        }
    }

    @Override // freemarker.core.b0
    protected void r0(f5 f5Var, String str, f5 f5Var2, f5.a aVar) {
        ((v5) f5Var).l = this.l.H(str, f5Var2, aVar);
    }

    @Override // freemarker.core.b0
    protected f5 s0(int i) {
        if (i == 0) {
            return this.l;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.b0
    protected List<f5> t0() {
        return Collections.singletonList(this.l);
    }

    @Override // freemarker.core.b0
    protected int u0() {
        return 1;
    }

    @Override // freemarker.core.b0
    protected final boolean v0() {
        return true;
    }

    protected abstract freemarker.template.l x0(du3 du3Var, freemarker.template.l lVar, boolean z, a aVar, Environment environment) throws TemplateException;

    protected f5 z0() {
        return this.l;
    }
}
