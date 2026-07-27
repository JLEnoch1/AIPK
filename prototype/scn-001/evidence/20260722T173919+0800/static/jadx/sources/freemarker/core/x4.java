package freemarker.core;

import defpackage.jt3;
import defpackage.nu3;
import defpackage.ou3;
import freemarker.core.f5;
import freemarker.template.SimpleCollection;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.k;
import freemarker.template.utility.Constants;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes5.dex */
class x4 extends f5 {
    private static final jt3 i = new SimpleCollection((Collection) new ArrayList(0));
    static final freemarker.template.l j = new b();
    private final f5 g;
    private final f5 h;

    private static class b implements nu3, ou3, freemarker.template.k {
        private b() {
        }

        @Override // defpackage.ou3
        public freemarker.template.l get(int i) {
            return null;
        }

        @Override // defpackage.ut3
        public freemarker.template.l get(String str) {
            return null;
        }

        @Override // defpackage.nu3
        public String getAsString() {
            return "";
        }

        @Override // defpackage.ut3
        public boolean isEmpty() {
            return true;
        }

        @Override // freemarker.template.k
        public k.b keyValuePairIterator() throws TemplateModelException {
            return Constants.k;
        }

        @Override // defpackage.vt3
        public jt3 keys() {
            return x4.i;
        }

        @Override // defpackage.ou3
        public int size() {
            return 0;
        }

        @Override // defpackage.vt3
        public jt3 values() {
            return x4.i;
        }
    }

    x4(f5 f5Var, f5 f5Var2) {
        this.g = f5Var;
        this.h = f5Var2;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVarK;
        f5 f5Var = this.g;
        if (f5Var instanceof i7) {
            boolean zM3 = environment.M3(true);
            try {
                lVarK = this.g.K(environment);
                environment.M3(zM3);
            } catch (InvalidReferenceException unused) {
                environment.M3(zM3);
                lVarK = null;
            } catch (Throwable th) {
                environment.M3(zM3);
                throw th;
            }
        } else {
            lVarK = f5Var.K(environment);
        }
        if (lVarK != null) {
            return lVarK;
        }
        f5 f5Var2 = this.h;
        return f5Var2 == null ? j : f5Var2.K(environment);
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        f5 f5VarH = this.g.H(str, f5Var, aVar);
        f5 f5Var2 = this.h;
        return new x4(f5VarH, f5Var2 != null ? f5Var2.H(str, f5Var, aVar) : null);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return false;
    }

    @Override // freemarker.core.z7
    public String n() {
        if (this.h == null) {
            return this.g.n() + '!';
        }
        return this.g.n() + '!' + this.h.n();
    }

    @Override // freemarker.core.z7
    String q() {
        return "...!...";
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i2) {
        return h7.a(i2);
    }

    @Override // freemarker.core.z7
    Object u(int i2) {
        if (i2 == 0) {
            return this.g;
        }
        if (i2 == 1) {
            return this.h;
        }
        throw new IndexOutOfBoundsException();
    }
}
