package defpackage;

/* JADX INFO: loaded from: classes4.dex */
public class q83 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f25479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f25480b;

    public q83(float f, float f2) {
        this.f25479a = f;
        this.f25480b = f2;
    }

    private static float a(q83 q83Var, q83 q83Var2, q83 q83Var3) {
        float f = q83Var2.f25479a;
        float f2 = q83Var2.f25480b;
        return ((q83Var3.f25479a - f) * (q83Var.f25480b - f2)) - ((q83Var3.f25480b - f2) * (q83Var.f25479a - f));
    }

    public static float b(q83 q83Var, q83 q83Var2) {
        return r12.a(q83Var.f25479a, q83Var.f25480b, q83Var2.f25479a, q83Var2.f25480b);
    }

    public static void e(q83[] q83VarArr) {
        q83 q83Var;
        q83 q83Var2;
        q83 q83Var3;
        float fB = b(q83VarArr[0], q83VarArr[1]);
        float fB2 = b(q83VarArr[1], q83VarArr[2]);
        float fB3 = b(q83VarArr[0], q83VarArr[2]);
        if (fB2 >= fB && fB2 >= fB3) {
            q83Var = q83VarArr[0];
            q83Var2 = q83VarArr[1];
            q83Var3 = q83VarArr[2];
        } else if (fB3 < fB2 || fB3 < fB) {
            q83Var = q83VarArr[2];
            q83Var2 = q83VarArr[0];
            q83Var3 = q83VarArr[1];
        } else {
            q83Var = q83VarArr[1];
            q83Var2 = q83VarArr[0];
            q83Var3 = q83VarArr[2];
        }
        if (a(q83Var2, q83Var, q83Var3) < 0.0f) {
            q83 q83Var4 = q83Var3;
            q83Var3 = q83Var2;
            q83Var2 = q83Var4;
        }
        q83VarArr[0] = q83Var2;
        q83VarArr[1] = q83Var;
        q83VarArr[2] = q83Var3;
    }

    public final float c() {
        return this.f25479a;
    }

    public final float d() {
        return this.f25480b;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q83) {
            q83 q83Var = (q83) obj;
            if (this.f25479a == q83Var.f25479a && this.f25480b == q83Var.f25480b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (Float.floatToIntBits(this.f25479a) * 31) + Float.floatToIntBits(this.f25480b);
    }

    public final String toString() {
        return "(" + this.f25479a + ',' + this.f25480b + ')';
    }
}
