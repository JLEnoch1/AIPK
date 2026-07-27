package freemarker.core;

import defpackage.iq3;
import defpackage.oy;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
public final class a8 extends w7 {
    private char[] j;
    private final boolean k;

    public a8(String str, boolean z) {
        this(str.toCharArray(), z);
    }

    private int A0() {
        int iU0 = u0();
        if (iU0 == -1 && this.f21202b != 1) {
            return 0;
        }
        int i = iU0 + 1;
        if (!iq3.D(this.j, i)) {
            return 0;
        }
        for (w7 w7VarH0 = h0(); w7VarH0 != null && w7VarH0.f21203c == this.e; w7VarH0 = w7VarH0.h0()) {
            if (w7VarH0.c0()) {
                return 0;
            }
        }
        return this.j.length - i;
    }

    private static char[] p0(char[] cArr, char[] cArr2) {
        char[] cArr3 = new char[cArr.length + cArr2.length];
        System.arraycopy(cArr, 0, cArr3, 0, cArr.length);
        System.arraycopy(cArr2, 0, cArr3, cArr.length, cArr2.length);
        return cArr3;
    }

    private boolean q0() {
        boolean z = false;
        for (w7 w7VarH0 = h0(); w7VarH0 != null && w7VarH0.f21203c == this.e; w7VarH0 = w7VarH0.h0()) {
            if (w7VarH0 instanceof c8) {
                c8 c8Var = (c8) w7VarH0;
                boolean z2 = c8Var.j;
                if (!z2 && !c8Var.k) {
                    z = true;
                }
                if (z2) {
                    int iU0 = u0();
                    if (iU0 >= 0 || this.f21202b == 1) {
                        int i = iU0 + 1;
                        char[] cArrZ0 = z0(this.j, 0, i);
                        char[] cArrY0 = y0(this.j, i);
                        if (iq3.C(cArrY0)) {
                            this.j = cArrZ0;
                            this.d = 0;
                        } else {
                            int i2 = 0;
                            while (Character.isWhitespace(cArrY0[i2])) {
                                i2++;
                            }
                            this.j = p0(cArrZ0, y0(cArrY0, i2));
                        }
                    }
                    z = true;
                }
            }
        }
        return z;
    }

    private boolean r0() {
        boolean z = false;
        for (w7 w7VarJ0 = j0(); w7VarJ0 != null && w7VarJ0.e == this.f21203c; w7VarJ0 = w7VarJ0.j0()) {
            if (w7VarJ0 instanceof c8) {
                c8 c8Var = (c8) w7VarJ0;
                if (!c8Var.j && !c8Var.k) {
                    z = true;
                }
                if (c8Var.k) {
                    int iS0 = s0() + 1;
                    if (iS0 == 0) {
                        return false;
                    }
                    char[] cArr = this.j;
                    if (cArr.length > iS0 && cArr[iS0 - 1] == '\r' && cArr[iS0] == '\n') {
                        iS0++;
                    }
                    char[] cArrY0 = y0(cArr, iS0);
                    char[] cArrZ0 = z0(this.j, 0, iS0);
                    if (iq3.C(cArrZ0)) {
                        this.j = cArrY0;
                        this.f21203c++;
                        this.f21202b = 1;
                    } else {
                        int length = cArrZ0.length - 1;
                        while (Character.isWhitespace(this.j[length])) {
                            length--;
                        }
                        char[] cArrZ02 = z0(this.j, 0, length + 1);
                        if (iq3.C(cArrY0)) {
                            w7 w7VarH0 = h0();
                            boolean z2 = true;
                            while (true) {
                                if (w7VarH0 == null || w7VarH0.f21203c != this.e) {
                                    break;
                                }
                                if (w7VarH0.a0()) {
                                    z2 = false;
                                }
                                if ((w7VarH0 instanceof c8) && ((c8) w7VarH0).j) {
                                    z2 = true;
                                    break;
                                }
                                w7VarH0 = w7VarH0.h0();
                            }
                            if (z2) {
                                cArrY0 = oy.f25082c;
                            }
                        }
                        this.j = p0(cArrZ02, cArrY0);
                    }
                    z = true;
                } else {
                    continue;
                }
            }
        }
        return z;
    }

    private int s0() {
        char[] cArr = this.j;
        for (int i = 0; i < cArr.length; i++) {
            char c2 = cArr[i];
            if (c2 == '\r' || c2 == '\n') {
                return i;
            }
        }
        return -1;
    }

    private boolean t0(w7 w7Var) {
        return w7Var == null || (w7Var.Z() == null && (w7Var instanceof w6));
    }

    private int u0() {
        char[] cArr = this.j;
        for (int length = cArr.length - 1; length >= 0; length--) {
            char c2 = cArr[length];
            if (c2 == '\r' || c2 == '\n') {
                return length;
            }
        }
        return -1;
    }

