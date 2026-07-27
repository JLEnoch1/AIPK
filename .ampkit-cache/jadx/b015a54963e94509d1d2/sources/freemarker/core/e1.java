package freemarker.core;

import defpackage.au3;
import defpackage.fj4;
import defpackage.nt3;
import defpackage.pt3;
import defpackage.rl3;
import defpackage.ut3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class e1 extends o {
    private final int l;

    private class a implements pt3, au3, ut3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f21047a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Environment f21048b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final nt3 f21049c;
        private pt3 d;

        a(String str, Environment environment) throws TemplateException {
            this.f21047a = str;
            this.f21048b = environment;
            this.f21049c = environment.P2(e1.this.l, Date.class, e1.this.g, false);
        }

        private pt3 b() throws TemplateModelException {
            if (this.d == null) {
                this.d = e(d(this.f21049c));
            }
            return this.d;
        }

        private Object d(nt3 nt3Var) throws TemplateModelException {
            try {
                return nt3Var.f(this.f21047a, e1.this.l);
            } catch (TemplateValueFormatException e) {
                Object[] objArr = new Object[8];
                objArr[0] = "The string doesn't match the expected date/time/date-time format. The string to parse was: ";
                objArr[1] = new fj4(this.f21047a);
                objArr[2] = ". ";
                objArr[3] = "The expected format was: ";
                objArr[4] = new fj4(nt3Var.a());
                objArr[5] = ".";
                objArr[6] = e.getMessage() != null ? "\nThe nested reason given follows:\n" : "";
                objArr[7] = e.getMessage() != null ? e.getMessage() : "";
                throw new _TemplateModelException(e, objArr);
            }
        }

        private pt3 e(Object obj) throws _TemplateModelException {
            if (obj instanceof Date) {
                return new rl3((Date) obj, e1.this.l);
            }
            pt3 pt3Var = (pt3) obj;
            if (pt3Var.i() == e1.this.l) {
                return pt3Var;
            }
            throw new _TemplateModelException("The result of the parsing was of the wrong date type.");
        }

        @Override // defpackage.au3
        public Object exec(List list) throws TemplateModelException {
            e1.this.g0(list, 0, 1);
            return list.size() == 0 ? b() : get((String) list.get(0));
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // defpackage.ut3
        public freemarker.template.l get(String str) throws TemplateModelException {
            try {
                Environment environment = this.f21048b;
                int i = e1.this.l;
                e1 e1Var = e1.this;
                return e(d(environment.T2(str, i, Date.class, e1Var.g, e1Var, true)));
            } catch (TemplateException e) {
                throw i8.d("Failed to get format", e);
            }
        }

        @Override // defpackage.pt3
        public int i() {
            return e1.this.l;
        }

        @Override // defpackage.ut3
        public boolean isEmpty() {
            return false;
        }

        @Override // defpackage.pt3
        public Date k() throws TemplateModelException {
            return b().k();
        }
    }

    e1(int i) {
        this.l = i;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = this.g.K(environment);
        if (!(lVarK instanceof pt3)) {
            return new a(this.g.L(environment), environment);
        }
        pt3 pt3Var = (pt3) lVarK;
        int i = pt3Var.i();
        if (this.l == i) {
            return lVarK;
        }
        if (i == 0 || i == 3) {
            return new rl3(pt3Var.k(), this.l);
        }
        List list = pt3.f0;
        throw new _MiscTemplateException(this, "Cannot convert ", list.get(i), " to ", list.get(this.l));
    }
}
