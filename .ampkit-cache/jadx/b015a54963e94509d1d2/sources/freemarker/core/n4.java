package freemarker.core;

import freemarker.core.f5;
import freemarker.template.TemplateException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
class n4 extends b0 {
    private f5 l;
    private f5 m;

    n4() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        return (this.g.O(environment) ? this.l : this.m).R(environment);
    }

    @Override // freemarker.core.b0
    void p0(List<f5> list, Token token, Token token2) throws ParseException {
        if (list.size() != 2) {
            throw w0("requires exactly 2", token, token2);
        }
        this.l = list.get(0);
        this.m = list.get(1);
    }

    @Override // freemarker.core.b0
    protected void r0(f5 f5Var, String str, f5 f5Var2, f5.a aVar) {
        n4 n4Var = (n4) f5Var;
        n4Var.l = this.l.H(str, f5Var2, aVar);
        n4Var.m = this.m.H(str, f5Var2, aVar);
    }

    @Override // freemarker.core.b0
    protected f5 s0(int i) {
        if (i == 0) {
            return this.l;
        }
        if (i == 1) {
            return this.m;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.b0
    protected List<f5> t0() {
        ArrayList arrayList = new ArrayList(2);
        arrayList.add(this.l);
        arrayList.add(this.m);
        return arrayList;
    }

    @Override // freemarker.core.b0
    protected int u0() {
        return 2;
    }
}
