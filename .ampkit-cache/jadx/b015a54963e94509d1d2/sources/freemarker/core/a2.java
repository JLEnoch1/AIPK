package freemarker.core;

import defpackage.au3;
import defpackage.ju3;
import defpackage.lu3;
import defpackage.nt3;
import defpackage.nu3;
import defpackage.pt3;
import defpackage.ut3;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class a2 extends o {

    private class a implements nu3, au3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final freemarker.template.j f21008a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Environment f21009b;

        a(freemarker.template.j jVar, Environment environment) {
            this.f21008a = jVar;
            this.f21009b = environment;
        }

        @Override // defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            a2.this.f0(list, 2);
            return new SimpleScalar((String) list.get(!this.f21008a.getAsBoolean() ? 1 : 0));
        }

        @Override // defpackage.nu3
        public String getAsString() throws TemplateModelException {
            freemarker.template.j jVar = this.f21008a;
            if (jVar instanceof nu3) {
                return ((nu3) jVar).getAsString();
            }
            try {
                return this.f21009b.e(jVar.getAsBoolean(), true);
            } catch (TemplateException e) {
                throw new TemplateModelException((Exception) e);
            }
        }
    }

    private class b implements nu3, ut3, au3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final pt3 f21011a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Environment f21012b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final nt3 f21013c;
        private String d;

        /* JADX WARN: Multi-variable type inference failed */
        b(pt3 pt3Var, Environment environment) throws TemplateException {
            this.f21011a = pt3Var;
            this.f21012b = environment;
            int i = pt3Var.i();
            this.f21013c = i == 0 ? null : environment.P2(i, d5.o(pt3Var, a2.this.g).getClass(), a2.this.g, true);
        }

        private freemarker.template.l b(String str) throws TemplateModelException {
            try {
                Environment environment = this.f21012b;
                pt3 pt3Var = this.f21011a;
                a2 a2Var = a2.this;
                return new SimpleScalar(environment.Y1(pt3Var, str, a2Var.g, a2Var, true));
            } catch (TemplateException e) {
                throw i8.d("Failed to format value", e);
            }
        }

        @Override // defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            a2.this.f0(list, 1);
            return b((String) list.get(0));
        }

        @Override // defpackage.ut3
        public freemarker.template.l get(String str) throws TemplateModelException {
            return b(str);
        }

        @Override // defpackage.nu3
        public String getAsString() throws TemplateModelException {
            if (this.d == null) {
                nt3 nt3Var = this.f21013c;
                if (nt3Var == null) {
                    if (this.f21011a.i() == 0) {
                        throw k8.n(a2.this.g, null);
                    }
                    throw new BugException();
                }
                try {
                    this.d = d5.b(nt3Var.c(this.f21011a));
                } catch (TemplateValueFormatException e) {
                    try {
                        throw k8.l(this.f21013c, a2.this.g, e, true);
                    } catch (TemplateException e2) {
                        throw i8.d("Failed to format date/time/datetime", e2);
                    }
                }
            }
            return this.d;
        }

        @Override // defpackage.ut3
        public boolean isEmpty() {
            return false;
        }
    }

    private class c implements nu3, ut3, au3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final lu3 f21014a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Number f21015b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Environment f21016c;
        private final ju3 d;
        private String e;

        c(lu3 lu3Var, Environment environment) throws TemplateException {
            this.f21016c = environment;
            this.f21014a = lu3Var;
            this.f21015b = d5.p(lu3Var, a2.this.g);
            try {
                this.d = environment.b3(a2.this, true);
            } catch (TemplateException e) {
                throw i8.d("Failed to get default number format", e);
            }
        }

        @Override // defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            a2.this.f0(list, 1);
            return get((String) list.get(0));
        }

        @Override // defpackage.ut3
        public freemarker.template.l get(String str) throws TemplateModelException {
            try {
                ju3 ju3VarD3 = this.f21016c.d3(str, a2.this, true);
                try {
                    return new SimpleScalar(ju3VarD3 instanceof i ? this.f21016c.b2(this.f21015b, (i) ju3VarD3, a2.this.g) : this.f21016c.Z1(this.f21014a, ju3VarD3, a2.this.g, true));
                } catch (TemplateException e) {
                    throw i8.d("Failed to format number", e);
                }
            } catch (TemplateException e2) {
                throw i8.d("Failed to get number format", e2);
            }
        }

        @Override // defpackage.nu3
        public String getAsString() throws TemplateModelException {
            if (this.e == null) {
                try {
                    ju3 ju3Var = this.d;
                    if (ju3Var instanceof i) {
                        this.e = this.f21016c.b2(this.f21015b, (i) ju3Var, a2.this.g);
                    } else {
                        this.e = this.f21016c.Z1(this.f21014a, ju3Var, a2.this.g, true);
                    }
                } catch (TemplateException e) {
                    throw i8.d("Failed to format number", e);
                }
            }
            return this.e;
        }

        @Override // defpackage.ut3
        public boolean isEmpty() {
            return false;
        }
    }

    a2() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (lVarK instanceof lu3) {
            return new c((lu3) lVarK, environment);
        }
        if (lVarK instanceof pt3) {
            return new b((pt3) lVarK, environment);
        }
        if (lVarK instanceof SimpleScalar) {
            return lVarK;
        }
        if (lVarK instanceof freemarker.template.j) {
            return new a((freemarker.template.j) lVarK, environment);
        }
        if (lVarK instanceof nu3) {
            return new SimpleScalar(((nu3) lVarK).getAsString());
        }
        if (environment.z0() && (lVarK instanceof freemarker.ext.beans.d)) {
            return new SimpleScalar(freemarker.ext.beans.x0.b((freemarker.ext.beans.d) lVarK));
        }
        throw new UnexpectedTypeException(this.g, lVarK, "number, date, boolean or string", new Class[]{lu3.class, pt3.class, freemarker.template.j.class, nu3.class}, environment);
    }
}
