package freemarker.core;

import defpackage.nu3;
import defpackage.rl3;
import defpackage.ut3;
import freemarker.core.f5;
import freemarker.core.s6;
import freemarker.template.SimpleScalar;
import freemarker.template.TemplateException;
import freemarker.template.TemplateModelException;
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
        To view partially-correct add '--show-bad-code' argument
    */
    o4(freemarker.core.Token r9, freemarker.core.i5 r10, freemarker.template.l r11) throws freemarker.core.ParseException {
        /*
            r8 = this;
            r8.<init>()
            java.lang.String r0 = r9.image
            r8.h = r11
            java.lang.String[] r11 = freemarker.core.o4.i
            int r11 = java.util.Arrays.binarySearch(r11, r0)
            if (r11 >= 0) goto La8
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r1 = "Unknown special variable name: "
            r11.append(r1)
            java.lang.String r1 = defpackage.iq3.G(r0)
            r11.append(r1)
            java.lang.String r1 = "."
            r11.append(r1)
            int r10 = r10.o
            r2 = 10
            r3 = 11
            if (r10 == r2) goto L2e
            goto L30
        L2e:
            r10 = 11
        L30:
            java.lang.String r2 = "auto_escape"
            boolean r2 = r0.equals(r2)
            r4 = 0
            if (r2 != 0) goto L60
            java.lang.String r2 = "auto_escaping"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L60
            java.lang.String r2 = "autoesc"
            boolean r2 = r0.equals(r2)
            if (r2 == 0) goto L4a
            goto L60
        L4a:
            java.lang.String r2 = "autoEscape"
            boolean r2 = r0.equals(r2)
            if (r2 != 0) goto L5d
            java.lang.String r2 = "autoEscaping"
            boolean r0 = r0.equals(r2)
            if (r0 == 0) goto L5b
            goto L5d
        L5b:
            r0 = r4
            goto L62
        L5d:
            java.lang.String r0 = "autoEsc"
            goto L62
        L60:
            java.lang.String r0 = "auto_esc"
        L62:
            if (r0 == 0) goto L73
            java.lang.String r2 = " You may meant: "
            r11.append(r2)
            java.lang.String r0 = defpackage.iq3.G(r0)
            r11.append(r0)
            r11.append(r1)
        L73:
            java.lang.String r0 = "\nThe allowed special variable names are: "
            r11.append(r0)
            r0 = 0
            r1 = 1
            r2 = 0
        L7b:
            java.lang.String[] r5 = freemarker.core.o4.i
            int r6 = r5.length
            if (r2 >= r6) goto L9e
            r5 = r5[r2]
            int r6 = defpackage.yi4.b(r5)
            r7 = 12
            if (r10 != r7) goto L8d
            if (r6 == r3) goto L9b
            goto L8f
        L8d:
            if (r6 == r7) goto L9b
        L8f:
            if (r1 == 0) goto L93
            r1 = 0
            goto L98
        L93:
            java.lang.String r6 = ", "
            r11.append(r6)
        L98:
            r11.append(r5)
        L9b:
            int r2 = r2 + 1
            goto L7b
        L9e:
            freemarker.core.ParseException r10 = new freemarker.core.ParseException
            java.lang.String r11 = r11.toString()
            r10.<init>(r11, r4, r9)
            throw r10
        La8:
            java.lang.String r9 = r0.intern()
            r8.g = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.o4.<init>(freemarker.core.Token, freemarker.core.i5, freemarker.template.l):void");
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
