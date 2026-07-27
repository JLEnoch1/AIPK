package freemarker.core;

import defpackage.hu3;
import defpackage.nu3;
import defpackage.ou3;
import defpackage.ut3;
import freemarker.template.SimpleSequence;
import freemarker.template.TemplateException;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class m7 extends w7 {
    f5 j;
    f5 k;

    m7(f5 f5Var, f5 f5Var2) {
        this.j = f5Var;
        this.k = f5Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v4, types: [freemarker.template.l, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r3v4, types: [freemarker.template.SimpleSequence] */
    @Override // freemarker.core.w7
    w7[] F(Environment environment) throws TemplateException, IOException {
        ?? E0;
        f5 f5Var = this.j;
        freemarker.template.l lVarK = f5Var == null ? null : f5Var.K(environment);
        if (lVarK != null && !(lVarK instanceof hu3)) {
            throw new NonNodeException(this.j, lVarK, "node", environment);
        }
        f5 f5Var2 = this.k;
        freemarker.template.l lVarK2 = f5Var2 == null ? null : f5Var2.K(environment);
        f5 f5Var3 = this.k;
        if (f5Var3 instanceof t7) {
            E0 = environment.l3(((nu3) lVarK2).getAsString(), null);
        } else {
            E0 = lVarK2;
            if (f5Var3 instanceof p6) {
                E0 = ((p6) f5Var3).e0(environment);
            }
        }
        if (E0 != 0) {
            if (E0 instanceof ut3) {
                ?? simpleSequence = new SimpleSequence(1);
                simpleSequence.add(E0);
                E0 = simpleSequence;
            } else if (!(E0 instanceof ou3)) {
                if (this.k != null) {
                    throw new NonSequenceException(this.k, E0, environment);
                }
                throw new _MiscTemplateException(environment, "Expecting a sequence of namespaces after \"using\"");
            }
        }
        environment.H3((hu3) lVarK, (ou3) E0);
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        StringBuilder sb = new StringBuilder();
        if (z) {
            sb.append('<');
        }
        sb.append(q());
        if (this.j != null) {
            sb.append(' ');
            sb.append(this.j.n());
        }
        if (this.k != null) {
            sb.append(" using ");
            sb.append(this.k.n());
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
        return "#recurse";
    }

    @Override // freemarker.core.z7
    int s() {
        return 2;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.J;
        }
        if (i == 1) {
            return h7.l;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return this.j;
        }
        if (i == 1) {
            return this.k;
        }
        throw new IndexOutOfBoundsException();
    }
}
