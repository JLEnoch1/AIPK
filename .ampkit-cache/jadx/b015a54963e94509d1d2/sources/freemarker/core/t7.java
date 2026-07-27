package freemarker.core;

import defpackage.ap2;
import defpackage.fq2;
import defpackage.iq3;
import defpackage.nu3;
import defpackage.pl3;
import defpackage.zt3;
import freemarker.core.f5;
import freemarker.template.SimpleScalar;
import freemarker.template.Template;
import freemarker.template.TemplateException;
import java.io.StringReader;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class t7 extends f5 implements nu3 {
    private final String g;
    private List<Object> h;

    t7(String str) {
        this.g = str;
    }

    private void d0(int i) {
        List<Object> list = this.h;
        if (list == null || i >= list.size()) {
            throw new IndexOutOfBoundsException();
        }
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        List<Object> list = this.h;
        if (list == null) {
            return new SimpleScalar(this.g);
        }
        zt3 zt3VarK = null;
        StringBuilder sb = null;
        for (Object objP0 : list) {
            if (!(objP0 instanceof String)) {
                objP0 = ((w5) objP0).p0(environment);
            }
            if (zt3VarK != null) {
                zt3VarK = d5.k(this, zt3VarK, objP0 instanceof String ? zt3VarK.f().h((String) objP0) : (zt3) objP0);
            } else if (objP0 instanceof String) {
                String str = (String) objP0;
                if (sb == null) {
                    sb = new StringBuilder(str);
                } else {
                    sb.append(str);
                }
            } else {
                zt3VarK = (zt3) objP0;
                if (sb != null) {
                    zt3VarK = d5.k(this, zt3VarK.f().h(sb.toString()), zt3VarK);
                    sb = null;
                }
            }
        }
        return zt3VarK != null ? zt3VarK : sb != null ? new SimpleScalar(sb.toString()) : nu3.g0;
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        t7 t7Var = new t7(this.g);
        t7Var.h = this.h;
        return t7Var;
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return this.h == null;
    }

    boolean e0() {
        List<Object> list = this.h;
        return list != null && list.size() == 1 && (this.h.get(0) instanceof w5);
    }

    void f0(FMParser fMParser, ap2 ap2Var) throws ParseException {
        Template templateY = y();
        fq2 fq2VarY1 = templateY.Y1();
        int iO = fq2VarY1.o();
        if (this.g.length() > 3) {
            if (((iO == 20 || iO == 21) && (this.g.indexOf("${") != -1 || (iO == 20 && this.g.indexOf("#{") != -1))) || (iO == 22 && this.g.indexOf("[=") != -1)) {
                try {
                    pl3 pl3Var = new pl3(new StringReader(this.g), this.f21203c, this.f21202b + 1, this.g.length());
                    pl3Var.m(fq2VarY1.i());
                    FMParser fMParser2 = new FMParser(templateY, false, new i5(pl3Var), fq2VarY1);
                    fMParser2.E3(fMParser, ap2Var);
                    try {
                        this.h = fMParser2.p0();
                        this.f = null;
                    } finally {
                        fMParser2.G3(fMParser);
                    }
                } catch (ParseException e) {
                    e.setTemplateName(templateY.d2());
                    throw e;
                }
            }
        }
    }

    @Override // defpackage.nu3
    public String getAsString() {
        return this.g;
    }

    @Override // freemarker.core.z7
    public String n() {
        if (this.h == null) {
            return iq3.x(this.g);
        }
        StringBuilder sb = new StringBuilder();
        sb.append('\"');
        for (Object obj : this.h) {
            if (obj instanceof w5) {
                sb.append(((w5) obj).r0());
            } else {
                sb.append(iq3.b((String) obj, '\"'));
            }
        }
        sb.append('\"');
        return sb.toString();
    }

    @Override // freemarker.core.z7
    String q() {
        return this.h == null ? n() : "dynamic \"...\"";
    }

    @Override // freemarker.core.z7
    int s() {
        List<Object> list = this.h;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        d0(i);
        return h7.G;
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        d0(i);
        return this.h.get(i);
    }
}
