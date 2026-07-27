package freemarker.core;

import com.huawei.hms.framework.common.ContainerUtils;
import freemarker.core.f5;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class r4 extends l {
    private final f5 g;
    private final f5 h;
    private final int i;
    private final String j;

    r4(f5 f5Var, f5 f5Var2, String str) {
        this.g = f5Var;
        this.h = f5Var2;
        String strIntern = str.intern();
        this.j = strIntern;
        if (strIntern == "==" || strIntern == ContainerUtils.KEY_VALUE_DELIMITER) {
            this.i = 1;
        } else if (strIntern == "!=") {
            this.i = 2;
        } else if (strIntern == "gt" || strIntern == "\\gt" || strIntern == ">" || strIntern == "&gt;") {
            this.i = 4;
        } else if (strIntern == "gte" || strIntern == "\\gte" || strIntern == ">=" || strIntern == "&gt;=") {
            this.i = 6;
        } else if (strIntern == "lt" || strIntern == "\\lt" || strIntern == "<" || strIntern == "&lt;") {
            this.i = 3;
        } else {
            if (strIntern != "lte" && strIntern != "\\lte" && strIntern != "<=" && strIntern != "&lt;=") {
                throw new BugException("Unknown comparison operator " + strIntern);
            }
            this.i = 5;
        }
        f5 f5VarA = v6.a(f5Var);
        f5 f5VarA2 = v6.a(f5Var2);
        if (f5VarA instanceof z1) {
            if (f5VarA2 instanceof c7) {
                ((z1) f5VarA).p0(this.i, (c7) f5VarA2);
            }
        } else if ((f5VarA2 instanceof z1) && (f5VarA instanceof c7)) {
            ((z1) f5VarA2).p0(d5.n(this.i), (c7) f5VarA);
        }
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        return new r4(this.g.H(str, f5Var, aVar), this.h.H(str, f5Var, aVar), this.j);
    }

    @Override // freemarker.core.f5
    boolean O(Environment environment) throws TemplateException {
        return d5.i(this.g, this.i, this.j, this.h, this, environment);
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return this.f != null || (this.g.Y() && this.h.Y());
    }

    @Override // freemarker.core.z7
    public String n() {
        return this.g.n() + ' ' + this.j + ' ' + this.h.n();
    }

    @Override // freemarker.core.z7
    String q() {
        return this.j;
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        return h7.a(i);
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        return i == 0 ? this.g : this.h;
    }
}
