package freemarker.core;

import defpackage.du3;
import defpackage.kt3;
import defpackage.ou3;
import defpackage.vt3;
import defpackage.wk2;
import freemarker.template.SimpleNumber;
import freemarker.template.TemplateException;

/* JADX INFO: loaded from: classes5.dex */
class z1 extends o {
    private int l;

    z1() {
    }

    @Override // freemarker.core.f5
    freemarker.template.l F(Environment environment) throws TemplateException {
        int size;
        freemarker.template.l lVarK = this.g.K(environment);
        if (this.l == 1 && (lVarK instanceof kt3)) {
            size = !((kt3) lVarK).isEmpty() ? 1 : 0;
        } else if (lVarK instanceof ou3) {
            size = ((ou3) lVarK).size();
        } else if (lVarK instanceof kt3) {
            size = ((kt3) lVarK).size();
        } else {
            if (!(lVarK instanceof vt3)) {
                int i = 0;
                if (lVarK instanceof e6) {
                    e6 e6Var = (e6) lVarK;
                    if (e6Var.d()) {
                        du3 it = e6Var.iterator();
                        while (it.hasNext() && (i = i + 1) != this.l) {
                            it.next();
                        }
                        size = i;
                    }
                }
                throw new UnexpectedTypeException(this.g, lVarK, "extended-hash or sequence or extended collection", new Class[]{vt3.class, ou3.class, kt3.class}, environment);
            }
            size = ((vt3) lVarK).size();
        }
        return new SimpleNumber(size);
    }

    @Override // freemarker.core.o
    protected void o0(f5 f5Var) {
        super.o0(f5Var);
        f5Var.J();
    }

    void p0(int i, c7 c7Var) {
        try {
            int iG = wk2.g(c7Var.getAsNumber());
            switch (i) {
                case 1:
                    this.l = iG + 1;
                    return;
                case 2:
                    this.l = iG + 1;
                    return;
                case 3:
                    this.l = iG;
                    return;
                case 4:
                    this.l = iG + 1;
                    return;
                case 5:
                    this.l = iG + 1;
                    return;
                case 6:
                    this.l = iG;
                    return;
                default:
                    throw new BugException("Unsupported comparator operator code: " + i);
            }
        } catch (ArithmeticException unused) {
        }
    }
}
