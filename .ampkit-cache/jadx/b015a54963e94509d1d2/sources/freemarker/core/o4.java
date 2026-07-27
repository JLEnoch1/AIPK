package freemarker.core;

import defpackage.iq3;
import defpackage.nu3;
import defpackage.rl3;
import defpackage.ut3;
import defpackage.yi4;
import freemarker.core.f5;
import freemarker.core.s6;
import freemarker.template.SimpleScalar;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
import java.util.Arrays;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
final class o4 extends f5 {
    static final String[] i = {"autoEsc", "auto_esc", "callerTemplateName", "caller_template_name", "currentNode", "currentTemplateName", "current_node", "current_template_name", "dataModel", "data_model", "error", "getOptionalTemplate", "get_optional_template", "globals", "incompatibleImprovements", "incompatible_improvements", "lang", "locale", "localeObject", "locale_object", "locals", "main", "mainTemplateName", "main_template_name", "namespace", "node", "now", "outputEncoding", "outputFormat", "output_encoding", "output_format", "pass", "templateName", "template_name", "urlEscapingCharset", "url_escaping_charset", "vars", "version"};
    private final String g;
    private final freemarker.template.l h;

    static class a implements ut3 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Environment f21141a;

        a(Environment environment) {
            this.f21141a = environment;
        }

        @Override // defpackage.ut3
        public freemarker.template.l get(String str) throws TemplateModelException {
            return this.f21141a.h3(str);
        }

        @Override // defpackage.ut3
        public boolean isEmpty() {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    o4(Token token, i5 i5Var, freemarker.template.l lVar) throws ParseException {
        String str = token.image;
        this.h = lVar;
        if (Arrays.binarySearch(i, str) >= 0) {
            this.g = str.intern();
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append("Unknown special variable name: ");
        sb.append(iq3.G(str));
        sb.append(".");
        int i2 = i5Var.o;
        i2 = i2 == 10 ? 11 : i2;
        String str2 = (str.equals("auto_escape") || str.equals("auto_escaping") || str.equals("autoesc")) ? "auto_esc" : (str.equals("autoEscape") || str.equals("autoEscaping")) ? "autoEsc" : null;
        if (str2 != null) {
            sb.append(" You may meant: ");
            sb.append(iq3.G(str2));
            sb.append(".");
        }
        sb.append("\nThe allowed special variable names are: ");
        boolean z = true;
        int i3 = 0;
        while (true) {
            String[] strArr = i;
            if (i3 >= strArr.length) {
                throw new ParseException(sb.toString(), (Template) null, token);
            }
            String str3 = strArr[i3];
            int iB = yi4.b(str3);
            if (i2 == 12) {
                if (iB != 11) {
                    if (z) {
                        z = false;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(str3);
                }
            } else if (iB != 12) {
            }
            i3++;
        }
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        freemarker.template.l lVar = this.h;
        if (lVar != null) {
            return lVar;
        }
        String str = this.g;
        if (str == "namespace") {
            return environment.h2();
        }
        if (str == "main") {
            return environment.D2();
        }
        if (str == "globals") {
            return environment.t2();
        }
        if (str == "locals") {
            s6.a aVarG2 = environment.g2();
            if (aVarG2 == null) {
                return null;
            }
            return aVarG2.c();
        }
        if (str == "data_model" || str == "dataModel") {
            return environment.m2();
        }
        if (str == "vars") {
            return new a(environment);
        }
        if (str == "locale") {
            return new SimpleScalar(environment.P().toString());
        }
        if (str == "locale_object" || str == "localeObject") {
            return environment.Y().b(environment.P());
        }
        if (str == "lang") {
            return new SimpleScalar(environment.P().getLanguage());
        }
        if (str == "current_node" || str == "node" || str == "currentNode") {
            return environment.k2();
        }
        if (str == "template_name" || str == "templateName") {
            return environment.e2().n().intValue() >= freemarker.template.n.f ? new SimpleScalar(environment.N2().W1()) : new SimpleScalar(environment.M2().W1());
        }
        if (str == "main_template_name" || str == "mainTemplateName") {
            return SimpleScalar.newInstanceOrNull(environment.E2().W1());
        }
        if (str == "current_template_name" || str == "currentTemplateName") {
            return SimpleScalar.newInstanceOrNull(environment.j2().W1());
        }
        if (str == "pass") {
            return s6.o;
        }
        if (str == "output_encoding" || str == "outputEncoding") {
            return SimpleScalar.newInstanceOrNull(environment.Z());
        }
        if (str == "url_escaping_charset" || str == "urlEscapingCharset") {
            return SimpleScalar.newInstanceOrNull(environment.l0());
        }
        if (str == "error") {
            return new SimpleScalar(environment.i2());
        }
        if (str == "now") {
            return new rl3(new Date(), 3);
        }
        if (str == "version") {
            return new SimpleScalar(freemarker.template.a.y2());
        }
        if (str == "incompatible_improvements" || str == "incompatibleImprovements") {
            return new SimpleScalar(environment.e2().n().toString());
        }
        if (str == "get_optional_template") {
            return l5.f21112b;
        }
        if (str == "getOptionalTemplate") {
            return l5.f21113c;
        }
        if (str != "caller_template_name" && str != "callerTemplateName") {
            throw new _MiscTemplateException(this, "Invalid special variable: ", this.g);
        }
        s6.a aVarG22 = environment.g2();
        if (aVarG22 != null) {
            z7 z7Var = aVarG22.f21161b;
            String strW1 = z7Var != null ? z7Var.y().W1() : null;
            return strW1 != null ? new SimpleScalar(strW1) : nu3.g0;
        }
        throw new TemplateException("Can't get ." + this.g + " here, as there's no macro or function (that's implemented in the template) call in context.", environment);
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return this;
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return false;
    }

    @Override // freemarker.core.z7
    public String n() {
        return "." + this.g;
    }

    @Override // freemarker.core.z7
    String q() {
        return n();
    }

    @Override // freemarker.core.z7
    int s() {
        return 0;
    }

    @Override // freemarker.core.z7
    h7 t(int i2) {
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    public String toString() {
        return "." + this.g;
    }

    @Override // freemarker.core.z7
    Object u(int i2) {
        throw new IndexOutOfBoundsException();
    }
}
