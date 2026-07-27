package freemarker.core;

import defpackage.dj4;
import defpackage.fj4;
import defpackage.iq3;
import defpackage.nu3;
import freemarker.template.MalformedTemplateNameException;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class u5 extends w7 {
    private final f5 j;
    private final f5 k;
    private final f5 l;
    private final f5 m;
    private final String n;
    private final Boolean o;
    private final Boolean p;

    u5(Template template, f5 f5Var, f5 f5Var2, f5 f5Var3, f5 f5Var4) throws ParseException {
        this.j = f5Var;
        this.k = f5Var2;
        if (f5Var2 != null && f5Var2.Y()) {
            try {
                freemarker.template.l lVarK = f5Var2.K(null);
                if (!(lVarK instanceof nu3)) {
                    throw new ParseException("Expected a string as the value of the \"encoding\" argument", f5Var2);
                }
                this.n = ((nu3) lVarK).getAsString();
            } catch (TemplateException e) {
                throw new BugException(e);
            }
        } else {
            this.n = null;
        }
        this.l = f5Var3;
        if (f5Var3 == null) {
            this.o = Boolean.TRUE;
        } else if (f5Var3.Y()) {
            try {
                if (f5Var3 instanceof t7) {
                    this.o = Boolean.valueOf(iq3.y(f5Var3.L(null)));
                } else {
                    try {
                        this.o = Boolean.valueOf(f5Var3.Q(template.R1()));
                    } catch (NonBooleanException e2) {
                        throw new ParseException("Expected a boolean or string as the value of the parse attribute", f5Var3, e2);
                    }
                }
            } catch (TemplateException e3) {
                throw new BugException(e3);
            }
        } else {
            this.o = null;
        }
        this.m = f5Var4;
        if (f5Var4 != null) {
            try {
                if (f5Var4.Y()) {
                    try {
                        this.p = Boolean.valueOf(f5Var4.Q(template.R1()));
                        return;
                    } catch (NonBooleanException e4) {
                        throw new ParseException("Expected a boolean as the value of the \"ignore_missing\" attribute", f5Var4, e4);
                    }
                }
            } catch (TemplateException e5) {
                throw new BugException(e5);
            }
        }
        this.p = null;
    }

    private boolean p0(f5 f5Var, String str) throws TemplateException {
        try {
            return iq3.y(str);
        } catch (IllegalArgumentException unused) {
            throw new _MiscTemplateException(f5Var, "Value must be boolean (or one of these strings: \"n\", \"no\", \"f\", \"false\", \"y\", \"yes\", \"t\", \"true\"), but it was ", new fj4(str), ".");
        }
    }

    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        boolean Z;
        boolean zO;
        String strL = this.j.L(environment);
        try {
            String strV3 = environment.V3(y().W1(), strL);
            String strL2 = this.n;
            if (strL2 == null) {
                f5 f5Var = this.k;
                strL2 = f5Var != null ? f5Var.L(environment) : null;
            }
            Boolean bool = this.o;
            if (bool != null) {
                Z = bool.booleanValue();
            } else {
                freemarker.template.l lVarK = this.l.K(environment);
                if (lVarK instanceof nu3) {
                    f5 f5Var2 = this.l;
                    Z = p0(f5Var2, d5.q((nu3) lVarK, f5Var2, environment));
                } else {
                    Z = this.l.Z(lVarK, environment);
                }
            }
            Boolean bool2 = this.p;
            if (bool2 != null) {
                zO = bool2.booleanValue();
            } else {
                f5 f5Var3 = this.m;
                zO = f5Var3 != null ? f5Var3.O(environment) : false;
            }
            try {
                Template templateZ2 = environment.Z2(strV3, strL2, Z, zO);
                if (templateZ2 != null) {
                    environment.o3(templateZ2);
                }
                return null;
            } catch (IOException e) {
                throw new _MiscTemplateException(e, environment, "Template inclusion failed (for parameter value ", new fj4(strL), "):\n", new dj4(e));
            }
        } catch (MalformedTemplateNameException e2) {
            throw new _MiscTemplateException(e2, environment, "Malformed template name ", new fj4(e2.getTemplateName()), ":\n", e2.getMalformednessDescription());
        }
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append(q());
        sb.append(' ');
        sb.append(this.j.n());
        if (this.k != null) {
            sb.append(" encoding=");
            sb.append(this.k.n());
        }
        if (this.l != null) {
            sb.append(" parse=");
            sb.append(this.l.n());
        }
        if (this.m != null) {
            sb.append(" ignore_missing=");
            sb.append(this.m.n());
        }
        if (z) {
            sb.append("/>");
        }
        return sb.toString();
    }

    @Override // freemarker.core.w7
    boolean f0() {
        return true;
    }

    @Override // freemarker.core.z7
    String q() {
        return "#include";
    }

    @Override // freemarker.core.z7
    int s() {
        return 4;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.v;
        }
        if (i == 1) {
            return h7.w;
        }
        if (i == 2) {
            return h7.x;
        }
        if (i == 3) {
            return h7.y;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        if (i == 1) {
            return this.l;
        }
        if (i == 2) {
            return this.k;
        }
        if (i == 3) {
            return this.m;
        }
        throw new IndexOutOfBoundsException();
    }
}
