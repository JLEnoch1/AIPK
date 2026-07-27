package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class hx3 {
    public static int a(int i) {
        return (int) (i * 1.3333334f);
    }

    public static boolean b(int i, int i2, b73 b73Var) {
        return ((float) a(i)) >= 2048.0f && a(i2) >= 2048;
    }

    public static boolean c(io0 io0Var, b73 b73Var) {
        if (io0Var == null) {
            return false;
        }
        int I = io0Var.I();
        return (I == 90 || I == 270) ? b(io0Var.getHeight(), io0Var.getWidth(), b73Var) : b(io0Var.getWidth(), io0Var.getHeight(), b73Var);
    }
}
