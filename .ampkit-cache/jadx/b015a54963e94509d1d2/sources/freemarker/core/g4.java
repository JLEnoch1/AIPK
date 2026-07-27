package freemarker.core;

import defpackage.ap2;
import defpackage.dj4;
import defpackage.ej4;
import defpackage.fq2;
import defpackage.pl3;
import defpackage.sj4;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import java.io.StringReader;

/* JADX INFO: loaded from: classes5.dex */
class g4 extends g7 {
    g4() {
    }

    @Override // freemarker.core.g7
    protected freemarker.template.l q0(Environment environment) throws TemplateException {
        return r0(z.q0(this.g, environment), environment);
    }

    freemarker.template.l r0(String str, Environment environment) throws TemplateException {
        Template templateY = y();
        try {
            try {
                fq2 fq2VarY1 = templateY.Y1();
                pl3 pl3Var = new pl3(new StringReader("(" + str + ")"), -1000000000, 1, str.length() + 2);
                pl3Var.m(fq2VarY1.i());
                i5 i5Var = new i5(pl3Var);
                i5Var.c(2);
                ap2 ap2VarF = fq2VarY1.f();
                ap2 ap2Var = this.l;
                if (ap2VarF != ap2Var) {
                    fq2VarY1 = new sj4(fq2VarY1, ap2Var, Integer.valueOf(this.m));
                }
                try {
                    return new FMParser(templateY, false, i5Var, fq2VarY1).w().K(environment);
                } catch (TemplateException e) {
                    throw new _MiscTemplateException(e, this, environment, "Failed to \"?", this.h, "\" string with this error:\n\n", "---begin-message---\n", new ej4(e), "\n---end-message---", "\n\nThe failing expression:");
                }
            } catch (ParseException e2) {
                throw new _MiscTemplateException(this, environment, "Failed to \"?", this.h, "\" string with this error:\n\n", "---begin-message---\n", new dj4(e2), "\n---end-message---", "\n\nThe failing expression:");
            }
        } catch (TokenMgrError e3) {
            throw e3.toParseException(templateY);
        }
    }
}
