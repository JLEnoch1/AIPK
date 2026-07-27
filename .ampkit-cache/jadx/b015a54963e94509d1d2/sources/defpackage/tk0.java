package defpackage;

import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class tk0 {
    static float a(n93 n93Var, @Nullable b73 b73Var, io0 io0Var) {
        kz2.b(io0.S(io0Var));
        return 1.0f;
    }

    public static int b(n93 n93Var, @Nullable b73 b73Var, io0 io0Var, int i) {
        if (!io0.S(io0Var)) {
            return 1;
        }
        float fA = a(n93Var, b73Var, io0Var);
        int iD = io0Var.H() == jf0.f23052a ? d(fA) : c(fA);
        int iMax = Math.max(io0Var.getHeight(), io0Var.getWidth());
        float f = i;
        while (iMax / iD > f) {
            iD = io0Var.H() == jf0.f23052a ? iD * 2 : iD + 1;
        }
        return iD;
    }

    static int c(float f) {
        if (f > 0.6666667f) {
            return 1;
        }
        int i = 2;
        while (true) {
            double d = i;
            if ((1.0d / d) + ((1.0d / (Math.pow(d, 2.0d) - d)) * 0.3333333432674408d) <= f) {
                return i - 1;
            }
            i++;
        }
    }

    static int d(float f) {
        if (f > 0.6666667f) {
            return 1;
        }
        int i = 2;
        while (true) {
            int i2 = i * 2;
            double d = 1.0d / ((double) i2);
            if (d + (0.3333333432674408d * d) <= f) {
                return i;
            }
            i = i2;
        }
    }
}
