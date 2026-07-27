package freemarker.core;

import defpackage.du3;
import defpackage.jt3;
import defpackage.lu3;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.ut3;
import defpackage.vt3;
import defpackage.zt3;
import freemarker.core.f5;
import freemarker.template.SimpleNumber;
import freemarker.template.SimpleScalar;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes5.dex */
final class a extends f5 {
    private final f5 g;
    private final f5 h;

    /* JADX INFO: renamed from: freemarker.core.a$a, reason: collision with other inner class name */
    private static class C0671a implements ut3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final ut3 f21003a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        protected final ut3 f21004b;

        C0671a(ut3 ut3Var, ut3 ut3Var2) {
            this.f21003a = ut3Var;
            this.f21004b = ut3Var2;
        }

        @Override // defpackage.ut3
        public freemarker.template.l get(String str) throws TemplateModelException {
            freemarker.template.l lVar = this.f21004b.get(str);
            return lVar != null ? lVar : this.f21003a.get(str);
        }

        @Override // defpackage.ut3
        public boolean isEmpty() throws TemplateModelException {
            return this.f21003a.isEmpty() && this.f21004b.isEmpty();
        }
    }

    private static final class b extends C0671a implements vt3 {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private CollectionAndSequence f21005c;
        private CollectionAndSequence d;

        b(vt3 vt3Var, vt3 vt3Var2) {
            super(vt3Var, vt3Var2);
        }

        private static void b(Set set, SimpleSequence simpleSequence, vt3 vt3Var) throws TemplateModelException {
            du3 it = vt3Var.keys().iterator();
            while (it.hasNext()) {
                nu3 nu3Var = (nu3) it.next();
                if (set.add(nu3Var.getAsString())) {
                    simpleSequence.add(nu3Var);
                }
            }
        }

        private void d() throws TemplateModelException {
            if (this.f21005c == null) {
                HashSet hashSet = new HashSet();
                SimpleSequence simpleSequence = new SimpleSequence(32);
                b(hashSet, simpleSequence, (vt3) this.f21003a);
                b(hashSet, simpleSequence, (vt3) this.f21004b);
                this.f21005c = new CollectionAndSequence(simpleSequence);
            }
        }

        private void e() throws TemplateModelException {
            if (this.d == null) {
                SimpleSequence simpleSequence = new SimpleSequence(size());
                int size = this.f21005c.size();
                for (int i = 0; i < size; i++) {
                    simpleSequence.add(get(((nu3) this.f21005c.get(i)).getAsString()));
                }
                this.d = new CollectionAndSequence(simpleSequence);
            }
        }

        @Override // defpackage.vt3
        public jt3 keys() throws TemplateModelException {
            d();
            return this.f21005c;
        }

        @Override // defpackage.vt3
        public int size() throws TemplateModelException {
            d();
            return this.f21005c.size();
        }

        @Override // defpackage.vt3
        public jt3 values() throws TemplateModelException {
            e();
            return this.d;
        }
    }

    private static final class c implements ou3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final ou3 f21006a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ou3 f21007b;

        c(ou3 ou3Var, ou3 ou3Var2) {
            this.f21006a = ou3Var;
            this.f21007b = ou3Var2;
        }

        @Override // defpackage.ou3
        public freemarker.template.l get(int i) throws TemplateModelException {
            int size = this.f21006a.size();
            return i < size ? this.f21006a.get(i) : this.f21007b.get(i - size);
        }

        @Override // defpackage.ou3
        public int size() throws TemplateModelException {
            return this.f21006a.size() + this.f21007b.size();
        }
    }

    a(f5 f5Var, f5 f5Var2) {
        this.g = f5Var;
        this.h = f5Var2;
    }

    static freemarker.template.l d0(Environment environment, z7 z7Var, f5 f5Var, freemarker.template.l lVar, f5 f5Var2, freemarker.template.l lVar2) throws TemplateException {
        if ((lVar instanceof lu3) && (lVar2 instanceof lu3)) {
            return e0(environment, z7Var, d5.p((lu3) lVar, f5Var), d5.p((lu3) lVar2, f5Var2));
        }
        if ((lVar instanceof ou3) && (lVar2 instanceof ou3)) {
            return new c((ou3) lVar, (ou3) lVar2);
        }
        boolean z = (lVar instanceof ut3) && (lVar2 instanceof ut3);
        try {
            Object objF = d5.f(lVar, f5Var, z, null, environment);
            if (objF == null) {
                return f0(lVar, lVar2);
            }
            Object objF2 = d5.f(lVar2, f5Var2, z, null, environment);
            if (objF2 == null) {
                return f0(lVar, lVar2);
            }
            if (!(objF instanceof String)) {
                zt3 zt3Var = (zt3) objF;
                return objF2 instanceof String ? d5.k(z7Var, zt3Var, zt3Var.f().h((String) objF2)) : d5.k(z7Var, zt3Var, (zt3) objF2);
            }
            if (objF2 instanceof String) {
                return new SimpleScalar(((String) objF).concat((String) objF2));
            }
            zt3 zt3Var2 = (zt3) objF2;
            return d5.k(z7Var, zt3Var2.f().h((String) objF), zt3Var2);
        } catch (NonStringOrTemplateOutputException e) {
            if (z) {
                return f0(lVar, lVar2);
            }
            throw e;
        }
    }

    static freemarker.template.l e0(Environment environment, z7 z7Var, Number number, Number number2) throws TemplateException {
        return new SimpleNumber(d5.m(environment, z7Var).c(number, number2));
    }

    private static freemarker.template.l f0(freemarker.template.l lVar, freemarker.template.l lVar2) throws TemplateModelException {
        if (!(lVar instanceof vt3) || !(lVar2 instanceof vt3)) {
            return new C0671a((ut3) lVar, (ut3) lVar2);
        }
        vt3 vt3Var = (vt3) lVar;
        vt3 vt3Var2 = (vt3) lVar2;
        return vt3Var.size() == 0 ? vt3Var2 : vt3Var2.size() == 0 ? vt3Var : new b(vt3Var, vt3Var2);
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        f5 f5Var = this.g;
        freemarker.template.l lVarK = f5Var.K(environment);
        f5 f5Var2 = this.h;
        return d0(environment, this, f5Var, lVarK, f5Var2, f5Var2.K(environment));
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new a(this.g.H(str, f5Var, aVar), this.h.H(str, f5Var, aVar));
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return this.f != null || (this.g.Y() && this.h.Y());
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.g.n() + " + " + this.h.n();
    }

    @Override // freemarker.core.z7
    String q() {
        return "+";
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        return h7.a(i);
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        return i == 0 ? this.g : this.h;
    }
}
