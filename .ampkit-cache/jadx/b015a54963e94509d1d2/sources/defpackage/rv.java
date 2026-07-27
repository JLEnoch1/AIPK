package defpackage;

/* JADX INFO: loaded from: classes3.dex */
public final class rv {
    public static void a(long j, cq2 cq2Var, cz3[] cz3VarArr) {
        while (true) {
            if (cq2Var.a() <= 1) {
                return;
            }
            int iC = c(cq2Var);
            int iC2 = c(cq2Var);
            int iF = cq2Var.f() + iC2;
            if (iC2 == -1 || iC2 > cq2Var.a()) {
                yy1.i("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                iF = cq2Var.g();
            } else if (iC == 4 && iC2 >= 8) {
                int iF2 = cq2Var.F();
                int iL = cq2Var.L();
                int iO = iL == 49 ? cq2Var.o() : 0;
                int iF3 = cq2Var.F();
                if (iL == 47) {
                    cq2Var.T(1);
                }
                boolean z = iF2 == 181 && (iL == 49 || iL == 47) && iF3 == 3;
                if (iL == 49) {
                    z &= iO == 1195456820;
                }
                if (z) {
                    b(j, cq2Var, cz3VarArr);
                }
            }
            cq2Var.S(iF);
        }
    }

    public static void b(long j, cq2 cq2Var, cz3[] cz3VarArr) {
        int iF = cq2Var.F();
        if ((iF & 64) != 0) {
            cq2Var.T(1);
            int i = (iF & 31) * 3;
            int iF2 = cq2Var.f();
            for (cz3 cz3Var : cz3VarArr) {
                cq2Var.S(iF2);
                cz3Var.a(cq2Var, i);
                if (j != -9223372036854775807L) {
                    cz3Var.b(j, 1, i, 0, null);
                }
            }
        }
    }

    private static int c(cq2 cq2Var) {
        int i = 0;
        while (cq2Var.a() != 0) {
            int iF = cq2Var.F();
            i += iF;
            if (iF != 255) {
                return i;
            }
        }
        return -1;
    }
}
