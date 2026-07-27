package freemarker.core;

import defpackage.jt3;
import defpackage.lu3;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.pt3;
import defpackage.ut3;
import defpackage.zt3;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import freemarker.template.utility.UndeclaredThrowableException;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class f5 extends z7 {
    freemarker.template.l f;

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        boolean f21058a;

        a() {
        }
    }

    private boolean P(Environment environment, freemarker.template.a aVar) throws TemplateException {
        return a0(K(environment), environment, aVar);
    }

    static boolean X(freemarker.template.l lVar) throws TemplateModelException {
        if (lVar instanceof freemarker.ext.beans.d) {
            return ((freemarker.ext.beans.d) lVar).isEmpty();
        }
        if (lVar instanceof ou3) {
            return ((ou3) lVar).size() == 0;
        }
        if (lVar instanceof nu3) {
            String asString = ((nu3) lVar).getAsString();
            return asString == null || asString.length() == 0;
        }
        if (lVar == null) {
            return true;
        }
        if (!(lVar instanceof zt3)) {
            return lVar instanceof jt3 ? !((jt3) lVar).iterator().hasNext() : lVar instanceof ut3 ? ((ut3) lVar).isEmpty() : ((lVar instanceof lu3) || (lVar instanceof pt3) || (lVar instanceof freemarker.template.j)) ? false : true;
        }
        zt3 zt3Var = (zt3) lVar;
        return zt3Var.f().l(zt3Var);
    }

    private boolean a0(freemarker.template.l lVar, Environment environment, freemarker.template.a aVar) throws TemplateException {
        if (lVar instanceof freemarker.template.j) {
            return ((freemarker.template.j) lVar).getAsBoolean();
        }
        if (environment == null ? !aVar.z0() : !environment.z0()) {
            throw new NonBooleanException(this, lVar, environment);
        }
        return (lVar == null || X(lVar)) ? false : true;
    }

    abstract freemarker.template.l F(Environment environment) throws TemplateException;

    final void G(freemarker.template.l lVar, Environment environment) throws InvalidReferenceException {
        if (lVar == null) {
            throw InvalidReferenceException.getInstance(this, environment);
        }
    }

    final f5 H(String str, f5 f5Var, a aVar) {
        f5 f5VarI = I(str, f5Var, aVar);
        if (f5VarI.f21203c == 0) {
            f5VarI.e(this);
        }
        return f5VarI;
    }

    protected abstract f5 I(String str, f5 f5Var, a aVar);

    void J() {
    }

    final freemarker.template.l K(Environment environment) throws TemplateException {
        try {
            freemarker.template.l lVar = this.f;
            return lVar != null ? lVar : F(environment);
        } catch (FlowControlException e) {
            throw e;
        } catch (TemplateException e2) {
            throw e2;
        } catch (Exception e3) {
            if (environment != null && d5.s(e3, environment)) {
                throw new _MiscTemplateException(this, e3, environment, "Expression has thrown an unchecked exception; see the cause exception.");
            }
            if (e3 instanceof RuntimeException) {
                throw ((RuntimeException) e3);
            }
            throw new UndeclaredThrowableException(e3);
        }
    }

    String L(Environment environment) throws TemplateException {
        return d5.d(K(environment), this, null, environment);
    }

    String M(Environment environment) throws TemplateException {
        return d5.g(K(environment), this, null, environment);
    }

    String N(Environment environment, String str) throws TemplateException {
        return d5.g(K(environment), this, str, environment);
    }

    boolean O(Environment environment) throws TemplateException {
        return P(environment, null);
    }

    boolean Q(freemarker.template.a aVar) throws TemplateException {
        return P(null, aVar);
    }

    final freemarker.template.l R(Environment environment) throws TemplateException {
        freemarker.template.l lVarK = K(environment);
        G(lVarK, environment);
        return lVarK;
    }

    Number W(Environment environment) throws TemplateException {
        return c0(K(environment), environment);
    }

    abstract boolean Y();

    final boolean Z(freemarker.template.l lVar, Environment environment) throws TemplateException {
        return a0(lVar, environment, null);
    }

    final Number c0(freemarker.template.l lVar, Environment environment) throws TemplateException {
        if (lVar instanceof lu3) {
            return d5.p((lu3) lVar, this);
        }
        throw new NonNumericalException(this, lVar, environment);
    }

    @Override // freemarker.core.z7
    final void z(Template template, int i, int i2, int i3, int i4) {
        super.z(template, i, i2, i3, i4);
        if (Y()) {
            try {
                this.f = F(null);
            } catch (Exception unused) {
            }
        }
    }
}