    private boolean v0(w7 w7Var) {
        return (w7Var instanceof s6) || (w7Var instanceof e) || (w7Var instanceof f) || (w7Var instanceof j7) || (w7Var instanceof n6) || (w7Var instanceof q4);
    }

    private int w0() {
        int iS0 = s0();
        if (iS0 == -1 && this.f21202b != 1) {
            return 0;
        }
        int i = iS0 + 1;
        char[] cArr = this.j;
        if (cArr.length > i && i > 0 && cArr[i - 1] == '\r' && cArr[i] == '\n') {
            i++;
        }
        if (!iq3.E(cArr, 0, i)) {
            return 0;
        }
        for (w7 w7VarJ0 = j0(); w7VarJ0 != null && w7VarJ0.e == this.f21203c; w7VarJ0 = w7VarJ0.j0()) {
            if (w7VarJ0.a0()) {
                return 0;
            }
        }
        return i;
    }

    private static char[] y0(char[] cArr, int i) {
        return z0(cArr, i, cArr.length);
    }

    private static char[] z0(char[] cArr, int i, int i2) {
        int i3 = i2 - i;
        char[] cArr2 = new char[i3];
        System.arraycopy(cArr, i, cArr2, 0, i3);
        return cArr2;
    }

    @Override // freemarker.core.w7
    public w7[] F(Environment environment) throws IOException {
        environment.K2().write(this.j);
        return null;
    }

    @Override // freemarker.core.w7
    protected String J(boolean z) {
        if (!z) {
            return "text " + iq3.G(new String(this.j));
        }
        String str = new String(this.j);
        if (!this.k) {
            return str;
        }
        return "<#noparse>" + str + "</#noparse>";
    }

    @Override // freemarker.core.w7
    boolean a0() {
        if (d0(true)) {
            return false;
        }
        for (int length = this.j.length - 1; length >= 0; length--) {
            char c2 = this.j[length];
            if (c2 == '\n' || c2 == '\r') {
                return false;
            }
            if (!Character.isWhitespace(c2)) {
                return true;
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0024, code lost:
    
        return false;
     */
    @Override // freemarker.core.w7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    boolean c0() {
        /*
            r5 = this;
            r0 = 1
            boolean r1 = r5.d0(r0)
            r2 = 0
            if (r1 == 0) goto L9
            return r2
        L9:
            r1 = 0
        La:
            char[] r3 = r5.j
            int r4 = r3.length
            if (r1 >= r4) goto L25
            char r3 = r3[r1]
            r4 = 10
            if (r3 == r4) goto L24
            r4 = 13
            if (r3 != r4) goto L1a
            goto L24
        L1a:
            boolean r3 = java.lang.Character.isWhitespace(r3)
            if (r3 != 0) goto L21
            return r0
        L21:
            int r1 = r1 + 1
            goto La
        L24:
            return r2
        L25:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: freemarker.core.a8.c0():boolean");
    }

    @Override // freemarker.core.w7
    boolean d0(boolean z) {
        char[] cArr = this.j;
        if (cArr == null || cArr.length == 0) {
            return true;
        }
        if (!z || !iq3.C(cArr)) {
            return false;
        }
        boolean zT0 = t0(Z());
        w7 w7VarK0 = k0();
        w7 w7VarG0 = g0();
        return ((w7VarK0 == null && zT0) || v0(w7VarK0)) && ((w7VarG0 == null && zT0) || v0(w7VarG0));
    }

    @Override // freemarker.core.w7
    w7 i0(boolean z) {
        if (this.j.length == 0) {
            return this;
        }
        boolean zQ0 = q0();
        boolean zR0 = r0();
        if (!z || this.j.length == 0 || (t0(Z()) && k0() == null)) {
            return this;
        }
        int iA0 = !zQ0 ? A0() : 0;
        int iW0 = !zR0 ? w0() : 0;
        if (iW0 == 0 && iA0 == 0) {
            return this;
        }
        char[] cArr = this.j;
        this.j = z0(cArr, iW0, cArr.length - iA0);
        if (iW0 > 0) {
            this.f21203c++;
            this.f21202b = 1;
        }
        if (iA0 > 0) {
            this.d = 0;
        }
        return this;
    }

    @Override // freemarker.core.z7
    String q() {
        return "#text";
    }

    @Override // freemarker.core.z7
    int s() {
        return 1;
    }

    @Override // freemarker.core.z7
    h7 t(int i) {
        if (i == 0) {
            return h7.E;
        }
        throw new IndexOutOfBoundsException();
    }

    @Override // freemarker.core.z7
    Object u(int i) {
        if (i == 0) {
            return new String(this.j);
        }
        throw new IndexOutOfBoundsException();
    }

    void x0(String str) {
        this.j = str.toCharArray();
    }

    a8(char[] cArr, boolean z) {
        this.j = cArr;
        this.k = z;
    }
}
