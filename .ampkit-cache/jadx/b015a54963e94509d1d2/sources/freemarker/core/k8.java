package freemarker.core;

import com.umeng.analytics.pro.bt;
import defpackage.bj4;
import defpackage.fj4;
import defpackage.hj4;
import defpackage.iq3;
import defpackage.ju3;
import defpackage.nt3;
import defpackage.vt3;
import defpackage.zi4;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.ArrayList;
import xyz.adscope.common.v2.dev.info.ResIdentify;

/* JADX INFO: loaded from: classes5.dex */
public class k8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Object[] f21109a = {"Use ?date, ?time, or ?datetime to tell FreeMarker the exact type.", "If you need a particular format only once, use ?string(pattern), like ?string('dd.MM.yyyy HH:mm:ss'), to specify which fields to display. "};

    public static StringBuilder a(StringBuilder sb, f5 f5Var) {
        boolean z = ((f5Var instanceof c7) || (f5Var instanceof t7) || (f5Var instanceof m) || (f5Var instanceof p6) || (f5Var instanceof m5) || (f5Var instanceof s5) || (f5Var instanceof z4) || (f5Var instanceof a5) || (f5Var instanceof u6) || (f5Var instanceof o) || (f5Var instanceof e5) || (f5Var instanceof i7)) ? false : true;
        if (z) {
            sb.append('(');
        }
        sb.append(f5Var.n());
        if (z) {
            sb.append(')');
        }
        return sb;
    }

    private static String b(String str, Template template, int i, int i2) {
        return c(str, template != null ? template.d2() : null, i, i2);
    }

    private static String c(String str, String str2, int i, int i2) {
        return d(str, str2, null, false, i, i2);
    }

    private static String d(String str, String str2, String str3, boolean z, int i, int i2) {
        String str4;
        String string;
        if (i < 0) {
            str4 = "?eval-ed string";
            str3 = null;
        } else if (str2 != null) {
            str4 = "template " + iq3.I(str2);
        } else {
            str4 = "nameless template";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("in ");
        sb.append(str4);
        if (str3 != null) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(" in ");
            sb2.append(z ? "function " : "macro ");
            sb2.append(iq3.G(str3));
            string = sb2.toString();
        } else {
            string = "";
        }
        sb.append(string);
        sb.append(" ");
        sb.append(str);
        sb.append(" ");
        sb.append(h(i, i2));
        return sb.toString();
    }

    static String e(s6 s6Var, int i, int i2) {
        Template templateY = s6Var.y();
        return d("at", templateY != null ? templateY.d2() : null, s6Var.u0(), s6Var.w0(), i, i2);
    }

    static String f(Template template, int i, int i2) {
        return b("at", template, i, i2);
    }

    static String g(String str, int i, int i2) {
        return c("in", str, i, i2);
    }

    static String h(int i, int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append("line ");
        if (i < 0) {
            i -= -1000000001;
        }
        sb.append(i);
        sb.append(", column ");
        sb.append(i2);
        return sb.toString();
    }

    public static String i(String str) {
        if (str == null) {
            return null;
        }
        if (str.length() == 0) {
            return "";
        }
        char lowerCase = Character.toLowerCase(str.charAt(0));
        if (lowerCase == 'a' || lowerCase == 'e' || lowerCase == 'i') {
            return "an";
        }
        if (lowerCase == 'h') {
            String lowerCase2 = str.toLowerCase();
            return (lowerCase2.startsWith("has") || lowerCase2.startsWith("hi")) ? bt.at : lowerCase2.startsWith("ht") ? "an" : "a(n)";
        }
        if (lowerCase == 'u' || lowerCase == 'o') {
            return "a(n)";
        }
        char cCharAt = str.length() > 1 ? str.charAt(1) : (char) 0;
        return (lowerCase != 'x' || cCharAt == 'a' || cCharAt == 'e' || cCharAt == 'i' || cCharAt == 'a' || cCharAt == 'o' || cCharAt == 'u') ? bt.at : "an";
    }

    public static TemplateModelException j(String str, int i, int i2) {
        return k(str, i, i2, i2);
    }

    public static TemplateModelException k(String str, int i, int i2, int i3) {
        ArrayList arrayList = new ArrayList(20);
        arrayList.add(str);
        arrayList.add("(");
        if (i3 != 0) {
            arrayList.add("...");
        }
        arrayList.add(") expects ");
        if (i2 == i3) {
            if (i3 == 0) {
                arrayList.add("no");
            } else {
                arrayList.add(Integer.valueOf(i3));
            }
        } else if (i3 - i2 == 1) {
            arrayList.add(Integer.valueOf(i2));
            arrayList.add(" or ");
            arrayList.add(Integer.valueOf(i3));
        } else {
            arrayList.add(Integer.valueOf(i2));
            if (i3 != Integer.MAX_VALUE) {
                arrayList.add(" to ");
                arrayList.add(Integer.valueOf(i3));
            } else {
                arrayList.add(" or more (unlimited)");
            }
        }
        arrayList.add(" argument");
        if (i3 > 1) {
            arrayList.add("s");
        }
        arrayList.add(" but has received ");
        if (i == 0) {
            arrayList.add("none");
        } else {
            arrayList.add(Integer.valueOf(i));
        }
        arrayList.add(".");
        return new _TemplateModelException(arrayList.toArray());
    }

    public static TemplateException l(nt3 nt3Var, f5 f5Var, TemplateValueFormatException templateValueFormatException, boolean z) {
        j8 j8VarB = new j8("Failed to format date/time/datetime with format ", new fj4(nt3Var.a()), ": ", templateValueFormatException.getMessage()).b(f5Var);
        return z ? new _TemplateModelException(templateValueFormatException, (Environment) null, j8VarB) : new _MiscTemplateException(templateValueFormatException, (Environment) null, j8VarB);
    }

    public static TemplateException m(ju3 ju3Var, f5 f5Var, TemplateValueFormatException templateValueFormatException, boolean z) {
        j8 j8VarB = new j8("Failed to format number with format ", new fj4(ju3Var.a()), ": ", templateValueFormatException.getMessage()).b(f5Var);
        return z ? new _TemplateModelException(templateValueFormatException, (Environment) null, j8VarB) : new _MiscTemplateException(templateValueFormatException, (Environment) null, j8VarB);
    }

    public static _TemplateModelException n(f5 f5Var, UnknownDateTypeFormattingUnsupportedException unknownDateTypeFormattingUnsupportedException) {
        return new _TemplateModelException(unknownDateTypeFormattingUnsupportedException, (Environment) null, new j8("Can't convert the date-like value to string because it isn't known if it's a date (no time part), time or date-time value.").b(f5Var).j(f21109a));
    }

    public static TemplateException o(String str, Environment environment) {
        return new _MiscTemplateException(environment, "Instantiating ", str, " is not allowed in the template for security reasons.");
    }

    public static TemplateModelException p(freemarker.template.l lVar, vt3 vt3Var) {
        return new _TemplateModelException(new j8("When listing key-value pairs of traditional hash implementations, all keys must be strings, but one of them was ", new zi4(new bj4(lVar)), ".").i("The listed value's TemplateModel class was ", new hj4(vt3Var.getClass()), ", which doesn't implement ", new hj4(freemarker.template.k.class), ", which leads to this restriction."));
    }

    public static TemplateException q(f5 f5Var) {
        return new _MiscTemplateException(f5Var, "The result is a listable value with lazy transformation(s) applied on it, but it's not an FTL sequence (it's not a List-like value, but an Iterator-like value). The place doesn't support such values due to technical limitations. So either pass it to a construct that supports such values (like ", "<#list transformedListable as x>", "), or, if you know that you don't have too many elements, use transformedListable?sequence to allow it to be treated as an FTL sequence.");
    }

    public static TemplateModelException r(String str, int i, Object... objArr) {
        return new _TemplateModelException(str, "(...) argument #", Integer.valueOf(i + 1), " had invalid value: ", objArr);
    }

    public static TemplateModelException s(String str, int i, freemarker.template.l lVar) {
        return w(str, i, "extended hash", lVar);
    }

    public static TemplateModelException t(String str, int i, freemarker.template.l lVar) {
        return w(str, i, "number", lVar);
    }

    public static TemplateModelException u(String str, int i, freemarker.template.l lVar) {
        return w(str, i, ResIdentify.RES_TYPE_STRING, lVar);
    }

    public static TemplateModelException v(String str, int i, freemarker.template.l lVar) {
        return w(str, i, "string or markup output", lVar);
    }

    public static TemplateModelException w(String str, int i, String str2, freemarker.template.l lVar) {
        return new _TemplateModelException(str, "(...) expects ", new zi4(str2), " as argument #", Integer.valueOf(i + 1), ", but received ", new zi4(new bj4(lVar)), ".");
    }

    public static TemplateModelException x(String str, Object... objArr) {
        return new _TemplateModelException(str, "(...) arguments have invalid value: ", objArr);
    }

    public static String y(String str, int i) {
        boolean z;
        if (i < 5) {
            i = 5;
        }
        int iIndexOf = str.indexOf(10);
        boolean z2 = true;
        if (iIndexOf != -1) {
            str = str.substring(0, iIndexOf);
            z = true;
        } else {
            z = false;
        }
        int iIndexOf2 = str.indexOf(13);
        if (iIndexOf2 != -1) {
            str = str.substring(0, iIndexOf2);
            z = true;
        }
        if (str.length() > i) {
            str = str.substring(0, i - 3);
        } else {
            z2 = z;
        }
        if (!z2) {
            return str;
        }
        if (!str.endsWith(".")) {
            return str + "...";
        }
        if (!str.endsWith("..")) {
            return str + "..";
        }
        if (str.endsWith("...")) {
            return str;
        }
        return str + ".";
    }
}
