package freemarker.core;

import anetwork.channel.util.RequestConstant;
import com.beizi.fusion.widget.ScrollClickView;
import defpackage.bj4;
import defpackage.cj4;
import defpackage.fj4;
import defpackage.ij4;
import defpackage.j12;
import defpackage.jt3;
import defpackage.ju3;
import defpackage.lu3;
import defpackage.nt3;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.pt3;
import defpackage.zi4;
import defpackage.zt3;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.lang.reflect.InvocationTargetException;
import java.util.Date;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class d5 {
    static Object a(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException("TemplateValueFormatter result can't be null");
    }

    static String b(String str) {
        if (str != null) {
            return str;
        }
        throw new NullPointerException("TemplateValueFormatter result can't be null");
    }

    private static String c(int i, String str) {
        if (str != null) {
            return str;
        }
        switch (i) {
            case 1:
                return "equals";
            case 2:
                return "not-equals";
            case 3:
                return "less-than";
            case 4:
                return "greater-than";
            case 5:
                return "less-than-equals";
            case 6:
                return "greater-than-equals";
            default:
                return "???";
        }
    }

    static String d(freemarker.template.l lVar, f5 f5Var, String str, Environment environment) throws TemplateException {
        return lVar instanceof lu3 ? b(environment.a2((lu3) lVar, f5Var, false)) : lVar instanceof pt3 ? b(environment.X1((pt3) lVar, f5Var, false)) : h(lVar, f5Var, str, false, false, environment);
    }

    static Object e(freemarker.template.l lVar, f5 f5Var, String str, Environment environment) throws TemplateException {
        return f(lVar, f5Var, false, str, environment);
    }

    static Object f(freemarker.template.l lVar, f5 f5Var, boolean z, String str, Environment environment) throws TemplateException {
        if (lVar instanceof lu3) {
            lu3 lu3Var = (lu3) lVar;
            ju3 ju3VarB3 = environment.b3(f5Var, false);
            try {
                return a(ju3VarB3.b(lu3Var));
            } catch (TemplateValueFormatException e) {
                throw k8.m(ju3VarB3, f5Var, e, false);
            }
        }
        if (!(lVar instanceof pt3)) {
            return lVar instanceof zt3 ? lVar : h(lVar, f5Var, str, true, z, environment);
        }
        pt3 pt3Var = (pt3) lVar;
        nt3 nt3VarR2 = environment.R2(pt3Var, f5Var, false);
        try {
            return a(nt3VarR2.b(pt3Var));
        } catch (TemplateValueFormatException e2) {
            throw k8.l(nt3VarR2, f5Var, e2, false);
        }
    }

    static String g(freemarker.template.l lVar, f5 f5Var, String str, Environment environment) throws TemplateException {
        if (lVar instanceof lu3) {
            lu3 lu3Var = (lu3) lVar;
            ju3 ju3VarB3 = environment.b3(f5Var, false);
            try {
                return l(ju3VarB3.b(lu3Var), f5Var, environment);
            } catch (TemplateValueFormatException e) {
                throw k8.m(ju3VarB3, f5Var, e, false);
            }
        }
        if (!(lVar instanceof pt3)) {
            return h(lVar, f5Var, str, false, false, environment);
        }
        pt3 pt3Var = (pt3) lVar;
        nt3 nt3VarR2 = environment.R2(pt3Var, f5Var, false);
        try {
            return l(nt3VarR2.b(pt3Var), f5Var, environment);
        } catch (TemplateValueFormatException e2) {
            throw k8.l(nt3VarR2, f5Var, e2, false);
        }
    }

    private static String h(freemarker.template.l lVar, f5 f5Var, String str, boolean z, boolean z2, Environment environment) throws TemplateException {
        if (lVar instanceof nu3) {
            return q((nu3) lVar, f5Var, environment);
        }
        if (lVar == null) {
            if (environment.z0()) {
                return "";
            }
            if (f5Var != null) {
                throw InvalidReferenceException.getInstance(f5Var, environment);
            }
            throw new InvalidReferenceException("Null/missing value (no more informatoin avilable)", environment);
        }
        if (lVar instanceof freemarker.template.j) {
            boolean asBoolean = ((freemarker.template.j) lVar).getAsBoolean();
            int iA = environment.A();
            if (iA == 0) {
                return environment.e(asBoolean, false);
            }
            if (iA == 1) {
                return asBoolean ? RequestConstant.TRUE : "";
            }
            if (iA == 2) {
                return lVar instanceof freemarker.ext.beans.d ? freemarker.ext.beans.x0.b((freemarker.ext.beans.d) lVar) : asBoolean ? RequestConstant.TRUE : "";
            }
            throw new BugException("Unsupported classic_compatible variation: " + iA);
        }
        if (environment.z0() && (lVar instanceof freemarker.ext.beans.d)) {
            return freemarker.ext.beans.x0.b((freemarker.ext.beans.d) lVar);
        }
        if (z2) {
            return null;
        }
        if (str == null || !((lVar instanceof ou3) || (lVar instanceof jt3))) {
            if (z) {
                throw new NonStringOrTemplateOutputException(f5Var, lVar, environment);
            }
            throw new NonStringException(f5Var, lVar, environment);
        }
        if (z) {
            throw new NonStringOrTemplateOutputException(f5Var, lVar, str, environment);
        }
        throw new NonStringException(f5Var, lVar, str, environment);
    }

    static boolean i(f5 f5Var, int i, String str, f5 f5Var2, f5 f5Var3, Environment environment) throws TemplateException {
        return j(f5Var.K(environment), f5Var, i, str, f5Var2.K(environment), f5Var2, f5Var3, false, false, false, false, environment);
    }

    static boolean j(freemarker.template.l lVar, f5 f5Var, int i, String str, freemarker.template.l lVar2, f5 f5Var2, f5 f5Var3, boolean z, boolean z2, boolean z3, boolean z4, Environment environment) throws TemplateException {
        freemarker.template.l lVar3;
        freemarker.template.l lVar4;
        int iCompare;
        String str2;
        f5 f5Var4 = f5Var;
        if (lVar != null) {
            lVar3 = lVar;
        } else {
            if (environment == null || !environment.z0()) {
                if (z3) {
                    return false;
                }
                if (f5Var4 != null) {
                    throw InvalidReferenceException.getInstance(f5Var4, environment);
                }
                throw new _MiscTemplateException(f5Var3, environment, "The left operand of the comparison was undefined or null.");
            }
            lVar3 = nu3.g0;
        }
        if (lVar2 != null) {
            lVar4 = lVar2;
        } else {
            if (environment == null || !environment.z0()) {
                if (z4) {
                    return false;
                }
                if (f5Var2 != null) {
                    throw InvalidReferenceException.getInstance(f5Var2, environment);
                }
                throw new _MiscTemplateException(f5Var3, environment, "The right operand of the comparison was undefined or null.");
            }
            lVar4 = nu3.g0;
        }
        if ((lVar3 instanceof lu3) && (lVar4 instanceof lu3)) {
            try {
                iCompare = (environment != null ? environment.q() : f5Var4 != null ? f5Var.y().q() : c.d).d(p((lu3) lVar3, f5Var4), p((lu3) lVar4, f5Var2));
            } catch (RuntimeException e) {
                throw new _MiscTemplateException(f5Var3, e, environment, "Unexpected error while comparing two numbers: ", e);
            }
        } else if ((lVar3 instanceof pt3) && (lVar4 instanceof pt3)) {
            pt3 pt3Var = (pt3) lVar3;
            pt3 pt3Var2 = (pt3) lVar4;
            int i2 = pt3Var.i();
            int i3 = pt3Var2.i();
            if (i2 == 0 || i3 == 0) {
                if (i2 == 0) {
                    str2 = ScrollClickView.DIR_LEFT;
                } else {
                    str2 = ScrollClickView.DIR_RIGHT;
                    f5Var4 = f5Var2;
                }
                if (f5Var4 == null) {
                    f5Var4 = f5Var3;
                }
                throw new _MiscTemplateException(f5Var4, environment, "The ", str2, " ", "value of the comparison is a date-like value where it's not known if it's a date (no time part), time, or date-time, and thus can't be used in a comparison.");
            }
            if (i2 != i3) {
                List list = pt3.f0;
                throw new _MiscTemplateException(f5Var3, environment, "Can't compare dates of different types. Left date type is ", list.get(i2), ", right date type is ", list.get(i3), ".");
            }
            iCompare = o(pt3Var, f5Var4).compareTo(o(pt3Var2, f5Var2));
        } else if ((lVar3 instanceof nu3) && (lVar4 instanceof nu3)) {
            if (i != 1 && i != 2) {
                throw new _MiscTemplateException(f5Var3, environment, "Can't use operator \"", c(i, str), "\" on string values.");
            }
            iCompare = environment.d2().compare(q((nu3) lVar3, f5Var4, environment), q((nu3) lVar4, f5Var2, environment));
        } else if ((lVar3 instanceof freemarker.template.j) && (lVar4 instanceof freemarker.template.j)) {
            if (i != 1 && i != 2) {
                throw new _MiscTemplateException(f5Var3, environment, "Can't use operator \"", c(i, str), "\" on boolean values.");
            }
            iCompare = (((freemarker.template.j) lVar3).getAsBoolean() ? 1 : 0) - (((freemarker.template.j) lVar4).getAsBoolean() ? 1 : 0);
        } else {
            if (!environment.z0()) {
                if (z2) {
                    if (i == 1) {
                        return false;
                    }
                    if (i == 2) {
                        return true;
                    }
                }
                Object[] objArr = new Object[12];
                objArr[0] = "Can't compare values of these types. ";
                objArr[1] = "Allowed comparisons are between two numbers, two strings, two dates, or two booleans.\n";
                objArr[2] = "Left hand operand ";
                String str3 = "";
                objArr[3] = (!z || f5Var4 == null) ? "" : new Object[]{"(", new cj4(f5Var4), ") value "};
                objArr[4] = "is ";
                objArr[5] = new zi4(new bj4(lVar3));
                objArr[6] = ".\n";
                objArr[7] = "Right hand operand ";
                Object obj = str3;
                obj = str3;
                if (z && f5Var2 != null) {
                    obj = new Object[]{"(", new cj4(f5Var2), ") value "};
                }
                objArr[8] = obj;
                objArr[9] = "is ";
                objArr[10] = new zi4(new bj4(lVar4));
                objArr[11] = ".";
                throw new _MiscTemplateException(f5Var3, environment, objArr);
            }
            iCompare = environment.d2().compare(f5Var4.L(environment), f5Var2.L(environment));
        }
        switch (i) {
            case 1:
                return iCompare == 0;
            case 2:
                return iCompare != 0;
            case 3:
                return iCompare < 0;
            case 4:
                return iCompare > 0;
            case 5:
                return iCompare <= 0;
            case 6:
                return iCompare >= 0;
            default:
                throw new BugException("Unsupported comparator operator code: " + i);
        }
    }

    static zt3 k(z7 z7Var, zt3 zt3Var, zt3 zt3Var2) throws TemplateException {
        j12 j12VarF = zt3Var.f();
        j12 j12VarF2 = zt3Var2.f();
        if (j12VarF2 == j12VarF) {
            return j12VarF.e(zt3Var, zt3Var2);
        }
        String strJ = j12VarF2.j(zt3Var2);
        if (strJ != null) {
            return j12VarF.e(zt3Var, j12VarF.h(strJ));
        }
        String strJ2 = j12VarF.j(zt3Var);
        if (strJ2 != null) {
            return j12VarF2.e(j12VarF2.h(strJ2), zt3Var2);
        }
        Object[] objArr = {"Concatenation left hand operand is in ", new ij4(j12VarF), " format, while the right hand operand is in ", new ij4(j12VarF2), ". Conversion to common format wasn't possible."};
        if (z7Var instanceof f5) {
            throw new _MiscTemplateException((f5) z7Var, objArr);
        }
        throw new _MiscTemplateException(objArr);
    }

    private static String l(Object obj, f5 f5Var, Environment environment) throws NonStringException {
        if (obj instanceof String) {
            return (String) obj;
        }
        a(obj);
        throw new NonStringException((Environment) null, new j8("Value was formatted to convert it to string, but the result was markup of ouput format ", new fj4(((zt3) obj).f()), ".").h("Use value?string to force formatting to plain text.").b(f5Var));
    }

    static c m(Environment environment, z7 z7Var) {
        return environment != null ? environment.q() : z7Var.y().Y1().q();
    }

    static int n(int i) {
        switch (i) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 4;
            case 4:
                return 3;
            case 5:
                return 6;
            case 6:
                return 5;
            default:
                throw new BugException("Unsupported comparator operator code: " + i);
        }
    }

    static Date o(pt3 pt3Var, f5 f5Var) throws TemplateModelException {
        Date dateK = pt3Var.k();
        if (dateK != null) {
            return dateK;
        }
        throw r(Date.class, pt3Var, f5Var);
    }

    static Number p(lu3 lu3Var, f5 f5Var) throws TemplateModelException {
        Number asNumber = lu3Var.getAsNumber();
        if (asNumber != null) {
            return asNumber;
        }
        throw r(Number.class, lu3Var, f5Var);
    }

    static String q(nu3 nu3Var, f5 f5Var, Environment environment) throws TemplateModelException {
        String asString = nu3Var.getAsString();
        if (asString != null) {
            return asString;
        }
        if (environment == null) {
            environment = Environment.f2();
        }
        if (environment == null || !environment.z0()) {
            throw r(String.class, nu3Var, f5Var);
        }
        return "";
    }

    static TemplateModelException r(Class cls, freemarker.template.l lVar, f5 f5Var) {
        return new _TemplateModelException(f5Var, _TemplateModelException.modelHasStoredNullDescription(cls, lVar));
    }

    static boolean s(Throwable th, Environment environment) {
        if (FlowControlException.class.isInstance(th)) {
            return false;
        }
        if (environment.m0()) {
            return true;
        }
        if (environment.e2().n().intValue() < freemarker.template.n.j) {
            return false;
        }
        Class<?> cls = th.getClass();
        return cls == NullPointerException.class || cls == ClassCastException.class || cls == IndexOutOfBoundsException.class || cls == InvocationTargetException.class;
    }
}
