package freemarker.core;

import defpackage.wi4;
import freemarker.template.TemplateException;
import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;
import javax.swing.tree.TreeNode;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public abstract class w7 extends z7 implements TreeNode {
    private w7 f;
    private w7[] g;
    private int h;
    private int i;

    static String O(w7[] w7VarArr) {
        if (w7VarArr == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (w7 w7Var : w7VarArr) {
            if (w7Var == null) {
                break;
            }
            sb.append(w7Var.n());
        }
        return sb.toString();
    }

    private w7 Q() {
        if (this.h == 0) {
            return null;
        }
        return this.g[0];
    }

    private w7 R() {
        w7 w7VarQ = this;
        while (!w7VarQ.e0() && !(w7VarQ instanceof s6) && !(w7VarQ instanceof j)) {
            w7VarQ = w7VarQ.Q();
        }
        return w7VarQ;
    }

    private w7 X() {
        int i = this.h;
        if (i == 0) {
            return null;
        }
        return this.g[i - 1];
    }

    private w7 Y() {
        w7 w7VarX = this;
        while (!w7VarX.e0() && !(w7VarX instanceof s6) && !(w7VarX instanceof j)) {
            w7VarX = w7VarX.X();
        }
        return w7VarX;
    }

    abstract w7[] F(Environment environment) throws TemplateException, IOException;

    final void G(int i, w7 w7Var) {
        int i2 = this.h;
        w7[] w7VarArr = this.g;
        if (w7VarArr == null) {
            w7VarArr = new w7[6];
            this.g = w7VarArr;
        } else if (i2 == w7VarArr.length) {
            m0(i2 != 0 ? i2 * 2 : 1);
            w7VarArr = this.g;
        }
        for (int i3 = i2; i3 > i; i3--) {
            w7 w7Var2 = w7VarArr[i3 - 1];
            w7Var2.i = i3;
            w7VarArr[i3] = w7Var2;
        }
        w7Var.i = i;
        w7Var.f = this;
        w7VarArr[i] = w7Var;
        this.h = i2 + 1;
    }

    final void H(w7 w7Var) {
        G(this.h, w7Var);
    }

    public Enumeration I() {
        w7[] w7VarArr = this.g;
        return w7VarArr != null ? new wi4(w7VarArr, this.h) : Collections.enumeration(Collections.EMPTY_LIST);
    }

    protected abstract String J(boolean z);

    final w7 K(int i) {
        return this.g[i];
    }

    final w7[] L() {
        return this.g;
    }

    public int M() {
        return this.h;
    }

    final String N() {
        return O(this.g);
    }

    public final String P() {
        return J(false);
    }

    @Deprecated
    public int W(TreeNode treeNode) {
        for (int i = 0; i < this.h; i++) {
            if (this.g[i].equals(treeNode)) {
                return i;
            }
        }
        return -1;
    }

    final w7 Z() {
        return this.f;
    }

    boolean a0() {
        return false;
    }

    boolean c0() {
        return false;
    }

    boolean d0(boolean z) {
        return false;
    }

    public boolean e0() {
        return this.h == 0;
    }

    boolean f0() {
        return false;
    }

    w7 g0() {
        w7 w7Var = this.f;
        if (w7Var == null) {
            return null;
        }
        int i = this.i;
        if (i + 1 < w7Var.h) {
            return w7Var.g[i + 1];
        }
        return null;
    }

    w7 h0() {
        w7 w7VarG0 = g0();
        if (w7VarG0 != null) {
            return w7VarG0.R();
        }
        w7 w7Var = this.f;
        if (w7Var != null) {
            return w7Var.h0();
        }
        return null;
    }

    w7 i0(boolean z) throws ParseException {
        int i = this.h;
        if (i != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                w7 w7VarI0 = this.g[i2].i0(z);
                this.g[i2] = w7VarI0;
                w7VarI0.f = this;
                w7VarI0.i = i2;
            }
            int i3 = 0;
            while (i3 < i) {
                if (this.g[i3].d0(z)) {
                    i--;
                    int i4 = i3;
                    while (i4 < i) {
                        w7[] w7VarArr = this.g;
                        int i5 = i4 + 1;
                        w7 w7Var = w7VarArr[i5];
                        w7VarArr[i4] = w7Var;
                        w7Var.i = i4;
                        i4 = i5;
                    }
                    this.g[i] = null;
                    this.h = i;
                    i3--;
                }
                i3++;
            }
            if (i == 0) {
                this.g = null;
            } else {
                w7[] w7VarArr2 = this.g;
                if (i < w7VarArr2.length && i <= (w7VarArr2.length * 3) / 4) {
                    w7[] w7VarArr3 = new w7[i];
                    for (int i6 = 0; i6 < i; i6++) {
                        w7VarArr3[i6] = this.g[i6];
                    }
                    this.g = w7VarArr3;
                }
            }
        }
        return this;
    }

    w7 j0() {
        w7 w7VarK0 = k0();
        if (w7VarK0 != null) {
            return w7VarK0.Y();
        }
        w7 w7Var = this.f;
        if (w7Var != null) {
            return w7Var.j0();
        }
        return null;
    }

    w7 k0() {
        int i;
        w7 w7Var = this.f;
        if (w7Var != null && (i = this.i) > 0) {
            return w7Var.g[i - 1];
        }
        return null;
    }

    public void l0(int i, w7 w7Var) {
        if (i < this.h && i >= 0) {
            this.g[i] = w7Var;
            w7Var.i = i;
            w7Var.f = this;
        } else {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + this.h);
        }
    }

    final void m0(int i) {
        int i2 = this.h;
        w7[] w7VarArr = new w7[i];
        for (int i3 = 0; i3 < i2; i3++) {
            w7VarArr[i3] = this.g[i3];
        }
        this.g = w7VarArr;
    }

    @Override // freemarker.core.z7
    public final String n() {
        return J(true);
    }

    final void n0(x7 x7Var) {
        w7[] w7VarArrB = x7Var.b();
        int iC = x7Var.c();
        for (int i = 0; i < iC; i++) {
            w7 w7Var = w7VarArrB[i];
            w7Var.i = i;
            w7Var.f = this;
        }
        this.g = w7VarArrB;
        this.h = iC;
    }

    final void o0() {
        this.i = 0;
        this.f = null;
    }
}
