package freemarker.core;

import defpackage.yi4;
import freemarker.core.f5;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
final class s5 extends f5 {
    private final String g;

    s5(String str) {
        this.g = str;
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        try {
            return environment.h3(this.g);
        } catch (NullPointerException e) {
            if (environment == null) {
                throw new _MiscTemplateException("Variables are not available (certainly you are in a parse-time executed directive). The name of the variable you tried to read: ", this.g);
            }
            throw e;
        }
    }

    @Override // freemarker.core.f5
    protected f5 I(String str, f5 f5Var, f5.a aVar) {
        if (!this.g.equals(str)) {
            return new s5(this.g);
        }
        if (!aVar.f21058a) {
            aVar.f21058a = true;
            return f5Var;
        }
        f5 f5VarH = f5Var.H(null, null, aVar);
        f5VarH.e(f5Var);
        return f5VarH;
    }

    @Override // freemarker.core.f5
    boolean Y() {
        return false;
    }

    String d0() {
        return this.g;
    }

    @Override // freemarker.core.z7
    public String n() {
        return yi4.e(this.g);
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
    h7 t(int i) {
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        throw new IndexOutOfBoundsException();
    }
}
